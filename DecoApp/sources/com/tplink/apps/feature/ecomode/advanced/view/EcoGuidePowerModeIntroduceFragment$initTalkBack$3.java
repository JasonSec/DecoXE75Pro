package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoGuidePowerModeIntroduceFragment$initTalkBack$3 extends Lambda implements a<String> {
    final /* synthetic */ EcoGuidePowerModeIntroduceFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuidePowerModeIntroduceFragment$initTalkBack$3(EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment) {
        super(0);
        this.this$0 = ecoGuidePowerModeIntroduceFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String str2;
        EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment = this.this$0;
        int i10 = c.h.mp_ad_eco_mode_accessibility_wife_band_will_be_enable_format;
        EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment2 = this.this$0;
        int i11 = c.k.common_enabled;
        String string = ecoGuidePowerModeIntroduceFragment.getString(i10, ecoGuidePowerModeIntroduceFragment.getString(c.h.mp_ad_eco_mode_accessibility_gigahertz_2_4), ecoGuidePowerModeIntroduceFragment2.getString(i11));
        f0.o(string, "getString(\n             …on_enabled)\n            )");
        if (f0.g(this.this$0.f30355o, "normal_power") || f0.g(this.this$0.f30355o, "low_power")) {
            EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment3 = this.this$0;
            str = ecoGuidePowerModeIntroduceFragment3.getString(i10, ecoGuidePowerModeIntroduceFragment3.getString(c.h.mp_ad_eco_mode_accessibility_gigahertz_5), this.this$0.getString(i11));
        } else {
            EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment4 = this.this$0;
            str = ecoGuidePowerModeIntroduceFragment4.getString(i10, ecoGuidePowerModeIntroduceFragment4.getString(c.h.mp_ad_eco_mode_accessibility_gigahertz_5), this.this$0.getString(c.k.common_disabled));
        }
        f0.o(str, "if (curPowerMode == Powe…      )\n                }");
        if (this.this$0.D1().b3()) {
            if (f0.g(this.this$0.f30355o, "normal_power")) {
                EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment5 = this.this$0;
                str2 = ecoGuidePowerModeIntroduceFragment5.getString(i10, ecoGuidePowerModeIntroduceFragment5.getString(c.h.mp_ad_eco_mode_accessibility_gigahertz_6), this.this$0.getString(i11));
            } else {
                EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment6 = this.this$0;
                str2 = ecoGuidePowerModeIntroduceFragment6.getString(i10, ecoGuidePowerModeIntroduceFragment6.getString(c.h.mp_ad_eco_mode_accessibility_gigahertz_6), this.this$0.getString(c.k.common_disabled));
            }
            f0.o(str2, "if (curPowerMode == Powe…      )\n                }");
            String string2 = this.this$0.getString(c.h.mp_ad_eco_mode_v2_wifi_bands);
            f0.o(string2, "getString(R.string.mp_ad_eco_mode_v2_wifi_bands)");
            return g.u(new String[]{string2, string, str, str2}, (Boolean) null, 2, (Object) null);
        }
        String string3 = this.this$0.getString(c.h.mp_ad_eco_mode_v2_wifi_bands);
        f0.o(string3, "getString(R.string.mp_ad_eco_mode_v2_wifi_bands)");
        return g.u(new String[]{string3, string, str}, (Boolean) null, 2, (Object) null);
    }
}
