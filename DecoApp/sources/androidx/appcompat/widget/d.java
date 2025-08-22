package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import d.a;

class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f1416a;

    /* renamed from: b  reason: collision with root package name */
    private final g f1417b;

    /* renamed from: c  reason: collision with root package name */
    private int f1418c = -1;

    /* renamed from: d  reason: collision with root package name */
    private c1 f1419d;

    /* renamed from: e  reason: collision with root package name */
    private c1 f1420e;

    /* renamed from: f  reason: collision with root package name */
    private c1 f1421f;

    d(@NonNull View view) {
        this.f1416a = view;
        this.f1417b = g.b();
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f1421f == null) {
            this.f1421f = new c1();
        }
        c1 c1Var = this.f1421f;
        c1Var.a();
        ColorStateList N = ViewCompat.N(this.f1416a);
        if (N != null) {
            c1Var.f1415d = true;
            c1Var.f1412a = N;
        }
        PorterDuff.Mode O = ViewCompat.O(this.f1416a);
        if (O != null) {
            c1Var.f1414c = true;
            c1Var.f1413b = O;
        }
        if (!c1Var.f1415d && !c1Var.f1414c) {
            return false;
        }
        g.j(drawable, c1Var, this.f1416a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f1419d != null;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        Drawable background = this.f1416a.getBackground();
        if (background == null) {
            return;
        }
        if (!k() || !a(background)) {
            c1 c1Var = this.f1420e;
            if (c1Var != null) {
                g.j(background, c1Var, this.f1416a.getDrawableState());
                return;
            }
            c1 c1Var2 = this.f1419d;
            if (c1Var2 != null) {
                g.j(background, c1Var2, this.f1416a.getDrawableState());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public ColorStateList c() {
        c1 c1Var = this.f1420e;
        if (c1Var != null) {
            return c1Var.f1412a;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        c1 c1Var = this.f1420e;
        if (c1Var != null) {
            return c1Var.f1413b;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void e(@Nullable AttributeSet attributeSet, int i10) {
        Context context = this.f1416a.getContext();
        int[] iArr = a.m.ViewBackgroundHelper;
        e1 G = e1.G(context, attributeSet, iArr, i10, 0);
        View view = this.f1416a;
        ViewCompat.z1(view, view.getContext(), iArr, attributeSet, G.B(), i10, 0);
        try {
            int i11 = a.m.ViewBackgroundHelper_android_background;
            if (G.C(i11)) {
                this.f1418c = G.u(i11, -1);
                ColorStateList f10 = this.f1417b.f(this.f1416a.getContext(), this.f1418c);
                if (f10 != null) {
                    h(f10);
                }
            }
            int i12 = a.m.ViewBackgroundHelper_backgroundTint;
            if (G.C(i12)) {
                ViewCompat.J1(this.f1416a, G.d(i12));
            }
            int i13 = a.m.ViewBackgroundHelper_backgroundTintMode;
            if (G.C(i13)) {
                ViewCompat.K1(this.f1416a, g0.e(G.o(i13, -1), (PorterDuff.Mode) null));
            }
        } finally {
            G.I();
        }
    }

    /* access modifiers changed from: package-private */
    public void f(Drawable drawable) {
        this.f1418c = -1;
        h((ColorStateList) null);
        b();
    }

    /* access modifiers changed from: package-private */
    public void g(int i10) {
        this.f1418c = i10;
        g gVar = this.f1417b;
        h(gVar != null ? gVar.f(this.f1416a.getContext(), i10) : null);
        b();
    }

    /* access modifiers changed from: package-private */
    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1419d == null) {
                this.f1419d = new c1();
            }
            c1 c1Var = this.f1419d;
            c1Var.f1412a = colorStateList;
            c1Var.f1415d = true;
        } else {
            this.f1419d = null;
        }
        b();
    }

    /* access modifiers changed from: package-private */
    public void i(ColorStateList colorStateList) {
        if (this.f1420e == null) {
            this.f1420e = new c1();
        }
        c1 c1Var = this.f1420e;
        c1Var.f1412a = colorStateList;
        c1Var.f1415d = true;
        b();
    }

    /* access modifiers changed from: package-private */
    public void j(PorterDuff.Mode mode) {
        if (this.f1420e == null) {
            this.f1420e = new c1();
        }
        c1 c1Var = this.f1420e;
        c1Var.f1413b = mode;
        c1Var.f1414c = true;
        b();
    }
}
