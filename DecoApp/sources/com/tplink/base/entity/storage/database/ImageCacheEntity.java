package com.tplink.base.entity.storage.database;

public class ImageCacheEntity {

    /* renamed from: id  reason: collision with root package name */
    private Long f45015id;
    private String path;
    private String url;

    public ImageCacheEntity() {
    }

    public ImageCacheEntity(Long l10, String str, String str2) {
        this.f45015id = l10;
        this.url = str;
        this.path = str2;
    }

    public Long getId() {
        return this.f45015id;
    }

    public String getPath() {
        return this.path;
    }

    public String getUrl() {
        return this.url;
    }

    public void setId(Long l10) {
        this.f45015id = l10;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
