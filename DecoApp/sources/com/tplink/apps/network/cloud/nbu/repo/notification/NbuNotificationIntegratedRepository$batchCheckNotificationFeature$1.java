package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/tplink/nbu/bean/notification/NotificationDeviceBean;", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class NbuNotificationIntegratedRepository$batchCheckNotificationFeature$1 extends Lambda implements l<List<? extends NotificationDeviceBean>, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuNotificationIntegratedRepository$batchCheckNotificationFeature$1 f44037a = new NbuNotificationIntegratedRepository$batchCheckNotificationFeature$1();

    NbuNotificationIntegratedRepository$batchCheckNotificationFeature$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull List<? extends NotificationDeviceBean> list) {
        f0.p(list, "it");
        return Boolean.valueOf(!list.isEmpty());
    }
}
