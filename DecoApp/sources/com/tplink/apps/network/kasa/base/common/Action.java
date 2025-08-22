package com.tplink.apps.network.kasa.base.common;

public enum Action {
    NONE(-1),
    OFF(0),
    ON(1),
    CUSTOM(2),
    CUSTOM_DIMMER(3),
    PATROL_OFF(4),
    PATROL_ON(5);
    
    private int value;

    private Action(int i10) {
        this.value = i10;
    }

    public static Action fromValue(int i10) {
        for (Action action : values()) {
            if (action.getValue() == i10) {
                return action;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i10) {
        this.value = i10;
    }
}
