package com.slycex.HyEconomy.components;

import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class EconomyComponent implements Component<EntityStore> {
    private long balance;

    public EconomyComponent() {
        this.balance = 0;
    }

    public EconomyComponent(long initialBalance) {
        this.balance = initialBalance;
    }

    public long getBalance() {
        return balance;
    }

    public void setBalance(long balance) {
        this.balance = balance;
    }

    @Override
    @Nonnull
    public Component<EntityStore> clone() {
        return new EconomyComponent(this.balance);
    }
}