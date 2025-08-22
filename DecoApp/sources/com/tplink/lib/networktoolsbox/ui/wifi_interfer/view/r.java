package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class r implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferTestParamSettingShareFragment f54908a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54909b;

    public /* synthetic */ r(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
        this.f54908a = wifiInterferTestParamSettingShareFragment;
        this.f54909b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        WifiInterferTestParamSettingShareFragment.X0(this.f54908a, this.f54909b, view, z10);
    }
}
