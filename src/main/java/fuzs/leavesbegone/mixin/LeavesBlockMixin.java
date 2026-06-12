package fuzs.leavesbegone.mixin;

import fuzs.leavesbegone.LeavesBeGone;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(LeavesBlock.class)
public abstract class LeavesBlockMixin {
    @Unique
    private boolean leavesbegone$wasNotRandomlyTicking;

    @Inject(method = "scheduledTick", at = @At("HEAD"))
    private void leavesbegone$onScheduledTickHead(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {
        this.leavesbegone$wasNotRandomlyTicking = !state.hasRandomTicks();
    }

    @Inject(method = "scheduledTick", at = @At("TAIL"))
    private void leavesbegone$onScheduledTickTail(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {
        BlockState newState = world.getBlockState(pos);
        if (newState.isOf(state.getBlock())) {
            if (this.leavesbegone$wasNotRandomlyTicking && newState.hasRandomTicks()) {
                int min = LeavesBeGone.CONFIG.minimumDecayTicks;
                int max = LeavesBeGone.CONFIG.maximumDecayTicks;
                int delay = min + random.nextInt(Math.max(1, max - min));
                world.getBlockTickScheduler().schedule(pos, newState.getBlock(), delay);
            } else if (!this.leavesbegone$wasNotRandomlyTicking && newState.hasRandomTicks()) {
                newState.randomTick(world, pos, random);
            }
        }
    }
}
