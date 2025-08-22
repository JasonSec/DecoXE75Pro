package com.tplink.cloud.bean.push;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.cloud.bean.push.params.SubscribeItemParams;
import java.util.List;

public class SubscribeMsgBean {
    @JsonAdapter(SubscribeMessageAdapter.class)
    private List<SubscribeItemParams> subscribeMsgType;

    public SubscribeMsgBean() {
    }

    public SubscribeMsgBean(List<SubscribeItemParams> list) {
        this.subscribeMsgType = list;
    }

    public List<SubscribeItemParams> getSubscribeMsgType() {
        return this.subscribeMsgType;
    }

    public void setSubscribeMsgType(List<SubscribeItemParams> list) {
        this.subscribeMsgType = list;
    }
}
