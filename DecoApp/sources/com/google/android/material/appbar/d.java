package com.google.android.material.appbar;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class d implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f22654a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f22655b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f22656c;

    public /* synthetic */ d(AppBarLayout.BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout) {
        this.f22654a = baseBehavior;
        this.f22655b = view;
        this.f22656c = appBarLayout;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f22654a.z0(this.f22655b, this.f22656c, view, i10, keyEvent);
    }
}
