package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.onboarding.model.f;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import td.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/f;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/iot/onboarding/model/f;)V"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$getchCommissionResult$1 extends Lambda implements l<f, d1> {
    final /* synthetic */ Ref.IntRef $requestTimes;
    final /* synthetic */ Ref.ObjectRef<f> $tempResult;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$getchCommissionResult$1(Ref.ObjectRef<f> objectRef, Ref.IntRef intRef) {
        super(1);
        this.$tempResult = objectRef;
        this.$requestTimes = intRef;
    }

    public final void a(f fVar) {
        this.$tempResult.element = fVar;
        this.$requestTimes.element++;
        a.e(AbstractIoTMatterConnectRepository.f28467n, "fetchCommissionResult send " + this.$requestTimes.element + " times");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((f) obj);
        return d1.f92397a;
    }
}
