package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.chip.Chip;
import cq.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.c;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.k;
import skin.support.widget.m;

public class SkinMaterialChip extends Chip implements h {
    private final k J;
    private final a K;
    private final c L;
    private int M;
    private int P;
    private int Q;
    private int S;
    private int W;

    /* renamed from: b1  reason: collision with root package name */
    private int f104029b1;

    /* renamed from: i1  reason: collision with root package name */
    private int f104030i1;

    /* renamed from: v1  reason: collision with root package name */
    private int f104031v1;

    /* renamed from: x1  reason: collision with root package name */
    private int f104032x1;

    public SkinMaterialChip(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.chipStyle);
    }

    public SkinMaterialChip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.M = 0;
        this.P = 0;
        this.Q = 0;
        this.S = 0;
        this.W = 0;
        this.f104029b1 = 0;
        this.f104030i1 = 0;
        this.f104031v1 = 0;
        this.f104032x1 = 0;
        c cVar = new c(this);
        this.L = cVar;
        cVar.d(attributeSet, i10);
        a aVar = new a(this);
        this.K = aVar;
        aVar.d(attributeSet, i10);
        k kVar = new k(this);
        this.J = kVar;
        kVar.l(attributeSet, i10);
        U(attributeSet, i10, b.n.Widget_MaterialComponents_Chip_Action);
    }

    private void L() {
        int b10 = d.b(this.f104031v1);
        this.f104031v1 = b10;
        if (b10 != 0) {
            super.setCheckedIcon(skin.support.content.res.k.a(getContext(), this.f104031v1));
        }
    }

    private void M() {
        int b10 = d.b(this.f104032x1);
        this.f104032x1 = b10;
        if (b10 != 0) {
            super.setCheckedIconTint(e.f(getContext(), this.f104032x1));
        }
    }

    private void N() {
        int b10 = d.b(this.M);
        this.M = b10;
        if (b10 != 0) {
            super.setChipBackgroundColor(e.f(getContext(), this.M));
        }
    }

    private void O() {
        int b10 = d.b(this.S);
        this.S = b10;
        if (b10 != 0) {
            super.setChipIcon(skin.support.content.res.k.a(getContext(), this.S));
        }
    }

    private void P() {
        int b10 = d.b(this.W);
        this.W = b10;
        if (b10 != 0) {
            super.setChipIconTint(e.f(getContext(), this.W));
        }
    }

    private void Q() {
        int b10 = d.b(this.P);
        this.P = b10;
        if (b10 != 0) {
            super.setChipStrokeColor(e.f(getContext(), this.P));
        }
    }

    private void R() {
        int b10 = d.b(this.f104029b1);
        this.f104029b1 = b10;
        if (b10 != 0) {
            super.setCloseIcon(skin.support.content.res.k.a(getContext(), this.f104029b1));
        }
    }

    private void S() {
        int b10 = d.b(this.f104030i1);
        this.f104030i1 = b10;
        if (b10 != 0) {
            super.setCloseIconTint(e.f(getContext(), this.f104030i1));
        }
    }

    private void T() {
        int b10 = d.b(this.Q);
        this.Q = b10;
        if (b10 != 0) {
            super.setRippleColor(e.f(getContext(), this.Q));
        }
    }

    private void U(@Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        m E = m.E(getContext(), attributeSet, b.o.Chip, i10, i11);
        int i12 = b.o.Chip_chipBackgroundColor;
        if (E.A(i12)) {
            this.M = E.s(i12, 0);
        }
        int i13 = b.o.Chip_chipStrokeColor;
        if (E.A(i13)) {
            this.P = E.s(i13, 0);
        }
        int i14 = b.o.Chip_rippleColor;
        if (E.A(i14)) {
            this.Q = E.s(i14, 0);
        }
        int i15 = b.o.Chip_chipIcon;
        if (E.A(i15)) {
            this.S = E.s(i15, 0);
        }
        int i16 = b.o.Chip_chipIconTint;
        if (E.A(i16)) {
            this.W = E.s(i16, 0);
        }
        int i17 = b.o.Chip_closeIcon;
        if (E.A(i17)) {
            this.f104029b1 = E.s(i17, 0);
        }
        int i18 = b.o.Chip_closeIconTint;
        if (E.A(i18)) {
            this.f104030i1 = E.s(i18, 0);
        }
        int i19 = b.o.Chip_checkedIcon;
        if (E.A(i19)) {
            this.f104031v1 = E.s(i19, 0);
        }
        int i20 = b.o.Chip_checkedIconTint;
        if (E.A(i20)) {
            this.f104032x1 = E.s(i20, 0);
        }
        E.G();
        N();
        Q();
        T();
        O();
        P();
        R();
        S();
        L();
        M();
    }

    public void applySkin() {
        c cVar = this.L;
        if (cVar != null) {
            cVar.a();
        }
        a aVar = this.K;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.J;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c cVar = this.L;
        if (cVar != null) {
            cVar.c();
        }
        a aVar = this.K;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.J;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.K;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.K;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setButtonDrawable(@DrawableRes int i10) {
        super.setButtonDrawable(i10);
        c cVar = this.L;
        if (cVar != null) {
            cVar.e(i10);
        }
    }

    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        super.setButtonTintList(colorStateList);
        c cVar = this.L;
        if (cVar != null) {
            cVar.f(colorStateList);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        super.setCheckedIcon(drawable);
        this.f104031v1 = 0;
        L();
    }

    public void setCheckedIconResource(int i10) {
        super.setCheckedIconResource(i10);
        this.f104031v1 = i10;
        L();
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        super.setCheckedIconTint(colorStateList);
        this.f104032x1 = 0;
        M();
    }

    public void setCheckedIconTintResource(int i10) {
        super.setCheckedIconTintResource(i10);
        this.f104032x1 = i10;
        M();
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        super.setChipBackgroundColor(colorStateList);
        this.M = 0;
        N();
    }

    public void setChipBackgroundColorResource(int i10) {
        super.setChipBackgroundColorResource(i10);
        this.M = i10;
        N();
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        super.setChipIcon(drawable);
        this.S = 0;
        O();
    }

    public void setChipIconResource(int i10) {
        super.setChipIconResource(i10);
        this.S = i10;
        O();
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        super.setChipIconTint(colorStateList);
        this.W = 0;
        P();
    }

    public void setChipIconTintResource(int i10) {
        super.setChipIconTintResource(i10);
        this.W = i10;
        P();
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        super.setChipStrokeColor(colorStateList);
        this.P = 0;
        Q();
    }

    public void setChipStrokeColorResource(int i10) {
        super.setChipStrokeColorResource(i10);
        this.P = i10;
        Q();
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        super.setCloseIcon(drawable);
        this.f104029b1 = 0;
        R();
    }

    public void setCloseIconResource(int i10) {
        super.setCloseIconResource(i10);
        this.f104029b1 = i10;
        R();
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        super.setCloseIconTint(colorStateList);
        this.f104030i1 = 0;
        S();
    }

    public void setCloseIconTintResource(int i10) {
        super.setCloseIconTintResource(i10);
        this.f104030i1 = i10;
        S();
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.J;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.J;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        super.setRippleColor(colorStateList);
        this.Q = 0;
        T();
    }

    public void setRippleColorResource(int i10) {
        super.setRippleColorResource(i10);
        this.Q = i10;
        T();
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.J;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.J;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
