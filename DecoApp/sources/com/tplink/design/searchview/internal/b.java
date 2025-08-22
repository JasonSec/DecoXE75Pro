package com.tplink.design.searchview.internal;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class b implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPMaterialSearchView f46704a;

    public /* synthetic */ b(TPMaterialSearchView tPMaterialSearchView) {
        this.f46704a = tPMaterialSearchView;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f46704a.p(textView, i10, keyEvent);
    }
}
