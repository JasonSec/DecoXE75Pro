package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.n1;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0000 \u0003*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/network/manager/repo/n1;", "preferences", "Lcom/tplink/apps/extensions/resource/k;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/manager/repo/n1;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$findConnectTargetNetwork$1 extends Lambda implements l<n1, k<n1>> {
    final /* synthetic */ k<Map<String, GenericNetwork>> $networkMapResource;
    final /* synthetic */ String $targetDeviceId;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$findConnectTargetNetwork$1(String str, GenericNetworkManager genericNetworkManager, k<Map<String, GenericNetwork>> kVar) {
        super(1);
        this.$targetDeviceId = str;
        this.this$0 = genericNetworkManager;
        this.$networkMapResource = kVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0017, code lost:
        r1 = r1.f44351b;
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.extensions.resource.k<com.tplink.apps.network.manager.repo.n1> invoke(@org.jetbrains.annotations.NotNull com.tplink.apps.network.manager.repo.n1 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "preferences"
            kotlin.jvm.internal.f0.p(r6, r0)
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r6.k()
            java.lang.String r1 = r5.$targetDeviceId
            r2 = 1
            if (r1 != 0) goto L_0x0056
            com.tplink.apps.network.manager.GenericNetworkManager r1 = r5.this$0
            com.tplink.apps.network.manager.context.a r1 = r1.f44330o
            r3 = 0
            if (r1 == 0) goto L_0x0020
            com.tplink.apps.network.manager.model.GenericNetwork r1 = r1.f44351b
            if (r1 == 0) goto L_0x0020
            java.lang.String r1 = r1.K()
            goto L_0x0021
        L_0x0020:
            r1 = r3
        L_0x0021:
            if (r1 == 0) goto L_0x0056
            com.tplink.apps.network.manager.GenericNetworkManager r1 = r5.this$0
            com.tplink.apps.network.manager.context.a r1 = r1.f44330o
            r4 = 0
            if (r1 == 0) goto L_0x0043
            com.tplink.apps.network.manager.model.GenericNetwork r1 = r1.f44351b
            if (r1 == 0) goto L_0x0043
            java.lang.String r1 = r1.K()
            if (r1 == 0) goto L_0x0043
            if (r0 == 0) goto L_0x003c
            java.lang.String r3 = r0.K()
        L_0x003c:
            boolean r1 = r1.equals(r3)
            if (r1 != r2) goto L_0x0043
            r4 = r2
        L_0x0043:
            if (r4 == 0) goto L_0x0056
            com.tplink.apps.network.manager.GenericNetworkManager r1 = r5.this$0
            com.tplink.apps.network.manager.context.a r1 = r1.f44330o
            if (r1 == 0) goto L_0x0056
            com.tplink.apps.network.manager.model.GenericNetwork r1 = r1.f44351b
            if (r1 == 0) goto L_0x0056
            if (r0 == 0) goto L_0x0056
            r0.b0(r1)
        L_0x0056:
            if (r0 == 0) goto L_0x0083
            java.lang.String r1 = r6.j()
            java.lang.String r0 = r0.w()
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r0 != 0) goto L_0x0067
            goto L_0x0083
        L_0x0067:
            com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork>> r0 = r5.$networkMapResource
            boolean r0 = r0.g()
            if (r0 == 0) goto L_0x007c
            com.tplink.apps.extensions.resource.k$a r0 = com.tplink.apps.extensions.resource.k.f29754e
            com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork>> r1 = r5.$networkMapResource
            java.lang.Throwable r1 = r1.d()
            com.tplink.apps.extensions.resource.k r6 = r0.c(r6, r2, r1)
            goto L_0x008f
        L_0x007c:
            com.tplink.apps.extensions.resource.k$a r0 = com.tplink.apps.extensions.resource.k.f29754e
            com.tplink.apps.extensions.resource.k r6 = r0.g(r6)
            goto L_0x008f
        L_0x0083:
            com.tplink.apps.extensions.resource.k$a r0 = com.tplink.apps.extensions.resource.k.f29754e
            com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork>> r1 = r5.$networkMapResource
            java.lang.Throwable r1 = r1.d()
            com.tplink.apps.extensions.resource.k r6 = r0.b(r6, r1)
        L_0x008f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.GenericNetworkManager$findConnectTargetNetwork$1.invoke(com.tplink.apps.network.manager.repo.n1):com.tplink.apps.extensions.resource.k");
    }
}
