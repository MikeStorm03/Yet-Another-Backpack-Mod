package com.msg.yet_another_backpack_mod.items;

import java.util.ArrayList;

import com.msg.yet_another_backpack_mod.menu.BackpackMenu;
import com.msg.yet_another_backpack_mod.menu.YABM_MenuType;

import io.wispforest.accessories.api.AccessoryItem;
import io.wispforest.accessories.api.slot.SlotReference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;

public class BackpackItem extends AccessoryItem {

    private final int size;

    public BackpackItem(Properties properties, int size) {
        super(properties.stacksTo(1));
        this.size = size;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack itemStack = player.getItemInHand(usedHand);
        return openBackpack(level, player, itemStack);
    }

    // public InteractionResultHolder<ItemStack> useKeybind(Level level, Player player, Slot slot) {
    //     ItemStack itemStack = slot.getItem();
    //     return openBackpack(level, player, itemStack);
    // }

    public InteractionResultHolder<ItemStack> useKeybind(Level level, Player player, SlotReference slot) {
        if (slot.isValid()) {
            ItemStack itemStack = slot.getStack();
            if (itemStack.is(this)) {
                return openBackpack(level, player, itemStack);
            }
        }
        return InteractionResultHolder.consume(new ItemStack(Items.AIR));
    }

    private InteractionResultHolder<ItemStack> openBackpack(Level level, Player player, ItemStack stack) {
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            Container backpackInv = validate_slot(stack, new SimpleContainer(this.size));
            serverPlayer.openMenu(new SimpleMenuProvider(
                        (containerId, inventory, player1) -> 
                            this.createMenu(containerId, inventory, backpackInv, stack),
                            stack.getHoverName()
                    ));
            return InteractionResultHolder.success(stack);
        }

        return InteractionResultHolder.consume(stack);
    }

    private Container validate_slot(ItemStack itemStack, SimpleContainer container){
        if (itemStack.has(DataComponents.CONTAINER)){

            int slot = 0;
            ArrayList<ItemStack> innerStack = new ArrayList<>();

            for (ItemStack stack : itemStack.get(DataComponents.CONTAINER).stream().toList()) {
                if (slot >= this.size) break;
                innerStack.add(stack);
                slot++;
            }

            ItemContainerContents invStacks = ItemContainerContents.fromItems(innerStack);
            itemStack.set(DataComponents.CONTAINER, invStacks);

            invStacks.copyInto(container.getItems());
        }

        return container;
    }

    private AbstractContainerMenu createMenu(int containerId, Inventory inventory, Container container, ItemStack itemStack) {
        switch (this.size) {
            case 9:
                return new BackpackMenu(YABM_MenuType.GENERIC_3x3, containerId, inventory, container, 3, 3, itemStack);
            case 18:
                return new BackpackMenu(YABM_MenuType.GENERIC_3x6, containerId, inventory, container, 3, 6, itemStack);
            default:
                return new BackpackMenu(YABM_MenuType.GENERIC_3x9, containerId, inventory, container, 3, 9, itemStack);
        }
    }

    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }

    @Override
    public boolean canEquipFromUse(ItemStack stack) {
        return false;
    }
}