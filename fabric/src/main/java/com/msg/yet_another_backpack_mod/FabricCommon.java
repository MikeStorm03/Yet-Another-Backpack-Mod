package com.msg.yet_another_backpack_mod;

import com.msg.yet_another_backpack_mod.items.YABM_Items;
import com.msg.yet_another_backpack_mod.menu.YABM_MenuType;
import com.msg.yet_another_backpack_mod.networking.ServerPacketHandler;
import com.msg.yet_another_backpack_mod.networking.YABM_Packet;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class FabricCommon implements ModInitializer {

    @Override
    public void onInitialize() {

        Common.init();
        YABM_Items.init();
        YABM_MenuType.init();

        PayloadTypeRegistry.playC2S().register(YABM_Packet.ID, YABM_Packet.CODEC);
        ServerPacketHandler.init();
    }
}
