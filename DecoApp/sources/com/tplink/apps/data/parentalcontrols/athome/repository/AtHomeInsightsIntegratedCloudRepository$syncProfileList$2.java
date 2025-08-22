package com.tplink.apps.data.parentalcontrols.athome.repository;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$syncProfileList$2 extends Lambda implements l<Boolean, e0<? extends Boolean>> {
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$syncProfileList$2(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends Boolean> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        if (!bool.booleanValue()) {
            return this.this$0.c3();
        }
        z just = z.just(Boolean.TRUE);
        f0.o(just, "{\n                Observ….just(true)\n            }");
        return just;
    }
}
