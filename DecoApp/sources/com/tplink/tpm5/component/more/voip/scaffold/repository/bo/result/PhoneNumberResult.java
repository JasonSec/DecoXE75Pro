package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import java.util.List;

public class PhoneNumberResult {
    @SerializedName("max_count")
    private int maxCount;
    @SerializedName("number_list")
    private List<PhoneNumberBean> phoneList;

    public int getMaxCount() {
        return this.maxCount;
    }

    public List<PhoneNumberBean> getPhoneList() {
        return this.phoneList;
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }

    public void setPhoneList(List<PhoneNumberBean> list) {
        this.phoneList = list;
    }
}
