package com.tplink.tpm5.component.more.sms.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SmsListResult {
    private int amount;
    @SerializedName("message_list")
    private List<SmsBean> messageList;
    private boolean more;
    private int sum;

    public int getAmount() {
        return this.amount;
    }

    public List<SmsBean> getMessageList() {
        return this.messageList;
    }

    public boolean getMore() {
        return this.more;
    }

    public int getSum() {
        return this.sum;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setMessageList(List<SmsBean> list) {
        this.messageList = list;
    }

    public void setMore(boolean z10) {
        this.more = z10;
    }

    public void setSum(int i10) {
        this.sum = i10;
    }
}
