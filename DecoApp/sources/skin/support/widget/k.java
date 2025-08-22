package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import d.a;
import skin.support.content.res.e;
import yp.b;

public class k extends d {

    /* renamed from: c  reason: collision with root package name */
    final TextView f104355c;

    /* renamed from: d  reason: collision with root package name */
    private int f104356d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104357e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f104358f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f104359g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f104360h = 0;

    /* renamed from: i  reason: collision with root package name */
    private int f104361i = 0;

    /* renamed from: j  reason: collision with root package name */
    private int f104362j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f104363k = 0;

    /* renamed from: l  reason: collision with root package name */
    private int f104364l = 0;

    /* renamed from: m  reason: collision with root package name */
    private int f104365m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f104366n = 0;

    /* renamed from: o  reason: collision with root package name */
    private int f104367o = 0;

    /* renamed from: p  reason: collision with root package name */
    private boolean f104368p = false;

    public k(TextView textView) {
        this.f104355c = textView;
    }

    private void c() {
        int b10 = d.b(this.f104361i);
        this.f104361i = b10;
        Drawable drawable = null;
        Drawable a10 = b10 != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104361i) : null;
        int b11 = d.b(this.f104363k);
        this.f104363k = b11;
        Drawable a11 = b11 != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104363k) : null;
        int b12 = d.b(this.f104362j);
        this.f104362j = b12;
        Drawable a12 = b12 != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104362j) : null;
        int b13 = d.b(this.f104360h);
        this.f104360h = b13;
        Drawable a13 = b13 != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104360h) : null;
        Drawable a14 = this.f104364l != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104364l) : null;
        if (this.f104365m != 0) {
            drawable = skin.support.content.res.k.a(this.f104355c.getContext(), this.f104365m);
        }
        Drawable drawable2 = drawable;
        if (this.f104361i != 0 || this.f104363k != 0 || this.f104362j != 0 || this.f104360h != 0 || this.f104364l != 0 || this.f104365m != 0) {
            r(a10, a11, a12, a13, a14, drawable2);
        }
    }

    private void d() {
        int b10 = d.b(this.f104361i);
        this.f104361i = b10;
        Drawable drawable = null;
        Drawable a10 = b10 != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104361i) : null;
        int b11 = d.b(this.f104363k);
        this.f104363k = b11;
        Drawable a11 = b11 != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104363k) : null;
        int b12 = d.b(this.f104362j);
        this.f104362j = b12;
        Drawable a12 = b12 != 0 ? skin.support.content.res.k.a(this.f104355c.getContext(), this.f104362j) : null;
        int b13 = d.b(this.f104360h);
        this.f104360h = b13;
        if (b13 != 0) {
            drawable = skin.support.content.res.k.a(this.f104355c.getContext(), this.f104360h);
        }
        Drawable drawable2 = drawable;
        if (this.f104361i != 0 || this.f104363k != 0 || this.f104362j != 0 || this.f104360h != 0) {
            r(a10, a11, a12, drawable2, (Drawable) null, (Drawable) null);
        }
    }

    private void f() {
        this.f104368p = false;
        int b10 = d.b(this.f104367o);
        this.f104367o = b10;
        if (b10 != 0) {
            TextView textView = this.f104355c;
            textView.setText(e.u(textView.getContext(), this.f104367o));
        }
        this.f104368p = true;
    }

    private void g() {
        int b10 = d.b(this.f104357e);
        this.f104357e = b10;
        if (b10 != 0) {
            try {
                this.f104355c.setHintTextColor(e.f(this.f104355c.getContext(), this.f104357e));
            } catch (Exception unused) {
            }
        }
    }

    private void h() {
        int b10 = d.b(this.f104358f);
        this.f104358f = b10;
        if (b10 != 0) {
            try {
                this.f104355c.setLinkTextColor(e.f(this.f104355c.getContext(), this.f104358f));
            } catch (Exception unused) {
            }
        }
    }

    private void i() {
        int b10 = d.b(this.f104356d);
        this.f104356d = b10;
        if (b10 != 0) {
            try {
                this.f104355c.setTextColor(e.f(this.f104355c.getContext(), this.f104356d));
            } catch (Exception unused) {
            }
        }
    }

    private void j() {
        int b10 = d.b(this.f104359g);
        this.f104359g = b10;
        if (b10 != 0) {
            try {
                Drawable a10 = skin.support.content.res.k.a(this.f104355c.getContext(), this.f104359g);
                if (Build.VERSION.SDK_INT >= 29) {
                    this.f104355c.setTextCursorDrawable(a10);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void m(m mVar) {
        int i10 = b.n.TextAppearance_android_textColor;
        if (mVar.A(i10)) {
            this.f104356d = mVar.s(i10, 0);
        }
        int i11 = b.n.TextAppearance_android_textColorHint;
        if (mVar.A(i11)) {
            this.f104357e = mVar.s(i11, 0);
        }
        int i12 = b.n.TextAppearance_android_textColorLink;
        if (mVar.A(i12)) {
            this.f104358f = mVar.s(i12, 0);
        }
    }

    private void r(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f104355c.getCompoundDrawablesRelative();
            TextView textView = this.f104355c;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        } else if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f104355c.getCompoundDrawablesRelative();
            Drawable drawable7 = compoundDrawablesRelative2[0];
            if (drawable7 == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = this.f104355c.getCompoundDrawables();
                TextView textView2 = this.f104355c;
                if (drawable == null) {
                    drawable = compoundDrawables[0];
                }
                if (drawable2 == null) {
                    drawable2 = compoundDrawables[1];
                }
                if (drawable3 == null) {
                    drawable3 = compoundDrawables[2];
                }
                if (drawable4 == null) {
                    drawable4 = compoundDrawables[3];
                }
                textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                return;
            }
            TextView textView3 = this.f104355c;
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            Drawable drawable8 = compoundDrawablesRelative2[2];
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
        }
    }

    public void a() {
        c();
        e();
        i();
        g();
        j();
        f();
    }

    public void e() {
        ColorStateList f10;
        int b10 = d.b(this.f104366n);
        this.f104366n = b10;
        if (b10 != 0 && (f10 = e.f(this.f104355c.getContext(), this.f104366n)) != null) {
            TextViewCompat.u(this.f104355c, f10);
        }
    }

    public int k() {
        return this.f104356d;
    }

    public void l(AttributeSet attributeSet, int i10) {
        Context context = this.f104355c.getContext();
        int[] iArr = b.n.SkinCompatTextHelper;
        m E = m.E(context, attributeSet, iArr, i10, 0);
        TextView textView = this.f104355c;
        ViewCompat.z1(textView, textView.getContext(), iArr, attributeSet, E.z(), i10, 0);
        int s10 = E.s(b.n.SkinCompatTextHelper_android_textAppearance, 0);
        int i11 = b.n.SkinCompatTextHelper_android_drawableLeft;
        if (E.A(i11)) {
            this.f104361i = E.s(i11, 0);
        }
        int i12 = b.n.SkinCompatTextHelper_android_drawableTop;
        if (E.A(i12)) {
            this.f104363k = E.s(i12, 0);
        }
        int i13 = b.n.SkinCompatTextHelper_android_drawableRight;
        if (E.A(i13)) {
            this.f104362j = E.s(i13, 0);
        }
        int i14 = b.n.SkinCompatTextHelper_android_drawableBottom;
        if (E.A(i14)) {
            this.f104360h = E.s(i14, 0);
        }
        int i15 = b.n.SkinCompatTextHelper_android_drawableStart;
        if (E.A(i15)) {
            this.f104364l = E.s(i15, 0);
        }
        int i16 = b.n.SkinCompatTextHelper_android_drawableEnd;
        if (E.A(i16)) {
            this.f104365m = E.s(i16, 0);
        }
        int i17 = b.n.SkinCompatTextHelper_android_textCursorDrawable;
        if (E.A(i17)) {
            this.f104359g = E.s(i17, 0);
        }
        int i18 = b.n.SkinCompatTextHelper_android_text;
        if (E.A(i18)) {
            this.f104367o = E.s(i18, 0);
        }
        E.G();
        if (s10 != 0) {
            m C = m.C(context, s10, b.n.TextAppearance);
            m(C);
            C.G();
        }
        m E2 = m.E(context, attributeSet, b.n.TextAppearance, i10, 0);
        m(E2);
        E2.G();
        m D = m.D(context, attributeSet, b.n.AppCompatTextView);
        int i19 = a.m.AppCompatTextView_drawableLeftCompat;
        if (D.A(i19)) {
            this.f104361i = D.s(i19, 0);
        }
        int i20 = a.m.AppCompatTextView_drawableTopCompat;
        if (D.A(i20)) {
            this.f104363k = D.s(i20, 0);
        }
        int i21 = a.m.AppCompatTextView_drawableRightCompat;
        if (D.A(i21)) {
            this.f104362j = D.s(i21, 0);
        }
        int i22 = a.m.AppCompatTextView_drawableBottomCompat;
        if (D.A(i22)) {
            this.f104360h = D.s(i22, 0);
        }
        int i23 = a.m.AppCompatTextView_drawableStartCompat;
        if (D.A(i23)) {
            this.f104364l = D.s(i23, 0);
        }
        int i24 = a.m.AppCompatTextView_drawableEndCompat;
        if (D.A(i24)) {
            this.f104365m = D.s(i24, 0);
        }
        int i25 = a.m.AppCompatTextView_drawableTint;
        if (D.A(i25)) {
            this.f104366n = D.s(i25, 0);
        }
        D.G();
        a();
    }

    public void n(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        this.f104364l = i10;
        this.f104363k = i11;
        this.f104365m = i12;
        this.f104360h = i13;
        c();
        e();
    }

    public void o(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        this.f104361i = i10;
        this.f104363k = i11;
        this.f104362j = i12;
        this.f104360h = i13;
        d();
        e();
    }

    public void p() {
        if (this.f104368p) {
            this.f104367o = 0;
        }
    }

    public void q(Context context, int i10) {
        m C = m.C(context, i10, b.n.TextAppearance);
        m(C);
        C.G();
        i();
        h();
        g();
    }

    public void s(int i10) {
        this.f104356d = i10;
        i();
    }
}
