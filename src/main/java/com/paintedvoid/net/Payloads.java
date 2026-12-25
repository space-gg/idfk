package com.paintedvoid.net;

import com.paintedvoid.PaintKeys;
import com.paintedvoid.PaintedVoid;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public final class Payloads {
    private Payloads() {}

    private static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> id(String name) {
        return new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(PaintedVoid.MOD_ID, name));
    }

    /** Server -> client: open the painter for this key. */
    public record OpenPainter(Identifier key) implements CustomPacketPayload {
        public static final Type<OpenPainter> TYPE = id("open_painter");
        public static final StreamCodec<RegistryFriendlyByteBuf, OpenPainter> CODEC = CustomPacketPayload.codec(
                (p, buf) -> buf.writeIdentifier(p.key), buf -> new OpenPainter(buf.readIdentifier()));
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    /** Server -> client: a finished painting (sent on join and whenever someone paints). */
    public record SyncPaint(Identifier key, int[] pixels, String painter) implements CustomPacketPayload {
        public static final Type<SyncPaint> TYPE = id("sync_paint");
        public static final StreamCodec<RegistryFriendlyByteBuf, SyncPaint> CODEC = CustomPacketPayload.codec(
                (p, buf) -> { buf.writeIdentifier(p.key); buf.writeVarIntArray(p.pixels); buf.writeUtf(p.painter); },
                buf -> new SyncPaint(buf.readIdentifier(), buf.readVarIntArray(PaintKeys.MAX_PIXELS), buf.readUtf(64)));
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    /** Client -> server: here is my painting. */
    public record SubmitPaint(Identifier key, int[] pixels) implements CustomPacketPayload {
        public static final Type<SubmitPaint> TYPE = id("submit_paint");
        public static final StreamCodec<RegistryFriendlyByteBuf, SubmitPaint> CODEC = CustomPacketPayload.codec(
                (p, buf) -> { buf.writeIdentifier(p.key); buf.writeVarIntArray(p.pixels); },
                buf -> new SubmitPaint(buf.readIdentifier(), buf.readVarIntArray(PaintKeys.MAX_PIXELS)));
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    /** Client -> server: I closed the painter without finishing. */
    public record CancelPaint(Identifier key) implements CustomPacketPayload {
        public static final Type<CancelPaint> TYPE = id("cancel_paint");
        public static final StreamCodec<RegistryFriendlyByteBuf, CancelPaint> CODEC = CustomPacketPayload.codec(
                (p, buf) -> buf.writeIdentifier(p.key), buf -> new CancelPaint(buf.readIdentifier()));
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }
}
