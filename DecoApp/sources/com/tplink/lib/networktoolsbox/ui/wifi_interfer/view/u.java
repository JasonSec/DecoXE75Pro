package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class u implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferTestParamSettingShareFragment f54914a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54915b;

    public /* synthetic */ u(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
        this.f54914a = wifiInterferTestParamSettingShareFragment;
        this.f54915b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        WifiInterferTestParamSettingShareFragment.a1(this.f54914a, this.f54915b, view, z10);
    }
}
