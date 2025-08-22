package com.tplink.apps.network.kasa.base.common;

import java.io.Serializable;

public class QuickResponseFile implements Serializable {
    private String fileContent;
    private Integer fileId;
    private Integer fileTime;

    public String getFileContent() {
        return this.fileContent;
    }

    public Integer getFileId() {
        return this.fileId;
    }

    public Integer getFileTime() {
        return this.fileTime;
    }

    public void setFileContent(String str) {
        this.fileContent = str;
    }

    public void setFileId(Integer num) {
        this.fileId = num;
    }

    public void setFileTime(Integer num) {
        this.fileTime = num;
    }
}
