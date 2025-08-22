package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoGuideEffectiveTimeFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoGuideEffectiveTimeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuideEffectiveTimeFragment$subscribeViewModel$1(EcoGuideEffectiveTimeFragment ecoGuideEffectiveTimeFragment) {
        super(1);
        this.this$0 = ecoGuideEffectiveTimeFragment;
    }

    public final void a(Boolean bool) {
        if (this.this$0.R0()) {
            f0.o(bool, "it");
            if (bool.booleanValue()) {
                this.this$0.B1().t1().n(3);
            } else {
                b.a aVar = b.f46261a;
                Context requireContext = this.this$0.requireContext();
                f0.o(requireContext, "requireContext()");
                b.a.v(aVar, requireContext, Integer.valueOf(c.h.mp_ad_first_set_eco_failed), (CharSequence) null, 4, (Object) null);
            }
            EcoGuideEffectiveTimeFragment.x1(this.this$0).f33388f.getActionLoading().setVisibility(8);
            EcoGuideEffectiveTimeFragment.x1(this.this$0).f33388f.getEndIcon().setVisibility(0);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
