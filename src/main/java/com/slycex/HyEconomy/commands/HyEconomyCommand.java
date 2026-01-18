package com.slycex.HyEconomy.commands;

import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;

public class HyEconomyCommand extends AbstractCommandCollection {

    public HyEconomyCommand(){
        super("wallet", "HyEconomy commands");
        this.addAliases(new String[]{"HyEconomy"});
        this.addSubCommand(new BalanceCommand());
        this.addSubCommand(new GiveMoneyCommand());
    }
}
