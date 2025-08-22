package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import skin.support.content.res.e;
import skin.support.content.res.k;
import yp.b;

public class l extends d {

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f104369j = {b.c.elevation};

    /* renamed from: c  reason: collision with root package name */
    private final Toolbar f104370c;

    /* renamed from: d  reason: collision with root package name */
    private int f104371d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104372e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f104373f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f104374g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f104375h = 0;

    /* renamed from: i  reason: collision with root package name */
    private int f104376i = 0;

    public l(Toolbar toolbar) {
        this.f104370c = toolbar;
    }

    private void c() {
        Drawable a10;
        int b10 = d.b(this.f104373f);
        this.f104373f = b10;
        if (b10 != 0 && (a10 = k.a(this.f104370c.getContext(), this.f104373f)) != null) {
            this.f104370c.setCollapseIcon(a10);
        }
    }

    private void d() {
        int b10 = d.b(this.f104376i);
        this.f104376i = b10;
        if (b10 != 0) {
            Resources n10 = e.h().n();
            int v10 = e.h().v(this.f104370c.getContext(), this.f104376i);
            if (v10 <= 0) {
                n10 = this.f104370c.getResources();
                v10 = this.f104376i;
            }
            this.f104370c.setElevation(n10.getDimension(v10));
        }
    }

    private void e() {
        Drawable a10;
        int b10 = d.b(this.f104374g);
        this.f104374g = b10;
        if (b10 != 0 && (a10 = k.a(this.f104370c.getContext(), this.f104374g)) != null) {
            this.f104370c.setLogo(a10);
        }
    }

    private void f() {
        Drawable a10;
        int b10 = d.b(this.f104375h);
        this.f104375h = b10;
        if (b10 != 0 && (a10 = k.a(this.f104370c.getContext(), this.f104375h)) != null) {
            this.f104370c.setNavigationIcon(a10);
        }
    }

    private void g() {
        ColorStateList f10;
        int b10 = d.b(this.f104372e);
        this.f104372e = b10;
        if (b10 != 0 && (f10 = e.f(this.f104370c.getContext(), this.f104372e)) != null) {
            this.f104370c.setSubtitleTextColor(f10);
        }
    }

    private void h() {
        ColorStateList f10;
        int b10 = d.b(this.f104371d);
        this.f104371d = b10;
        if (b10 != 0 && (f10 = e.f(this.f104370c.getContext(), this.f104371d)) != null) {
            this.f104370c.setTitleTextColor(f10);
        }
    }

    public void a() {
        c();
        f();
        e();
        h();
        g();
        d();
    }

    public void i(AttributeSet attributeSet, int i10) {
        Context context = this.f104370c.getContext();
        int[] iArr = b.n.Toolbar;
        m E = m.E(context, attributeSet, iArr, i10, 0);
        Toolbar toolbar = this.f104370c;
        ViewCompat.z1(toolbar, toolbar.getContext(), iArr, attributeSet, E.z(), i10, 0);
        int s10 = E.s(b.n.Toolbar_titleTextAppearance, 0);
        int s11 = E.s(b.n.Toolbar_subtitleTextAppearance, 0);
        int i11 = b.n.Toolbar_collapseIcon;
        if (E.A(i11)) {
            this.f104373f = E.s(i11, 0);
        }
        int i12 = b.n.Toolbar_navigationIcon;
        if (E.A(i12)) {
            this.f104375h = E.s(i12, 0);
        }
        int i13 = b.n.Toolbar_logo;
        if (E.A(i13)) {
            this.f104374g = E.s(i13, 0);
        }
        int i14 = b.n.Toolbar_titleTextColor;
        if (E.A(i14)) {
            this.f104371d = E.s(i14, 0);
        }
        int i15 = b.n.Toolbar_subtitleTextColor;
        if (E.A(i15)) {
            this.f104372e = E.s(i15, 0);
        }
        E.G();
        if (s10 != 0 && this.f104371d == 0) {
            m C = m.C(this.f104370c.getContext(), s10, b.n.TextAppearance);
            this.f104371d = C.s(b.n.TextAppearance_android_textColor, 0);
            C.G();
        }
        if (s11 != 0 && this.f104372e == 0) {
            m C2 = m.C(this.f104370c.getContext(), s11, b.n.TextAppearance);
            this.f104372e = C2.s(b.n.TextAppearance_android_textColor, 0);
            C2.G();
        }
        m D = m.D(this.f104370c.getContext(), attributeSet, f104369j);
        if (D.A(0)) {
            this.f104376i = D.s(0, 0);
        }
        D.G();
        a();
    }

    public void j(int i10) {
        this.f104373f = i10;
        c();
    }

    public void k(int i10) {
        this.f104374g = i10;
        e();
    }

    public void l(@DrawableRes int i10) {
        this.f104375h = i10;
        f();
    }

    public void m(Context context, int i10) {
        if (i10 != 0) {
            m C = m.C(context, i10, b.n.TextAppearance);
            this.f104372e = C.s(b.n.TextAppearance_android_textColor, 0);
            C.G();
            g();
        }
    }

    public void n(Context context, int i10) {
        if (i10 != 0) {
            m C = m.C(context, i10, b.n.TextAppearance);
            this.f104371d = C.s(b.n.TextAppearance_android_textColor, 0);
            C.G();
            h();
        }
    }
}
