package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54547a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54548b;

    public /* synthetic */ m(TPTextField tPTextField, TPTextField tPTextField2) {
        this.f54547a = tPTextField;
        this.f54548b = tPTextField2;
    }

    public final void onClick(View view) {
        PingTestSettingModalFragment.Z2(this.f54547a, this.f54548b, view);
    }
}
