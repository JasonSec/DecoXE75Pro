package com.tplink.tpm5.component.more.wan.view;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

public final /* synthetic */ class r2 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetConnectionSettingFragment f70729a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TabLayout.g f70730b;

    public /* synthetic */ r2(InternetConnectionSettingFragment internetConnectionSettingFragment, TabLayout.g gVar) {
        this.f70729a = internetConnectionSettingFragment;
        this.f70730b = gVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f70729a.J1(this.f70730b, view, motionEvent);
    }
}
