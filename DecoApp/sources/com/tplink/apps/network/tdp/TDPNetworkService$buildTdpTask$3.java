package com.tplink.apps.network.tdp;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/Map;)V"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$buildTdpTask$3 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService$buildTdpTask$3 f44836a = new TDPNetworkService$buildTdpTask$3();

    TDPNetworkService$buildTdpTask$3() {
        super(1);
    }

    public final void a(Map<String, ? extends TDPGenericDevice> map) {
        for (TDPGenericDevice tDPGenericDevice : map.values()) {
            TDPNetworkService.f44830k.put(tDPGenericDevice.getMac(), tDPGenericDevice);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Map) obj);
        return d1.f92397a;
    }
}
