package net.reianis.frecurbase.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemLore;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.reianis.frecurbase.FreCurrencyBase;

import java.util.List;

public class FreCoins {
    public static final DeferredRegister.Items FRECOINS = DeferredRegister.createItems(FreCurrencyBase.MOD_ID);

    public static final DeferredItem<Item> ONE_FRITZ = FRECOINS.register("one_fritz",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TWO_FRITZ = FRECOINS.register("two_fritz",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FIVE_FRITZ = FRECOINS.register("five_fritz",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> FRECURR = FRECOINS.register("frecurr",
            () -> new Item(new Item.Properties()
                    .component(DataComponents.LORE, new ItemLore(
                            List.of(
                            Component.translatable("item.frecurbase.frecur.lore.line1")
                            )))));



    public static void register(IEventBus eventBus) {
        FRECOINS.register(eventBus);
    }
}
