package cc.insidious.cosmic.registration.gameplay;

import cc.insidious.cosmic.CosmicPlugin;
import cc.insidious.cosmic.api.registration.IRegistrationHandler;
import cc.insidious.cosmic.commands.*;
import cc.insidious.cosmic.profile.commands.CommandBack;
import cc.insidious.cosmic.profile.commands.CommandHome;
import cc.insidious.cosmic.profile.commands.CommandReply;
import cc.insidious.cosmic.profile.commands.CommandSocialSpy;
import cc.insidious.cosmic.spawn.commands.CommandSpawn;
import cc.insidious.cosmic.warp.command.CommandWarp;
import cc.insidious.fethmusmioma.CommandHandler;
import lombok.RequiredArgsConstructor;

import java.util.stream.Stream;

@RequiredArgsConstructor
public class CommandRegistrationHandler implements IRegistrationHandler {

    private final CosmicPlugin instance;

    @Override
    public void registerObjects() {
        CommandHandler commandHandler = new CommandHandler(this.instance, "cosmic");

        Stream.of(new CommandFly(this.instance),
                        new CommandFeed(this.instance),
                        new CommandHeal(this.instance),
                        new CommandWarp(this.instance),
                        new CommandHome(this.instance),
                        new CommandSpawn(this.instance),
                        new CommandGod(this.instance),
                        new CommandFix(this.instance),
                        new CommandNear(this.instance),
                        new CommandGamemode(this.instance),
                        new CommandClear(this.instance),
                        new CommandCraft(this.instance),
                        new CommandTrash(this.instance),
                        new CommandInvsee(this.instance),
                        new CommandTpa(this.instance),
                        new CommandMsg(this.instance),
                        new CommandBlock(this.instance),
                        new CommandTp(this.instance),
                        new CommandItem(this.instance),
                        new CommandBroadcast(this.instance),
                        new CommandBack(this.instance),
                        new CommandSmite(this.instance),
                        new CommandReply(this.instance),
                        new CommandSuicide(this.instance),
                        new CommandSocialSpy(this.instance),
                        new CommandMore(this.instance))
                .forEach(commandHandler::registerCommand);
    }
}
