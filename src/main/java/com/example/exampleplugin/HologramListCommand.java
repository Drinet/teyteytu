package com.example.exampleplugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;

import javax.annotation.Nonnull;

public class HologramListCommand extends CommandBase {
    private final HologramManager hologramManager;

    public HologramListCommand(HologramManager hologramManager) {
        super("hololist", "List all holograms");
        this.setPermissionGroup(GameMode.Adventure);
        this.hologramManager = hologramManager;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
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
