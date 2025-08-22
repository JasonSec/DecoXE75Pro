package com.tplink.apps.feature.ecomode.advanced.view;

import android.widget.CheckBox;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoGuideAdvancedWorkdayEditFragment$initCheckBoxAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ CheckBox $checkBox;
    final /* synthetic */ EcoGuideAdvancedWorkdayEditFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuideAdvancedWorkdayEditFragment$initCheckBoxAccessibility$1(CheckBox checkBox, EcoGuideAdvancedWorkdayEditFragment ecoGuideAdvancedWorkdayEditFragment) {
        super(0);
        this.$checkBox = checkBox;
        this.this$0 = ecoGuideAdvancedWorkdayEditFragment;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        if (this.$checkBox.isChecked()) {
            String string = this.this$0.getString(c.k.parent_control_time_control_workday);
            f0.o(string, "getString(com.tplink.app…rol_time_control_workday)");
            String string2 = this.this$0.getString(c.h.mp_ad_eco_mode_accessibility_switch_to_weekends);
            f0.o(string2, "getString(R.string.mp_ad…ility_switch_to_weekends)");
            return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
        }
        String string3 = this.this$0.getString(c.h.mp_ad_eco_mode_Weekends);
        f0.o(string3, "getString(R.string.mp_ad_eco_mode_Weekends)");
        String string4 = this.this$0.getString(c.h.mp_ad_eco_mode_accessibility_switch_to_weekdays);
        f0.o(string4, "getString(R.string.mp_ad…ility_switch_to_weekdays)");
        return g.u(new String[]{string3, string4}, (Boolean) null, 2, (Object) null);
    }
}
