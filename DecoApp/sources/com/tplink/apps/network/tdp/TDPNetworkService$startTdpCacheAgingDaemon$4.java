package com.tplink.apps.network.tdp;

import android.content.Context;
import android.net.Network;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tdp.bean.c;
import com.tplink.tdp.android.b;
import gm.l;
import io.reactivex.e0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pe.k;
import qe.n;
import td.a;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001aZ\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003 \u0006*,\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lqe/n;", "it", "Lio/reactivex/e0;", "", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "kotlin.jvm.PlatformType", "a", "(Lqe/n;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$startTdpCacheAgingDaemon$4 extends Lambda implements l<n, e0<? extends Map<String, ? extends TDPGenericDevice>>> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Network $network;
    final /* synthetic */ List<String> $targetDeviceTypes;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TDPNetworkService$startTdpCacheAgingDaemon$4(Context context, Network network, List<String> list) {
        super(1);
        this.$context = context;
        this.$network = network;
        this.$targetDeviceTypes = list;
    }

    /* renamed from: a */
    public final e0<? extends Map<String, TDPGenericDevice>> invoke(@NotNull n nVar) {
        f0.p(nVar, "it");
        a.e("TDP", "TdpCacheAgingDaemon is running");
        return TDPNetworkService.f44820a.K(new c(new k(new b(this.$context, this.$network), nVar), this.$targetDeviceTypes));
    }
}
