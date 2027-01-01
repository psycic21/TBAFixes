package com.tba.fixes;

import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(TbaFixes.MOD_ID)
public final class TbaFixes {
    public static final String MOD_ID = "tbafixes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public TbaFixes() {
        LOGGER.info("Loaded TBA Pack Fixes (ManaPod DH tint fix, TX Jade split fix, OmniPots/Botania static hook, sgearmetalworks bucket models)");
    }
}
