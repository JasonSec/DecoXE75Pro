package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import jd.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aJ\u0012\u001e\b\u0001\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\u0004 \u0005*\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005*$\u0012\u001e\b\u0001\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\u0004 \u0005*\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljd/a;", "result", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/network/tapo/TPIoTDeviceContext;", "kotlin.jvm.PlatformType", "a", "(Ljd/a;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$checkIoTDeviceWifiConnected$1 extends Lambda implements l<a, e0<? extends k<? extends TPIoTDeviceContext>>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIotClientConnectRepository$checkIoTDeviceWifiConnected$1 f79224a = new TopoIotClientConnectRepository$checkIoTDeviceWifiConnected$1();

    TopoIotClientConnectRepository$checkIoTDeviceWifiConnected$1() {
        super(1);
    }

    /* renamed from: a */
    public final e0<? extends k<? extends TPIoTDeviceContext>> invoke(@NotNull a aVar) {
        k b10;
        f0.p(aVar, "result");
        if (aVar.e()) {
            k.a aVar2 = k.f29754e;
            com.tplink.libtpnetwork.IoTNetwork.TPIoTDeviceContext d10 = aVar.d();
            f0.o(d10, "result.ioTDeviceContext");
            b10 = aVar2.g(i1.a(d10));
        } else {
            b10 = k.f29754e.b(null, (Throwable) null);
        }
        return z.just(b10);
    }
}
