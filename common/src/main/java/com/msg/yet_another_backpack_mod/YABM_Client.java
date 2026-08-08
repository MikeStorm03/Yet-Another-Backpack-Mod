package com.msg.yet_another_backpack_mod;

import org.lwjgl.glfw.GLFW;

import com.msg.yet_another_backpack_mod.items.YABM_Items;
import com.msg.yet_another_backpack_mod.items.client.BackpackRenderer;
import com.msg.yet_another_backpack_mod.menu.BackpackMenuScreen;
import com.msg.yet_another_backpack_mod.menu.YABM_MenuType;

import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.MenuScreens;

public class YABM_Client {
    public static final KeyMapping OPEN_BACKPACK= new KeyMapping("key.yet_another_backpack_mod.open_backpack", GLFW.GLFW_KEY_B, "key.category.yet_another_backpack_mod");

    public static void init() {
        AccessoriesRendererRegistry.registerRenderer(YABM_Items.IRON_BACKPACK, () -> new BackpackRenderer());
        AccessoriesRendererRegistry.registerRenderer(YABM_Items.GOLD_BACKPACK, () -> new BackpackRenderer());
        AccessoriesRendererRegistry.registerRenderer(YABM_Items.DIAMOND_BACKPACK, () -> new BackpackRenderer());
    }

    public static void registryMenuScreens(){
    
        MenuScreens.register(YABM_MenuType.GENERIC_3x3, BackpackMenuScreen::new);
        MenuScreens.register(YABM_MenuType.GENERIC_3x6, BackpackMenuScreen::new);
        MenuScreens.register(YABM_MenuType.GENERIC_3x9, BackpackMenuScreen::new);

    }

}
