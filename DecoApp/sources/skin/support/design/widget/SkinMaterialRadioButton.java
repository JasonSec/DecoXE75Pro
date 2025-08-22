package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.radiobutton.MaterialRadioButton;
import cq.b;
import skin.support.widget.a;
import skin.support.widget.c;
import skin.support.widget.h;
import skin.support.widget.k;

public class SkinMaterialRadioButton extends MaterialRadioButton implements h {

    /* renamed from: i  reason: collision with root package name */
    private final k f104036i;

    /* renamed from: j  reason: collision with root package name */
    private final a f104037j;

    /* renamed from: k  reason: collision with root package name */
    private final c f104038k;

    public SkinMaterialRadioButton(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.radioButtonStyle);
    }

    public SkinMaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c cVar = new c(this);
        this.f104038k = cVar;
        cVar.d(attributeSet, i10);
        a aVar = new a(this);
        this.f104037j = aVar;
        aVar.d(attributeSet, i10);
        k kVar = new k(this);
        this.f104036i = kVar;
        kVar.l(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104037j;
        if (aVar != null) {
            aVar.a();
        }
        c cVar = this.f104038k;
        if (cVar != null) {
            cVar.a();
        }
        k kVar = this.f104036i;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c cVar = this.f104038k;
        if (cVar != null) {
            cVar.c();
        }
        a aVar = this.f104037j;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.f104036i;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104037j;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104037j;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setButtonDrawable(@DrawableRes int i10) {
        super.setButtonDrawable(i10);
        c cVar = this.f104038k;
        if (cVar != null) {
            cVar.e(i10);
        }
    }

    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        super.setButtonTintList(colorStateList);
        c cVar = this.f104038k;
        if (cVar != null) {
            cVar.f(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104036i;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104036i;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.f104036i;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.f104036i;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
