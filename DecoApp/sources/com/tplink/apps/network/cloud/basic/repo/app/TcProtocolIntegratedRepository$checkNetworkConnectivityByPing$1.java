package com.tplink.apps.network.cloud.basic.repo.app;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "ping1", "ping2", "a", "(ZZ)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcProtocolIntegratedRepository$checkNetworkConnectivityByPing$1 extends Lambda implements p<Boolean, Boolean, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcProtocolIntegratedRepository$checkNetworkConnectivityByPing$1 f43730a = new TcProtocolIntegratedRepository$checkNetworkConnectivityByPing$1();

    TcProtocolIntegratedRepository$checkNetworkConnectivityByPing$1() {
        super(2);
    }

    @NotNull
    public final Boolean a(boolean z10, boolean z11) {
        return Boolean.valueOf(z10 || z11);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
    }
}
