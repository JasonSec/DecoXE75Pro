package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.AppInfoListResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AppInfoListResult;", "result", "", "a", "(Lcom/tplink/nbu/bean/homecare/AppInfoListResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$1 extends Lambda implements l<AppInfoListResult, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$1 f43974a = new NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$1();

    NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$1() {
        super(1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0022, code lost:
        if ((!r2.isEmpty()) != false) goto L_0x0026;
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull com.tplink.nbu.bean.homecare.AppInfoListResult r2) {
        /*
            r1 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.Integer r0 = r2.getVersion()
            if (r0 == 0) goto L_0x0025
            java.util.List r0 = r2.getAppIconList()
            if (r0 == 0) goto L_0x0025
            java.util.List r2 = r2.getAppIconList()
            java.lang.String r0 = "result.appIconList"
            kotlin.jvm.internal.f0.o(r2, r0)
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r0 = 1
            r2 = r2 ^ r0
            if (r2 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r0 = 0
        L_0x0026:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.nbu.repo.homecare.NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$1.invoke(com.tplink.nbu.bean.homecare.AppInfoListResult):java.lang.Boolean");
    }
}
