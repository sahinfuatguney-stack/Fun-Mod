package com.fuat.funmod.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FunModClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("funmod");

    @Override
    public void onInitializeClient() {
        LOGGER.info("[FUN-MOD-DIAG] Client initializer entered.");
        // Client-only rendering registrations are added alongside the dedicated mob models.
        LOGGER.info("[FUN-MOD-DIAG] Client initializer completed.");
    }
}
