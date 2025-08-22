package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.onboarding.model.f;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.matter.exception.MatterActionException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0000 \u0004*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00030\u0003 \u0004* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0000 \u0004*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/f;", "result", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/data/iot/onboarding/model/f;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$getchCommissionResult$5 extends Lambda implements l<f, e0<? extends k<f>>> {
    final /* synthetic */ Ref.IntRef $requestTimes;
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$getchCommissionResult$5(Ref.IntRef intRef, AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.$requestTimes = intRef;
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends k<f>> invoke(@NotNull f fVar) {
        f0.p(fVar, "result");
        return (!f0.g(fVar.d(), "waiting") || this.$requestTimes.element < this.this$0.f28473b) ? z.just(k.f29754e.g(fVar)) : z.error((Throwable) new MatterActionException(1009, "exceed the max loop times"));
    }
}
