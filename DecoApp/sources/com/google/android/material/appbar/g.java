package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

class g<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: f  reason: collision with root package name */
    private h f22672f;

    /* renamed from: g  reason: collision with root package name */
    private int f22673g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f22674h = 0;

    public g() {
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public int J() {
        h hVar = this.f22672f;
        if (hVar != null) {
            return hVar.d();
        }
        return 0;
    }

    public int K() {
        h hVar = this.f22672f;
        if (hVar != null) {
            return hVar.e();
        }
        return 0;
    }

    public boolean L() {
        h hVar = this.f22672f;
        return hVar != null && hVar.f();
    }

    public boolean M() {
        h hVar = this.f22672f;
        return hVar != null && hVar.g();
    }

    /* access modifiers changed from: protected */
    public void N(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        coordinatorLayout.K(v10, i10);
    }

    public void O(boolean z10) {
        h hVar = this.f22672f;
        if (hVar != null) {
            hVar.i(z10);
        }
    }

    public boolean P(int i10) {
        h hVar = this.f22672f;
        if (hVar != null) {
            return hVar.j(i10);
        }
        this.f22674h = i10;
        return false;
    }

    public boolean Q(int i10) {
        h hVar = this.f22672f;
        if (hVar != null) {
            return hVar.k(i10);
        }
        this.f22673g = i10;
        return false;
    }

    public void R(boolean z10) {
        h hVar = this.f22672f;
        if (hVar != null) {
            hVar.l(z10);
        }
    }

    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        N(coordinatorLayout, v10, i10);
        if (this.f22672f == null) {
            this.f22672f = new h(v10);
        }
        this.f22672f.h();
        this.f22672f.a();
        int i11 = this.f22673g;
        if (i11 != 0) {
            this.f22672f.k(i11);
            this.f22673g = 0;
        }
        int i12 = this.f22674h;
        if (i12 == 0) {
            return true;
        }
        this.f22672f.j(i12);
        this.f22674h = 0;
        return true;
    }
}
