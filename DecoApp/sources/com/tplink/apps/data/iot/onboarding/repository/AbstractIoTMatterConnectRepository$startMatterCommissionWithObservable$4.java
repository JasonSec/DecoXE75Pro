package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.extensions.resource.k;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;
import va.b;
import va.c;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lva/b;", "commissionInitBean", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "Lva/c;", "kotlin.jvm.PlatformType", "a", "(Lva/b;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$4 extends Lambda implements l<b, e0<? extends k<c>>> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$4(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends k<c>> invoke(@NotNull b bVar) {
        f0.p(bVar, "commissionInitBean");
        a.l(AbstractIoTMatterConnectRepository.f28467n, "fetchMatterIotInfoFromDeco success");
        return this.this$0.f28480i.C(bVar, this.this$0.f28479h);
    }
}
