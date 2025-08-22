package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CallLogModifyParams {
    @SerializedName("mark_read_logs")
    private List<String> markLogs;

    public CallLogModifyParams() {
    }

    public CallLogModifyParams(List<String> list) {
        this.markLogs = list;
    }

    public List<String> getMarkLogs() {
        return this.markLogs;
    }

    public void setMarkLogs(List<String> list) {
        this.markLogs = list;
    }
}
