package org.yorpgorp.bizzarecraft.payloads;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.yorpgorp.bizzarecraft.Bizzarecraft;

public record AbilityInsertRequestPayload() implements CustomPacketPayload {

    public static final Type<AbilityInsertRequestPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(Bizzarecraft.MODID, "ability_inv"));

    // No data needed, so codec just writes/reads nothing
    public static final StreamCodec<ByteBuf, AbilityInsertRequestPayload> STREAM_CODEC =
            StreamCodec.unit(new AbilityInsertRequestPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}