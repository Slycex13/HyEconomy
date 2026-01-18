package com.slycex.HyEconomy;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.slycex.HyEconomy.commands.HyEconomyCommand;
import com.slycex.HyEconomy.components.EconomyComponent;
import com.slycex.HyEconomy.events.PlayerHudListener;

import javax.annotation.Nonnull;

public class EconomyPlugin extends JavaPlugin {

    public static ComponentType<EntityStore, EconomyComponent> ECONOMY_COMPONENT;
    PlayerHudListener hudListener = new PlayerHudListener();

    public EconomyPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        getCommandRegistry().registerCommand(new HyEconomyCommand());
        getEventRegistry().register(
                PlayerReadyEvent.class,
                (String) null,
                hudListener::handle
        );


        // ✅ REGISTRATION OFFICIELLE ECS (EntityStore)
        ECONOMY_COMPONENT =
                this.getEntityStoreRegistry()
                        .registerComponent(
                                EconomyComponent.class,
                                EconomyComponent::new
                        );
    }
}
