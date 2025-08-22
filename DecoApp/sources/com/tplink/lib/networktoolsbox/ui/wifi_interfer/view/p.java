package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.widget.CompoundButton;

public final /* synthetic */ class p implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferTestParamSettingShareFragment f54906a;

    public /* synthetic */ p(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment) {
        this.f54906a = wifiInterferTestParamSettingShareFragment;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        WifiInterferTestParamSettingShareFragment.e1(this.f54906a, compoundButton, z10);
    }
}
