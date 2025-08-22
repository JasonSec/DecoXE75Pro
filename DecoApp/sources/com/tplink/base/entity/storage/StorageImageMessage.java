package com.tplink.base.entity.storage;

import java.io.Serializable;

public class StorageImageMessage implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    public Long f45011id;
    public Long[] overdueIds;
    public String path;
    public String url;

    public StorageImageMessage() {
    }

    public StorageImageMessage(Long l10, Long[] lArr, String str, String str2) {
        this.f45011id = l10;
        this.overdueIds = lArr;
        this.url = str;
        this.path = str2;
    }
}
