package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import com.tplink.nbu.bean.notification.NotificationFeatureListResult;
import com.tplink.nbu.bean.notification.NotificationResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/notification/NotificationResult;", "Lcom/tplink/nbu/bean/notification/NotificationFeatureListResult;", "result", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/notification/NotificationResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class NbuNotificationIntegratedRepository$checkNotificationFeature$1 extends Lambda implements l<NotificationResult<NotificationFeatureListResult>, Boolean> {
    final /* synthetic */ String $deviceId;
    final /* synthetic */ String $fwVer;
    final /* synthetic */ String $hwId;
    final /* synthetic */ String $oemId;
    final /* synthetic */ NbuNotificationIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuNotificationIntegratedRepository$checkNotificationFeature$1(String str, String str2, String str3, String str4, NbuNotificationIntegratedRepository nbuNotificationIntegratedRepository) {
        super(1);
        this.$deviceId = str;
        this.$fwVer = str2;
        this.$hwId = str3;
        this.$oemId = str4;
        this.this$0 = nbuNotificationIntegratedRepository;
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull NotificationResult<NotificationFeatureListResult> notificationResult) {
        f0.p(notificationResult, "result");
        if (notificationResult.getErrorCode() != 0 || notificationResult.getResult() == null) {
            return Boolean.FALSE;
        }
        String str = this.$deviceId;
        String str2 = this.$fwVer;
        String str3 = this.$hwId;
        String str4 = this.$oemId;
        NotificationFeatureListResult result = notificationResult.getResult();
        f0.m(result);
        this.this$0.f44034f.put(this.$deviceId, new NotificationDeviceBean(str, str2, str3, str4, result.getFeatureList()));
        NotificationFeatureListResult result2 = notificationResult.getResult();
        f0.m(result2);
        return Boolean.valueOf(result2.isNotificationFeatureEnable());
    }
}
