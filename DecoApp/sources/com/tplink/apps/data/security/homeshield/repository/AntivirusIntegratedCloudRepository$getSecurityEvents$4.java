package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "securityEventsResult", "Lcom/tplink/apps/data/security/homeshield/model/l;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;)Lcom/tplink/apps/data/security/homeshield/model/l;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getSecurityEvents$4 extends Lambda implements l<SecurityEventsResult, com.tplink.apps.data.security.homeshield.model.l> {
    final /* synthetic */ boolean $isIntrusion;
    final /* synthetic */ int $page;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getSecurityEvents$4(int i10, AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10) {
        super(1);
        this.$page = i10;
        this.this$0 = antivirusIntegratedCloudRepository;
        this.$isIntrusion = z10;
    }

    /* renamed from: a */
    public final com.tplink.apps.data.security.homeshield.model.l invoke(@NotNull SecurityEventsResult securityEventsResult) {
        f0.p(securityEventsResult, "securityEventsResult");
        securityEventsResult.getPaginator().setPage(this.$page);
        com.tplink.apps.data.security.homeshield.model.l u12 = this.this$0.F2(this.$isIntrusion, securityEventsResult);
        f0.m(u12);
        return u12;
    }
}
