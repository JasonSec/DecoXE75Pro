package com.tplink.base.entity.storage;

import java.io.Serializable;

public class StorageCommandMessage implements Serializable {
    public String cmdContent;
    public String cmdName;

    /* renamed from: id  reason: collision with root package name */
    public Long f45010id;

    public StorageCommandMessage() {
    }

    public StorageCommandMessage(Long l10) {
        this.f45010id = l10;
    }

    public StorageCommandMessage(Long l10, String str, String str2) {
        this.f45010id = l10;
        this.cmdName = str;
        this.cmdContent = str2;
    }

    public StorageCommandMessage(String str, String str2) {
        this.cmdName = str;
        this.cmdContent = str2;
    }
}
