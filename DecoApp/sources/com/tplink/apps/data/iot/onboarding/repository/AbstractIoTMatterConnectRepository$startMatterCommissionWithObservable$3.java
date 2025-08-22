package com.tplink.apps.data.iot.onboarding.repository;

import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;
import va.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lva/b;", "result", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Lva/b;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$3 extends Lambda implements l<b, e0<? extends b>> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$3(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends b> invoke(@NotNull b bVar) {
        f0.p(bVar, "result");
        a.l(AbstractIoTMatterConnectRepository.f28467n, "sendICACPublicKey success");
        return this.this$0.o0(bVar);
    }
}
