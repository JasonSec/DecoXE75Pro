package com.tplink.apps.feature.lan.ip.lanip.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class r0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LanSettingsApEditFragment f32233a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f32234b;

    public /* synthetic */ r0(LanSettingsApEditFragment lanSettingsApEditFragment, TPTextField tPTextField) {
        this.f32233a = lanSettingsApEditFragment;
        this.f32234b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        LanSettingsApEditFragment.e2(this.f32233a, this.f32234b, view, z10);
    }
}
