package com.blazemc.client;

import com.blazemc.client.client.BlazeClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class BlazeMCClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlazeClient.initialize();
    }
}
