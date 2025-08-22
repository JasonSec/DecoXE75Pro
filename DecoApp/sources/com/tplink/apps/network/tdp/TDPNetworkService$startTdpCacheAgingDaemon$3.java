package com.tplink.apps.network.tdp;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import qe.n;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lqe/n;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Long;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$startTdpCacheAgingDaemon$3 extends Lambda implements l<Long, e0<? extends n>> {
    final /* synthetic */ List<String> $targetDeviceTypes;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TDPNetworkService$startTdpCacheAgingDaemon$3(List<String> list) {
        super(1);
        this.$targetDeviceTypes = list;
    }

    /* renamed from: a */
    public final e0<? extends n> invoke(@NotNull Long l10) {
        f0.p(l10, "it");
        return z.fromIterable(TDPNetworkService.f44820a.J(this.$targetDeviceTypes));
    }
}
