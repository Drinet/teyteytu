package com.example.exampleplugin;

import com.hypixel.hytale.logger.HytaleLogger;

public class HologramChatListener {
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    private final HologramInputState inputState;
    private final HologramManager hologramManager;

    public HologramChatListener(HologramInputState inputState, HologramManager hologramManager) {
        this.inputState = inputState;
        this.hologramManager = hologramManager;
    }

    public void onPlayerChat(String playerName, String message) {
        if (!inputState.isWaiting(playerName)) {
            return;
        }

        HologramInputState.InputType waitingType = inputState.getWaitingType(playerName);
        inputState.clearWaiting(playerName);

        if (waitingType == HologramInputState.InputType.CREATE_HOLOGRAM) {
            handleCreateHologram(playerName, message);
        } else if (waitingType == HologramInputState.InputType.REMOVE_HOLOGRAM) {
            handleRemoveHologram(playerName, message);
        }
    }

    private void handleCreateHologram(String playerName, String text) {
        if (text.trim().isEmpty()) {
            LOGGER.atInfo().log("Player %s provided empty hologram text", playerName);
            return;
        }

        String world = "overworld";
        double x = 0;
        double y = 100;
        double z = 0;

        Hologram hologram = hologramManager.createHologram(world, x, y, z, text, playerName);

        LOGGER.atInfo().log("Hologram created by %s! ID: %s", playerName, hologram.getId());
        LOGGER.atInfo().log("Location: %.1f, %.1f, %.1f", x, y, z);

        String[] lines = hologram.getLines();
        LOGGER.atInfo().log("Preview:");
        for (String line : lines) {
            String parsed = ColorCodeParser.parseColorCodes(line);
            LOGGER.atInfo().log("  %s", parsed);
        }
    }

    private void handleRemoveHologram(String playerName, String idString) {
        java.util.UUID id;
        try {
            id = java.util.UUID.fromString(idString.trim());
        } catch (IllegalArgumentException e) {
            LOGGER.atInfo().log("Invalid UUID format from player %s: %s", playerName, idString);
            return;
        }

        boolean success = hologramManager.removeHologram(id);
        if (success) {
            LOGGER.atInfo().log("Hologram removed successfully by %s!", playerName);
        } else {
            LOGGER.atInfo().log("Hologram not found with ID: %s (requested by %s)", id, playerName);
        }
    }
}
