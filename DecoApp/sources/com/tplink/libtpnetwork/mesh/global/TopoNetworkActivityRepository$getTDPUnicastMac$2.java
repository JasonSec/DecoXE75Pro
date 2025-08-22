package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "it", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkActivityRepository$getTDPUnicastMac$2 extends Lambda implements l<TDPGenericDevice, String> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoNetworkActivityRepository$getTDPUnicastMac$2 f56194a = new TopoNetworkActivityRepository$getTDPUnicastMac$2();

    TopoNetworkActivityRepository$getTDPUnicastMac$2() {
        super(1);
    }

    /* renamed from: a */
    public final String invoke(@NotNull TDPGenericDevice tDPGenericDevice) {
        f0.p(tDPGenericDevice, "it");
        return tDPGenericDevice.getMac();
    }
}
