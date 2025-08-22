package skin.support.design.widget;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.button.MaterialButton;
import cq.b;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.d;
import skin.support.widget.m;

public class a extends d {

    /* renamed from: c  reason: collision with root package name */
    private final MaterialButton f104071c;

    /* renamed from: d  reason: collision with root package name */
    private int f104072d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104073e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f104074f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f104075g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f104076h = 0;

    public a(MaterialButton materialButton) {
        this.f104071c = materialButton;
    }

    private void c() {
        Drawable a10;
        int b10 = d.b(this.f104072d);
        this.f104072d = b10;
        if (b10 != 0 && (a10 = k.a(this.f104071c.getContext(), this.f104072d)) != null) {
            this.f104071c.setIcon(a10);
        }
    }

    private void d() {
        ColorStateList f10;
        int b10 = d.b(this.f104073e);
        this.f104073e = b10;
        if (b10 != 0 && (f10 = e.f(this.f104071c.getContext(), this.f104073e)) != null) {
            this.f104071c.setIconTint(f10);
        }
    }

    private void e() {
        ColorStateList f10;
        int b10 = d.b(this.f104075g);
        this.f104075g = b10;
        if (b10 != 0 && (f10 = e.f(this.f104071c.getContext(), this.f104075g)) != null) {
            this.f104071c.setRippleColor(f10);
        }
    }

    private void f() {
        ColorStateList f10;
        int b10 = d.b(this.f104074f);
        this.f104074f = b10;
        if (b10 != 0 && (f10 = e.f(this.f104071c.getContext(), this.f104074f)) != null) {
            this.f104071c.setStrokeColor(f10);
        }
    }

    public void a() {
        g();
        c();
        d();
        f();
        e();
    }

    public void g() {
        ColorStateList f10;
        int b10 = d.b(this.f104076h);
        this.f104076h = b10;
        if (b10 != 0 && (f10 = e.f(this.f104071c.getContext(), this.f104076h)) != null) {
            ViewCompat.J1(this.f104071c, f10);
        }
    }

    public void h(AttributeSet attributeSet, int i10) {
        m E = m.E(this.f104071c.getContext(), attributeSet, b.o.MaterialButton, i10, b.n.Widget_MaterialComponents_Button);
        if (!E.A(b.o.MaterialButton_android_background)) {
            int i11 = b.o.MaterialButton_backgroundTint;
            if (E.A(i11)) {
                this.f104076h = E.s(i11, 0);
            }
        }
        int i12 = b.o.MaterialButton_icon;
        if (E.A(i12)) {
            this.f104072d = E.s(i12, 0);
        }
        int i13 = b.o.MaterialButton_iconTint;
        if (E.A(i13)) {
            this.f104073e = E.s(i13, 0);
        }
        int i14 = b.o.MaterialButton_strokeColor;
        if (E.A(i14)) {
            this.f104074f = E.s(i14, 0);
        }
        int i15 = b.o.MaterialButton_rippleColor;
        if (E.A(i15)) {
            this.f104075g = E.s(i15, 0);
        }
        E.G();
        a();
    }

    public void i(int i10) {
        this.f104072d = i10;
        c();
    }

    public void j(int i10) {
        this.f104073e = i10;
        d();
    }

    public void k(int i10) {
        this.f104075g = i10;
        e();
    }

    public void l(int i10) {
        this.f104074f = i10;
        f();
    }
}
