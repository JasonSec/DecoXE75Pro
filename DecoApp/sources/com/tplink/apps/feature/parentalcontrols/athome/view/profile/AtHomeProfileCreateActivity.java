package com.tplink.apps.feature.parentalcontrols.athome.view.profile;

import android.os.Bundle;
import androidx.annotation.Nullable;
import dagger.hilt.android.AndroidEntryPoint;
import g8.a;

@AndroidEntryPoint
public class AtHomeProfileCreateActivity extends c2<a> {
    private static final String S = "client_mac";

    private void l2() {
        AtHomeProfileSettingFragment B4 = AtHomeProfileSettingFragment.B4((String) null, (getIntent() == null || !getIntent().hasExtra("client_mac")) ? null : getIntent().getStringExtra("client_mac"));
        B4.show(B0(), AtHomeProfileSettingFragment.class.getName());
        B4.G4(new b(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: k2 */
    public a t1(@Nullable Bundle bundle) {
        return a.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        l2();
    }
}
