package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.libtpnetwork.cloud.basic.bean.UnsubscribeMsgBean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/message/UnsubscribeMsgBean;", "Lcom/tplink/libtpnetwork/cloud/basic/bean/UnsubscribeMsgBean;", "b", "libtpnetwork_distRelease"}, k = 2, mv = {1, 7, 1})
public final class u {
    /* access modifiers changed from: private */
    public static final UnsubscribeMsgBean b(com.tplink.apps.network.cloud.basic.model.message.UnsubscribeMsgBean unsubscribeMsgBean) {
        return new UnsubscribeMsgBean(unsubscribeMsgBean.getMsgTypes());
    }
}
