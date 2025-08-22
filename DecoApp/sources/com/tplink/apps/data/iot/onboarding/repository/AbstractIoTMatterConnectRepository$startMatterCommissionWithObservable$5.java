package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.onboarding.model.f;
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

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00000\u0000 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lva/c;", "result", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/f;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$5 extends Lambda implements l<k<c>, e0<? extends k<f>>> {
    final /* synthetic */ b $initBean;
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$5(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository, b bVar) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
        this.$initBean = bVar;
    }

    /* renamed from: a */
    public final e0<? extends k<f>> invoke(@NotNull k<c> kVar) {
        f0.p(kVar, "result");
        if (kVar.j()) {
            a.l(AbstractIoTMatterConnectRepository.f28467n, "commission success");
            return this.this$0.I0(this.$initBean.h());
        }
        a.l(AbstractIoTMatterConnectRepository.f28467n, "commission continue/error flow");
        return this.this$0.L0(kVar);
    }
}
