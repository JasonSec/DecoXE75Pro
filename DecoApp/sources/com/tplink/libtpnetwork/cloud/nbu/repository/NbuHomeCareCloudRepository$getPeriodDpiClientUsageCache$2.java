package com.tplink.libtpnetwork.cloud.nbu.repository;

import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aJ\u0012\u001e\b\u0001\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003 \u0005*$\u0012\u001e\b\u0001\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "cacheKey", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareCloudRepository$getPeriodDpiClientUsageCache$2 extends Lambda implements l<String, e0<? extends ProfileInsightsResult<DpiClientUsagesInfo>>> {
    final /* synthetic */ NbuHomeCareCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuHomeCareCloudRepository$getPeriodDpiClientUsageCache$2(NbuHomeCareCloudRepository nbuHomeCareCloudRepository) {
        super(1);
        this.this$0 = nbuHomeCareCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends ProfileInsightsResult<DpiClientUsagesInfo>> invoke(@NotNull String str) {
        f0.p(str, "cacheKey");
        ProfileInsightsResult profileInsightsResult = (ProfileInsightsResult) this.this$0.f56101v.get(str);
        return profileInsightsResult == null ? z.empty() : z.just(profileInsightsResult);
    }
}
