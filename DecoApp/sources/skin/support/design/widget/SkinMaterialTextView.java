package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.textview.MaterialTextView;
import skin.support.widget.a;
import skin.support.widget.h;
import skin.support.widget.k;

public class SkinMaterialTextView extends MaterialTextView implements h {

    /* renamed from: h  reason: collision with root package name */
    private final k f104068h;

    /* renamed from: i  reason: collision with root package name */
    private final a f104069i;

    public SkinMaterialTextView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public SkinMaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SkinMaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a aVar = new a(this);
        this.f104069i = aVar;
        aVar.e(attributeSet, i10, i11);
        k kVar = new k(this);
        this.f104068h = kVar;
        kVar.l(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.f104069i;
        if (aVar != null) {
            aVar.a();
        }
        k kVar = this.f104068h;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104069i;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.f104068h;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104069i;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104069i;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104068h;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104068h;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.f104068h;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(@NonNull Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.f104068h;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }
}
