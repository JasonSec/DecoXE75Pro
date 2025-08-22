package com.tplink.apps.network.tdp;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00000\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "it", "Lcom/tplink/apps/network/tdp/bean/TDPIoTDevice;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$startIoTBroadcast$1 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, Map<String, ? extends TDPIoTDevice>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService$startIoTBroadcast$1 f44845a = new TDPNetworkService$startIoTBroadcast$1();

    TDPNetworkService$startIoTBroadcast$1() {
        super(1);
    }

    /* renamed from: a */
    public final Map<String, TDPIoTDevice> invoke(@NotNull Map<String, ? extends TDPGenericDevice> map) {
        f0.p(map, "it");
        return TDPNetworkService.f44820a.P1(map, TDPIoTDevice.class);
    }
}
