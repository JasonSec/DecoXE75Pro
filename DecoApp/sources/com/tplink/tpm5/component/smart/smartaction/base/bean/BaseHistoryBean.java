package com.tplink.tpm5.component.smart.smartaction.base.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BaseHistoryBean implements Serializable {
    private List<String> error_list = new ArrayList();
    private String history_id;
    private boolean is_success;
    private String name;
    private int time;

    public List<String> getError_list() {
        return this.error_list;
    }

    public String getHistory_id() {
        return this.history_id;
    }

    public String getName() {
        return this.name;
    }

    public int getTime() {
        return this.time;
    }

    public boolean is_success() {
        return this.is_success;
    }

    public void setError_list(List<String> list) {
        this.error_list = list;
    }

    public void setHistory_id(String str) {
        this.history_id = str;
    }

    public void setIs_success(boolean z10) {
        this.is_success = z10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTime(int i10) {
        this.time = i10;
    }
}
