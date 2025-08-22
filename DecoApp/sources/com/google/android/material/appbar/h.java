package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

class h {

    /* renamed from: a  reason: collision with root package name */
    private final View f22675a;

    /* renamed from: b  reason: collision with root package name */
    private int f22676b;

    /* renamed from: c  reason: collision with root package name */
    private int f22677c;

    /* renamed from: d  reason: collision with root package name */
    private int f22678d;

    /* renamed from: e  reason: collision with root package name */
    private int f22679e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f22680f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f22681g = true;

    public h(View view) {
        this.f22675a = view;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        View view = this.f22675a;
        ViewCompat.f1(view, this.f22678d - (view.getTop() - this.f22676b));
        View view2 = this.f22675a;
        ViewCompat.e1(view2, this.f22679e - (view2.getLeft() - this.f22677c));
    }

    public int b() {
        return this.f22677c;
    }

    public int c() {
        return this.f22676b;
    }

    public int d() {
        return this.f22679e;
    }

    public int e() {
        return this.f22678d;
    }

    public boolean f() {
        return this.f22681g;
    }

    public boolean g() {
        return this.f22680f;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        this.f22676b = this.f22675a.getTop();
        this.f22677c = this.f22675a.getLeft();
    }

    public void i(boolean z10) {
        this.f22681g = z10;
    }

    public boolean j(int i10) {
        if (!this.f22681g || this.f22679e == i10) {
            return false;
        }
        this.f22679e = i10;
        a();
        return true;
    }

    public boolean k(int i10) {
        if (!this.f22680f || this.f22678d == i10) {
            return false;
        }
        this.f22678d = i10;
        a();
        return true;
    }

    public void l(boolean z10) {
        this.f22680f = z10;
    }
}
