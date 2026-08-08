package com.msg.yet_another_backpack_mod;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.resources.ResourceLocation;

public interface Constants {

	String NAMESPACE = "yet_another_backpack_mod";
	String MOD_NAME = "Yet Another Backpack Mod";
	Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    static ResourceLocation resourcesLocation(String path){
        return ResourceLocation.fromNamespaceAndPath(NAMESPACE, path);
    }
}