package com.slycex.HyEconomy.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.slycex.HyEconomy.services.EconomyService;

import javax.annotation.Nonnull;
public class GiveMoneyCommand extends AbstractPlayerCommand {
    private final RequiredArg<Integer> amountArg;

    private final EconomyService economyService = new EconomyService();

    public GiveMoneyCommand(){
        super("givemoney", "Give amount of money");
        this.amountArg = this.withRequiredArg("amount", "Amount of money", ArgTypes.INTEGER);
    }

    @Override
    protected void execute(@Nonnull CommandContext context, @Nonnull Store<EntityStore> store, @Nonnull Ref<EntityStore> ref, @Nonnull PlayerRef playerRef, @Nonnull World world){

        Player sender = context.senderAs(Player.class);

        Integer amount = context.get(this.amountArg);
        economyService.deposit(sender, amount);
        sender.sendMessage(Message.raw("Amount given : " + amount));
        sender.sendMessage(Message.raw("Amount : " + String.valueOf(economyService.getBalance(sender))));
    }
}
