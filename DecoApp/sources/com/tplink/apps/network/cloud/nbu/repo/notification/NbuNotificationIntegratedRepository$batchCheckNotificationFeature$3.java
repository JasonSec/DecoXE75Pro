package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationFeatureBatchResult;
import com.tplink.nbu.bean.notification.NotificationResult;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006 \u0002*\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/nbu/bean/notification/NotificationResult;", "Lcom/tplink/nbu/bean/notification/NotificationFeatureBatchResult;", "kotlin.jvm.PlatformType", "it", "", "", "", "a", "(Lcom/tplink/nbu/bean/notification/NotificationResult;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class NbuNotificationIntegratedRepository$batchCheckNotificationFeature$3 extends Lambda implements l<NotificationResult<NotificationFeatureBatchResult>, Map<String, ? extends Boolean>> {
    final /* synthetic */ NbuNotificationIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuNotificationIntegratedRepository$batchCheckNotificationFeature$3(NbuNotificationIntegratedRepository nbuNotificationIntegratedRepository) {
        super(1);
        this.this$0 = nbuNotificationIntegratedRepository;
    }

    /* renamed from: a */
    public final Map<String, Boolean> invoke(@NotNull NotificationResult<NotificationFeatureBatchResult> notificationResult) {
        f0.p(notificationResult, "it");
        return this.this$0.y3(notificationResult);
    }
}
