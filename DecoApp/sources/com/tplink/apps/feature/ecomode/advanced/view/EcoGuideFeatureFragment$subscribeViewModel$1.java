package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoGuideFeatureFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoGuideFeatureFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuideFeatureFragment$subscribeViewModel$1(EcoGuideFeatureFragment ecoGuideFeatureFragment) {
        super(1);
        this.this$0 = ecoGuideFeatureFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            this.this$0.X1().t1().n(5);
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.v(aVar, requireContext, Integer.valueOf(c.h.mp_ad_first_set_eco_failed), (CharSequence) null, 4, (Object) null);
            EcoGuideFeatureFragment.R1(this.this$0).f33415k.setInProgress(false);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
