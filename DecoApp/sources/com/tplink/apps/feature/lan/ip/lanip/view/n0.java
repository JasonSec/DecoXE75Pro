package com.tplink.apps.feature.lan.ip.lanip.view;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class n0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LanSettingSubnetMaskFragment f32223a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f32224b;

    public /* synthetic */ n0(LanSettingSubnetMaskFragment lanSettingSubnetMaskFragment, EditText editText) {
        this.f32223a = lanSettingSubnetMaskFragment;
        this.f32224b = editText;
    }

    public final void onFocusChange(View view, boolean z10) {
        LanSettingSubnetMaskFragment.E1(this.f32223a, this.f32224b, view, z10);
    }
}
