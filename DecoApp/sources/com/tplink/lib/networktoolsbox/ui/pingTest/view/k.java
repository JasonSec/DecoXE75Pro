package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class k implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PingTestSettingModalFragment f54542a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54543b;

    public /* synthetic */ k(PingTestSettingModalFragment pingTestSettingModalFragment, TPTextField tPTextField) {
        this.f54542a = pingTestSettingModalFragment;
        this.f54543b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        PingTestSettingModalFragment.W2(this.f54542a, this.f54543b, view, z10);
    }
}
