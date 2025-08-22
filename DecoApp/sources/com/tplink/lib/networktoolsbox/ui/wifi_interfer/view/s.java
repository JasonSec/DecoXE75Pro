package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class s implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferTestParamSettingShareFragment f54910a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54911b;

    public /* synthetic */ s(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
        this.f54910a = wifiInterferTestParamSettingShareFragment;
        this.f54911b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        WifiInterferTestParamSettingShareFragment.Y0(this.f54910a, this.f54911b, view, z10);
    }
}
