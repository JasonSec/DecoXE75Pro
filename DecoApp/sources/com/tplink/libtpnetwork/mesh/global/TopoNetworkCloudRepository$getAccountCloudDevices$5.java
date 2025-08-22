package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.cloud.basic.repo.device.h0;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkCloudRepository$getAccountCloudDevices$5 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ TopoNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkCloudRepository$getAccountCloudDevices$5(TopoNetworkCloudRepository topoNetworkCloudRepository) {
        super(1);
        this.this$0 = topoNetworkCloudRepository;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        if ((th2 instanceof NetworkConnectException) && ((NetworkConnectException) th2).getErrCode() == 5) {
            h0 y02 = this.this$0.f44435d;
            f0.n(y02, "null cannot be cast to non-null type com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository");
            ((TCDeviceRepository) y02).D4(new ArrayList());
        }
    }
}
