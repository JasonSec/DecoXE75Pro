package com.tplink.libtpnetwork.cloud.basic.bean;

import java.io.Serializable;
import java.util.List;

public class UnsubscribeMsgBean implements Serializable {
    private List<String> msgTypes;

    public UnsubscribeMsgBean() {
    }

    public UnsubscribeMsgBean(List<String> list) {
        this.msgTypes = list;
    }

    public List<String> getMsgTypes() {
        return this.msgTypes;
    }

    public void setMsgTypes(List<String> list) {
        this.msgTypes = list;
    }
}
