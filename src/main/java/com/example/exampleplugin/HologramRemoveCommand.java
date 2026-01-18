package com.example.exampleplugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.command.system.arguments.types.StringArgument;

import javax.annotation.Nonnull;
import java.util.UUID;

public class HologramRemoveCommand extends CommandBase {
    private final HologramManager hologramManager;

    public HologramRemoveCommand(HologramManager hologramManager) {
        super("holorem", "Remove a hologram by ID. Usage: /holorem <id>");
        this.setPermissionGroup(GameMode.Adventure);
        this.hologramManager = hologramManager;

        this.addArgument(StringArgument.remaining("id"));
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        String rawInput = ctx.getInputString().trim();

        if (rawInput.isEmpty()) {
            ctx.sendMessage(Message.raw("§cUsage: /holorem <id>"));
            ctx.sendMessage(Message.raw("§7Use /hololist to see all hologram IDs"));
            return;
        }

        String idString = rawInput;

        UUID id;
        try {
            id = UUID.fromString(idString);
        } catch (IllegalArgumentException e) {
            ctx.sendMessage(Message.raw("§cInvalid UUID format: " + idString));
            ctx.sendMessage(Message.raw("§7Use /hololist to see valid hologram IDs"));
            return;
        }

        boolean success = hologramManager.removeHologram(id);
        if (success) {
            ctx.sendMessage(Message.raw("§aHologram removed successfully!"));
        } else {
            ctx.sendMessage(Message.raw("§cHologram not found with ID: " + id));
            ctx.sendMessage(Message.raw("§7Use /hololist to see available holograms"));
        }
    }
}
