
package com.davigj.just_dandy.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;

public class JDClientItemExtensions implements IClientItemExtensions {
    @Override
    public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, @NotNull InteractionHand hand, @NotNull ItemStack itemStack) {
        if (entityLiving.isUsingItem() && entityLiving.getUsedItemHand() == hand) {
            return JDEnumExtensions.JUST_DANDY_BLOW.getValue();
        }
        return null;
    }

    @Override
    public boolean applyForgeHandTransform(@NotNull PoseStack poseStack, LocalPlayer player, @NotNull HumanoidArm arm, @NotNull ItemStack itemInHand, float partialTick, float equipProcess, float swingProcess) {
        if (player.isUsingItem() && player.getUsedItemHand() == (arm == player.getMainArm() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND)) {
            float side = arm == HumanoidArm.RIGHT ? 1.0F : -1.0F;

            poseStack.translate(side * 0.5F, -0.5F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(side * 90.0F));
            poseStack.mulPose(Axis.XP.rotationDegrees(40.0F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(side * 3.6F));
        }

        return false;
    }
}
