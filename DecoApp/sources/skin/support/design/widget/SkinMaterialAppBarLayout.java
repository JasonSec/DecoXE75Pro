package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.AppBarLayout;
import cq.b;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;

public class SkinMaterialAppBarLayout extends AppBarLayout implements h {
    private final a F;
    private int G;

    public SkinMaterialAppBarLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialAppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.appBarLayoutStyle);
    }

    public SkinMaterialAppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.G = 0;
        a aVar = new a(this);
        this.F = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialAppBarLayout, i10, b.n.Widget_Design_AppBarLayout);
        int i11 = b.o.SkinMaterialAppBarLayout_statusBarForeground;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.G = obtainStyledAttributes.getResourceId(i11, 0);
        }
        obtainStyledAttributes.recycle();
        M();
    }

    private void M() {
        Drawable a10;
        int b10 = d.b(this.G);
        this.G = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.G)) != null) {
            setStatusBarForeground(a10);
        }
    }

    public void applySkin() {
        a aVar = this.F;
        if (aVar != null) {
            aVar.a();
        }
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

    public void setStatusBarForegroundResource(int i10) {
        super.setStatusBarForegroundResource(i10);
        this.G = i10;
        M();
    }
}
