package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.apps.network.cloud.basic.model.account.MFAConfigBean;
import com.tplink.apps.network.cloud.basic.model.account.MFAStatusBean;
import com.tplink.apps.network.cloud.basic.model.account.MFASummaryBean;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "download", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$getMultiVersionConfig$3 extends Lambda implements l<String, e0<? extends Boolean>> {
    final /* synthetic */ TcMFAIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMFAIntegratedRepository$getMultiVersionConfig$3(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        super(1);
        this.this$0 = tcMFAIntegratedRepository;
    }

    /* renamed from: a */
    public final e0<? extends Boolean> invoke(@NotNull String str) {
        f0.p(str, "download");
        if (str.length() == 0) {
            return z.error((Throwable) new CloudException());
        }
        TcMFAIntegratedRepository.a aVar = TcMFAIntegratedRepository.f43640i;
        if (f0.g(aVar.b(), str)) {
            MFAStatusBean V2 = this.this$0.f43649e;
            f0.m(V2);
            return z.just(Boolean.valueOf(!V2.isRollback()));
        }
        MFAConfigBean mFAConfigBean = (MFAConfigBean) b.a().n(str, MFAConfigBean.class);
        if ((mFAConfigBean != null ? mFAConfigBean.getSummary() : null) == null) {
            return z.error((Throwable) new CloudException());
        }
        MFAStatusBean V22 = this.this$0.f43649e;
        f0.m(V22);
        MFASummaryBean summary = mFAConfigBean.getSummary();
        f0.m(summary);
        V22.setRollback(summary.getRollback());
        androidx.lifecycle.f0 O2 = this.this$0.f43652h;
        MFASummaryBean summary2 = mFAConfigBean.getSummary();
        f0.m(summary2);
        O2.n(Boolean.valueOf(!summary2.getRollback()));
        this.this$0.t2(aVar.f(), b.a().z(this.this$0.f43649e));
        MFAStatusBean V23 = this.this$0.f43649e;
        f0.m(V23);
        return z.just(Boolean.valueOf(!V23.isRollback()));
    }
}
