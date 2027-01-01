package owmii.powah.block.reactor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import owmii.powah.util.ValueIOUtil;

public class Builder {
    private final ReactorBlockEntity reactor;
    private List<BlockPos> queue = new ArrayList<>();
    public boolean built;
    private boolean validated;
    private boolean demolishing;

    private int delay = 5;

    private enum StructureStatus {
        COMPLETE,
        INCOMPLETE,
        UNLOADED
    }

    public Builder(ReactorBlockEntity reactor) {
        this.reactor = reactor;
    }

    public void read(ValueInput input) {
        this.built = input.getBooleanOr("built", false);
        this.validated = false;
        if (!this.built) {
            this.queue = ValueIOUtil.readPosList(input, "queue_pos", new ArrayList<>());
        } else {
            this.queue.clear();
        }
    }

    public void write(ValueOutput output) {
        output.putBoolean("built", this.built);
        if (!this.built) {
            ValueIOUtil.writePosList(output, this.queue, "queue_pos");
        }
    }

    public boolean isBuilding() {
        return !this.queue.isEmpty();
    }

    public boolean isDone(Level world) {
        if (this.built) {
            if (this.validated) {
                return true;
            }
            return validateOrUpdateStructure(world);
        } else if (!this.queue.isEmpty()) {
            if (this.delay-- <= 0) {
                Iterator<BlockPos> itr = this.queue.iterator();
                while (itr.hasNext()) {
                    BlockPos pos = itr.next();
                    BlockState state = this.reactor.getBlock().defaultBlockState();
                    if (!world.getBlockState(pos).canBeReplaced()) {
                        this.demolish(world);
                        return false;
                    }
                    world.setBlock(pos, state.setValue(ReactorBlock.CORE, false), 3);
                    BlockEntity tileEntity = world.getBlockEntity(pos);
                    if (tileEntity instanceof ReactorPartBlockEntity part) {
                        part.setCorePos(this.reactor.getBlockPos());
                        world.levelEvent(2001, pos, Block.getId(this.reactor.getBlockState()));
                        itr.remove();
                        this.delay = 5;
                        return false;
                    }
                }
            }
        } else if (this.reactor.ticks % 20 == 0 || this.delay == 5) {
            this.delay = 0;
            return validateOrUpdateStructure(world);
        }
        return false;
    }

    private StructureStatus checkStructure(Level world) {
        BlockPos corePos = this.reactor.getBlockPos();
        for (BlockPos pos : getPosList()) {
            if (!world.isLoaded(pos)) {
                return StructureStatus.UNLOADED;
            }
            if (!world.getBlockState(pos).is(this.reactor.getBlock())) {
                return StructureStatus.INCOMPLETE;
            }
            if (!(world.getBlockEntity(pos) instanceof ReactorPartBlockEntity part)
                    || part.isOwnedByOtherReactor(world, corePos)) {
                return StructureStatus.INCOMPLETE;
            }
        }
        return StructureStatus.COMPLETE;
    }

    private boolean validateOrUpdateStructure(Level world) {
        StructureStatus status = checkStructure(world);
        if (status == StructureStatus.UNLOADED) {
            return false;
        }
        if (status == StructureStatus.INCOMPLETE) {
            if (this.built) {
                this.built = false;
                this.reactor.sync();
            }
            return false;
        }

        BlockPos corePos = this.reactor.getBlockPos();
        boolean wasBuilt = this.built;
        for (BlockPos pos : getPosList()) {
            if (world.getBlockEntity(pos) instanceof ReactorPartBlockEntity part) {
                boolean changed = false;
                if (!part.getCorePos().equals(corePos)) {
                    part.setCorePos(corePos);
                    changed = true;
                }
                boolean shouldBeExtractor = isExtractorPos(corePos, pos);
                if (part.isExtractor() != shouldBeExtractor) {
                    part.setExtractor(shouldBeExtractor);
                    // Send block update to make cables reconnect
                    world.updateNeighborsAt(pos, part.getBlock());
                    changed = true;
                }
                if (!part.isBuilt()) {
                    part.setBuilt(true);
                    changed = true;
                }
                if (changed) {
                    part.sync();
                }
            }
        }
        this.built = true;
        this.validated = true;
        if (!wasBuilt) {
            this.reactor.sync();
            return false;
        }
        return true;
    }

    private static boolean isExtractorPos(BlockPos corePos, BlockPos pos) {
        int dx = pos.getX() - corePos.getX();
        int dy = pos.getY() - corePos.getY();
        int dz = pos.getZ() - corePos.getZ();
        return (dy == 0 && Math.abs(dx) + Math.abs(dz) == 1)
                || (dx == 0 && dy == 3 && dz == 0);
    }

    public void shuffle() {
        this.queue.addAll(getPosList());
        Collections.shuffle(this.queue);
    }

    public void demolish(Level world) {
        if (this.demolishing) {
            return;
        }
        this.demolishing = true;
        try {
            List<BlockPos> list = getPosList();
            list.add(this.reactor.getBlockPos());
            list.removeAll(this.queue);
            int count = 0;
            for (BlockPos blockPos : list) {
                if (isOwnedBlock(world, blockPos)) {
                    count++;
                    world.setBlock(blockPos, Blocks.AIR.defaultBlockState(), 3);
                }
            }
            int total = count + this.queue.size();
            this.queue.clear();
            this.built = false;
            this.validated = false;
            if (total > 0) {
                Block.popResource(world, this.reactor.getBlockPos(), new ItemStack(this.reactor.getBlock(), total));
            }
            if (world.getBlockEntity(this.reactor.getBlockPos()) == this.reactor
                    && world.getBlockState(this.reactor.getBlockPos()).is(this.reactor.getBlock())) {
                world.setBlock(this.reactor.getBlockPos(), Blocks.AIR.defaultBlockState(), 3);
            }
        } finally {
            this.demolishing = false;
        }
    }

    private boolean isOwnedBlock(Level world, BlockPos blockPos) {
        if (!world.getBlockState(blockPos).is(this.reactor.getBlock())) {
            return false;
        }
        if (blockPos.equals(this.reactor.getBlockPos())) {
            return world.getBlockEntity(blockPos) == this.reactor;
        }
        return world.getBlockEntity(blockPos) instanceof ReactorPartBlockEntity part
                && part.getCorePos().equals(this.reactor.getBlockPos());
    }

    public static boolean isPartPos(BlockPos corePos, BlockPos partPos) {
        int dx = partPos.getX() - corePos.getX();
        int dy = partPos.getY() - corePos.getY();
        int dz = partPos.getZ() - corePos.getZ();
        return dx >= -1 && dx <= 1 && dy >= 0 && dy <= 3 && dz >= -1 && dz <= 1
                && (dx != 0 || dy != 0 || dz != 0);
    }

    public List<BlockPos> getPosList() {
        final BlockPos pos = this.reactor.getBlockPos();
        return BlockPos.betweenClosedStream(pos.offset(-1, 0, -1), pos.offset(1, 3, 1))
                .map(BlockPos::immutable)
                .filter(pos1 -> !pos1.equals(pos))
                .collect(Collectors.toList());
    }
}
