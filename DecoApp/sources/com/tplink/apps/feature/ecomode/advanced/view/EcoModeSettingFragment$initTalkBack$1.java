package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoModeSettingFragment$initTalkBack$1 extends Lambda implements a<String> {
    final /* synthetic */ EcoModeSettingFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeSettingFragment$initTalkBack$1(EcoModeSettingFragment ecoModeSettingFragment) {
        super(0);
        this.this$0 = ecoModeSettingFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.h.mp_ad_eco_mode_v2_save_power);
        f0.o(string, "getString(R.string.mp_ad_eco_mode_v2_save_power)");
        return g.u(new String[]{string, EcoModeSettingFragment.N1(this.this$0).f33554z.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
