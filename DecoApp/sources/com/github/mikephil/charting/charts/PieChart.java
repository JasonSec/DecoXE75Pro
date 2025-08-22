package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.p;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.renderer.m;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import java.util.List;
import m2.i;

public class PieChart extends PieRadarChartBase<p> {
    private float E3 = 0.0f;
    private boolean O2 = true;
    private boolean V1 = false;
    private float V2 = 100.0f;

    /* renamed from: b1  reason: collision with root package name */
    private RectF f20455b1 = new RectF();

    /* renamed from: b2  reason: collision with root package name */
    private boolean f20456b2 = false;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f20457i1 = true;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f20458i2 = false;

    /* renamed from: v1  reason: collision with root package name */
    private float[] f20459v1 = new float[1];

    /* renamed from: v2  reason: collision with root package name */
    private CharSequence f20460v2 = "";

    /* renamed from: w2  reason: collision with root package name */
    private g f20461w2 = g.c(0.0f, 0.0f);

    /* renamed from: w3  reason: collision with root package name */
    protected float f20462w3 = 360.0f;

    /* renamed from: x1  reason: collision with root package name */
    private float[] f20463x1 = new float[1];

    /* renamed from: x2  reason: collision with root package name */
    private float f20464x2 = 50.0f;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f20465y1 = true;

    /* renamed from: y2  reason: collision with root package name */
    protected float f20466y2 = 55.0f;

    public PieChart(Context context) {
        super(context);
    }

    public PieChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PieChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    private float e0(float f10) {
        return f0(f10, ((p) this.f20422b).T());
    }

    private float f0(float f10, float f11) {
        return (f10 / f11) * this.f20462w3;
    }

    private void g0() {
        int r10 = ((p) this.f20422b).r();
        if (this.f20459v1.length != r10) {
            this.f20459v1 = new float[r10];
        } else {
            for (int i10 = 0; i10 < r10; i10++) {
                this.f20459v1[i10] = 0.0f;
            }
        }
        if (this.f20463x1.length != r10) {
            this.f20463x1 = new float[r10];
        } else {
            for (int i11 = 0; i11 < r10; i11++) {
                this.f20463x1[i11] = 0.0f;
            }
        }
        float T = ((p) this.f20422b).T();
        List q10 = ((p) this.f20422b).q();
        float f10 = this.E3;
        boolean z10 = f10 != 0.0f && ((float) r10) * f10 <= this.f20462w3;
        float[] fArr = new float[r10];
        float f11 = 0.0f;
        float f12 = 0.0f;
        int i12 = 0;
        for (int i13 = 0; i13 < ((p) this.f20422b).m(); i13++) {
            i iVar = (i) q10.get(i13);
            for (int i14 = 0; i14 < iVar.f1(); i14++) {
                float f02 = f0(Math.abs(((PieEntry) iVar.w(i14)).d()), T);
                if (z10) {
                    float f13 = this.E3;
                    float f14 = f02 - f13;
                    if (f14 <= 0.0f) {
                        fArr[i12] = f13;
                        f11 += -f14;
                    } else {
                        fArr[i12] = f02;
                        f12 += f14;
                    }
                }
                this.f20459v1[i12] = f02;
                float[] fArr2 = this.f20463x1;
                if (i12 == 0) {
                    fArr2[i12] = f02;
                } else {
                    fArr2[i12] = fArr2[i12 - 1] + f02;
                }
                i12++;
            }
        }
        if (z10) {
            for (int i15 = 0; i15 < r10; i15++) {
                float f15 = fArr[i15];
                float f16 = f15 - (((f15 - this.E3) / f12) * f11);
                fArr[i15] = f16;
                if (i15 == 0) {
                    this.f20463x1[0] = fArr[0];
                } else {
                    float[] fArr3 = this.f20463x1;
                    fArr3[i15] = fArr3[i15 - 1] + f16;
                }
            }
            this.f20459v1 = fArr;
        }
    }

