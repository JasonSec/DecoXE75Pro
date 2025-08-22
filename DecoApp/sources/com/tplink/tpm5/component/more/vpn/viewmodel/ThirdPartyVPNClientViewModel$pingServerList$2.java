package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "it", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "c", "(Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$pingServerList$2 extends Lambda implements l<ThirdPartyServerBean, e0<? extends Float>> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$pingServerList$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    /* access modifiers changed from: private */
    public static final Float d(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ThirdPartyServerBean thirdPartyServerBean) {
        f0.p(thirdPartyVPNClientViewModel, "this$0");
        f0.p(thirdPartyServerBean, "$it");
        String connectionName = thirdPartyServerBean.getConnectionName();
        f0.m(connectionName);
        return Float.valueOf(thirdPartyVPNClientViewModel.D3(connectionName));
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends Float> invoke(@NotNull final ThirdPartyServerBean thirdPartyServerBean) {
        f0.p(thirdPartyServerBean, "it");
        return z.fromCallable(new m1(this.this$0, thirdPartyServerBean)).doOnNext(new n1(new l<Float, d1>() {
            public final void a(Float f10) {
                ThirdPartyServerBean thirdPartyServerBean = thirdPartyServerBean;
                f0.o(f10, "rtt");
                thirdPartyServerBean.setPingDelay(f10.floatValue());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Float) obj);
                return d1.f92397a;
            }
        })).subscribeOn(this.this$0.V1);
    }
}
