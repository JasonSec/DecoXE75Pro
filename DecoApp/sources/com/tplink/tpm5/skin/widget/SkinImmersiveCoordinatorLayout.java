package com.tplink.tpm5.skin.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.d;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.h;

public class SkinImmersiveCoordinatorLayout extends ImmersiveCoordinatorLayout implements h {
    private final a J;
    private int K;

    public SkinImmersiveCoordinatorLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinImmersiveCoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    public SkinImmersiveCoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.K = 0;
        a aVar = new a(this);
        this.J = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = i10 == 0 ? getContext().obtainStyledAttributes(attributeSet, d.t.SkinMaterialCoordinatorLayout, 0, 2132018500) : getContext().obtainStyledAttributes(attributeSet, d.t.SkinMaterialCoordinatorLayout, i10, 0);
        if (obtainStyledAttributes.hasValue(0)) {
            this.K = obtainStyledAttributes.getResourceId(0, 0);
        }
        obtainStyledAttributes.recycle();
        g0();
    }

    private void g0() {
        Drawable a10;
        int b10 = skin.support.widget.d.b(this.K);
        this.K = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.K)) != null) {
            setStatusBarBackground(a10);
        }
    }

    public void applySkin() {
        a aVar = this.J;
        if (aVar != null) {
            aVar.a();
        }
        g0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.J;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.J;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.J;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setStatusBarBackgroundResource(int i10) {
        super.setStatusBarBackgroundResource(i10);
        this.K = i10;
        g0();
    }
}
