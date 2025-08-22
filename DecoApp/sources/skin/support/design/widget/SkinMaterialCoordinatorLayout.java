package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import cq.b;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;

public class SkinMaterialCoordinatorLayout extends CoordinatorLayout implements h {
    private final a F;
    private int G;

    public SkinMaterialCoordinatorLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.coordinatorLayoutStyle);
    }

    public SkinMaterialCoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.G = 0;
        a aVar = new a(this);
        this.F = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = i10 == 0 ? getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialCoordinatorLayout, 0, b.n.Widget_Support_CoordinatorLayout) : getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialCoordinatorLayout, i10, 0);
        int i11 = b.o.SkinMaterialCoordinatorLayout_statusBarBackground;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.G = obtainStyledAttributes.getResourceId(i11, 0);
        }
        obtainStyledAttributes.recycle();
        a0();
    }

    private void a0() {
        Drawable a10;
        int b10 = d.b(this.G);
        this.G = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.G)) != null) {
            setStatusBarBackground(a10);
        }
    }

    public void applySkin() {
        a aVar = this.F;
        if (aVar != null) {
            aVar.a();
        }
        a0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.F;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.F;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setStatusBarBackgroundResource(int i10) {
        super.setStatusBarBackgroundResource(i10);
        this.G = i10;
        a0();
    }
}
