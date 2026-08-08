package com.msg.yet_another_backpack_mod.menu;

import com.msg.yet_another_backpack_mod.Constants;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public class YABM_MenuType {

    public static final MenuType<BackpackMenu> GENERIC_3x3 = Registry.register(BuiltInRegistries.MENU, Constants.resourcesLocation("backpack_3x3"), new MenuType<>(BackpackMenu::threeColumns, FeatureFlags.VANILLA_SET));
    public static final MenuType<BackpackMenu> GENERIC_3x6 = Registry.register(BuiltInRegistries.MENU, Constants.resourcesLocation("backpack_3x6"), new MenuType<>(BackpackMenu::sixColumns, FeatureFlags.VANILLA_SET));
    public static final MenuType<BackpackMenu> GENERIC_3x9 = Registry.register(BuiltInRegistries.MENU, Constants.resourcesLocation("backpack_3x9"), new MenuType<>(BackpackMenu::nineColumns, FeatureFlags.VANILLA_SET));

    public static void init(){}

}
