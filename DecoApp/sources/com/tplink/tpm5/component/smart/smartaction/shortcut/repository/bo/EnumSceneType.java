package com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo;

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
