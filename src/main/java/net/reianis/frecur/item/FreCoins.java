package net.reianis.frecur.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.reianis.frecur.FreCurrency;

public class FreCoins {
    public static final DeferredRegister.Items FRECOINS = DeferredRegister.createItems(FreCurrency.MOD_ID);

    public static final DeferredItem<Item> ONE_FRITZ = FRECOINS.register("one_fritz",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TWO_FRITZ = FRECOINS.register("two_fritz",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FIVE_FRITZ = FRECOINS.register("five_fritz",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TEN_FRITZ = FRECOINS.register("ten_fritz",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TWENTY_FRITZ = FRECOINS.register("twenty_fritz",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FIFTY_FRITZ = FRECOINS.register("fifty_fritz",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        FRECOINS.register(eventBus);
    }
}
