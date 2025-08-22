package com.tplink.tpm5.component.more.sms.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SmsV2DeleteParams {
    @SerializedName("delete_messages")
    private List<Integer> deleteMessages;
    @SerializedName("is_delete_all")
    private boolean isDeleteAll;
    @SerializedName("phone_num")
    private String phoneNum;

    public SmsV2DeleteParams(String str, boolean z10, List<Integer> list) {
        this.phoneNum = str;
        this.isDeleteAll = z10;
        this.deleteMessages = list;
    }

    public List<Integer> getDeleteMessages() {
        return this.deleteMessages;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }

    public boolean isDeleteAll() {
        return this.isDeleteAll;
    }

    public void setDeleteAll(boolean z10) {
        this.isDeleteAll = z10;
    }

    public void setDeleteMessages(List<Integer> list) {
        this.deleteMessages = list;
    }

    public void setPhoneNum(String str) {
        this.phoneNum = str;
    }
}
