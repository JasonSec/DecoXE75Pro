package com.tplink.base.entity.storage.database;

public class RecordEntity {

    /* renamed from: id  reason: collision with root package name */
    private Long f45017id;
    private String moduleName;
    private String record;
    private String recordType;
    private String toolName;

    public RecordEntity() {
    }

    public RecordEntity(Long l10, String str, String str2, String str3, String str4) {
        this.f45017id = l10;
        this.moduleName = str;
        this.toolName = str2;
        this.recordType = str3;
        this.record = str4;
    }

    public Long getId() {
        return this.f45017id;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public String getRecord() {
        return this.record;
    }

    public String getRecordType() {
        return this.recordType;
    }

    public String getToolName() {
        return this.toolName;
    }

    public void setId(Long l10) {
        this.f45017id = l10;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public void setRecord(String str) {
        this.record = str;
    }

    public void setRecordType(String str) {
        this.recordType = str;
    }

    public void setToolName(String str) {
        this.toolName = str;
    }
}
