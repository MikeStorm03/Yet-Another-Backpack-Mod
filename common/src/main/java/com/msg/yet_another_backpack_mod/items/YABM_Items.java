package com.msg.yet_another_backpack_mod.items;

import com.msg.yet_another_backpack_mod.Constants;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class YABM_Items {

    // Backpack items
    public static final Item IRON_BACKPACK = registerBackpackItem("small_backpack", 9);
    public static final Item GOLD_BACKPACK = registerBackpackItem("medium_backpack", 18);
    public static final Item DIAMOND_BACKPACK = registerBackpackItem("large_backpack", 27);

    // Creative tabs
    public static final CreativeModeTab CREATIVE_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                                                                        Constants.resourcesLocation("yet_another_backpack_mod"),
                                                                        CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                                                                            .title(Component.translatable("itemgroup.yet_another_backpack_mod"))
                                                                            .icon(() -> new ItemStack(IRON_BACKPACK))
                                                                            .displayItems((parameters, output) -> {
                                                                                output.accept(IRON_BACKPACK);
                                                                                output.accept(GOLD_BACKPACK);
                                                                                output.accept(DIAMOND_BACKPACK);
                                                                            })
                                                                            .build());

    public static final Item registerBackpackItem(String name, int size) {
        return Registry.register(BuiltInRegistries.ITEM, Constants.resourcesLocation(name), new BackpackItem(new Item.Properties(), size));
    }

    public static final void init(){}
}