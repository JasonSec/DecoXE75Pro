package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.button.MaterialButton;
import cq.b;
import skin.support.widget.a;
import skin.support.widget.h;
import skin.support.widget.k;

public class SkinMaterialButton extends MaterialButton implements h {
    private final k B;
    private final a C;
    private final a D;

    public SkinMaterialButton(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.materialButtonStyle);
    }

    public SkinMaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a(this);
        this.C = aVar;
        aVar.d(attributeSet, i10);
        k kVar = new k(this);
        this.B = kVar;
        kVar.l(attributeSet, i10);
        a aVar2 = new a(this);
        this.D = aVar2;
        aVar2.h(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.C;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.B;
        if (kVar != null) {
            kVar.a();
        }
        a aVar2 = this.D;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.C;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.B;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.C;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.C;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.B;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.B;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setIconResource(int i10) {
        super.setIconResource(i10);
        a aVar = this.D;
        if (aVar != null) {
            aVar.i(i10);
        }
    }

    public void setIconTintResource(int i10) {
        super.setIconTintResource(i10);
        a aVar = this.D;
        if (aVar != null) {
            aVar.j(i10);
        }
    }

    public void setRippleColorResource(int i10) {
        super.setRippleColorResource(i10);
        a aVar = this.D;
        if (aVar != null) {
            aVar.k(i10);
        }
    }

    public void setStrokeColorResource(int i10) {
        super.setStrokeColorResource(i10);
        a aVar = this.D;
        if (aVar != null) {
            aVar.l(i10);
        }
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.B;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.B;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
