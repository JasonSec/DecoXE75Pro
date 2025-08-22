package com.tplink.tpm5.component.more.sms.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SmsV2DeleteListParams {
    @SerializedName("phone_num_list")
    private List<String> phoneNumList;

    public SmsV2DeleteListParams() {
    }

    public SmsV2DeleteListParams(List<String> list) {
        this.phoneNumList = list;
    }

    public List<String> getPhoneNumList() {
        return this.phoneNumList;
    }

    public void setPhoneNumList(List<String> list) {
        this.phoneNumList = list;
    }
}
