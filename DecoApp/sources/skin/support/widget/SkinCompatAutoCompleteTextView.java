package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import skin.support.content.res.k;
import yp.b;

public class SkinCompatAutoCompleteTextView extends AppCompatAutoCompleteTextView implements h {

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f104268h = {16843126};

    /* renamed from: e  reason: collision with root package name */
    private int f104269e;

    /* renamed from: f  reason: collision with root package name */
    private final k f104270f;

    /* renamed from: g  reason: collision with root package name */
    private final a f104271g;

    public SkinCompatAutoCompleteTextView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.autoCompleteTextViewStyle);
    }

    public SkinCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104269e = 0;
        m E = m.E(getContext(), attributeSet, f104268h, i10, 0);
        if (E.A(0)) {
            this.f104269e = E.s(0, 0);
        }
        E.G();
        c();
        a aVar = new a(this);
        this.f104271g = aVar;
        aVar.d(attributeSet, i10);
        k kVar = new k(this);
        this.f104270f = kVar;
        kVar.l(attributeSet, i10);
    }

    private void c() {
        Drawable a10;
        int b10 = d.b(this.f104269e);
        this.f104269e = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.f104269e)) != null) {
            setDropDownBackgroundDrawable(a10);
        }
    }

    public void applySkin() {
        a aVar = this.f104271g;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.f104270f;
        if (kVar != null) {
            kVar.a();
        }
        c();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104271g;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.f104270f;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104271g;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104271g;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104270f;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104270f;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setDropDownBackgroundResource(@DrawableRes int i10) {
        super.setDropDownBackgroundResource(i10);
        this.f104269e = i10;
        c();
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.f104270f;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.f104270f;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
