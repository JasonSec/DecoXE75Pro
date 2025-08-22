package com.tplink.apps.network.tdp;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import pe.i;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lpe/i;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lpe/i;)V"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$startTdpCacheAgingDaemon$1 extends Lambda implements l<i, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService$startTdpCacheAgingDaemon$1 f44852a = new TDPNetworkService$startTdpCacheAgingDaemon$1();

    TDPNetworkService$startTdpCacheAgingDaemon$1() {
        super(1);
    }

    public final void a(i iVar) {
        if (iVar instanceof TDPGenericDevice) {
            TDPNetworkService.f44830k.put(((TDPGenericDevice) iVar).getMac(), iVar);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((i) obj);
        return d1.f92397a;
    }
}
