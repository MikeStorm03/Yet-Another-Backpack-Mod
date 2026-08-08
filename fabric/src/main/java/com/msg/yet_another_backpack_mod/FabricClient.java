package com.msg.yet_another_backpack_mod;

import com.msg.yet_another_backpack_mod.items.YABM_Items;
import com.msg.yet_another_backpack_mod.networking.YABM_Packet;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;

public class FabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        YABM_Client.init();
        YABM_Client.registryMenuScreens();

        KeyBindingHelper.registerKeyBinding(YABM_Client.OPEN_BACKPACK);
        ColorProviderRegistry.ITEM.register((ItemStack stack, int tintIndex) -> {
            if (tintIndex != 0) return -1;
            return DyedItemColor.getOrDefault(stack, DyedItemColor.LEATHER_COLOR);
        }, YABM_Items.IRON_BACKPACK, YABM_Items.GOLD_BACKPACK, YABM_Items.DIAMOND_BACKPACK);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (YABM_Client.OPEN_BACKPACK.consumeClick()) {
                ClientPlayNetworking.send(new YABM_Packet());
            }
        });
    }

}
