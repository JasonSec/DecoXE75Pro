package com.google.android.material.search;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.o1;

public final /* synthetic */ class m implements o1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f24581a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f24582b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f24583c;

    public /* synthetic */ m(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        this.f24581a = marginLayoutParams;
        this.f24582b = i10;
        this.f24583c = i11;
    }

    public final WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
        return SearchView.D(this.f24581a, this.f24582b, this.f24583c, view, windowInsetsCompat);
    }
}
