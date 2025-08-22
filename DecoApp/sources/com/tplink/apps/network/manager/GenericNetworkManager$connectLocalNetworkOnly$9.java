package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import io.reactivex.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "throwable", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$connectLocalNetworkOnly$9 extends Lambda implements l<Throwable, g> {
    final /* synthetic */ Map<String, GenericNetwork> $accountNetworkMap;
    final /* synthetic */ Throwable $cloudLoginException;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$connectLocalNetworkOnly$9(Throwable th2, GenericNetworkManager genericNetworkManager, Map<String, GenericNetwork> map) {
        super(1);
        this.$cloudLoginException = th2;
        this.this$0 = genericNetworkManager;
        this.$accountNetworkMap = map;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.tplink.apps.network.manager.exception.NetworkConnectException} */
    /* JADX WARNING: type inference failed for: r8v6, types: [java.lang.Throwable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.reactivex.g invoke(@org.jetbrains.annotations.NotNull java.lang.Throwable r8) {
        /*
            r7 = this;
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.Throwable r0 = r7.$cloudLoginException
            boolean r0 = com.tplink.cloud.define.CloudException.isCloudStatusException(r0)
            if (r0 == 0) goto L_0x0012
        L_0x000d:
            io.reactivex.a r8 = io.reactivex.a.T(r8)
            goto L_0x0063
        L_0x0012:
            com.tplink.apps.network.manager.GenericNetworkManager r0 = r7.this$0
            boolean r0 = r0.isCloudAvailable()
            if (r0 == 0) goto L_0x0023
            java.lang.Throwable r0 = r7.$cloudLoginException
            if (r0 == 0) goto L_0x0023
            io.reactivex.a r8 = io.reactivex.a.T(r0)
            goto L_0x0063
        L_0x0023:
            com.tplink.apps.network.manager.GenericNetworkManager r0 = r7.this$0
            boolean r0 = r0.isCloudAvailable()
            if (r0 == 0) goto L_0x0041
            java.util.Map<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork> r0 = r7.$accountNetworkMap
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0041
            com.tplink.apps.network.manager.exception.NetworkConnectException r8 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x000d
        L_0x0041:
            java.util.Map<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork> r0 = r7.$accountNetworkMap
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x004c
            goto L_0x000d
        L_0x004c:
            java.lang.Throwable r8 = r7.$cloudLoginException
            if (r8 == 0) goto L_0x0051
            goto L_0x000d
        L_0x0051:
            com.tplink.apps.network.manager.GenericNetworkManager r8 = r7.this$0
            r0 = 0
            r8.f44330o = r0
            com.tplink.apps.network.manager.exception.NetworkConnectException r8 = new com.tplink.apps.network.manager.exception.NetworkConnectException
            r2 = 5
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x000d
        L_0x0063:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.GenericNetworkManager$connectLocalNetworkOnly$9.invoke(java.lang.Throwable):io.reactivex.g");
    }
}
