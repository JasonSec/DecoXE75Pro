package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.selectdevice;

import android.view.View;
import com.tplink.tpm5.component.quicksetup.adapter.o0;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshFastSwitchSelectDeviceFragment f78158a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o0 f78159b;

    public /* synthetic */ f(MeshFastSwitchSelectDeviceFragment meshFastSwitchSelectDeviceFragment, o0 o0Var) {
        this.f78158a = meshFastSwitchSelectDeviceFragment;
        this.f78159b = o0Var;
    }

    public final void onClick(View view) {
        this.f78158a.P1(this.f78159b, view);
    }
}
