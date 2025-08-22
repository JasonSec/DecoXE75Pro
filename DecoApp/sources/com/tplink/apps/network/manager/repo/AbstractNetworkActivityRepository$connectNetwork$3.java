package com.tplink.apps.network.manager.repo;

import gm.l;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/network/manager/context/a;", "T", "", "t", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkActivityRepository$connectNetwork$3 extends Lambda implements l<Throwable, g> {

    /* renamed from: a  reason: collision with root package name */
    public static final AbstractNetworkActivityRepository$connectNetwork$3 f44431a = new AbstractNetworkActivityRepository$connectNetwork$3();

    AbstractNetworkActivityRepository$connectNetwork$3() {
        super(1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX WARNING: type inference failed for: r10v4, types: [java.lang.Throwable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.reactivex.g invoke(@org.jetbrains.annotations.NotNull java.lang.Throwable r10) {
        /*
            r9 = this;
            java.lang.String r0 = "t"
            kotlin.jvm.internal.f0.p(r10, r0)
            boolean r0 = r10 instanceof com.tplink.tmp.transport.ssh2.SSH2TransportLayerException
            if (r0 == 0) goto L_0x0027
            r0 = r10
            com.tplink.tmp.transport.ssh2.SSH2TransportLayerException r0 = (com.tplink.tmp.transport.ssh2.SSH2TransportLayerException) r0
            int r1 = r0.getErrCode()
            r2 = -1420(0xfffffffffffffa74, float:NaN)
            if (r1 != r2) goto L_0x0027
            com.tplink.apps.network.manager.exception.NetworkConnectException r10 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            r4 = 6
            java.lang.String r5 = r0.getErrMsg()
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
        L_0x0022:
            io.reactivex.a r10 = io.reactivex.a.T(r10)
            goto L_0x0080
        L_0x0027:
            boolean r0 = r10 instanceof com.tplink.tmp.transport.tls.TlsTransportLayerException
            if (r0 == 0) goto L_0x006d
            r0 = r10
            com.tplink.tmp.transport.tls.TlsTransportLayerException r0 = (com.tplink.tmp.transport.tls.TlsTransportLayerException) r0
            int r1 = r0.getErrCode()
            r2 = -1613(0xfffffffffffff9b3, float:NaN)
            if (r1 == r2) goto L_0x005e
            int r1 = r0.getErrCode()
            r2 = -1617(0xfffffffffffff9af, float:NaN)
            if (r1 == r2) goto L_0x005e
            int r1 = r0.getErrCode()
            r2 = -1619(0xfffffffffffff9ad, float:NaN)
            if (r1 == r2) goto L_0x005e
            int r1 = r0.getErrCode()
            r2 = -1620(0xfffffffffffff9ac, float:NaN)
            if (r1 == r2) goto L_0x005e
            int r1 = r0.getErrCode()
            r2 = -1621(0xfffffffffffff9ab, float:NaN)
            if (r1 == r2) goto L_0x005e
            int r1 = r0.getErrCode()
            r2 = -1622(0xfffffffffffff9aa, float:NaN)
            if (r1 != r2) goto L_0x006d
        L_0x005e:
            com.tplink.apps.network.manager.exception.NetworkConnectException r1 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            r2 = 6
            java.lang.String r0 = r0.getErrMsg()
            r1.<init>(r2, r0, r10)
            io.reactivex.a r10 = io.reactivex.a.T(r1)
            goto L_0x0080
        L_0x006d:
            boolean r0 = r10 instanceof com.tplink.cloud.define.CloudException
            if (r0 == 0) goto L_0x0022
            com.tplink.apps.network.manager.exception.NetworkConnectException r0 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            com.tplink.cloud.define.CloudException r10 = (com.tplink.cloud.define.CloudException) r10
            java.lang.String r1 = r10.getMsg()
            r0.<init>((com.tplink.cloud.define.CloudException) r10, (java.lang.Object) r1)
            io.reactivex.a r10 = io.reactivex.a.T(r0)
        L_0x0080:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.repo.AbstractNetworkActivityRepository$connectNetwork$3.invoke(java.lang.Throwable):io.reactivex.g");
    }
}
