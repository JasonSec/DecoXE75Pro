package com.tplink.apps.data.security.homeshield.repository;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "meshAntivirusSettings", "cloudAntivirusSettings", "a", "(ZLjava/lang/Boolean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$setAntivirusSettings$1 extends Lambda implements p<Boolean, Boolean, Boolean> {
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$setAntivirusSettings$1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(2);
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r0 = (r0 = r0.getModulesStatus()).getWebProtection();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean a(boolean r5, @org.jetbrains.annotations.Nullable java.lang.Boolean r6) {
        /*
            r4 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.f0.g(r0, r6)
            if (r6 != 0) goto L_0x00c0
            r6 = 0
            if (r5 == 0) goto L_0x005e
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r5 = r4.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r0 = r5.O1()
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r0 = r0.getModulesStatus()
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r0.getWebProtection()
            if (r0 == 0) goto L_0x0026
            boolean r0 = r0.getEnabled()
            goto L_0x0027
        L_0x0026:
            r0 = r6
        L_0x0027:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r1 = r4.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r1 = r1.O1()
            if (r1 == 0) goto L_0x0040
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r1 = r1.getModulesStatus()
            if (r1 == 0) goto L_0x0040
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = r1.getIntrusionPrevention()
            if (r1 == 0) goto L_0x0040
            boolean r1 = r1.getEnabled()
            goto L_0x0041
        L_0x0040:
            r1 = r6
        L_0x0041:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r2 = r4.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r2 = r2.O1()
            if (r2 == 0) goto L_0x0059
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r2 = r2.getModulesStatus()
            if (r2 == 0) goto L_0x0059
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r2 = r2.getIotPrevention()
            if (r2 == 0) goto L_0x0059
            boolean r6 = r2.getEnabled()
        L_0x0059:
            io.reactivex.z r5 = r5.Q2(r0, r1, r6)
            goto L_0x00b4
        L_0x005e:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r5 = r4.this$0
            java.lang.String r0 = r5.o2()
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r1 = r4.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r1 = r1.O1()
            if (r1 == 0) goto L_0x007d
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r1 = r1.getModulesStatus()
            if (r1 == 0) goto L_0x007d
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = r1.getWebProtection()
            if (r1 == 0) goto L_0x007d
            boolean r1 = r1.getEnabled()
            goto L_0x007e
        L_0x007d:
            r1 = r6
        L_0x007e:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r2 = r4.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r2 = r2.O1()
            if (r2 == 0) goto L_0x0097
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r2 = r2.getModulesStatus()
            if (r2 == 0) goto L_0x0097
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r2 = r2.getIntrusionPrevention()
            if (r2 == 0) goto L_0x0097
            boolean r2 = r2.getEnabled()
            goto L_0x0098
        L_0x0097:
            r2 = r6
        L_0x0098:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r3 = r4.this$0
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r3 = r3.O1()
            if (r3 == 0) goto L_0x00b0
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r3 = r3.getModulesStatus()
            if (r3 == 0) goto L_0x00b0
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r3 = r3.getIotPrevention()
            if (r3 == 0) goto L_0x00b0
            boolean r6 = r3.getEnabled()
        L_0x00b0:
            io.reactivex.z r5 = r5.H2(r0, r1, r2, r6)
        L_0x00b4:
            r5.subscribe()
            com.tplink.nbu.exception.NbuCloudException r5 = new com.tplink.nbu.exception.NbuCloudException
            r6 = -1
            java.lang.String r0 = "settings of mesh/cloud failed!!!"
            r5.<init>(r6, r0)
            throw r5
        L_0x00c0:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository$setAntivirusSettings$1.a(boolean, java.lang.Boolean):java.lang.Boolean");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (Boolean) obj2);
    }
}
