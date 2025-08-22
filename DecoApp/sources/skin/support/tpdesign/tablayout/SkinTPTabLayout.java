package skin.support.tpdesign.tablayout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.tplink.design.tablayout.TPTabLayout;
import fq.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

public class SkinTPTabLayout extends TPTabLayout implements h {

    /* renamed from: gd  reason: collision with root package name */
    private final a f104218gd;

    /* renamed from: hd  reason: collision with root package name */
    private int f104219hd;

    /* renamed from: id  reason: collision with root package name */
    private int f104220id;

    /* renamed from: jd  reason: collision with root package name */
    private int f104221jd;

    /* renamed from: kd  reason: collision with root package name */
    private int f104222kd;

    /* renamed from: ld  reason: collision with root package name */
    private int f104223ld;

    public SkinTPTabLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinTPTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.tabStyle);
    }

    public SkinTPTabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104219hd = 0;
        this.f104220id = 0;
        this.f104221jd = 0;
        this.f104222kd = 0;
        this.f104223ld = 0;
        a aVar = new a(this);
        this.f104218gd = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.SkinTPTabLayout, i10, b.p.Widget_Design_TabLayout);
        int i11 = b.q.SkinTPTabLayout_tabIndicatorColor;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f104219hd = obtainStyledAttributes.getResourceId(i11, 0);
        }
        int i12 = b.q.SkinTPTabLayout_tabTextAppearance;
        if (obtainStyledAttributes.hasValue(i12)) {
            m C = m.C(getContext(), obtainStyledAttributes.getResourceId(i12, b.p.TextAppearance_Design_Tab), b.q.TextAppearance);
            try {
                this.f104220id = C.s(b.q.TextAppearance_android_textColor, 0);
            } finally {
                C.G();
            }
        }
        int i13 = b.q.SkinTPTabLayout_tabTextColor;
        if (obtainStyledAttributes.hasValue(i13)) {
            this.f104220id = obtainStyledAttributes.getResourceId(i13, 0);
        }
        int i14 = b.q.SkinTPTabLayout_tabSelectedTextColor;
        if (obtainStyledAttributes.hasValue(i14)) {
            this.f104221jd = obtainStyledAttributes.getResourceId(i14, 0);
        }
        int i15 = b.q.SkinTPTabLayout_tabIconTint;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.f104222kd = obtainStyledAttributes.getResourceId(i15, 0);
        }
        int i16 = b.q.SkinTPTabLayout_tabRippleColor;
        if (obtainStyledAttributes.hasValue(i16)) {
            this.f104223ld = obtainStyledAttributes.getResourceId(i16, 0);
        }
        obtainStyledAttributes.recycle();
        applySkin();
    }

    private void b0() {
        ColorStateList f10;
        int b10 = d.b(this.f104222kd);
        this.f104222kd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104222kd)) != null) {
            setTabIconTint(f10);
        }
    }

    private void c0() {
        int b10 = d.b(this.f104219hd);
        this.f104219hd = b10;
        if (b10 != 0) {
            setSelectedTabIndicatorColor(e.e(getContext(), this.f104219hd));
        }
    }

    private void d0() {
        ColorStateList f10;
        int b10 = d.b(this.f104223ld);
        this.f104223ld = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104223ld)) != null) {
            setTabRippleColor(f10);
        }
    }

    private void e0() {
        int b10 = d.b(this.f104220id);
        this.f104220id = b10;
        if (b10 != 0) {
            setTabTextColors(e.f(getContext(), this.f104220id));
        }
        int b11 = d.b(this.f104221jd);
        this.f104221jd = b11;
        if (b11 != 0) {
            int e10 = e.e(getContext(), this.f104221jd);
            if (getTabTextColors() != null) {
                setTabTextColors(getTabTextColors().getDefaultColor(), e10);
            }
        }
    }

    public void applySkin() {
        c0();
        e0();
        b0();
        d0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104218gd;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104218gd;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104218gd;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setTabIconTintResource(int i10) {
        super.setTabIconTintResource(i10);
        this.f104222kd = i10;
        b0();
    }

    public void setTabRippleColorResource(int i10) {
        super.setTabRippleColorResource(i10);
        this.f104223ld = i10;
        d0();
    }
}
