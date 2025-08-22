package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/nbu/bean/provider/DeviceBindStatusResult;", "deviceBindStatusResult", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/provider/DeviceBindStatusResult;)V"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$getDeviceBindStatus$1 extends Lambda implements l<DeviceBindStatusResult, d1> {
    final /* synthetic */ NbuProviderIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuProviderIntegratedRepository$getDeviceBindStatus$1(NbuProviderIntegratedRepository nbuProviderIntegratedRepository) {
        super(1);
        this.this$0 = nbuProviderIntegratedRepository;
    }

    public final void a(@NotNull DeviceBindStatusResult deviceBindStatusResult) {
        f0.p(deviceBindStatusResult, "deviceBindStatusResult");
        this.this$0.M3(deviceBindStatusResult.getReport());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DeviceBindStatusResult) obj);
        return d1.f92397a;
    }
}
