package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.view.View;
import com.tplink.design.text.TPTextField;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PingTestSettingModalFragment f54544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54545b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTextField f54546c;

    public /* synthetic */ l(PingTestSettingModalFragment pingTestSettingModalFragment, TPTextField tPTextField, TPTextField tPTextField2) {
        this.f54544a = pingTestSettingModalFragment;
        this.f54545b = tPTextField;
        this.f54546c = tPTextField2;
    }

    public final void onClick(View view) {
        PingTestSettingModalFragment.Y2(this.f54544a, this.f54545b, this.f54546c, view);
    }
}
