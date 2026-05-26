package net.tamao.learningmod.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tamao.learningmod.LearningMod;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LearningMod.MOD_ID);

    //register SPHERE
    public static final DeferredItem<Item> SPHERE = ITEMS.register("sphere",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}