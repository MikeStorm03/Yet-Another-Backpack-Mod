package com.msg.yet_another_backpack_mod.networking;

import com.msg.yet_another_backpack_mod.items.BackpackItem;

import io.wispforest.accessories.api.slot.SlotReference;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

public class ServerPacketHandler {
    public static void init(){
        ServerPlayNetworking.registerGlobalReceiver(YABM_Packet.ID,
			(payload, context) -> {
                ServerPlayer player = context.player();
                SlotReference backSlot = SlotReference.of(player, "back", 0);
                ((BackpackItem) backSlot.getStack().getItem()).useKeybind(player.level(), player, backSlot);
			}
		);
    }
}