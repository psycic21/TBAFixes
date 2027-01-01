package com.tba.fixes.compat;

import com.thaumaturgicexploration.brazier.SoulBrazierBlockEntity;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.StreamServerDataProvider;
import snownee.jade.api.config.IPluginConfig;

public final class TXBrazierJadeCompat {
    public static final Identifier BRAZIER_UID = Identifier.fromNamespaceAndPath("thaumaturgicexploration", "soul_brazier");

    private TXBrazierJadeCompat() {}

    public record BrazierDataPayload(boolean active, int warp) {
        public static final StreamCodec<ByteBuf, BrazierDataPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            BrazierDataPayload::active,
            ByteBufCodecs.VAR_INT,
            BrazierDataPayload::warp,
            BrazierDataPayload::new
        );
    }

    public enum BrazierServerProvider implements StreamServerDataProvider<BlockAccessor, BrazierDataPayload> {
        INSTANCE;

        @Override
        public BrazierDataPayload streamData(BlockAccessor accessor) {
            if (accessor.getBlockEntity() instanceof SoulBrazierBlockEntity be) {
                return new BrazierDataPayload(be.active(), be.storedWarp());
            }
            return new BrazierDataPayload(false, 0);
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, BrazierDataPayload> streamCodec() {
            return BrazierDataPayload.CODEC.cast();
        }

        @Override
        public Identifier getUid() {
            return BRAZIER_UID;
        }
    }

    public enum BrazierClientProvider implements IBlockComponentProvider {
        INSTANCE;

        @Override
        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
            BrazierServerProvider.INSTANCE.decodeFromData(accessor).ifPresent(info -> {
                tooltip.add(Component.translatable(
                    info.active()
                        ? "jade.thaumaturgicexploration.brazier.lit"
                        : "jade.thaumaturgicexploration.brazier.out"
                ));
                if (info.warp() > 0) {
                    tooltip.add(Component.translatable("jade.thaumaturgicexploration.brazier.warp", info.warp()));
                }
            });
        }

        @Override
        public Identifier getUid() {
            return BRAZIER_UID;
        }
    }
}
