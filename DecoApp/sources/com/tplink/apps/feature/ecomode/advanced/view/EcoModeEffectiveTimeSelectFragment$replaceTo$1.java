package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoModeEffectiveTimeSelectFragment$replaceTo$1 extends Lambda implements a<String> {
    final /* synthetic */ TPTwoLineItemView $this_replaceTo;
    final /* synthetic */ EcoModeEffectiveTimeSelectFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeEffectiveTimeSelectFragment$replaceTo$1(TPTwoLineItemView tPTwoLineItemView, EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment) {
        super(0);
        this.$this_replaceTo = tPTwoLineItemView;
        this.this$0 = ecoModeEffectiveTimeSelectFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String obj = this.$this_replaceTo.getContent().getText().toString();
        String string = this.this$0.getString(c.h.mp_ad_eco_mode_accessibility_to);
        f0.o(string, "getString(R.string.mp_ad…co_mode_accessibility_to)");
        return g.u(new String[]{this.$this_replaceTo.getTitle().getText().toString(), u.k2(obj, "-", string, false, 4, (Object) null)}, (Boolean) null, 2, (Object) null);
    }
}
