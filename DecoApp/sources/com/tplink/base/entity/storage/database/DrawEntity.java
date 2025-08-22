package com.tplink.base.entity.storage.database;

public class DrawEntity {
    private String description;
    private String drawName;
    private Long groupId;

    /* renamed from: id  reason: collision with root package name */
    private Long f45014id;
    private String imgSrc;
    private Long lastTestTime;
    private String shotView;

    public DrawEntity() {
    }

    public DrawEntity(Long l10, String str, String str2, String str3, String str4, Long l11, Long l12) {
        this.f45014id = l10;
        this.drawName = str;
        this.imgSrc = str2;
        this.shotView = str3;
        this.description = str4;
        this.lastTestTime = l11;
        this.groupId = l12;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDrawName() {
        return this.drawName;
    }

    public Long getGroupId() {
        return this.groupId;
    }

    public Long getId() {
        return this.f45014id;
    }

    public String getImgSrc() {
        return this.imgSrc;
    }

    public Long getLastTestTime() {
        return this.lastTestTime;
    }

    public String getShotView() {
        return this.shotView;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDrawName(String str) {
        this.drawName = str;
    }

    public void setGroupId(Long l10) {
        this.groupId = l10;
    }

    public void setId(Long l10) {
        this.f45014id = l10;
    }

    public void setImgSrc(String str) {
        this.imgSrc = str;
    }

    public void setLastTestTime(Long l10) {
        this.lastTestTime = l10;
    }

    public void setShotView(String str) {
        this.shotView = str;
    }
}
