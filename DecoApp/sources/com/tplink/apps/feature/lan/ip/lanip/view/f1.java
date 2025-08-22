package com.tplink.apps.feature.lan.ip.lanip.view;

import android.view.View;
import s7.k;

public final /* synthetic */ class f1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f32202a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LanSettingsFragment f32203b;

    public /* synthetic */ f1(k kVar, LanSettingsFragment lanSettingsFragment) {
        this.f32202a = kVar;
        this.f32203b = lanSettingsFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        LanSettingsFragment.W1(this.f32202a, this.f32203b, view, z10);
    }
}
