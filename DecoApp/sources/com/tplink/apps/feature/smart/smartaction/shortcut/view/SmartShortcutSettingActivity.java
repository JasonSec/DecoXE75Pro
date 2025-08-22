package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import dagger.hilt.android.AndroidEntryPoint;
import p9.f;

@AndroidEntryPoint
public class SmartShortcutSettingActivity extends d<f> {
    private void m2() {
        SmartShortcutSettingFragment h42 = SmartShortcutSettingFragment.h4(SmartShortcutSettingFragment.G5, (ShortcutSceneBean) null);
        h42.show(B0(), SmartShortcutSettingFragment.class.getName());
        h42.getLifecycle().a(new y(this));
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
