package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoGuidePowerModeIntroduceFragment$initTalkBack$4 extends Lambda implements a<String> {
    final /* synthetic */ EcoGuidePowerModeIntroduceFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoGuidePowerModeIntroduceFragment$initTalkBack$4(EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment) {
        super(0);
        this.this$0 = ecoGuidePowerModeIntroduceFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment = this.this$0;
        return ecoGuidePowerModeIntroduceFragment.getString(c.h.mp_ad_eco_mode_accessibility_wife_band_will_be_enable_format, ecoGuidePowerModeIntroduceFragment.getString(c.h.mp_ad_eco_mode_v2_unused_lan), this.this$0.getString(c.k.common_disabled));
    }
}
