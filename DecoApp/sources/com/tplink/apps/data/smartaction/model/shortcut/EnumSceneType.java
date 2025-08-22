package com.tplink.apps.data.smartaction.model.shortcut;

public enum EnumSceneType {
    NORMAL("normal"),
    ALEXA("alexa"),
    NULL("");
    
    private final String name;

    private EnumSceneType(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return getName();
    }
}
