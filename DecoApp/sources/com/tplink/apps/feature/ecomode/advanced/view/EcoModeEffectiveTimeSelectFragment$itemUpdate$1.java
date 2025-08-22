package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoModeEffectiveTimeSelectFragment$itemUpdate$1 extends Lambda implements a<String> {
    final /* synthetic */ EcoModeEffectiveTimeSelectFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeEffectiveTimeSelectFragment$itemUpdate$1(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment) {
        super(0);
        this.this$0 = ecoModeEffectiveTimeSelectFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment = this.this$0;
        int i10 = c.h.mp_ad_set_schedule_time_tips;
        EcoModeViewModel W1 = ecoModeEffectiveTimeSelectFragment.n2();
        Context requireContext = this.this$0.requireContext();
        f0.o(requireContext, "requireContext()");
        return ecoModeEffectiveTimeSelectFragment.getString(i10, W1.W0(requireContext, this.this$0.n2().m1().getBeyondScheduleMode()));
    }
}
