package com.tplink.tpm5.component.more.wan.view;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

public final /* synthetic */ class s2 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetConnectionSettingFragment f70735a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TabLayout.g f70736b;

    public /* synthetic */ s2(InternetConnectionSettingFragment internetConnectionSettingFragment, TabLayout.g gVar) {
        this.f70735a = internetConnectionSettingFragment;
        this.f70736b = gVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f70735a.L1(this.f70736b, view, motionEvent);
    }
}
