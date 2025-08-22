package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuNotificationIntegratedRepository$getNotificationFeature$1 extends Lambda implements l<String, e0<? extends Boolean>> {
    final /* synthetic */ String $fwVer;
    final /* synthetic */ String $hwId;
    final /* synthetic */ String $oemId;
    final /* synthetic */ NbuNotificationIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuNotificationIntegratedRepository$getNotificationFeature$1(NbuNotificationIntegratedRepository nbuNotificationIntegratedRepository, String str, String str2, String str3) {
        super(1);
        this.this$0 = nbuNotificationIntegratedRepository;
        this.$fwVer = str;
        this.$hwId = str2;
        this.$oemId = str3;
    }

    /* renamed from: a */
    public final e0<? extends Boolean> invoke(@NotNull String str) {
        f0.p(str, "it");
        NotificationDeviceBean notificationDeviceBean = (NotificationDeviceBean) this.this$0.f44034f.get(str);
        return notificationDeviceBean != null ? z.just(Boolean.valueOf(notificationDeviceBean.isNotificationFeatureEnable())) : this.this$0.k3(str, this.$fwVer, this.$hwId, this.$oemId);
    }
}
