package com.tplink.apps.network.cloud.basic.repo.account;

import ba.a;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import ol.o;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "t", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "c", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$loginCloudAccount$3 extends Lambda implements l<Throwable, e0<? extends Boolean>> {
    final /* synthetic */ TCAccountBean $accountInfo;
    final /* synthetic */ a $mfaMetadata;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$loginCloudAccount$3(a aVar, TcAccountIntegratedRepository tcAccountIntegratedRepository, TCAccountBean tCAccountBean) {
        super(1);
        this.$mfaMetadata = aVar;
        this.this$0 = tcAccountIntegratedRepository;
        this.$accountInfo = tCAccountBean;
    }

    /* access modifiers changed from: private */
    public static final Boolean d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends Boolean> invoke(@NotNull Throwable th2) {
        z<LoginV2Result> zVar;
        o oVar;
        f0.p(th2, "t");
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -20651 || cloudException.getErrCode() == -20652 || cloudException.getErrCode() == -20675) {
                a aVar = this.$mfaMetadata;
                if ((aVar != null ? aVar.f() : null) != null) {
                    TcAccountIntegratedRepository tcAccountIntegratedRepository = this.this$0;
                    TCAccountBean tCAccountBean = this.$accountInfo;
                    f0.m(tCAccountBean);
                    String cloudUserName = tCAccountBean.getCloudUserName();
                    f0.o(cloudUserName, "accountInfo!!.cloudUserName");
                    String password = this.$accountInfo.getPassword();
                    f0.o(password, "accountInfo.password");
                    zVar = tcAccountIntegratedRepository.a1(cloudUserName, password, this.$mfaMetadata.g(), Integer.valueOf(this.$mfaMetadata.h()), this.$mfaMetadata.f());
                    oVar = new l0(AnonymousClass1.f43636a);
                } else {
                    TcAccountIntegratedRepository tcAccountIntegratedRepository2 = this.this$0;
                    TCAccountBean tCAccountBean2 = this.$accountInfo;
                    f0.m(tCAccountBean2);
                    String cloudUserName2 = tCAccountBean2.getCloudUserName();
                    f0.o(cloudUserName2, "accountInfo!!.cloudUserName");
                    String password2 = this.$accountInfo.getPassword();
                    f0.o(password2, "accountInfo.password");
                    zVar = tcAccountIntegratedRepository2.z(cloudUserName2, password2);
                    oVar = new m0(AnonymousClass2.f43637a);
                }
                return zVar.map(oVar);
            }
        }
        return z.error(th2);
    }
}
