package com.chameleon538.createlikeplacement;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CreateLikePlacementMod.MOD_ID)
public class CreateLikePlacementMod {
    public static final String MOD_ID = "create_like_placement";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateLikePlacementMod() {
        LOGGER.info("Create Like Placement loaded.");
    }
}
