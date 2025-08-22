package com.tplink.apps.data.security.homeshield.repository;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "meshAntivirusSettings", "cloudAntivirusSettings", "a", "(ZLjava/lang/Boolean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$setAntivirusSettings$3 extends Lambda implements p<Boolean, Boolean, Boolean> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$setAntivirusSettings$3(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10) {
        super(2);
        this.this$0 = antivirusIntegratedCloudRepository;
        this.$enable = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r0 = (r0 = r0.getModulesStatus()).getWebProtection();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean a(boolean r4, @org.jetbrains.annotations.Nullable java.lang.Boolean r5) {
        /*
            r3 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.f0.g(r0, r5)
            if (r5 != 0) goto L_0x008b
            r5 = 0
            if (r4 == 0) goto L_0x005e
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r4 = r3.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r0 = r4.O1()
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r0 = r0.getModulesStatus()
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r0.getWebProtection()
            if (r0 == 0) goto L_0x0026
            boolean r0 = r0.getEnabled()
            goto L_0x0027
        L_0x0026:
            r0 = r5
        L_0x0027:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r1 = r3.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r1 = r1.O1()
            if (r1 == 0) goto L_0x0040
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r1 = r1.getModulesStatus()
            if (r1 == 0) goto L_0x0040
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = r1.getIntrusionPrevention()
            if (r1 == 0) goto L_0x0040
            boolean r1 = r1.getEnabled()
            goto L_0x0041
        L_0x0040:
            r1 = r5
        L_0x0041:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r2 = r3.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r2 = r2.O1()
            if (r2 == 0) goto L_0x0059
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r2 = r2.getModulesStatus()
            if (r2 == 0) goto L_0x0059
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r2 = r2.getIotPrevention()
            if (r2 == 0) goto L_0x0059
            boolean r5 = r2.getEnabled()
        L_0x0059:
            io.reactivex.z r4 = r4.Q2(r0, r1, r5)
            goto L_0x007f
        L_0x005e:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r4 = r3.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r4 = r4.O1()
            if (r4 == 0) goto L_0x0075
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r4 = r3.this$0
            java.lang.String r5 = r4.o2()
            boolean r0 = r3.$enable
            r0 = r0 ^ 1
            io.reactivex.z r4 = r4.O2(r5, r0)
            goto L_0x007f
        L_0x0075:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r4 = r3.this$0
            java.lang.String r0 = r4.o2()
            io.reactivex.z r4 = r4.O2(r0, r5)
        L_0x007f:
            r4.subscribe()
            com.tplink.nbu.exception.NbuCloudException r4 = new com.tplink.nbu.exception.NbuCloudException
            r5 = -1
            java.lang.String r0 = "settings of mesh/cloud failed!!!"
            r4.<init>(r5, r0)
            throw r4
        L_0x008b:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository$setAntivirusSettings$3.a(boolean, java.lang.Boolean):java.lang.Boolean");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (Boolean) obj2);
    }
}
