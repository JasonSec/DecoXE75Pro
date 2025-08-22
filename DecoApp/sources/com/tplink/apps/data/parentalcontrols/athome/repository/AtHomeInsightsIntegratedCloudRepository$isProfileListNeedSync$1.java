package com.tplink.apps.data.parentalcontrols.athome.repository;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/Long;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$1 extends Lambda implements l<Long, e0<? extends Long>> {
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$1(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends Long> invoke(@NotNull Long l10) {
        f0.p(l10, "it");
        if (this.this$0.f28784g != -1) {
            return z.just(l10);
        }
        z<Long> Z2 = this.this$0.Z2();
        final AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository = this.this$0;
        return Z2.doOnNext(new c0(new l<Long, d1>() {
            public final void a(Long l10) {
                AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository = atHomeInsightsIntegratedCloudRepository;
                f0.o(l10, "topoLocalTime");
                atHomeInsightsIntegratedCloudRepository.f28784g = l10.longValue();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Long) obj);
                return d1.f92397a;
            }
        }));
    }
}
