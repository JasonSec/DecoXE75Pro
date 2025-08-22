package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.slider.RangeSlider;
import cq.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

public class SkinMaterialRangeSlider extends RangeSlider implements h {

    /* renamed from: od  reason: collision with root package name */
    private final a f104039od;

    /* renamed from: pd  reason: collision with root package name */
    private int f104040pd;

    /* renamed from: qd  reason: collision with root package name */
    private int f104041qd;

    /* renamed from: rd  reason: collision with root package name */
    private int f104042rd;

    /* renamed from: sd  reason: collision with root package name */
    private int f104043sd;

    /* renamed from: td  reason: collision with root package name */
    private int f104044td;

    /* renamed from: ud  reason: collision with root package name */
    private int f104045ud;

    /* renamed from: vd  reason: collision with root package name */
    private int f104046vd;

    public SkinMaterialRangeSlider(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialRangeSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.sliderStyle);
    }

    public SkinMaterialRangeSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104040pd = 0;
        this.f104041qd = 0;
        this.f104042rd = 0;
        this.f104043sd = 0;
        this.f104044td = 0;
        this.f104045ud = 0;
        this.f104046vd = 0;
        a aVar = new a(this);
        this.f104039od = aVar;
        int i11 = b.n.Widget_MaterialComponents_Slider;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.o.Slider, i10, i11);
        int i12 = b.o.Slider_trackColor;
        if (E.A(i12)) {
            int s10 = E.s(i12, 0);
            this.f104041qd = s10;
            this.f104040pd = s10;
        } else {
            int i13 = b.o.Slider_trackColorInactive;
            if (E.A(i13)) {
                this.f104040pd = E.s(i13, 0);
            }
            int i14 = b.o.Slider_trackColorActive;
            if (E.A(i14)) {
                this.f104041qd = E.s(i14, 0);
            }
        }
        int i15 = b.o.Slider_thumbColor;
        if (E.A(i15)) {
            this.f104042rd = E.s(i15, 0);
        }
        int i16 = b.o.Slider_thumbStrokeColor;
        if (E.A(i16)) {
            this.f104043sd = E.s(i16, 0);
        }
        int i17 = b.o.Slider_haloColor;
        if (E.A(i17)) {
            this.f104044td = E.s(i17, 0);
        }
        int i18 = b.o.Slider_tickColor;
        if (E.A(i18)) {
            int s11 = E.s(i18, 0);
            this.f104046vd = s11;
            this.f104045ud = s11;
        } else {
            int i19 = b.o.Slider_tickColorInactive;
            if (E.A(i19)) {
                this.f104045ud = E.s(i19, 0);
            }
            int i20 = b.o.Slider_tickColorActive;
            if (E.A(i20)) {
                this.f104046vd = E.s(i20, 0);
            }
        }
        E.G();
        K0();
        J0();
        F0();
        G0();
        E0();
        I0();
        H0();
    }

    private void E0() {
        ColorStateList f10;
        int b10 = d.b(this.f104044td);
        this.f104044td = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104044td)) != null) {
            setHaloTintList(f10);
        }
    }

    private void F0() {
        ColorStateList f10;
        int b10 = d.b(this.f104042rd);
        this.f104042rd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104042rd)) != null) {
            setThumbTintList(f10);
        }
    }

    private void G0() {
        ColorStateList f10;
        int b10 = d.b(this.f104043sd);
        this.f104043sd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104043sd)) != null) {
            setThumbStrokeColor(f10);
        }
    }

    private void H0() {
        ColorStateList f10;
        int b10 = d.b(this.f104046vd);
        this.f104046vd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104046vd)) != null) {
            setTickActiveTintList(f10);
        }
    }

    private void I0() {
        ColorStateList f10;
        int b10 = d.b(this.f104045ud);
        this.f104045ud = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104045ud)) != null) {
            setTickInactiveTintList(f10);
        }
    }

    private void J0() {
        ColorStateList f10;
        int b10 = d.b(this.f104041qd);
        this.f104041qd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104041qd)) != null) {
            setTrackActiveTintList(f10);
        }
    }

    private void K0() {
        ColorStateList f10;
        int b10 = d.b(this.f104040pd);
        this.f104040pd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104040pd)) != null) {
            setTrackInactiveTintList(f10);
        }
    }

    public void applySkin() {
        a aVar = this.f104039od;
        if (aVar != null) {
            aVar.a();
        }
        K0();
        J0();
        F0();
        G0();
        E0();
        I0();
        H0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104039od;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104039od;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104039od;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setThumbStrokeColorResource(int i10) {
        super.setThumbStrokeColorResource(i10);
        this.f104043sd = i10;
        G0();
    }
}
