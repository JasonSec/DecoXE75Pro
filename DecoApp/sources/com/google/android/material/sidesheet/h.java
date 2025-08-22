package com.google.android.material.sidesheet;

import android.view.View;
import androidx.core.view.accessibility.m0;

public final /* synthetic */ class h implements m0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f24870a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f24871b;

    public /* synthetic */ h(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f24870a = sideSheetBehavior;
        this.f24871b = i10;
    }

    public final boolean perform(View view, m0.a aVar) {
        return this.f24870a.v0(this.f24871b, view, aVar);
    }
}
