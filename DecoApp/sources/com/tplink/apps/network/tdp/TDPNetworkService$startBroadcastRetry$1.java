package com.tplink.apps.network.tdp;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001d\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\u0010\u0007\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00020\u0002 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00060\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "it", "", "kotlin.jvm.PlatformType", "", "a", "(Ljava/util/Map;)Ljava/lang/Iterable;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$startBroadcastRetry$1 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, Iterable<? extends TDPGenericDevice>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService$startBroadcastRetry$1 f44843a = new TDPNetworkService$startBroadcastRetry$1();

    TDPNetworkService$startBroadcastRetry$1() {
        super(1);
    }

    /* renamed from: a */
    public final Iterable<TDPGenericDevice> invoke(@NotNull Map<String, ? extends TDPGenericDevice> map) {
        f0.p(map, "it");
        return map.values();
    }
}
