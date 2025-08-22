package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class f0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWanIspVlanSettingFragment f77605a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77606b;

    public /* synthetic */ f0(MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment, TPTextField tPTextField) {
        this.f77605a = meshWanIspVlanSettingFragment;
        this.f77606b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77605a.n4(this.f77606b, view, z10);
    }
}
