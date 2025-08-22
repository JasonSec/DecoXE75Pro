package skin.support.design.widget;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorRes;
import androidx.annotation.StyleRes;
import com.google.android.material.textfield.TextInputLayout;
import cq.b;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.d;
import skin.support.widget.m;

public class c extends d {

    /* renamed from: c  reason: collision with root package name */
    private final TextInputLayout f104080c;

    /* renamed from: d  reason: collision with root package name */
    private int f104081d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104082e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f104083f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f104084g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f104085h = 0;

    /* renamed from: i  reason: collision with root package name */
    private int f104086i = 0;

    /* renamed from: j  reason: collision with root package name */
    private int f104087j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f104088k = 0;

    /* renamed from: l  reason: collision with root package name */
    private int f104089l = 0;

    /* renamed from: m  reason: collision with root package name */
    private int f104090m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f104091n = 0;

    /* renamed from: o  reason: collision with root package name */
    private int f104092o = 0;

    /* renamed from: p  reason: collision with root package name */
    private int f104093p = 0;

    /* renamed from: q  reason: collision with root package name */
    private int f104094q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f104095r = 0;

    /* renamed from: s  reason: collision with root package name */
    private int f104096s = 0;

    /* renamed from: t  reason: collision with root package name */
    private int f104097t = 0;

    /* renamed from: u  reason: collision with root package name */
    private int f104098u = 0;

    public c(TextInputLayout textInputLayout) {
        this.f104080c = textInputLayout;
    }

