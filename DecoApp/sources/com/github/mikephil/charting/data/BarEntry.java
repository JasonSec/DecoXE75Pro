package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.highlight.j;

@SuppressLint({"ParcelCreator"})
public class BarEntry extends Entry {

    /* renamed from: e  reason: collision with root package name */
    private float[] f20553e;

    /* renamed from: f  reason: collision with root package name */
    private j[] f20554f;

    /* renamed from: g  reason: collision with root package name */
    private float f20555g;

    /* renamed from: h  reason: collision with root package name */
    private float f20556h;

    public BarEntry(float f10, float f11) {
        super(f10, f11);
    }

    public BarEntry(float f10, float f11, Drawable drawable) {
        super(f10, f11, drawable);
    }

    public BarEntry(float f10, float f11, Drawable drawable, Object obj) {
        super(f10, f11, drawable, obj);
    }

    public BarEntry(float f10, float f11, Object obj) {
        super(f10, f11, obj);
    }

    public BarEntry(float f10, float[] fArr) {
        super(f10, u(fArr));
        this.f20553e = fArr;
        s();
        t();
    }

    public BarEntry(float f10, float[] fArr, Drawable drawable) {
        super(f10, u(fArr), drawable);
        this.f20553e = fArr;
        s();
        t();
    }

    public BarEntry(float f10, float[] fArr, Drawable drawable, Object obj) {
        super(f10, u(fArr), drawable, obj);
        this.f20553e = fArr;
        s();
        t();
    }

    public BarEntry(float f10, float[] fArr, Object obj) {
        super(f10, u(fArr), obj);
        this.f20553e = fArr;
        s();
        t();
    }

    private void s() {
        float[] fArr = this.f20553e;
        if (fArr == null) {
            this.f20555g = 0.0f;
            this.f20556h = 0.0f;
            return;
        }
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (float f12 : fArr) {
            if (f12 <= 0.0f) {
                f10 += Math.abs(f12);
            } else {
                f11 += f12;
            }
        }
        this.f20555g = f10;
        this.f20556h = f11;
    }

    private static float u(float[] fArr) {
        float f10 = 0.0f;
        if (fArr == null) {
            return 0.0f;
        }
        for (float f11 : fArr) {
            f10 += f11;
        }
        return f10;
    }

    public float E() {
        return this.f20555g;
    }

    public float G() {
        return this.f20556h;
    }

    public j[] H() {
        return this.f20554f;
    }

    public float J(int i10) {
        float[] fArr = this.f20553e;
        float f10 = 0.0f;
        if (fArr == null) {
            return 0.0f;
        }
        int length = fArr.length - 1;
        while (length > i10 && length >= 0) {
            f10 += this.f20553e[length];
            length--;
        }
        return f10;
    }

    public float[] K() {
        return this.f20553e;
    }

    public boolean L() {
        return this.f20553e != null;
    }

    public void Q(float[] fArr) {
        k(u(fArr));
        this.f20553e = fArr;
        s();
        t();
    }

    public float d() {
        return super.d();
    }

    /* access modifiers changed from: protected */
    public void t() {
        float[] K = K();
        if (K != null && K.length != 0) {
            this.f20554f = new j[K.length];
            float f10 = -E();
            int i10 = 0;
            float f11 = 0.0f;
            while (true) {
                j[] jVarArr = this.f20554f;
                if (i10 < jVarArr.length) {
                    float f12 = K[i10];
                    if (f12 < 0.0f) {
                        float f13 = f10 - f12;
                        jVarArr[i10] = new j(f10, f13);
                        f10 = f13;
                    } else {
                        float f14 = f12 + f11;
                        jVarArr[i10] = new j(f11, f14);
                        f11 = f14;
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: v */
    public BarEntry m() {
        BarEntry barEntry = new BarEntry(o(), d(), b());
        barEntry.Q(this.f20553e);
        return barEntry;
    }

    @Deprecated
    public float w(int i10) {
        return J(i10);
    }
}
