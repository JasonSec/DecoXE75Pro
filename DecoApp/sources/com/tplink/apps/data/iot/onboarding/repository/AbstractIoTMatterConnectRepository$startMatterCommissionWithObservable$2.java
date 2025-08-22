package com.tplink.apps.data.iot.onboarding.repository;

import gm.l;
import io.reactivex.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import va.b;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "it", "Lio/reactivex/e0;", "Lva/b;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$2 extends Lambda implements l<List<? extends byte[]>, e0<? extends b>> {
    final /* synthetic */ b $initBean;
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$2(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository, b bVar) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
        this.$initBean = bVar;
    }

    /* renamed from: a */
    public final e0<? extends b> invoke(@NotNull List<byte[]> list) {
        f0.p(list, "it");
        AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository = this.this$0;
        String x10 = abstractIoTMatterConnectRepository.f28480i.x();
        f0.m(x10);
        return abstractIoTMatterConnectRepository.c0(x10, this.$initBean);
    }
}
