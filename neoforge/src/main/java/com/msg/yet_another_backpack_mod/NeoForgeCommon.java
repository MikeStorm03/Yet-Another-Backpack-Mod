package com.msg.yet_another_backpack_mod;

import com.msg.yet_another_backpack_mod.items.BackpackItem;
import com.msg.yet_another_backpack_mod.items.YABM_Items;
import com.msg.yet_another_backpack_mod.networking.YABM_Packet;

import io.wispforest.accessories.api.slot.SlotReference;
import net.minecraft.core.Registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.NAMESPACE)
@EventBusSubscriber(modid = Constants.NAMESPACE)
public class NeoForgeCommon {

    public NeoForgeCommon() {
        Common.init();
    }

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        Registry<?> registry = event.getRegistry();
        if (registry.equals(BuiltInRegistries.ITEM)) YABM_Items.init();
    }

    @SubscribeEvent
    public static void registerPayloadHandlerEvent(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer( YABM_Packet.ID,
                                YABM_Packet.CODEC,
                                (data, context) -> {
                                    Player player = context.player();
                                    SlotReference backSlot = SlotReference.of(player, "back", 0);
                                    ((BackpackItem) backSlot.getStack().getItem()).useKeybind(player.level(), player, backSlot);
                                }
        );
    }
}