package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "p", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/Integer;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getSecurityEvents$2 extends Lambda implements l<Integer, e0<? extends SecurityEventsResult>> {
    final /* synthetic */ long $currentTime;
    final /* synthetic */ boolean $isIntrusion;
    final /* synthetic */ long $lastYearTime;
    final /* synthetic */ Ref.IntRef $tempPage;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getSecurityEvents$2(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10, long j10, long j11, Ref.IntRef intRef) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
        this.$isIntrusion = z10;
        this.$currentTime = j10;
        this.$lastYearTime = j11;
        this.$tempPage = intRef;
    }

    /* access modifiers changed from: private */
    public static final boolean c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* renamed from: b */
    public final e0<? extends SecurityEventsResult> invoke(@NotNull final Integer num) {
        f0.p(num, "p");
        AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository = this.this$0;
        z t12 = antivirusIntegratedCloudRepository.A2(antivirusIntegratedCloudRepository.o2(), this.$isIntrusion, this.$currentTime, this.$lastYearTime, num.intValue());
        final Ref.IntRef intRef = this.$tempPage;
        return t12.filter(new k0(new l<SecurityEventsResult, Boolean>() {
            @NotNull
            /* renamed from: a */
            public final Boolean invoke(@NotNull SecurityEventsResult securityEventsResult) {
                f0.p(securityEventsResult, "it");
                if (num.intValue() - 1 <= 0 || !securityEventsResult.getSecurityEventList().isEmpty()) {
                    return Boolean.TRUE;
                }
                Ref.IntRef intRef = intRef;
                intRef.element--;
                throw new NbuCloudException(-1, "");
            }
        }));
    }
}
