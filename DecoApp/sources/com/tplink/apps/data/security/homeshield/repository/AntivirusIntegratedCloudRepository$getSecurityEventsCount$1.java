package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.apps.data.security.homeshield.model.m;
import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "result", "Lcom/tplink/apps/data/security/homeshield/model/m;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;)Lcom/tplink/apps/data/security/homeshield/model/m;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getSecurityEventsCount$1 extends Lambda implements l<SecurityEventsResult, m> {
    final /* synthetic */ long $currentTime;
    final /* synthetic */ long $lastYearTime;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getSecurityEventsCount$1(long j10, long j11) {
        super(1);
        this.$currentTime = j10;
        this.$lastYearTime = j11;
    }

    /* renamed from: a */
    public final m invoke(@NotNull SecurityEventsResult securityEventsResult) {
        f0.p(securityEventsResult, "result");
        return new m(securityEventsResult.getPaginator().getTotal(), this.$currentTime, this.$lastYearTime);
    }
}
