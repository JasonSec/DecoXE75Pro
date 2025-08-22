package com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo;

import com.tplink.tpm5.component.network.client.repository.bo.FingClientType;

public enum EnumSceneAvatar {
    DEFAULT("Default"),
    GAME("Game"),
    MUSIC("Music"),
    MOVIE("Movie"),
    DINNING("Dining"),
    READING("Reading"),
    ARRIVE_HOME("Arrive Home"),
    LEAVE_HOME("Leave Home"),
    DAY("Day"),
    NIGHT("Night"),
    PARTY("Party"),
    SPORTS("Sports"),
    SLEEP("Sleep"),
    TURN_ON("Turn on"),
    TURN_OFF("Turn off"),
    LIGHT("Light"),
    LOCK("Lock"),
    PLUG("Plug"),
    SWITCH(FingClientType.FING_SWITCH),
    OUTLET("Outlet"),
    THERMOSTAT("Thermostat"),
    NETWORK_DEVICE("Network Device"),
    COFFEE("Coffee"),
    COOKING("Cooking"),
    DRINK("Drink"),
    LIKE("Like"),
    LIVING_ROOM("Living Room"),
    HIGH_TEMPERATURE("High Temperature"),
    LOW_TEMPERATURE("Low Temperature");
    
    private final String name;

    private EnumSceneAvatar(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return getName();
    }
}
