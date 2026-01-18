package com.slycex.HyEconomy;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.slycex.HyEconomy.commands.BalanceCommand;
import com.slycex.HyEconomy.commands.GiveMoneyCommand;
import com.slycex.HyEconomy.components.EconomyComponent;

import javax.annotation.Nonnull;

public class EconomyPlugin extends JavaPlugin {

    public static ComponentType<EntityStore, EconomyComponent> ECONOMY_COMPONENT;

    public EconomyPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        getCommandRegistry().registerCommand(new BalanceCommand());
        getCommandRegistry().registerCommand(new GiveMoneyCommand());

        // ✅ REGISTRATION OFFICIELLE ECS (EntityStore)
        ECONOMY_COMPONENT =
                this.getEntityStoreRegistry()
                        .registerComponent(
                                EconomyComponent.class,
                                EconomyComponent::new
                        );
    }
}
