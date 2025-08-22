package com.google.android.material.search;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class j implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f24579a;

    public /* synthetic */ j(SearchView searchView) {
        this.f24579a = searchView;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f24579a.C(view, motionEvent);
    }
}
