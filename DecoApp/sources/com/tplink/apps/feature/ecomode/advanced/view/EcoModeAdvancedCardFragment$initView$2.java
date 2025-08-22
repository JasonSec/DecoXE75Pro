package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoModeAdvancedCardFragment$initView$2 extends Lambda implements a<String> {
    final /* synthetic */ EcoModeAdvancedCardFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeAdvancedCardFragment$initView$2(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment) {
        super(0);
        this.this$0 = ecoModeAdvancedCardFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (this.this$0.f30404o) {
            String string = this.this$0.getString(c.h.mp_ad_eco_mode_accessibility_expanded);
            f0.o(string, "getString(R.string.mp_ad…e_accessibility_expanded)");
            return g.u(new String[]{EcoModeAdvancedCardFragment.C1(this.this$0).f33455e.getTitle().getText().toString(), string}, (Boolean) null, 2, (Object) null);
        }
        String string2 = this.this$0.getString(c.h.mp_ad_eco_mode_accessibility_collapsed);
        f0.o(string2, "getString(R.string.mp_ad…_accessibility_collapsed)");
        return g.u(new String[]{EcoModeAdvancedCardFragment.C1(this.this$0).f33455e.getTitle().getText().toString(), string2}, (Boolean) null, 2, (Object) null);
    }
}
