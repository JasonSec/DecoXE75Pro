package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import java.io.Serializable;
import java.util.List;

public class CallLogUnreadResult implements Serializable {
    @SerializedName("call_log_list")
    private List<CallLogBean> callLogList;
    @SerializedName("unread_count")
    private int unreadCount;

    public List<CallLogBean> getCallLogList() {
        return this.callLogList;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public void setCallLogList(List<CallLogBean> list) {
        this.callLogList = list;
    }

    public void setUnreadCount(int i10) {
        this.unreadCount = i10;
    }
}
