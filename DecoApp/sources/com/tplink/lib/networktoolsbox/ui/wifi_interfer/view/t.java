package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class t implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferTestParamSettingShareFragment f54912a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54913b;

    public /* synthetic */ t(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
        this.f54912a = wifiInterferTestParamSettingShareFragment;
        this.f54913b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        WifiInterferTestParamSettingShareFragment.Z0(this.f54912a, this.f54913b, view, z10);
    }
}
