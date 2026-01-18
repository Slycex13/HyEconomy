package com.slycex.HyEconomy.events;

import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.slycex.HyEconomy.ui.WalletUI;

import java.util.concurrent.TimeUnit;

public class PlayerHudListener {

    public void handle(PlayerReadyEvent event) {
        Player player = event.getPlayer();
        Ref<EntityStore> senderRef = event.getPlayerRef();

        // Exécuter dans le contexte du monde pour la sécurité des threads
        assert player.getWorld() != null;
        player.getWorld().execute(() -> {
            // Attendre 1 tick (50ms) pour s'assurer que le client est prêt
            HytaleServer.SCHEDULED_EXECUTOR.schedule(() -> {
                PlayerRef playerRef = senderRef.getStore().getComponent(senderRef, PlayerRef.getComponentType());
                if (playerRef == null) return;

                System.out.println("[HyEconomy] Inject WalletUI for " + player.getDisplayName());

                var current = player.getHudManager().getCustomHud();
                if (!(current instanceof WalletUI)) {
                    player.getHudManager().setCustomHud(playerRef, new WalletUI(playerRef));
                }
            }, 500, TimeUnit.MILLISECONDS);
        });
    }
}
