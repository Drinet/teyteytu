package com.example.exampleplugin;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class HologramInputState {
    private final Map<String, InputType> waitingPlayers = new ConcurrentHashMap<>();

    public enum InputType {
        CREATE_HOLOGRAM,
        REMOVE_HOLOGRAM
    }

    public void setWaiting(String playerName, InputType type) {
        waitingPlayers.put(playerName, type);
    }

    public InputType getWaitingType(String playerName) {
        return waitingPlayers.get(playerName);
    }

    public boolean isWaiting(String playerName) {
        return waitingPlayers.containsKey(playerName);
    }

    public void clearWaiting(String playerName) {
        waitingPlayers.remove(playerName);
    }
}
