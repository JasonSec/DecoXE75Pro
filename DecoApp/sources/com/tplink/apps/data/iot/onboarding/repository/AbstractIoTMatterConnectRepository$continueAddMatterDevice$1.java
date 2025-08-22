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

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/iot/onboarding/model/f;", "completeResult", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$continueAddMatterDevice$1 extends Lambda implements l<k<f>, e0<? extends Integer>> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$continueAddMatterDevice$1(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends Integer> invoke(@NotNull k<f> kVar) {
        f0.p(kVar, "completeResult");
        a.l(AbstractIoTMatterConnectRepository.f28467n, "continueAddMatterDevice：fetchCommissionResult success");
        AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository = this.this$0;
        return abstractIoTMatterConnectRepository.M0(kVar, abstractIoTMatterConnectRepository.f28475d);
    }
}
