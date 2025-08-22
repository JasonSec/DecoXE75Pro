package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import gm.l;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/nbu/bean/notification/NotificationDeviceBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class NbuNotificationIntegratedRepository$loadDeviceNotificationFeatureInfo$1 extends Lambda implements l<List<? extends NotificationDeviceBean>, d1> {
    final /* synthetic */ NbuNotificationIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuNotificationIntegratedRepository$loadDeviceNotificationFeatureInfo$1(NbuNotificationIntegratedRepository nbuNotificationIntegratedRepository) {
        super(1);
        this.this$0 = nbuNotificationIntegratedRepository;
    }

    public final void a(List<? extends NotificationDeviceBean> list) {
        this.this$0.f44034f.clear();
        for (NotificationDeviceBean notificationDeviceBean : list) {
            HashMap V2 = this.this$0.f44034f;
            String deviceId = notificationDeviceBean.getDeviceId();
            f0.o(deviceId, "bean.deviceId");
            V2.put(deviceId, notificationDeviceBean);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
