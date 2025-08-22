package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.apps.network.cloud.basic.model.account.MFAStatusBean;
import com.tplink.cloud.bean.webservice.VersionConfigBean;
import com.tplink.cloud.bean.webservice.result.MultiVersionConfigResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/webservice/result/MultiVersionConfigResult;", "result", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/webservice/result/MultiVersionConfigResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$getMultiVersionConfig$2 extends Lambda implements l<MultiVersionConfigResult, e0<? extends String>> {
    final /* synthetic */ TcMFAIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMFAIntegratedRepository$getMultiVersionConfig$2(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        super(1);
        this.this$0 = tcMFAIntegratedRepository;
    }

    /* renamed from: a */
    public final e0<? extends String> invoke(@NotNull MultiVersionConfigResult multiVersionConfigResult) {
        f0.p(multiVersionConfigResult, "result");
        if (multiVersionConfigResult.getConfigs() == null || multiVersionConfigResult.getConfigs().isEmpty()) {
            return z.error((Throwable) new CloudException());
        }
        boolean z10 = false;
        VersionConfigBean versionConfigBean = multiVersionConfigResult.getConfigs().get(0);
        MFAStatusBean V2 = this.this$0.f43649e;
        f0.m(V2);
        V2.setConfigVersion(versionConfigBean.getVersion());
        String name = versionConfigBean.getName();
        if (!(name == null || name.length() == 0)) {
            MFAStatusBean V22 = this.this$0.f43649e;
            f0.m(V22);
            String name2 = versionConfigBean.getName();
            f0.o(name2, "bean.name");
            V22.setConfigName(name2);
        }
        String url = versionConfigBean.getUrl();
        if (url == null || url.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            return this.this$0.Z2(versionConfigBean.getUrl()).N7();
        }
        androidx.lifecycle.f0 O2 = this.this$0.f43652h;
        MFAStatusBean V23 = this.this$0.f43649e;
        f0.m(V23);
        O2.n(Boolean.valueOf(!V23.isRollback()));
        return z.just(TcMFAIntegratedRepository.f43640i.b());
    }
}
