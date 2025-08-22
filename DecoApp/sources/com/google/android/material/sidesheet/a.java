package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.customview.widget.d;

final class a extends c {

    /* renamed from: a  reason: collision with root package name */
    final SideSheetBehavior<? extends View> f24855a;

    a(@NonNull SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f24855a = sideSheetBehavior;
    }

    private boolean k(@NonNull View view) {
        return view.getLeft() > (e() - d()) / 2;
    }

    private boolean l(float f10, float f11) {
        return f.a(f10, f11) && f11 > ((float) this.f24855a.o0());
    }

    /* access modifiers changed from: package-private */
    public int a(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    /* access modifiers changed from: package-private */
    public float b(int i10) {
        float e10 = (float) e();
        return (e10 - ((float) i10)) / (e10 - ((float) d()));
    }

    /* access modifiers changed from: package-private */
    public int c(@NonNull View view, float f10, float f11) {
        if (f10 < 0.0f) {
            return 3;
        }
        if (i(view, f10)) {
            if (!l(f10, f11) && !k(view)) {
                return 3;
            }
        } else if (f10 == 0.0f || !f.a(f10, f11)) {
            int left = view.getLeft();
            if (Math.abs(left - d()) < Math.abs(left - e())) {
                return 3;
            }
        }
        return 5;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return Math.max(0, (e() - this.f24855a.e0()) - this.f24855a.k0());
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f24855a.n0();
    }

    /* access modifiers changed from: package-private */
    public <V extends View> int f(@NonNull V v10) {
        return v10.getLeft() - this.f24855a.k0();
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public boolean h(View view, int i10, boolean z10) {
        int m02 = this.f24855a.m0(i10);
        d p02 = this.f24855a.p0();
        return p02 != null && (!z10 ? p02.X(view, m02, view.getTop()) : p02.V(m02, view.getTop()));
    }

    /* access modifiers changed from: package-private */
    public boolean i(@NonNull View view, float f10) {
        return Math.abs(((float) view.getRight()) + (f10 * this.f24855a.i0())) > this.f24855a.j0();
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int n02 = this.f24855a.n0();
        if (i10 <= n02) {
            marginLayoutParams.rightMargin = n02 - i10;
        }
    }
}
