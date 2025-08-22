package com.tplink.tpm5.component.more.sms.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;
import java.util.List;

public class SmsV2NewestResult {
    private int amount;
    private boolean more;
    @SerializedName("number_info_list")
    private List<SmsV2NumBean> numberInfoList;
    private int sum;

    public int getAmount() {
        return this.amount;
    }

    public List<SmsV2NumBean> getNumberInfoList() {
        return this.numberInfoList;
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

    public void setMore(boolean z10) {
        this.more = z10;
    }

    public void setNumberInfoList(List<SmsV2NumBean> list) {
        this.numberInfoList = list;
    }

    public void setSum(int i10) {
        this.sum = i10;
    }
}
