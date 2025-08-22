package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.design.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class EcoGuideSheetFragment$subscribeViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ EcoGuideSheetFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuideSheetFragment$subscribeViewModel$1(EcoGuideSheetFragment ecoGuideSheetFragment) {
        super(1);
        this.this$0 = ecoGuideSheetFragment;
    }

    public final void a(Integer num) {
        if (num != null && num.intValue() == 1) {
            this.this$0.J3();
        } else if (num != null && num.intValue() == 2) {
            this.this$0.u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
            this.this$0.q2(Integer.valueOf(c.k.talkback_back));
            this.this$0.T3(2);
        } else if (num != null && num.intValue() == 3) {
            this.this$0.O2 = EcoGuideEffectiveTimeFragment.f30335q;
            this.this$0.M3();
        } else if (num != null && num.intValue() == 4) {
            this.this$0.N3().N1().n(Boolean.FALSE);
            this.this$0.f30398y2 = 3;
            EcoGuideSheetFragment.C3(this.this$0).f33435b.setCurrentItem(this.this$0.f30398y2, false);
        } else if (num != null && num.intValue() == 5) {
            this.this$0.M3();
            this.this$0.u2(Integer.valueOf(c.f.mp_svg_nav_cross));
            this.this$0.q2(Integer.valueOf(c.k.common_close));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
