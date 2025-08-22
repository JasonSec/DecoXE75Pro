package com.tplink.tpm5.component.more.sms.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;
import java.util.List;

public class SmsV2NumMsgResult {
    private int amount;
    @SerializedName("message_list")
    private List<SmsV2Bean> messageList;
    private boolean more;
    private int sum;

    public int getAmount() {
        return this.amount;
    }

    public List<SmsV2Bean> getMessageList() {
        return this.messageList;
    }

    public int getSum() {
        return this.sum;
    }

    public boolean isMore() {
        return this.more;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setMessageList(List<SmsV2Bean> list) {
        this.messageList = list;
    }

    public void setMore(boolean z10) {
        this.more = z10;
    }

    public void setSum(int i10) {
        this.sum = i10;
    }
}
