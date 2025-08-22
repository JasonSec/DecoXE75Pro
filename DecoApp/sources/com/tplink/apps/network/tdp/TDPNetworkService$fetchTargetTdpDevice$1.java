package com.tplink.apps.network.tdp;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00020\u0002 \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "it", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$fetchTargetTdpDevice$1 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, e0<? extends TDPGenericDevice>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService$fetchTargetTdpDevice$1 f44839a = new TDPNetworkService$fetchTargetTdpDevice$1();

    TDPNetworkService$fetchTargetTdpDevice$1() {
        super(1);
    }

    /* renamed from: a */
    public final e0<? extends TDPGenericDevice> invoke(@NotNull Map<String, ? extends TDPGenericDevice> map) {
        f0.p(map, "it");
        return z.fromIterable(map.values());
    }
}
