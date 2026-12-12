package owmii.powah.lib.logistics.inventory;

import java.util.List;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import owmii.powah.lib.logistics.inventory.slot.SlotBase;

public abstract class BaseMenu extends AbstractContainerMenu {
    public final Player player;
    public final Level world;

    public BaseMenu(@Nullable MenuType<?> type, int id, Inventory inventory, FriendlyByteBuf buffer) {
        this(type, id, inventory);
    }

    public BaseMenu(@Nullable MenuType<?> type, int id, Inventory inventory) {
        super(type, id);
        this.player = inventory.player;
        this.world = this.player.level();
        init(inventory);
    }

    protected void init(Inventory inventory) {
    }

    @Override
    public void initializeContents(int stateId, List<ItemStack> items, ItemStack carried) {
        for (int i = 0; i < items.size(); ++i) {
            var slot = this.getSlot(i);
            if (slot instanceof SlotBase slotIh) {
                slotIh.initialize(items.get(i));
            } else {
                slot.set(items.get(i));
            }
        }

        this.setCarried(carried);
        this.stateId = stateId;
    }

    protected void addPlayerInventory(Inventory playerInventory, int x, int y, int yDif) {
        for (int l = 0; l < 3; ++l) {
            for (int k = 0; k < 9; ++k) {
                addSlot(new Slot(playerInventory, k + l * 9 + 9, x + k * 18, l * 18 + y, Slot.Section.INVENTORY));
            }
        }
        for (int i1 = 0; i1 < 9; ++i1) {
            addSlot(new Slot(playerInventory, i1, x + i1 * 18, y + 54 + yDif, Slot.Section.HOTBAR));
        }
    }

    @Override
    public boolean stillValid(Player playerIn) {
        return true;
    }

    public static final AbstractContainerMenu DUMMY = new AbstractContainerMenu(null, 0) {
        @Override
        public boolean stillValid(Player playerIn) {
            return true;
        }

        @Override
        public ItemStack quickMoveStack(Player player, int index) {
            return ItemStack.EMPTY;
        }
    };
}
