package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationInfoListResult;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import com.tplink.nbu.bean.notification.NotificationResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005 \u0002*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/nbu/bean/notification/NotificationResult;", "Lcom/tplink/nbu/bean/notification/NotificationInfoListResult;", "kotlin.jvm.PlatformType", "result", "", "Lcom/tplink/nbu/bean/notification/NotificationInfoResult;", "a", "(Lcom/tplink/nbu/bean/notification/NotificationResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class NbuNotificationIntegratedRepository$getNotificationInfoList$1 extends Lambda implements l<NotificationResult<NotificationInfoListResult>, List<? extends NotificationInfoResult>> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuNotificationIntegratedRepository$getNotificationInfoList$1 f44038a = new NbuNotificationIntegratedRepository$getNotificationInfoList$1();

    NbuNotificationIntegratedRepository$getNotificationInfoList$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<NotificationInfoResult> invoke(@NotNull NotificationResult<NotificationInfoListResult> notificationResult) {
        f0.p(notificationResult, "result");
        return notificationResult.getResult().getNotificationList();
    }
}