    private void c() {
        ColorStateList f10;
        int b10 = d.b(this.f104081d);
        this.f104081d = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104081d)) != null) {
            this.f104080c.setBoxBackgroundColorStateList(f10);
        }
    }

    private void d() {
        int b10 = d.b(this.f104084g);
        this.f104084g = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(this.f104080c.getContext(), this.f104084g);
            if (f10 != null) {
                this.f104080c.setBoxStrokeColorStateList(f10);
                return;
            }
            TextInputLayout textInputLayout = this.f104080c;
            textInputLayout.setBoxStrokeColor(e.e(textInputLayout.getContext(), this.f104084g));
        }
    }

    private void e() {
        ColorStateList f10;
        int b10 = d.b(this.f104085h);
        this.f104085h = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104085h)) != null) {
            this.f104080c.setBoxStrokeErrorColor(f10);
        }
    }

    private void f() {
        ColorStateList f10;
        int b10 = d.b(this.f104094q);
        this.f104094q = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104094q)) != null) {
            this.f104080c.setCounterOverflowTextColor(f10);
        }
    }

    private void g() {
        ColorStateList f10;
        int b10 = d.b(this.f104093p);
        this.f104093p = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104093p)) != null) {
            this.f104080c.setCounterTextColor(f10);
        }
    }

    private void h() {
        ColorStateList f10;
        int b10 = d.b(this.f104082e);
        this.f104082e = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104082e)) != null) {
            this.f104080c.setDefaultHintTextColor(f10);
        }
    }

    private void i() {
        ColorStateList f10;
        Drawable a10;
        int b10 = d.b(this.f104097t);
        this.f104097t = b10;
        if (!(b10 == 0 || (a10 = k.a(this.f104080c.getContext(), this.f104097t)) == null)) {
            this.f104080c.setEndIconDrawable(a10);
        }
        int b11 = d.b(this.f104098u);
        this.f104098u = b11;
        if (b11 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104098u)) != null) {
            this.f104080c.setEndIconTintList((ColorStateList) null);
            this.f104080c.setEndIconTintList(f10);
        }
    }

    private void j() {
        ColorStateList f10;
        Drawable a10;
        int b10 = d.b(this.f104087j);
        this.f104087j = b10;
        if (!(b10 == 0 || (a10 = k.a(this.f104080c.getContext(), this.f104087j)) == null)) {
            this.f104080c.setErrorIconDrawable(a10);
        }
        int b11 = d.b(this.f104088k);
        this.f104088k = b11;
        if (b11 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104088k)) != null) {
            this.f104080c.setErrorIconTintList(f10);
        }
    }

    private void k() {
        ColorStateList f10;
        int b10 = d.b(this.f104086i);
        this.f104086i = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104086i)) != null) {
            this.f104080c.setErrorTextColor(f10);
        }
    }

    private void l() {
        ColorStateList f10;
        int b10 = d.b(this.f104083f);
        this.f104083f = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104083f)) != null) {
            this.f104080c.setHintTextColor(f10);
        }
    }

    private void m() {
        ColorStateList f10;
        int b10 = d.b(this.f104089l);
        this.f104089l = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104089l)) != null) {
            this.f104080c.setHelperTextColor(f10);
        }
    }

    private void n() {
        ColorStateList f10;
        int b10 = d.b(this.f104090m);
        this.f104090m = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104090m)) != null) {
            this.f104080c.setPlaceholderTextColor(f10);
        }
    }

    private void o() {
        ColorStateList f10;
        int b10 = d.b(this.f104091n);
        this.f104091n = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104091n)) != null) {
            this.f104080c.setPrefixTextColor(f10);
        }
    }

    private void p() {
        ColorStateList f10;
        Drawable a10;
        int b10 = d.b(this.f104095r);
        this.f104095r = b10;
        if (!(b10 == 0 || (a10 = k.a(this.f104080c.getContext(), this.f104095r)) == null)) {
            this.f104080c.setStartIconDrawable(a10);
        }
        int b11 = d.b(this.f104096s);
        this.f104096s = b11;
        if (b11 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104096s)) != null) {
            this.f104080c.setStartIconTintList((ColorStateList) null);
            this.f104080c.setStartIconTintList(f10);
        }
    }

    private void q() {
        ColorStateList f10;
        int b10 = d.b(this.f104092o);
        this.f104092o = b10;
        if (b10 != 0 && (f10 = e.f(this.f104080c.getContext(), this.f104092o)) != null) {
            this.f104080c.setSuffixTextColor(f10);
        }
    }

    private int s(@StyleRes int i10) {
        if (i10 != 0) {
            TypedArray obtainStyledAttributes = this.f104080c.getContext().obtainStyledAttributes(i10, b.o.TextAppearance);
            int i11 = b.o.TextAppearance_android_textColor;
            if (obtainStyledAttributes.hasValue(i11)) {
                return obtainStyledAttributes.getResourceId(i11, 0);
            }
            obtainStyledAttributes.recycle();
        }
        return 0;
    }

    public void A(@StyleRes int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104083f = s10;
            l();
        }
    }

    public void B(int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104090m = s10;
            n();
        }
    }

    public void C(int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104091n = s10;
            o();
        }
    }

    public void D(int i10) {
        this.f104095r = i10;
        this.f104096s = 0;
        p();
    }

    public void E(int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104092o = s10;
            q();
        }
    }

    public void a() {
        c();
        h();
        l();
        d();
        e();
        k();
        j();
        m();
        n();
        o();
        q();
        g();
        f();
        p();
        i();
    }

    public void r(AttributeSet attributeSet, int i10) {
        int s10;
        int s11;
        int s12;
        int s13;
        int s14;
        int s15;
        int s16;
        int s17;
        m E = m.E(this.f104080c.getContext(), attributeSet, b.o.TextInputLayout, i10, b.n.Widget_Design_TextInputLayout);
        int i11 = b.o.TextInputLayout_boxBackgroundColor;
        if (E.A(i11)) {
            this.f104081d = E.s(i11, 0);
        }
        int i12 = b.o.TextInputLayout_android_textColorHint;
        if (E.A(i12)) {
            int s18 = E.s(i12, 0);
            this.f104083f = s18;
            this.f104082e = s18;
        }
        int i13 = b.o.TextInputLayout_hintTextAppearance;
        if (E.A(i13) && (s17 = s(E.s(i13, 0))) != 0) {
            this.f104083f = s17;
        }
        int i14 = b.o.TextInputLayout_hintTextColor;
        if (E.A(i14)) {
            this.f104083f = E.s(i14, 0);
        }
        int i15 = b.o.TextInputLayout_boxStrokeColor;
        if (E.A(i15)) {
            this.f104084g = E.s(i15, 0);
        }
        int i16 = b.o.TextInputLayout_boxStrokeErrorColor;
        if (E.A(i16)) {
            this.f104085h = E.s(i16, 0);
        }
        int i17 = b.o.TextInputLayout_errorTextAppearance;
        if (E.A(i17) && (s16 = s(E.s(i17, 0))) != 0) {
            this.f104086i = s16;
        }
        int i18 = b.o.TextInputLayout_errorTextColor;
        if (E.A(i18)) {
            this.f104086i = E.s(i18, 0);
        }
        int i19 = b.o.TextInputLayout_errorIconDrawable;
        if (E.A(i19)) {
            this.f104087j = E.s(i19, 0);
        }
        int i20 = b.o.TextInputLayout_errorIconTint;
        if (E.A(i20)) {
            this.f104088k = E.s(i20, 0);
        }
        int i21 = b.o.TextInputLayout_helperTextTextAppearance;
        if (E.A(i21) && (s15 = s(E.s(i21, 0))) != 0) {
            this.f104089l = s15;
        }
        int i22 = b.o.TextInputLayout_helperTextTextColor;
        if (E.A(i22)) {
            this.f104089l = E.s(i22, 0);
        }
        int i23 = b.o.TextInputLayout_placeholderTextAppearance;
        if (E.A(i23) && (s14 = s(E.s(i23, 0))) != 0) {
            this.f104090m = s14;
        }
        int i24 = b.o.TextInputLayout_placeholderTextColor;
        if (E.A(i24)) {
            this.f104090m = E.s(i24, 0);
        }
        int i25 = b.o.TextInputLayout_prefixTextAppearance;
        if (E.A(i25) && (s13 = s(E.s(i25, 0))) != 0) {
            this.f104091n = s13;
        }
        int i26 = b.o.TextInputLayout_prefixTextColor;
        if (E.A(i26)) {
            this.f104091n = E.s(i26, 0);
        }
        int i27 = b.o.TextInputLayout_suffixTextAppearance;
        if (E.A(i27) && (s12 = s(E.s(i27, 0))) != 0) {
            this.f104091n = s12;
        }
        int i28 = b.o.TextInputLayout_suffixTextColor;
        if (E.A(i28)) {
            this.f104091n = E.s(i28, 0);
        }
        int i29 = b.o.TextInputLayout_counterTextAppearance;
        if (E.A(i29) && (s11 = s(E.s(i29, 0))) != 0) {
            this.f104093p = s11;
        }
        int i30 = b.o.TextInputLayout_counterTextColor;
        if (E.A(i30)) {
            this.f104093p = E.s(i30, 0);
        }
        int i31 = b.o.TextInputLayout_counterOverflowTextAppearance;
        if (E.A(i31) && (s10 = s(E.s(i31, 0))) != 0) {
            this.f104094q = s10;
        }
        int i32 = b.o.TextInputLayout_counterOverflowTextColor;
        if (E.A(i32)) {
            this.f104094q = E.s(i32, 0);
        }
        int i33 = b.o.TextInputLayout_startIconDrawable;
        if (E.A(i33)) {
            this.f104095r = E.s(i33, 0);
        }
        int i34 = b.o.TextInputLayout_startIconTint;
        if (E.A(i34)) {
            this.f104096s = E.s(i34, 0);
        }
        if (E.A(b.o.TextInputLayout_endIconMode)) {
            int i35 = b.o.TextInputLayout_endIconDrawable;
            if (E.A(i35)) {
                this.f104097t = E.s(i35, 0);
            }
        } else if (E.A(b.o.TextInputLayout_passwordToggleEnabled)) {
            int i36 = b.o.TextInputLayout_passwordToggleDrawable;
            if (E.A(i36)) {
                this.f104097t = E.s(i36, 0);
            }
            int i37 = b.o.TextInputLayout_passwordToggleTint;
            if (E.A(i37)) {
                this.f104098u = E.s(i37, 0);
            }
        }
        if (!E.A(b.o.TextInputLayout_passwordToggleEnabled)) {
            int i38 = b.o.TextInputLayout_endIconTint;
            if (E.A(i38)) {
                this.f104098u = E.s(i38, 0);
            }
        }
        E.G();
        a();
    }

    public void t(@ColorRes int i10) {
        this.f104081d = i10;
        c();
    }

    public void u(int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104094q = s10;
            f();
        }
    }

    public void v(int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104093p = s10;
            g();
        }
    }

    public void w(int i10) {
        this.f104097t = i10;
        this.f104098u = 0;
        i();
    }

    public void x(int i10) {
        this.f104087j = i10;
        this.f104088k = 0;
        j();
    }

    public void y(@StyleRes int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104086i = s10;
            k();
        }
    }

    public void z(int i10) {
        int s10 = s(i10);
        if (s10 != 0) {
            this.f104089l = s10;
            m();
        }
    }
}
