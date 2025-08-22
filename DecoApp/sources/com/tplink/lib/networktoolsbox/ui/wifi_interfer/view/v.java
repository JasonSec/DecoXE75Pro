package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class v implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferTestParamSettingShareFragment f54916a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54917b;

    public /* synthetic */ v(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
        this.f54916a = wifiInterferTestParamSettingShareFragment;
        this.f54917b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        WifiInterferTestParamSettingShareFragment.b1(this.f54916a, this.f54917b, view, z10);
    }
}
