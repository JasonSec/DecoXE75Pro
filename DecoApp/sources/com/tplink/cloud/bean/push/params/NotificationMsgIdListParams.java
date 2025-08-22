package com.tplink.cloud.bean.push.params;

import java.util.List;

public class NotificationMsgIdListParams {
    private List<NotificationMsgIdParams> msgIdList;

    public List<NotificationMsgIdParams> getMsgIdList() {
        return this.msgIdList;
    }

    public void setMsgIdList(List<NotificationMsgIdParams> list) {
        this.msgIdList = list;
    }
}
