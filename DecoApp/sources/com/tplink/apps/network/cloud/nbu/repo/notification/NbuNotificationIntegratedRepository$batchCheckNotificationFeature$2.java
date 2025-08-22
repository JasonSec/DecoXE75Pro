package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import com.tplink.nbu.bean.notification.NotificationFeatureBatchResult;
import com.tplink.nbu.bean.notification.NotificationResult;
import gm.l;
import io.reactivex.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004 \u0006*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Lcom/tplink/nbu/bean/notification/NotificationDeviceBean;", "it", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/notification/NotificationResult;", "Lcom/tplink/nbu/bean/notification/NotificationFeatureBatchResult;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuNotificationIntegratedRepository$batchCheckNotificationFeature$2 extends Lambda implements l<List<? extends NotificationDeviceBean>, e0<? extends NotificationResult<NotificationFeatureBatchResult>>> {
    final /* synthetic */ String $userDeviceToken;
    final /* synthetic */ NbuNotificationIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuNotificationIntegratedRepository$batchCheckNotificationFeature$2(NbuNotificationIntegratedRepository nbuNotificationIntegratedRepository, String str) {
        super(1);
        this.this$0 = nbuNotificationIntegratedRepository;
        this.$userDeviceToken = str;
    }

    /* renamed from: a */
    public final e0<? extends NotificationResult<NotificationFeatureBatchResult>> invoke(@NotNull List<? extends NotificationDeviceBean> list) {
        f0.p(list, "it");
        return this.this$0.n3().c(this.this$0.f44036h, this.this$0.g3(this.$userDeviceToken, list));
    }
}
