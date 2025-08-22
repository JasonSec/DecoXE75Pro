package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.feature.advanced.ecomode.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoGuideScheduleTimeFragment$subscribeViewModel$3 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoGuideScheduleTimeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuideScheduleTimeFragment$subscribeViewModel$3(EcoGuideScheduleTimeFragment ecoGuideScheduleTimeFragment) {
        super(1);
        this.this$0 = ecoGuideScheduleTimeFragment;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            this.this$0.O2();
            this.this$0.X1();
            return;
        }
        EcoGuideScheduleTimeFragment.S1(this.this$0).f33428g.setText(this.this$0.i2().N2() ? this.this$0.getString(c.h.mp_ad_eco_mode_v2_set_schedule_description) : this.this$0.c2());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
