package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.widget.CompoundButton;

public final /* synthetic */ class o implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferTestParamSettingShareFragment f54905a;

    public /* synthetic */ o(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment) {
        this.f54905a = wifiInterferTestParamSettingShareFragment;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        WifiInterferTestParamSettingShareFragment.d1(this.f54905a, compoundButton, z10);
    }
}
