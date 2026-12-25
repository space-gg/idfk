package com.paintedvoid.client;

import com.paintedvoid.net.Payloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

/** Stage 1 of the 26.4 port: the painter only. The world doesn't show paintings yet. */
public class PaintedVoidClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(Payloads.SyncPaint.TYPE, (p, ctx) -> {});
        ClientPlayNetworking.registerGlobalReceiver(Payloads.OpenPainter.TYPE,
                (p, ctx) -> ctx.client().gui.setScreen(new PaintScreen(p.key())));
    }
}
