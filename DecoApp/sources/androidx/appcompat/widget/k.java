package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.widget.l;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class k {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f1513a;

    /* renamed from: b  reason: collision with root package name */
    private c1 f1514b;

    /* renamed from: c  reason: collision with root package name */
    private c1 f1515c;

    /* renamed from: d  reason: collision with root package name */
    private c1 f1516d;

    /* renamed from: e  reason: collision with root package name */
    private int f1517e = 0;

    public k(@NonNull ImageView imageView) {
        this.f1513a = imageView;
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f1516d == null) {
            this.f1516d = new c1();
        }
        c1 c1Var = this.f1516d;
        c1Var.a();
        ColorStateList a10 = l.a(this.f1513a);
        if (a10 != null) {
            c1Var.f1415d = true;
            c1Var.f1412a = a10;
        }
        PorterDuff.Mode b10 = l.b(this.f1513a);
        if (b10 != null) {
            c1Var.f1414c = true;
            c1Var.f1413b = b10;
        }
        if (!c1Var.f1415d && !c1Var.f1414c) {
            return false;
        }
        g.j(drawable, c1Var, this.f1513a.getDrawableState());
        return true;
    }

    private boolean m() {
        return this.f1514b != null;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (this.f1513a.getDrawable() != null) {
            this.f1513a.getDrawable().setLevel(this.f1517e);
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        Drawable drawable = this.f1513a.getDrawable();
        if (drawable != null) {
            g0.b(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!m() || !a(drawable)) {
            c1 c1Var = this.f1515c;
            if (c1Var != null) {
                g.j(drawable, c1Var, this.f1513a.getDrawableState());
                return;
            }
            c1 c1Var2 = this.f1514b;
            if (c1Var2 != null) {
                g.j(drawable, c1Var2, this.f1513a.getDrawableState());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public ColorStateList d() {
        c1 c1Var = this.f1515c;
        if (c1Var != null) {
            return c1Var.f1412a;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public PorterDuff.Mode e() {
        c1 c1Var = this.f1515c;
        if (c1Var != null) {
            return c1Var.f1413b;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return !(this.f1513a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int u10;
        Context context = this.f1513a.getContext();
        int[] iArr = a.m.AppCompatImageView;
        e1 G = e1.G(context, attributeSet, iArr, i10, 0);
        ImageView imageView = this.f1513a;
        ViewCompat.z1(imageView, imageView.getContext(), iArr, attributeSet, G.B(), i10, 0);
        try {
            Drawable drawable = this.f1513a.getDrawable();
            if (!(drawable != null || (u10 = G.u(a.m.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = e.a.b(this.f1513a.getContext(), u10)) == null)) {
                this.f1513a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                g0.b(drawable);
            }
            int i11 = a.m.AppCompatImageView_tint;
            if (G.C(i11)) {
                l.c(this.f1513a, G.d(i11));
            }
            int i12 = a.m.AppCompatImageView_tintMode;
            if (G.C(i12)) {
                l.d(this.f1513a, g0.e(G.o(i12, -1), (PorterDuff.Mode) null));
            }
        } finally {
            G.I();
        }
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull Drawable drawable) {
        this.f1517e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable b10 = e.a.b(this.f1513a.getContext(), i10);
            if (b10 != null) {
                g0.b(b10);
            }
            this.f1513a.setImageDrawable(b10);
        } else {
            this.f1513a.setImageDrawable((Drawable) null);
        }
        c();
    }

    /* access modifiers changed from: package-private */
    public void j(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1514b == null) {
                this.f1514b = new c1();
            }
            c1 c1Var = this.f1514b;
            c1Var.f1412a = colorStateList;
            c1Var.f1415d = true;
        } else {
            this.f1514b = null;
        }
        c();
    }

    /* access modifiers changed from: package-private */
    public void k(ColorStateList colorStateList) {
        if (this.f1515c == null) {
            this.f1515c = new c1();
        }
        c1 c1Var = this.f1515c;
        c1Var.f1412a = colorStateList;
        c1Var.f1415d = true;
        c();
    }

    /* access modifiers changed from: package-private */
    public void l(PorterDuff.Mode mode) {
        if (this.f1515c == null) {
            this.f1515c = new c1();
        }
        c1 c1Var = this.f1515c;
        c1Var.f1413b = mode;
        c1Var.f1414c = true;
        c();
    }
}
