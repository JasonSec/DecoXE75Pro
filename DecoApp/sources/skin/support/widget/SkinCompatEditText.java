package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import d.a;

public class SkinCompatEditText extends AppCompatEditText implements h {

    /* renamed from: g  reason: collision with root package name */
    private final k f104283g;

    /* renamed from: h  reason: collision with root package name */
    private final a f104284h;

    public SkinCompatEditText(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.editTextStyle);
    }

    public SkinCompatEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.f104284h = aVar;
        aVar.d(attributeSet, i10);
        k kVar = new k(this);
        this.f104283g = kVar;
        kVar.l(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104284h;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.f104283g;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104284h;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.f104283g;
        if (kVar != null) {
            kVar.e();
        }
    }

    public int getTextColorResId() {
        k kVar = this.f104283g;
        if (kVar != null) {
            return kVar.k();
        }
        return 0;
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104284h;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104284h;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104283g;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104283g;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.f104283g;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.f104283g;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
