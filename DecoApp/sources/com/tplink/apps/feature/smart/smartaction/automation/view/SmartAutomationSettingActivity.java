package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import dagger.hilt.android.AndroidEntryPoint;
import p9.f;

@AndroidEntryPoint
public class SmartAutomationSettingActivity extends e<f> {
    private void m2() {
        SmartAutomationSettingFragment y42 = SmartAutomationSettingFragment.y4("automation_mode_create", (AutomationTaskBean) null);
        y42.show(B0(), SmartAutomationSettingFragment.class.getName());
        y42.getLifecycle().a(new g0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(x xVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        m2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public f t1(@Nullable Bundle bundle) {
        return f.c(getLayoutInflater());
    }
}
