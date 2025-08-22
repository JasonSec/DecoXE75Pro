package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import cq.b;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.k;
import skin.support.widget.m;

public class SkinMaterialAutoCompleteTextView extends MaterialAutoCompleteTextView implements h {

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f104015p = {16843126};

    /* renamed from: m  reason: collision with root package name */
    private int f104016m;

    /* renamed from: n  reason: collision with root package name */
    private final k f104017n;

    /* renamed from: o  reason: collision with root package name */
    private final a f104018o;

    public SkinMaterialAutoCompleteTextView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.autoCompleteTextViewStyle);
    }

    public SkinMaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104016m = 0;
        m E = m.E(getContext(), attributeSet, f104015p, i10, 0);
        if (E.A(0)) {
            this.f104016m = E.s(0, 0);
        }
        E.G();
        l();
        a aVar = new a(this);
        this.f104018o = aVar;
        aVar.d(attributeSet, i10);
        k kVar = new k(this);
        this.f104017n = kVar;
        kVar.l(attributeSet, i10);
    }

    private void l() {
        Drawable a10;
        int b10 = d.b(this.f104016m);
        this.f104016m = b10;
        if (b10 != 0 && (a10 = skin.support.content.res.k.a(getContext(), this.f104016m)) != null) {
            setDropDownBackgroundDrawable(a10);
        }
    }

    public void applySkin() {
        a aVar = this.f104018o;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.f104017n;
        if (kVar != null) {
            kVar.a();
        }
        l();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104018o;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.f104017n;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104018o;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104018o;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104017n;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104017n;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setDropDownBackgroundResource(@DrawableRes int i10) {
        super.setDropDownBackgroundResource(i10);
        this.f104016m = i10;
        l();
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.f104017n;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.f104017n;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
