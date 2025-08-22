package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import cq.b;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

public class SkinMaterialCollapsingToolbarLayout extends CollapsingToolbarLayout implements h {
    private final a J;
    private int K;
    private int L;
    private int M;
    private int P;

    public SkinMaterialCollapsingToolbarLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialCollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.collapsingToolbarLayoutStyle);
    }

    public SkinMaterialCollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.P = 0;
        a aVar = new a(this);
        this.J = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialCollapsingToolbarLayout, i10, b.n.Widget_Design_CollapsingToolbar);
        int i11 = b.o.SkinMaterialCollapsingToolbarLayout_expandedTitleTextAppearance;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.K = F(obtainStyledAttributes.getResourceId(i11, 0));
        }
        int i12 = b.o.SkinMaterialCollapsingToolbarLayout_expandedTitleTextColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            this.K = obtainStyledAttributes.getResourceId(i12, 0);
        }
        int i13 = b.o.SkinMaterialCollapsingToolbarLayout_collapsedTitleTextAppearance;
        if (obtainStyledAttributes.hasValue(i13)) {
            this.L = F(obtainStyledAttributes.getResourceId(i13, 0));
        }
        int i14 = b.o.SkinMaterialCollapsingToolbarLayout_collapsedTitleTextColor;
        if (obtainStyledAttributes.hasValue(i14)) {
            this.L = obtainStyledAttributes.getResourceId(i14, 0);
        }
        int i15 = b.o.SkinMaterialCollapsingToolbarLayout_contentScrim;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.M = obtainStyledAttributes.getResourceId(i15, 0);
        }
        int i16 = b.o.SkinMaterialCollapsingToolbarLayout_statusBarScrim;
        if (obtainStyledAttributes.hasValue(i16)) {
            this.P = obtainStyledAttributes.getResourceId(i16, 0);
        }
        obtainStyledAttributes.recycle();
        C();
        E();
        D();
        B();
    }

    private void B() {
        ColorStateList f10;
        if (this.L != 0 && (f10 = e.f(getContext(), this.L)) != null) {
            setCollapsedTitleTextColor(f10);
        }
    }

    private void C() {
        Drawable a10;
        int b10 = d.b(this.M);
        this.M = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.M)) != null) {
            setContentScrim(a10);
        }
    }

    private void D() {
        ColorStateList f10;
        if (this.K != 0 && (f10 = e.f(getContext(), this.K)) != null) {
            setExpandedTitleTextColor(f10);
        }
    }

    private void E() {
        Drawable a10;
        int b10 = d.b(this.P);
        this.P = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.P)) != null) {
            setStatusBarScrim(a10);
        }
    }

    private int F(int i10) {
        int b10 = d.b(i10);
        int i11 = 0;
        if (b10 == 0) {
            return 0;
        }
        m C = m.C(getContext(), b10, b.o.TextAppearance);
        int i12 = b.o.TextAppearance_android_textColor;
        if (C.A(i12)) {
            i11 = C.s(i12, 0);
        }
        C.G();
        return d.b(i11);
    }

    public void applySkin() {
        a aVar = this.J;
        if (aVar != null) {
            aVar.a();
        }
        C();
        E();
        D();
        B();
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

    public void setCollapsedTitleTextAppearance(int i10) {
        super.setCollapsedTitleTextAppearance(i10);
        this.L = F(i10);
        B();
    }

    public void setCollapsedTitleTextColor(@ColorInt int i10) {
        super.setCollapsedTitleTextColor(i10);
        this.L = i10;
        B();
    }

    public void setContentScrimResource(int i10) {
        super.setContentScrimResource(i10);
        this.M = i10;
        C();
    }

    public void setExpandedTitleColor(@ColorInt int i10) {
        super.setExpandedTitleColor(i10);
        this.K = i10;
        D();
    }

    public void setExpandedTitleTextAppearance(int i10) {
        super.setExpandedTitleTextAppearance(i10);
        this.K = F(i10);
        D();
    }

    public void setStatusBarScrimResource(int i10) {
        super.setStatusBarScrimResource(i10);
        this.P = i10;
        E();
    }
}
