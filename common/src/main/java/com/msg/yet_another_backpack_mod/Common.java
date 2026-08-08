package com.msg.yet_another_backpack_mod;

import com.msg.yet_another_backpack_mod.platform.Services;

public class Common {

    public static void init() {

        Constants.LOG.info("Mod {} is running on {}! we are currently in a {} environment!", 
                            Constants.MOD_NAME,
                            Services.PLATFORM.getPlatformName(),
                            Services.PLATFORM.getEnvironmentName());
    }
}