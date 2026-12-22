package net.spudacious5705.shops.screen.networking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
public final class NetworkHelper {
    public static void register() {
        PayloadTypeRegistry.playC2S().register(ShopTabSyncPkt.TYPE, ShopTabSyncPkt.STREAM_CODEC);
        PayloadTypeRegistry.playS2C().register(ShopTabSyncPkt.TYPE, ShopTabSyncPkt.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ToggleSyncPkt.TYPE, ToggleSyncPkt.STREAM_CODEC);
        PayloadTypeRegistry.playS2C().register(ToggleSyncPkt.TYPE, ToggleSyncPkt.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(ShopSelfDemotePkt.TYPE, ShopSelfDemotePkt.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ShopTabSyncPkt.TYPE, (packet, ctx) -> ctx.server().execute(() -> packet.handleServerSide(ctx.player())));
        ServerPlayNetworking.registerGlobalReceiver(ToggleSyncPkt.TYPE, (packet, ctx) -> ctx.server().execute(() -> packet.handleServerSide(ctx.player())));
        ServerPlayNetworking.registerGlobalReceiver(ShopSelfDemotePkt.TYPE, (packet, ctx) -> ctx.server().execute(() -> packet.handle(ctx.player())));
    }
}
