package com.tplink.tpm5.component.more.sms.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SmsV2MarkParams {
    @SerializedName("mark_messages_number_list")
    private List<String> markMessagesNumberList;

    public SmsV2MarkParams() {
    }

    public SmsV2MarkParams(List<String> list) {
        this.markMessagesNumberList = list;
    }

    public List<String> getMarkMessagesNumberList() {
        return this.markMessagesNumberList;
    }

    public void setMarkMessagesNumberList(List<String> list) {
        this.markMessagesNumberList = list;
    }
}
