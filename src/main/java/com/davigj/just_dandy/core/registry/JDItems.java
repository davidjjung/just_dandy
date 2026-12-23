package com.davigj.just_dandy.core.registry;

import com.davigj.just_dandy.common.item.FluffyDandelionItem;
import com.davigj.just_dandy.core.JustDandy;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

import static com.davigj.just_dandy.core.registry.JDBlocks.FLUFFY_DANDELION;

public class JDItems {
    public static final ItemSubRegistryHelper ITEMS= JustDandy.REGISTRY_HELPER.getItemSubHelper();

    public static final DeferredItem<FluffyDandelionItem> FLUFFY_DANDELION_ITEM = ITEMS.createItem("fluffy_dandelion", () -> new FluffyDandelionItem(FLUFFY_DANDELION.get(), new Item.Properties()));

}
