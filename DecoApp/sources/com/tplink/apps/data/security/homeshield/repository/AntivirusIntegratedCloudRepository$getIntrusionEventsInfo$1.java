package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.apps.data.security.homeshield.model.m;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/m;", "securityEventsCount", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/security/homeshield/model/l;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/data/security/homeshield/model/m;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getIntrusionEventsInfo$1 extends Lambda implements l<m, e0<? extends com.tplink.apps.data.security.homeshield.model.l>> {
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getIntrusionEventsInfo$1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends com.tplink.apps.data.security.homeshield.model.l> invoke(@NotNull m mVar) {
        f0.p(mVar, "securityEventsCount");
        this.this$0.f29113o = mVar;
        return this.this$0.s2(true, mVar.g(), mVar.h(), mVar.f() / 50);
    }
}
