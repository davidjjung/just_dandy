package com.davigj.just_dandy.core.other;

import com.davigj.just_dandy.client.JDClientItemExtensions;
import com.davigj.just_dandy.core.JustDandy;
import com.davigj.just_dandy.core.registry.JDItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = JustDandy.MOD_ID, value = Dist.CLIENT)
public class JDClientEvents {
    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new JDClientItemExtensions(), JDItems.FLUFFY_DANDELION_ITEM.get());
    }
}
