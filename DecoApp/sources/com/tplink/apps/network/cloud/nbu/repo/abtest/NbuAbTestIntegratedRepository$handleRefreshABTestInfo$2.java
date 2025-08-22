package com.tplink.apps.network.cloud.nbu.repo.abtest;

import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.nbu.bean.abtest.AbTestResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u001e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001 \u0004*\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/abtest/AbTestResult;", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "cacheResult", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "b", "(Lcom/tplink/nbu/bean/abtest/AbTestResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuAbTestIntegratedRepository$handleRefreshABTestInfo$2 extends Lambda implements l<AbTestResult<AbTestInfoResult>, e0<? extends AbTestInfoResult>> {
    final /* synthetic */ String $deviceId;
    final /* synthetic */ String $testId;
    final /* synthetic */ NbuAbTestIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuAbTestIntegratedRepository$handleRefreshABTestInfo$2(NbuAbTestIntegratedRepository nbuAbTestIntegratedRepository, String str, String str2) {
        super(1);
        this.this$0 = nbuAbTestIntegratedRepository;
        this.$deviceId = str;
        this.$testId = str2;
    }

    /* access modifiers changed from: private */
    public static final AbTestInfoResult c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (AbTestInfoResult) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends AbTestInfoResult> invoke(@NotNull AbTestResult<AbTestInfoResult> abTestResult) {
        f0.p(abTestResult, "cacheResult");
        return abTestResult.getErrorCode() == 0 ? this.this$0.f3(this.$deviceId, this.$testId).map(new l(AnonymousClass1.f43846a)) : z.empty();
    }
}
