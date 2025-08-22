package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CallLogRemoveParams {
    @SerializedName("call_log_list")
    private List<String> callLogList;

    public CallLogRemoveParams() {
    }

    public CallLogRemoveParams(List<String> list) {
        this.callLogList = list;
    }

    public List<String> getCallLogList() {
        return this.callLogList;
    }

    public void setCallLogList(List<String> list) {
        this.callLogList = list;
    }
}
