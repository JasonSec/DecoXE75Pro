package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.onboarding.model.f;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/f;", "result", "", "a", "(Lcom/tplink/apps/data/iot/onboarding/model/f;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$getchCommissionResult$3 extends Lambda implements l<f, Boolean> {
    final /* synthetic */ Ref.IntRef $requestTimes;
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$getchCommissionResult$3(Ref.IntRef intRef, AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.$requestTimes = intRef;
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull f fVar) {
        f0.p(fVar, "result");
        return this.$requestTimes.element >= this.this$0.f28473b ? Boolean.TRUE : Boolean.valueOf(!f0.g(fVar.d(), "waiting"));
    }
}
