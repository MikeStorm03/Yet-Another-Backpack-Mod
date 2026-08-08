package com.msg.yet_another_backpack_mod.networking;

import com.msg.yet_another_backpack_mod.Constants;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record YABM_Packet() implements CustomPacketPayload {
	public static final CustomPacketPayload.Type<YABM_Packet> ID = new CustomPacketPayload.Type<>(Constants.resourcesLocation("open_backpack"));
	public static final StreamCodec<RegistryFriendlyByteBuf, YABM_Packet> CODEC = StreamCodec.unit(new YABM_Packet());
	@Override
	public Type<? extends CustomPacketPayload> type() {
		return ID;
	}
}