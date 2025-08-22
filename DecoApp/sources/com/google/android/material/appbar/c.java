package com.google.android.material.appbar;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class c implements View.OnUnhandledKeyEventListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f22651a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f22652b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f22653c;

    public /* synthetic */ c(AppBarLayout.BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout) {
        this.f22651a = baseBehavior;
        this.f22652b = view;
        this.f22653c = appBarLayout;
    }

    public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
        return this.f22651a.y0(this.f22652b, this.f22653c, view, keyEvent);
    }
}
