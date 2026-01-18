package com.example.exampleplugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.command.system.arguments.types.StringArgument;

import javax.annotation.Nonnull;

public class HologramCreateCommand extends CommandBase {
    private final HologramManager hologramManager;

    public HologramCreateCommand(HologramManager hologramManager) {
        super("holo", "Create a hologram at your location. Usage: /holo <text>");
        this.setPermissionGroup(GameMode.Adventure);
        this.hologramManager = hologramManager;

        this.addArgument(StringArgument.remaining("text"));
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        String rawInput = ctx.getInputString().trim();

        if (rawInput.isEmpty()) {
            ctx.sendMessage(Message.raw("§cUsage: /holo <text>"));
            ctx.sendMessage(Message.raw("§7Use & for color codes (e.g., &agreen)"));
            ctx.sendMessage(Message.raw("§7Use \\n or | for multiple lines"));
            ctx.sendMessage(Message.raw("§7Example: /holo &aHello &bWorld!"));
            return;
        }

        String text = rawInput;
        String playerName = "Console";
        String world = "overworld";
        double x = 0;
        double y = 100;
        double z = 0;

        Hologram hologram = hologramManager.createHologram(world, x, y, z, text, playerName);

        ctx.sendMessage(Message.raw("§aHologram created successfully!"));
        ctx.sendMessage(Message.raw("§7ID: §f" + hologram.getId()));
        ctx.sendMessage(Message.raw("§7Location: §f" + String.format("%.1f, %.1f, %.1f", x, y, z)));

        ctx.sendMessage(Message.raw("§7Preview:"));
        String[] lines = hologram.getLines();
        for (String line : lines) {
            String parsed = ColorCodeParser.parseColorCodes(line);
            ctx.sendMessage(Message.raw("  " + parsed));
        }
    }
}
