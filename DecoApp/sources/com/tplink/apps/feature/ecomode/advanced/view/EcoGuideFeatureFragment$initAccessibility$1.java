package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoGuideFeatureFragment$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ EcoGuideFeatureFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuideFeatureFragment$initAccessibility$1(EcoGuideFeatureFragment ecoGuideFeatureFragment) {
        super(0);
        this.this$0 = ecoGuideFeatureFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[2];
        boolean z10 = false;
        strArr[0] = EcoGuideFeatureFragment.R1(this.this$0).f33416l.getText().toString();
        EcoGuideFeatureFragment ecoGuideFeatureFragment = this.this$0;
        TPConstraintCardView tPConstraintCardView = EcoGuideFeatureFragment.R1(ecoGuideFeatureFragment).f33406b;
        f0.o(tPConstraintCardView, "viewBinding.cvFeature1");
        if (tPConstraintCardView.getVisibility() == 8) {
            z10 = true;
        }
        String string = ecoGuideFeatureFragment.getString(z10 ? c.h.mp_ad_eco_mode_accessibility_collapsed : c.h.mp_ad_eco_mode_accessibility_expanded);
        f0.o(string, "getString(\n             …      }\n                )");
        strArr[1] = string;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
