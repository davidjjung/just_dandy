
package com.davigj.just_dandy.common.item;

import com.davigj.just_dandy.core.registry.JDParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;

public class FluffyDandelionItem extends BlockItem {
    public FluffyDandelionItem(Block block, Item.Properties properties) {
        super(block, properties);
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseDuration) {
        if (!(level instanceof ServerLevel serverLevel) || !(entity instanceof Player player)) return;
        if (remainingUseDuration % 3 != 0) return;

        RandomSource random = player.getRandom();
        Vec3 look = player.getLookAngle();
        Vec3 origin = player.getEyePosition().add(look.scale(0.25)).add(0.0, -0.08, 0.0);

        double x = origin.x + random.nextGaussian() * 0.015;
        double y = origin.y + random.nextGaussian() * 0.015;
        double z = origin.z + random.nextGaussian() * 0.015;

        Vec3 velocity = look.scale(0.1).add(
                random.nextGaussian() * 0.01,
                random.nextGaussian() * 0.01,
                random.nextGaussian() * 0.01
        );

        serverLevel.sendParticles(
                JDParticleTypes.DANDELION_FLUFF.get(),
                x, y, z,
                0,
                velocity.x, velocity.y, velocity.z,
                1.0D
        );
    }
}
