package com.tplink.apps.feature.smart.management.client.view;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import dagger.hilt.android.AndroidEntryPoint;
import v8.b0;

@AndroidEntryPoint
public class SmartLightStripUserGuideActivity extends k<b0> {
    private void l2() {
        ((b0) this.J).f52124e.setTitle(c.h.mp_iot_light_strip_control_button_explanation_title);
        ((b0) this.J).f52124e.setNavigationContentDescription(c.k.talkback_back);
        ((b0) this.J).f52128i.setText(getString(c.h.mp_iot_light_strip_onboarding_guide3, new Object[]{5}));
        ((b0) this.J).f52129j.setText(getString(c.h.mp_iot_light_strip_onboarding_guide4, new Object[]{10}));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        l2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: k2 */
    public b0 t1(@Nullable Bundle bundle) {
        return b0.c(getLayoutInflater());
    }
}
