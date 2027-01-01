package com.thaumaturgicexploration.brazier;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SoulBrazierBlockEntity extends BlockEntity {
    public SoulBrazierBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public boolean active() {
        return false;
    }

    public int storedWarp() {
        return 0;
    }
}
