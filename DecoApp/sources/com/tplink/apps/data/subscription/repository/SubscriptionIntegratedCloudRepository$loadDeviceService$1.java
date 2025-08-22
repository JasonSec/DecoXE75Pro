package com.tplink.apps.data.subscription.repository;

import android.content.Context;
import gm.l;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Long;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$loadDeviceService$1 extends Lambda implements l<Long, g> {
    final /* synthetic */ String $activatedDeviceId;
    final /* synthetic */ Context $context;
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$loadDeviceService$1(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository, Context context, String str) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
        this.$context = context;
        this.$activatedDeviceId = str;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Long l10) {
        f0.p(l10, "it");
        return this.this$0.y1(this.$context, this.$activatedDeviceId, true);
    }
}
