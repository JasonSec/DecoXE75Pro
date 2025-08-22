package com.tplink.apps.network.cloud.basic.repo.message;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/push/result/NotificationMsgListResult;", "result", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/push/result/NotificationMsgListResult;"}, k = 3, mv = {1, 7, 1})
final class TcMessagePushIntegratedRepository$getCloudMessageByPage$1 extends Lambda implements l<CloudResult<NotificationMsgListResult>, NotificationMsgListResult> {
    final /* synthetic */ List<NotificationMsgBean> $finalMessageList;
    final /* synthetic */ NotificationMsgParam $param;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMessagePushIntegratedRepository$getCloudMessageByPage$1(List<NotificationMsgBean> list, NotificationMsgParam notificationMsgParam) {
        super(1);
        this.$finalMessageList = list;
        this.$param = notificationMsgParam;
    }

    /* renamed from: a */
    public final NotificationMsgListResult invoke(@NotNull CloudResult<NotificationMsgListResult> cloudResult) {
        f0.p(cloudResult, "result");
        List<NotificationMsgBean> list = this.$finalMessageList;
        List<NotificationMsgBean> notifications = cloudResult.getResult().getNotifications();
        f0.o(notifications, "result.result.notifications");
        list.addAll(notifications);
        NotificationMsgParam notificationMsgParam = this.$param;
        f0.m(notificationMsgParam);
        notificationMsgParam.setIndex(this.$param.getIndex() + this.$param.getLimit());
        if (this.$param.getIndex() > this.$finalMessageList.size()) {
            NotificationMsgListResult result = cloudResult.getResult();
            result.setNotifications(this.$finalMessageList);
            return result;
        }
        throw new CloudException(-2, "");
    }
}
