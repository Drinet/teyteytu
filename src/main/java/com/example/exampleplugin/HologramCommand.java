package com.example.exampleplugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.command.system.arguments.types.StringArgument;

import javax.annotation.Nonnull;
import java.util.UUID;

public class HologramCommand extends CommandBase {
    private final HologramManager hologramManager;

    public HologramCommand(HologramManager hologramManager) {
        super("hologram", "Manage holograms with color codes. Usage: /hologram <create|list|remove> [args]");
        this.setPermissionGroup(GameMode.Adventure);
        this.hologramManager = hologramManager;

        this.addArgument(StringArgument.optionalRemaining("args"));
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        String rawInput = ctx.getInputString().trim();
        String[] args = rawInput.isEmpty() ? new String[0] : rawInput.split("\\s+", 2);

        if (args.length == 0) {
            ctx.sendMessage(Message.raw("§cUsage: /hologram <create|list|remove> [args]"));
            ctx.sendMessage(Message.raw("§e/hologram create <text> §7- Create a hologram"));
            ctx.sendMessage(Message.raw("§e/hologram list §7- List all holograms"));
            ctx.sendMessage(Message.raw("§e/hologram remove <id> §7- Remove hologram by ID"));
            ctx.sendMessage(Message.raw("§7Use §e& §7for color codes (e.g., &a for green)"));
            ctx.sendMessage(Message.raw("§7Use §e\\n §7or §e| §7for new lines"));
            return;
        }

        String subCommand = args[0].toLowerCase();

        switch (subCommand) {
            case "create":
                if (args.length < 2) {
                    ctx.sendMessage(Message.raw("§cUsage: /hologram create <text>"));
                    ctx.sendMessage(Message.raw("§7Example: /hologram create &aHello &bWorld!"));
                    ctx.sendMessage(Message.raw("§7Use \\n or | for multiple lines"));
                } else {
                    handleCreate(ctx, args[1]);
                }
                break;
            case "list":
                handleList(ctx);
                break;
            case "remove":
                if (args.length < 2) {
                    ctx.sendMessage(Message.raw("§cUsage: /hologram remove <id>"));
                    ctx.sendMessage(Message.raw("§7Use /hologram list to see all hologram IDs"));
                } else {
                    handleRemove(ctx, args[1]);
                }
                break;
            default:
                ctx.sendMessage(Message.raw("§cUnknown subcommand: " + subCommand));
                break;
        }
    }

    private void handleCreate(CommandContext ctx, String text) {
        if (text == null || text.isEmpty()) {
            ctx.sendMessage(Message.raw("§cUsage: /hologram create <text>"));
            return;
        }

        String world = "overworld";
        double x = 0;
        double y = 100;
        double z = 0;
        String creator = "Console";

        Hologram hologram = hologramManager.createHologram(world, x, y, z, text, creator);
        ctx.sendMessage(Message.raw("§aHologram created! ID: §e" + hologram.getId()));
        ctx.sendMessage(Message.raw("§7Location: §f" + String.format("%.1f, %.1f, %.1f", x, y, z)));

        String[] lines = hologram.getLines();
        ctx.sendMessage(Message.raw("§7Preview:"));
        for (String line : lines) {
            String parsed = ColorCodeParser.parseColorCodes(line);
            ctx.sendMessage(Message.raw(parsed));
        }
    }

    private void handleRemove(CommandContext ctx, String idString) {
        UUID id;
        try {
            id = UUID.fromString(idString);
        } catch (IllegalArgumentException e) {
            ctx.sendMessage(Message.raw("§cInvalid UUID format!"));
            return;
        }

        boolean success = hologramManager.removeHologram(id);
        if (success) {
            ctx.sendMessage(Message.raw("§aHologram removed successfully!"));
        } else {
            ctx.sendMessage(Message.raw("§cHologram not found with ID: " + id));
        }
    }

    private void handleList(CommandContext ctx) {
        var holograms = hologramManager.getAllHolograms();

        if (holograms.isEmpty()) {
            ctx.sendMessage(Message.raw("§cNo holograms exist."));
            return;
        }

        ctx.sendMessage(Message.raw("§e=== Holograms (" + holograms.size() + ") ==="));
        for (Hologram hologram : holograms) {
            String location = String.format("%.1f, %.1f, %.1f", hologram.getX(), hologram.getY(), hologram.getZ());
            String preview = hologram.getText();
            if (preview.length() > 30) {
                preview = preview.substring(0, 27) + "...";
            }

            ctx.sendMessage(Message.raw("§7ID: §f" + hologram.getId()));
            ctx.sendMessage(Message.raw("§7Location: §f" + location + " §7in §f" + hologram.getWorld()));
            ctx.sendMessage(Message.raw("§7Text: §f" + preview));
            ctx.sendMessage(Message.raw("§7Creator: §f" + hologram.getCreatedBy()));
            ctx.sendMessage(Message.raw(""));
        }
    }
}
