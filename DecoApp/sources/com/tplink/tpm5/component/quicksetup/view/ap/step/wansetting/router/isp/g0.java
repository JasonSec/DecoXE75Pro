package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class g0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWanIspVlanSettingFragment f77608a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f77609b;

    public /* synthetic */ g0(MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment, TPTextField tPTextField) {
        this.f77608a = meshWanIspVlanSettingFragment;
        this.f77609b = tPTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f77608a.o4(this.f77609b, view, z10);
    }
}
