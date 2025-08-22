package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.apps.data.iot.onboarding.model.k;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentExtraInfoBean;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupComponentResult;", "componentResult", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/k;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupComponentResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$getTapoDeviceComponent$1$1 extends Lambda implements l<QuickSetupComponentResult, e0<? extends k>> {
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$getTapoDeviceComponent$1$1(TopoIotClientConnectRepository topoIotClientConnectRepository) {
        super(1);
        this.this$0 = topoIotClientConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends k> invoke(@NotNull QuickSetupComponentResult quickSetupComponentResult) {
        f0.p(quickSetupComponentResult, "componentResult");
        boolean z10 = true;
        if (this.this$0.f0(quickSetupComponentResult) <= 0) {
            return z.error((Throwable) new IoTOnboardingException(1));
        }
        boolean z11 = this.this$0.Y(quickSetupComponentResult) > 0;
        boolean z12 = this.this$0.g0(quickSetupComponentResult) > 0;
        QuickSetupComponentExtraInfoBean extraInfo = quickSetupComponentResult.getExtraInfo();
        if (extraInfo == null || !extraInfo.isKlap()) {
            z10 = false;
        }
        return z.just(new k(z11, z12, z10));
    }
}
