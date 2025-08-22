package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import gm.l;
import io.reactivex.e0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001ar\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003 \u0007*8\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "t", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$getAccountCloudDevices$2 extends Lambda implements l<Throwable, e0<? extends k<Map<String, ? extends TCGenericDevice>>>> {

    /* renamed from: a  reason: collision with root package name */
    public static final AbstractNetworkCloudRepository$getAccountCloudDevices$2 f44440a = new AbstractNetworkCloudRepository$getAccountCloudDevices$2();

    AbstractNetworkCloudRepository$getAccountCloudDevices$2() {
        super(1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX WARNING: type inference failed for: r8v1, types: [java.lang.Throwable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.reactivex.e0<? extends com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice>>> invoke(@org.jetbrains.annotations.NotNull java.lang.Throwable r8) {
        /*
            r7 = this;
            java.lang.String r0 = "t"
            kotlin.jvm.internal.f0.p(r8, r0)
            boolean r0 = com.tplink.cloud.define.CloudException.isCloudStatusException(r8)
            if (r0 == 0) goto L_0x0016
            com.tplink.apps.network.manager.exception.NetworkConnectException r8 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            r2 = 3
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6)
        L_0x0016:
            io.reactivex.z r8 = io.reactivex.z.error((java.lang.Throwable) r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.repo.AbstractNetworkCloudRepository$getAccountCloudDevices$2.invoke(java.lang.Throwable):io.reactivex.e0");
    }
}
