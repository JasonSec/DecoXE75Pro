package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.TransitionFirmwareResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/TransitionFirmwareResult;", "it", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/TransitionFirmwareResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$getTransitionFirmwareInfo$1 extends Lambda implements l<TransitionFirmwareResult, e0<? extends Boolean>> {
    final /* synthetic */ String $deviceId;
    final /* synthetic */ NbuHomeCareIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuHomeCareIntegratedRepository$getTransitionFirmwareInfo$1(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository, String str) {
        super(1);
        this.this$0 = nbuHomeCareIntegratedRepository;
        this.$deviceId = str;
    }

    /* renamed from: a */
    public final e0<? extends Boolean> invoke(@NotNull TransitionFirmwareResult transitionFirmwareResult) {
        f0.p(transitionFirmwareResult, "it");
        if (transitionFirmwareResult.isHasFirmware()) {
            this.this$0.f43969g.n(this.$deviceId);
        }
        return z.just(Boolean.valueOf(transitionFirmwareResult.isHasFirmware()));
    }
}
