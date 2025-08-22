package com.tplink.tpm5.component.network.device.viewmodel;

import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "<anonymous parameter 0>", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class DeviceTopologyHelper$invalidateVirtualView$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ DeviceTopologyHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DeviceTopologyHelper$invalidateVirtualView$1(DeviceTopologyHelper deviceTopologyHelper) {
        super(1);
        this.this$0 = deviceTopologyHelper;
    }

    public final void a(@Nullable Integer num) {
        List e10 = this.this$0.f73753d;
        DeviceTopologyHelper deviceTopologyHelper = this.this$0;
        synchronized (e10) {
            deviceTopologyHelper.w();
            deviceTopologyHelper.f73751b.K0(deviceTopologyHelper.f73753d);
            if (deviceTopologyHelper.f73759j.compareAndSet(true, false)) {
                int T = deviceTopologyHelper.f73751b.T();
                if (deviceTopologyHelper.f73751b.D0(T) != null) {
                    deviceTopologyHelper.f73751b.c0(T);
                }
            }
            d1 d1Var = d1.f92397a;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
