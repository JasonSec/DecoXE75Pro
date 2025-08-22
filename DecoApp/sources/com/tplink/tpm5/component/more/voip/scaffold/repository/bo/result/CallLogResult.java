package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import java.io.Serializable;
import java.util.List;

public class CallLogResult implements Serializable {
    @SerializedName("all_return")
    private boolean allReturn;
    private int amount;
    @SerializedName("call_log_list")
    private List<CallLogBean> callLogList;

    public int getAmount() {
        return this.amount;
    }

    public List<CallLogBean> getCallLogList() {
        return this.callLogList;
    }

    public boolean isAllReturn() {
        return this.allReturn;
    }

    public void setAllReturn(boolean z10) {
        this.allReturn = z10;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setCallLogList(List<CallLogBean> list) {
        this.callLogList = list;
    }
}
