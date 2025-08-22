package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.apps.network.cloud.basic.model.account.MFAStatusBean;
import com.tplink.cloud.bean.webservice.result.MultiVersionConfigResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "config", "Lio/reactivex/e0;", "Lcom/tplink/cloud/bean/webservice/result/MultiVersionConfigResult;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$getMultiVersionConfig$1 extends Lambda implements l<String, e0<? extends MultiVersionConfigResult>> {
    final /* synthetic */ String $cloudUserName;
    final /* synthetic */ TcMFAIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMFAIntegratedRepository$getMultiVersionConfig$1(TcMFAIntegratedRepository tcMFAIntegratedRepository, String str) {
        super(1);
        this.this$0 = tcMFAIntegratedRepository;
        this.$cloudUserName = str;
    }

    /* renamed from: a */
    public final e0<? extends MultiVersionConfigResult> invoke(@NotNull String str) {
        f0.p(str, "config");
        this.this$0.f43649e = (MFAStatusBean) b.a().n(str, MFAStatusBean.class);
        if (this.this$0.f43649e == null) {
            return z.error((Throwable) new CloudException());
        }
        TcMFAIntegratedRepository tcMFAIntegratedRepository = this.this$0;
        String d10 = tcMFAIntegratedRepository.mAccountContext.i().d();
        String str2 = this.$cloudUserName;
        MFAStatusBean V2 = this.this$0.f43649e;
        f0.m(V2);
        Integer valueOf = Integer.valueOf(V2.getConfigVersion());
        MFAStatusBean V22 = this.this$0.f43649e;
        f0.m(V22);
        return tcMFAIntegratedRepository.F1(d10, "cloudUserName", str2, valueOf, V22.getConfigName());
    }
}
