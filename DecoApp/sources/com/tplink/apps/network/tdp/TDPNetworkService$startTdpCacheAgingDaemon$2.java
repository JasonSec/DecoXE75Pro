package com.tplink.apps.network.tdp;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$startTdpCacheAgingDaemon$2 extends Lambda implements l<Long, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService$startTdpCacheAgingDaemon$2 f44853a = new TDPNetworkService$startTdpCacheAgingDaemon$2();

    TDPNetworkService$startTdpCacheAgingDaemon$2() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull Long l10) {
        f0.p(l10, "it");
        return Boolean.valueOf(TDPNetworkService.f44834o.get());
    }
}
