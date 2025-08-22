package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;

public class IacMessageContent implements Serializable {
    private String content;
    private String taskId;
    private String title;

    public IacMessageContent() {
    }

    public IacMessageContent(String str, String str2, String str3) {
        this.title = str;
        this.content = str2;
        this.taskId = str3;
    }

    public String getContent() {
        return this.content;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
