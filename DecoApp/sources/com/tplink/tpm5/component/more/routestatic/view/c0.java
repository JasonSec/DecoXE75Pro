package com.tplink.tpm5.component.more.routestatic.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class c0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RouteStaticModifyActivity f64682a;

    public /* synthetic */ c0(RouteStaticModifyActivity routeStaticModifyActivity) {
        this.f64682a = routeStaticModifyActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f64682a.X2(textView, i10, keyEvent);
    }
}
