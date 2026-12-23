
package com.davigj.just_dandy.client;

import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;
import net.neoforged.neoforge.client.IArmPoseTransformer;

public class JDEnumExtensions {
    public static final EnumProxy<HumanoidModel.ArmPose> JUST_DANDY_BLOW = new EnumProxy<>(HumanoidModel.ArmPose.class, false, (IArmPoseTransformer) JDEnumExtensions::blowUp);

    private static void blowUp(HumanoidModel<?> model, LivingEntity entity, HumanoidArm arm) {
        ModelPart armPart = arm == HumanoidArm.RIGHT ? model.rightArm : model.leftArm;
        float side = arm == HumanoidArm.RIGHT ? 1.0F : -1.0F;

        armPart.xRot = model.head.xRot - 1.20F;
        armPart.yRot = model.head.yRot - side * 0.12F;
        armPart.zRot = side * 0.22F;

        AnimationUtils.bobModelPart(armPart, entity.tickCount, -side);
    }
}
