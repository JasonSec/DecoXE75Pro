package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "securityEventsResult", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;)V"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getMoreSecurityEventInfo$1 extends Lambda implements l<SecurityEventsResult, d1> {
    final /* synthetic */ boolean $isIntrusion;
    final /* synthetic */ int $page;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getMoreSecurityEventInfo$1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10, int i10) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
        this.$isIntrusion = z10;
        this.$page = i10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0051, code lost:
        if ((r5.f29114p - 1) >= 0) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x008b, code lost:
        if ((r5.f29114p - 1) >= 0) goto L_0x008d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull com.tplink.nbu.bean.homecare.SecurityEventsResult r8) {
        /*
            r7 = this;
            java.lang.String r0 = "securityEventsResult"
            kotlin.jvm.internal.f0.p(r8, r0)
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r0 = r7.this$0
            com.tplink.nbu.bean.homecare.PaginatorBean r1 = r8.getPaginator()
            int r1 = r1.getPage()
            r0.f29114p = r1
            boolean r0 = r7.$isIntrusion
            r1 = 0
            java.lang.String r2 = "securityEventsResult.securityEventList"
            r3 = 1
            if (r0 == 0) goto L_0x0054
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r0 = r7.this$0
            com.tplink.nbu.bean.homecare.SecurityEventsResult r0 = r0.f29111m
            if (r0 == 0) goto L_0x0095
            int r4 = r7.$page
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r5 = r7.this$0
            java.util.List r6 = r0.getSecurityEventList()
            java.util.List r8 = r8.getSecurityEventList()
            kotlin.jvm.internal.f0.o(r8, r2)
            java.util.Collection r8 = (java.util.Collection) r8
            r6.addAll(r8)
            com.tplink.nbu.bean.homecare.PaginatorBean r8 = r0.getPaginator()
            r8.setPage(r4)
            com.tplink.nbu.bean.homecare.PaginatorBean r8 = r0.getPaginator()
            int r8 = r8.getPage()
            r5.f29114p = r8
            androidx.lifecycle.f0 r8 = r5.W1()
            int r2 = r5.f29114p
            int r2 = r2 - r3
            if (r2 < 0) goto L_0x008e
            goto L_0x008d
        L_0x0054:
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r0 = r7.this$0
            com.tplink.nbu.bean.homecare.SecurityEventsResult r0 = r0.f29112n
            if (r0 == 0) goto L_0x0095
            int r4 = r7.$page
            com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository r5 = r7.this$0
            java.util.List r6 = r0.getSecurityEventList()
            java.util.List r8 = r8.getSecurityEventList()
            kotlin.jvm.internal.f0.o(r8, r2)
            java.util.Collection r8 = (java.util.Collection) r8
            r6.addAll(r8)
            com.tplink.nbu.bean.homecare.PaginatorBean r8 = r0.getPaginator()
            r8.setPage(r4)
            com.tplink.nbu.bean.homecare.PaginatorBean r8 = r0.getPaginator()
            int r8 = r8.getPage()
            r5.f29114p = r8
            androidx.lifecycle.f0 r8 = r5.Y1()
            int r2 = r5.f29114p
            int r2 = r2 - r3
            if (r2 < 0) goto L_0x008e
        L_0x008d:
            r1 = r3
        L_0x008e:
            com.tplink.apps.data.security.homeshield.model.l r0 = com.tplink.apps.data.security.homeshield.model.n.b(r0, r1)
            r8.n(r0)
        L_0x0095:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository$getMoreSecurityEventInfo$1.a(com.tplink.nbu.bean.homecare.SecurityEventsResult):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((SecurityEventsResult) obj);
        return d1.f92397a;
    }
}
