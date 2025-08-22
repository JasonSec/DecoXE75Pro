package skin.support.design.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.slider.Slider;
import cq.b;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

public class SkinMaterialSlider extends Slider implements h {

    /* renamed from: md  reason: collision with root package name */
    private final a f104050md;

    /* renamed from: nd  reason: collision with root package name */
    private int f104051nd;

    /* renamed from: od  reason: collision with root package name */
    private int f104052od;

    /* renamed from: pd  reason: collision with root package name */
    private int f104053pd;

    /* renamed from: qd  reason: collision with root package name */
    private int f104054qd;

    /* renamed from: rd  reason: collision with root package name */
    private int f104055rd;

    /* renamed from: sd  reason: collision with root package name */
    private int f104056sd;

    /* renamed from: td  reason: collision with root package name */
    private int f104057td;

    public SkinMaterialSlider(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinMaterialSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.sliderStyle);
    }

    public SkinMaterialSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f104051nd = 0;
        this.f104052od = 0;
        this.f104053pd = 0;
        this.f104054qd = 0;
        this.f104055rd = 0;
        this.f104056sd = 0;
        this.f104057td = 0;
        a aVar = new a(this);
        this.f104050md = aVar;
        int i11 = b.n.Widget_MaterialComponents_Slider;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.o.Slider, i10, i11);
        int i12 = b.o.Slider_trackColor;
        if (E.A(i12)) {
            int s10 = E.s(i12, 0);
            this.f104052od = s10;
            this.f104051nd = s10;
        } else {
            int i13 = b.o.Slider_trackColorInactive;
            if (E.A(i13)) {
                this.f104051nd = E.s(i13, 0);
            }
            int i14 = b.o.Slider_trackColorActive;
            if (E.A(i14)) {
                this.f104052od = E.s(i14, 0);
            }
        }
        int i15 = b.o.Slider_thumbColor;
        if (E.A(i15)) {
            this.f104053pd = E.s(i15, 0);
        }
        int i16 = b.o.Slider_thumbStrokeColor;
        if (E.A(i16)) {
            this.f104054qd = E.s(i16, 0);
        }
        int i17 = b.o.Slider_haloColor;
        if (E.A(i17)) {
            this.f104055rd = E.s(i17, 0);
        }
        int i18 = b.o.Slider_tickColor;
        if (E.A(i18)) {
            int s11 = E.s(i18, 0);
            this.f104057td = s11;
            this.f104056sd = s11;
        } else {
            int i19 = b.o.Slider_tickColorInactive;
            if (E.A(i19)) {
                this.f104056sd = E.s(i19, 0);
            }
            int i20 = b.o.Slider_tickColorActive;
            if (E.A(i20)) {
                this.f104057td = E.s(i20, 0);
            }
        }
        E.G();
        J0();
        I0();
        E0();
        F0();
        D0();
        H0();
        G0();
    }

    private void D0() {
        ColorStateList f10;
        int b10 = d.b(this.f104055rd);
        this.f104055rd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104055rd)) != null) {
            setHaloTintList(f10);
        }
    }

    private void E0() {
        ColorStateList f10;
        int b10 = d.b(this.f104053pd);
        this.f104053pd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104053pd)) != null) {
            setThumbTintList(f10);
        }
    }

    private void F0() {
        ColorStateList f10;
        int b10 = d.b(this.f104054qd);
        this.f104054qd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104054qd)) != null) {
            setThumbStrokeColor(f10);
        }
    }

    private void G0() {
        ColorStateList f10;
        int b10 = d.b(this.f104057td);
        this.f104057td = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104057td)) != null) {
            setTickActiveTintList(f10);
        }
    }

    private void H0() {
        ColorStateList f10;
        int b10 = d.b(this.f104056sd);
        this.f104056sd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104056sd)) != null) {
            setTickInactiveTintList(f10);
        }
    }

    private void I0() {
        ColorStateList f10;
        int b10 = d.b(this.f104052od);
        this.f104052od = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104052od)) != null) {
            setTrackActiveTintList(f10);
        }
    }

    private void J0() {
        ColorStateList f10;
        int b10 = d.b(this.f104051nd);
        this.f104051nd = b10;
        if (b10 != 0 && (f10 = e.f(getContext(), this.f104051nd)) != null) {
            setTrackInactiveTintList(f10);
        }
    }

    public void applySkin() {
        a aVar = this.f104050md;
        if (aVar != null) {
            aVar.a();
        }
        J0();
        I0();
        E0();
        F0();
        D0();
        H0();
        G0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f104050md;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.f104050md;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.f104050md;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setThumbStrokeColorResource(int i10) {
        super.setThumbStrokeColorResource(i10);
        this.f104054qd = i10;
        F0();
    }
}
