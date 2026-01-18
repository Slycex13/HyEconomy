package com.slycex.HyEconomy.services;

import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.slycex.HyEconomy.EconomyPlugin;
import com.slycex.HyEconomy.components.EconomyComponent;

public class EconomyService {

    private EconomyComponent getOrCreate(Player player) {

        EntityStore entityStore = player.getWorld().getEntityStore();
        Store<EntityStore> store = entityStore.getStore();

        EconomyComponent component =
                store.getComponent(
                        player.getReference(),
                        EconomyPlugin.ECONOMY_COMPONENT
                );

        if (component == null) {
            component = new EconomyComponent();
            store.addComponent(
                    player.getReference(),
                    EconomyPlugin.ECONOMY_COMPONENT,
                    component
            );
        }

        return component;
    }

    // exemples simples
    public long getBalance(Player player) {
        return getOrCreate(player).getBalance();
    }

    public void deposit(Player player, long amount) {
        if (amount <= 0) return;
        EconomyComponent wallet = getOrCreate(player);
        wallet.setBalance(wallet.getBalance() + amount);
    }

    public boolean withdraw(Player player, long amount) {
        if (amount <= 0) return false;
        EconomyComponent wallet = getOrCreate(player);
        if (wallet.getBalance() < amount) return false;
        wallet.setBalance(wallet.getBalance() - amount);
        return true;
    }
}
