package net.reianis.frecurbase.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.reianis.frecurbase.FreCurrencyBase;

public class CurIngredients {
    public static final DeferredRegister.Items CURINGRED = DeferredRegister.createItems(FreCurrencyBase.MOD_ID);

    public static final DeferredItem<Item> CRUDE_BRASS = CURINGRED.register("crude_brass",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHUNK_OF_CRUDE_BRASS = CURINGRED.register("chunk_of_crude_brass",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HUGE_CHUNK_OF_CRUDE_BRASS = CURINGRED.register("huge_chunk_of_crude_brass",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        CURINGRED.register(eventBus);
    }
}
