package com.tplink.tpm5.component.network.message.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.message.repository.bo.content.BaseMessageBean;
import java.util.ArrayList;
import java.util.List;

public class MessageResult {
    @SerializedName("message_list")
    private List<BaseMessageBean> messageBeanList = new ArrayList();

    public List<BaseMessageBean> getMessageBeanList() {
        return this.messageBeanList;
    }

    public void setMessageBeanList(List<BaseMessageBean> list) {
        this.messageBeanList = list;
    }
}
