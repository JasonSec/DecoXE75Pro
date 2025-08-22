package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.feature.advanced.ecomode.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoModeAdvancedCardFragment$initView$3 extends Lambda implements a<String> {
    final /* synthetic */ EcoModeAdvancedCardFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeAdvancedCardFragment$initView$3(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment) {
        super(0);
        this.this$0 = ecoModeAdvancedCardFragment;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        int i10;
        EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment;
        if (this.this$0.f30404o) {
            ecoModeAdvancedCardFragment = this.this$0;
            i10 = c.h.mp_ad_eco_mode_accessibility_activate_to_collapse_details;
        } else {
            ecoModeAdvancedCardFragment = this.this$0;
            i10 = c.h.mp_ad_eco_mode_accessibility_activate_to_expand_details;
        }
        String string = ecoModeAdvancedCardFragment.getString(i10);
        f0.o(string, "{\n                    ge…etails)\n                }");
        return string;
    }
}