    /* access modifiers changed from: protected */
    public void H() {
        super.H();
        this.f20438r = new m(this, this.f20441u, this.f20440t);
        this.f20429i = null;
        this.f20439s = new com.github.mikephil.charting.highlight.g(this);
    }

    public int Z(float f10) {
        float z10 = k.z(f10 - getRotationAngle());
        int i10 = 0;
        while (true) {
            float[] fArr = this.f20463x1;
            if (i10 >= fArr.length) {
                return -1;
            }
            if (fArr[i10] > z10) {
                return i10;
            }
            i10++;
        }
    }

    public float[] getAbsoluteAngles() {
        return this.f20463x1;
    }

    public g getCenterCircleBox() {
        return g.c(this.f20455b1.centerX(), this.f20455b1.centerY());
    }

    public CharSequence getCenterText() {
        return this.f20460v2;
    }

    public g getCenterTextOffset() {
        g gVar = this.f20461w2;
        return g.c(gVar.f20847c, gVar.f20848d);
    }

    public float getCenterTextRadiusPercent() {
        return this.V2;
    }

    public RectF getCircleBox() {
        return this.f20455b1;
    }

    public float[] getDrawAngles() {
        return this.f20459v1;
    }

    public float getHoleRadius() {
        return this.f20464x2;
    }

    public float getMaxAngle() {
        return this.f20462w3;
    }

    public float getMinAngleForSlices() {
        return this.E3;
    }

    public float getRadius() {
        RectF rectF = this.f20455b1;
        if (rectF == null) {
            return 0.0f;
        }
        return Math.min(rectF.width() / 2.0f, this.f20455b1.height() / 2.0f);
    }

    /* access modifiers changed from: protected */
    public float getRequiredBaseOffset() {
        return 0.0f;
    }

    /* access modifiers changed from: protected */
    public float getRequiredLegendOffset() {
        return this.f20437q.e().getTextSize() * 2.0f;
    }

    public float getTransparentCircleRadius() {
        return this.f20466y2;
    }

    @Deprecated
    public XAxis getXAxis() {
        throw new RuntimeException("PieChart has no XAxis");
    }

    public int h0(int i10) {
        List q10 = ((p) this.f20422b).q();
        for (int i11 = 0; i11 < q10.size(); i11++) {
            if (((i) q10.get(i11)).n0((float) i10, Float.NaN) != null) {
                return i11;
            }
        }
        return -1;
    }

    public boolean i0() {
        return this.O2;
    }

    public boolean j0() {
        return this.f20457i1;
    }

    public boolean k0() {
        return this.f20465y1;
    }

    public boolean l0() {
        return this.f20458i2;
    }

    public boolean m0() {
        return this.V1;
    }

    public boolean n0() {
        return this.f20456b2;
    }

    /* access modifiers changed from: protected */
    public void o() {
        g0();
    }

    public boolean o0(int i10) {
        if (!W()) {
            return false;
        }
        int i11 = 0;
        while (true) {
            d[] dVarArr = this.A;
            if (i11 >= dVarArr.length) {
                return false;
            }
            if (((int) dVarArr[i11].h()) == i10) {
                return true;
            }
            i11++;
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        com.github.mikephil.charting.renderer.g gVar = this.f20438r;
        if (gVar != null && (gVar instanceof m)) {
            ((m) gVar).w();
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f20422b != null) {
            this.f20438r.b(canvas);
            if (W()) {
                this.f20438r.d(canvas, this.A);
            }
            this.f20438r.c(canvas);
            this.f20438r.f(canvas);
            this.f20437q.f(canvas);
            u(canvas);
            v(canvas);
        }
    }

    public void p() {
        super.p();
        if (this.f20422b != null) {
            float diameter = getDiameter() / 2.0f;
            g centerOffsets = getCenterOffsets();
            float Q = ((p) this.f20422b).Q().Q();
            RectF rectF = this.f20455b1;
            float f10 = centerOffsets.f20847c;
            float f11 = centerOffsets.f20848d;
            rectF.set((f10 - diameter) + Q, (f11 - diameter) + Q, (f10 + diameter) - Q, (f11 + diameter) - Q);
            g.h(centerOffsets);
        }
    }

    public void setCenterText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        this.f20460v2 = charSequence;
    }

