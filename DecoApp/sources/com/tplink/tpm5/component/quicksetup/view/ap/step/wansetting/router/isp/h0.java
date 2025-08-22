package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class h0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWanIspVlanSettingFragment f77611a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77612b;

    public /* synthetic */ h0(MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment, TPTextField tPTextField) {
        this.f77611a = meshWanIspVlanSettingFragment;
        this.f77612b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77611a.p4(this.f77612b, view, z10);
    }
}
