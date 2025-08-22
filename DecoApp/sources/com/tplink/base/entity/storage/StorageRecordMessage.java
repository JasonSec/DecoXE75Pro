package com.tplink.base.entity.storage;

import java.io.Serializable;

public class StorageRecordMessage implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    public Long f45012id;
    public String moduleName;
    public String record;
    public String recordType;
    public String toolName;

    public StorageRecordMessage() {
    }

    public StorageRecordMessage(Long l10, String str, String str2, String str3, String str4) {
        this.f45012id = l10;
        this.moduleName = str;
        this.toolName = str2;
        this.recordType = str3;
        this.record = str4;
    }
}