    public void setCenterTextColor(int i10) {
        ((m) this.f20438r).r().setColor(i10);
    }

    public void setCenterTextOffset(float f10, float f11) {
        this.f20461w2.f20847c = k.e(f10);
        this.f20461w2.f20848d = k.e(f11);
    }

    public void setCenterTextRadiusPercent(float f10) {
        this.V2 = f10;
    }

    public void setCenterTextSize(float f10) {
        ((m) this.f20438r).r().setTextSize(k.e(f10));
    }

    public void setCenterTextSizePixels(float f10) {
        ((m) this.f20438r).r().setTextSize(f10);
    }

    public void setCenterTextTypeface(Typeface typeface) {
        ((m) this.f20438r).r().setTypeface(typeface);
    }

    public void setDrawCenterText(boolean z10) {
        this.O2 = z10;
    }

    public void setDrawEntryLabels(boolean z10) {
        this.f20457i1 = z10;
    }

    public void setDrawHoleEnabled(boolean z10) {
        this.f20465y1 = z10;
    }

    public void setDrawRoundedSlices(boolean z10) {
        this.f20458i2 = z10;
    }

    @Deprecated
    public void setDrawSliceText(boolean z10) {
        this.f20457i1 = z10;
    }

    public void setDrawSlicesUnderHole(boolean z10) {
        this.V1 = z10;
    }

    public void setEntryLabelColor(int i10) {
        ((m) this.f20438r).s().setColor(i10);
    }

    public void setEntryLabelTextSize(float f10) {
        ((m) this.f20438r).s().setTextSize(k.e(f10));
    }

    public void setEntryLabelTypeface(Typeface typeface) {
        ((m) this.f20438r).s().setTypeface(typeface);
    }

    public void setHoleColor(int i10) {
        ((m) this.f20438r).t().setColor(i10);
    }

    public void setHoleRadius(float f10) {
        this.f20464x2 = f10;
    }

    public void setMaxAngle(float f10) {
        if (f10 > 360.0f) {
            f10 = 360.0f;
        }
        if (f10 < 90.0f) {
            f10 = 90.0f;
        }
        this.f20462w3 = f10;
    }

    public void setMinAngleForSlices(float f10) {
        float f11 = this.f20462w3;
        if (f10 > f11 / 2.0f) {
            f10 = f11 / 2.0f;
        } else if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.E3 = f10;
    }

    public void setTransparentCircleAlpha(int i10) {
        ((m) this.f20438r).u().setAlpha(i10);
    }

    public void setTransparentCircleColor(int i10) {
        Paint u10 = ((m) this.f20438r).u();
        int alpha = u10.getAlpha();
        u10.setColor(i10);
        u10.setAlpha(alpha);
    }

    public void setTransparentCircleRadius(float f10) {
        this.f20466y2 = f10;
    }

    public void setUsePercentValues(boolean z10) {
        this.f20456b2 = z10;
    }

    /* access modifiers changed from: protected */
    public float[] y(d dVar) {
        g centerCircleBox = getCenterCircleBox();
        float radius = getRadius();
        float f10 = (radius / 10.0f) * 3.6f;
        if (k0()) {
            f10 = (radius - ((radius / 100.0f) * getHoleRadius())) / 2.0f;
        }
        float f11 = radius - f10;
        float rotationAngle = getRotationAngle();
        int h10 = (int) dVar.h();
        float f12 = this.f20459v1[h10] / 2.0f;
        double d10 = (double) f11;
        float cos = (float) ((Math.cos(Math.toRadians((double) (((this.f20463x1[h10] + rotationAngle) - f12) * this.f20441u.i()))) * d10) + ((double) centerCircleBox.f20847c));
        g.h(centerCircleBox);
        return new float[]{cos, (float) ((d10 * Math.sin(Math.toRadians((double) (((rotationAngle + this.f20463x1[h10]) - f12) * this.f20441u.i())))) + ((double) centerCircleBox.f20848d))};
    }
}
