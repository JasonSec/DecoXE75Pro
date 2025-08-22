package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.google.android.material.tabs.TabLayout;
import cq.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

public class SkinMaterialTabLayout extends TabLayout implements h {

    /* renamed from: fd  reason: collision with root package name */
    private final a f104058fd;

    /* renamed from: gd  reason: collision with root package name */
    private int f104059gd;

    /* renamed from: hd  reason: collision with root package name */
    private int f104060hd;

    /* renamed from: id  reason: collision with root package name */
    private int f104061id;

    /* renamed from: jd  reason: collision with root package name */
    private int f104062jd;

    /* renamed from: kd  reason: collision with root package name */
    private int f104063kd;

    public SkinMaterialTabLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.tabStyle);
    }

    public SkinMaterialTabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104059gd = 0;
        this.f104060hd = 0;
        this.f104061id = 0;
        this.f104062jd = 0;
        this.f104063kd = 0;
        a aVar = new a(this);
        this.f104058fd = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.o.SkinMaterialTabLayout, i10, b.n.Widget_Design_TabLayout);
        int i11 = b.o.SkinMaterialTabLayout_tabIndicatorColor;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f104059gd = obtainStyledAttributes.getResourceId(i11, 0);
        }
        int i12 = b.o.SkinMaterialTabLayout_tabTextAppearance;
        if (obtainStyledAttributes.hasValue(i12)) {
            m C = m.C(getContext(), obtainStyledAttributes.getResourceId(i12, b.n.TextAppearance_Design_Tab), b.o.TextAppearance);
            try {
                this.f104060hd = C.s(b.o.TextAppearance_android_textColor, 0);
            } finally {
                C.G();
            }
        }
        int i13 = b.o.SkinMaterialTabLayout_tabTextColor;
        if (obtainStyledAttributes.hasValue(i13)) {
            this.f104060hd = obtainStyledAttributes.getResourceId(i13, 0);
        }
        int i14 = b.o.SkinMaterialTabLayout_tabSelectedTextColor;
        if (obtainStyledAttributes.hasValue(i14)) {
            this.f104061id = obtainStyledAttributes.getResourceId(i14, 0);
        }
        int i15 = b.o.SkinMaterialTabLayout_tabIconTint;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.f104062jd = obtainStyledAttributes.getResourceId(i15, 0);
        }
        int i16 = b.o.SkinMaterialTabLayout_tabRippleColor;
        if (obtainStyledAttributes.hasValue(i16)) {
            this.f104063kd = obtainStyledAttributes.getResourceId(i16, 0);
        }
        obtainStyledAttributes.recycle();
        applySkin();
    }

    private void a0() {
        ColorStateList f10;
        int b10 = d.b(this.f104062jd);
        this.f104062jd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104062jd)) != null) {
            setTabIconTint(f10);
        }
    }

    private void b0() {
        int b10 = d.b(this.f104059gd);
        this.f104059gd = b10;
        if (b10 != 0) {
            setSelectedTabIndicatorColor(e.e(getContext(), this.f104059gd));
        }
    }

    private void c0() {
        ColorStateList f10;
        int b10 = d.b(this.f104063kd);
        this.f104063kd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104063kd)) != null) {
            setTabRippleColor(f10);
        }
    }

    private void d0() {
        int b10 = d.b(this.f104060hd);
        this.f104060hd = b10;
        if (b10 != 0) {
            setTabTextColors(e.f(getContext(), this.f104060hd));
        }
        int b11 = d.b(this.f104061id);
        this.f104061id = b11;
        if (b11 != 0) {
            int e10 = e.e(getContext(), this.f104061id);
            if (getTabTextColors() != null) {
                setTabTextColors(getTabTextColors().getDefaultColor(), e10);
            }
        }
    }

    public void applySkin() {
        b0();
        d0();
        a0();
        c0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104058fd;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104058fd;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104058fd;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setTabIconTintResource(int i10) {
        super.setTabIconTintResource(i10);
        this.f104062jd = i10;
        a0();
    }

    public void setTabRippleColorResource(int i10) {
        super.setTabRippleColorResource(i10);
        this.f104063kd = i10;
        c0();
    }
}
