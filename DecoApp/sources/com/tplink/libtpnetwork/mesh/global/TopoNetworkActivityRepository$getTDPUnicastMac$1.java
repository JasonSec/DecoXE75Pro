package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "it", "", "a", "(Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkActivityRepository$getTDPUnicastMac$1 extends Lambda implements l<TDPGenericDevice, Boolean> {
    final /* synthetic */ String $ip;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkActivityRepository$getTDPUnicastMac$1(String str) {
        super(1);
        this.$ip = str;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull TDPGenericDevice tDPGenericDevice) {
        f0.p(tDPGenericDevice, "it");
        return Boolean.valueOf(f0.g(tDPGenericDevice.getIp(), this.$ip));
    }
}
