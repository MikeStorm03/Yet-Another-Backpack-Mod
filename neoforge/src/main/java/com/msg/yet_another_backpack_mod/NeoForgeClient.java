package com.msg.yet_another_backpack_mod;

import com.msg.yet_another_backpack_mod.items.YABM_Items;
import com.msg.yet_another_backpack_mod.menu.BackpackMenuScreen;
import com.msg.yet_another_backpack_mod.menu.YABM_MenuType;
import com.msg.yet_another_backpack_mod.networking.YABM_Packet;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = Constants.NAMESPACE, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Constants.NAMESPACE, value = Dist.CLIENT)
public class NeoForgeClient {

    public NeoForgeClient(){
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        YABM_Client.init();
    }

    @SubscribeEvent
    public static void onRegisterMenuScreen(RegisterEvent event){
        Registry<?> registry = event.getRegistry();
        if (registry.equals(BuiltInRegistries.MENU)){
            YABM_Client.registryMenuScreens();
        }
    }

    @SubscribeEvent
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        event.register(YABM_Client.OPEN_BACKPACK);
    }
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (YABM_Client.OPEN_BACKPACK.consumeClick()) {
            PacketDistributor.sendToServer(new YABM_Packet());
        }
    }

    @SubscribeEvent
    public static void registryItemColor(RegisterColorHandlersEvent.Item event){
        event.register((ItemStack stack, int tintIndex) -> {
                            if (tintIndex != 0) return -1;
                            return DyedItemColor.getOrDefault(stack, DyedItemColor.LEATHER_COLOR);
                        }, YABM_Items.IRON_BACKPACK, YABM_Items.GOLD_BACKPACK, YABM_Items.DIAMOND_BACKPACK
        );
    }
}
