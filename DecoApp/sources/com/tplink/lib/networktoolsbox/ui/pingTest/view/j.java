package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class j implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PingTestSettingModalFragment f54540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54541b;

    public /* synthetic */ j(PingTestSettingModalFragment pingTestSettingModalFragment, TPTextField tPTextField) {
        this.f54540a = pingTestSettingModalFragment;
        this.f54541b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        PingTestSettingModalFragment.V2(this.f54540a, this.f54541b, view, z10);
    }
}
