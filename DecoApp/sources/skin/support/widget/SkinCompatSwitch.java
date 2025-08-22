package skin.support.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import yp.b;

public class SkinCompatSwitch extends SwitchCompat implements h {
    private final i O2;
    private final a V2;

    /* renamed from: w3  reason: collision with root package name */
    private final c f104313w3;

    /* renamed from: y2  reason: collision with root package name */
    private final k f104314y2;

    public SkinCompatSwitch(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCompatSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.switchStyle);
    }

    public SkinCompatSwitch(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c cVar = new c(this);
        this.f104313w3 = cVar;
        cVar.d(attributeSet, i10);
        a aVar = new a(this);
        this.V2 = aVar;
        aVar.d(attributeSet, i10);
        i iVar = new i(this);
        this.O2 = iVar;
        iVar.i(attributeSet, i10);
        k kVar = new k(this);
        this.f104314y2 = kVar;
        kVar.l(attributeSet, i10);
    }

    public void applySkin() {
        a aVar = this.V2;
        if (aVar != null) {
            aVar.a();
        }
        c cVar = this.f104313w3;
        if (cVar != null) {
            cVar.a();
        }
        i iVar = this.O2;
        if (iVar != null) {
            iVar.a();
        }
        k kVar = this.f104314y2;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c cVar = this.f104313w3;
        if (cVar != null) {
            cVar.c();
        }
        a aVar = this.V2;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.f104314y2;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.V2;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.V2;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setButtonDrawable(@DrawableRes int i10) {
        super.setButtonDrawable(i10);
        c cVar = this.f104313w3;
        if (cVar != null) {
            cVar.e(i10);
        }
    }

    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        super.setButtonTintList(colorStateList);
        c cVar = this.f104313w3;
        if (cVar != null) {
            cVar.f(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104314y2;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.f104314y2;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.f104314y2;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.f104314y2;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }

    public void setThumbResource(int i10) {
        super.setThumbResource(i10);
        i iVar = this.O2;
        if (iVar != null) {
            iVar.j(i10);
        }
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        super.setThumbTintList(colorStateList);
        i iVar = this.O2;
        if (iVar != null) {
            iVar.k(colorStateList);
        }
    }

    public void setTrackResource(int i10) {
        super.setTrackResource(i10);
        i iVar = this.O2;
        if (iVar != null) {
            iVar.l(i10);
        }
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        super.setTrackTintList(colorStateList);
        i iVar = this.O2;
        if (iVar != null) {
            iVar.m(colorStateList);
        }
    }
}
