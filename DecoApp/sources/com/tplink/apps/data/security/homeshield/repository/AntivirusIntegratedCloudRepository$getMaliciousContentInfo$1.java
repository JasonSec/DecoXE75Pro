package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.apps.data.security.homeshield.model.e;
import com.tplink.apps.data.security.homeshield.model.f;
import com.tplink.nbu.bean.homecare.MaliciousContentResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;", "newResult", "Lcom/tplink/apps/data/security/homeshield/model/e;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;)Lcom/tplink/apps/data/security/homeshield/model/e;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getMaliciousContentInfo$1 extends Lambda implements l<MaliciousContentResult, e> {
    final /* synthetic */ long $lastYearTime;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getMaliciousContentInfo$1(long j10, AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(1);
        this.$lastYearTime = j10;
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e invoke(@NotNull MaliciousContentResult maliciousContentResult) {
        f0.p(maliciousContentResult, "newResult");
        maliciousContentResult.getDateFilter().setLe(maliciousContentResult.getDateFilter().getGe());
        maliciousContentResult.getDateFilter().setGe(this.$lastYearTime);
        this.this$0.f29109k = maliciousContentResult;
        this.this$0.f29110l = maliciousContentResult;
        MaliciousContentResult k12 = this.this$0.f29109k;
        f0.m(k12);
        e b10 = f.b(k12);
        this.this$0.a2().n(b10);
        return b10;
    }
}
