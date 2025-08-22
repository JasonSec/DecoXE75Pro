package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.q;
import com.github.mikephil.charting.highlight.i;
import com.github.mikephil.charting.renderer.n;
import com.github.mikephil.charting.renderer.s;
import com.github.mikephil.charting.renderer.v;
import com.github.mikephil.charting.utils.k;
import m2.j;

public class RadarChart extends PieRadarChartBase<q> {
    private boolean V1 = true;

    /* renamed from: b1  reason: collision with root package name */
    private float f20471b1 = 2.5f;

    /* renamed from: b2  reason: collision with root package name */
    private int f20472b2 = 0;

    /* renamed from: i1  reason: collision with root package name */
    private float f20473i1 = 1.5f;

    /* renamed from: i2  reason: collision with root package name */
    private YAxis f20474i2;

    /* renamed from: v1  reason: collision with root package name */
    private int f20475v1 = Color.rgb(122, 122, 122);

    /* renamed from: v2  reason: collision with root package name */
    protected v f20476v2;

    /* renamed from: w2  reason: collision with root package name */
    protected s f20477w2;

    /* renamed from: x1  reason: collision with root package name */
    private int f20478x1 = Color.rgb(122, 122, 122);

    /* renamed from: y1  reason: collision with root package name */
    private int f20479y1 = 150;

    public RadarChart(Context context) {
        super(context);
    }

    public RadarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RadarChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* access modifiers changed from: protected */
    public void H() {
        super.H();
        this.f20474i2 = new YAxis(YAxis.AxisDependency.LEFT);
        this.f20471b1 = k.e(1.5f);
        this.f20473i1 = k.e(0.75f);
        this.f20438r = new n(this, this.f20441u, this.f20440t);
        this.f20476v2 = new v(this.f20440t, this.f20474i2, this);
        this.f20477w2 = new s(this.f20440t, this.f20429i, this);
        this.f20439s = new i(this);
    }

    public void O() {
        if (this.f20422b != null) {
            o();
            v vVar = this.f20476v2;
            YAxis yAxis = this.f20474i2;
            vVar.a(yAxis.H, yAxis.G, yAxis.I0());
            s sVar = this.f20477w2;
            XAxis xAxis = this.f20429i;
            sVar.a(xAxis.H, xAxis.G, false);
            Legend legend = this.f20432l;
            if (legend != null && !legend.I()) {
                this.f20437q.a(this.f20422b);
            }
            p();
        }
    }

    public int Z(float f10) {
        float z10 = k.z(f10 - getRotationAngle());
        float sliceAngle = getSliceAngle();
        int f12 = ((j) ((q) this.f20422b).w()).f1();
        int i10 = 0;
        while (i10 < f12) {
            int i11 = i10 + 1;
            if ((((float) i11) * sliceAngle) - (sliceAngle / 2.0f) > z10) {
                return i10;
            }
            i10 = i11;
        }
        return 0;
    }

    public float getFactor() {
        RectF q10 = this.f20440t.q();
        return Math.min(q10.width() / 2.0f, q10.height() / 2.0f) / this.f20474i2.I;
    }

    public float getRadius() {
        RectF q10 = this.f20440t.q();
        return Math.min(q10.width() / 2.0f, q10.height() / 2.0f);
    }

    /* access modifiers changed from: protected */
    public float getRequiredBaseOffset() {
        return (!this.f20429i.f() || !this.f20429i.P()) ? k.e(10.0f) : (float) this.f20429i.L;
    }

    /* access modifiers changed from: protected */
    public float getRequiredLegendOffset() {
        return this.f20437q.e().getTextSize() * 4.0f;
    }

    public int getSkipWebLineCount() {
        return this.f20472b2;
    }

    public float getSliceAngle() {
        return 360.0f / ((float) ((j) ((q) this.f20422b).w()).f1());
    }

    public int getWebAlpha() {
        return this.f20479y1;
    }

    public int getWebColor() {
        return this.f20475v1;
    }

    public int getWebColorInner() {
        return this.f20478x1;
    }

    public float getWebLineWidth() {
        return this.f20471b1;
    }

    public float getWebLineWidthInner() {
        return this.f20473i1;
    }

    public YAxis getYAxis() {
        return this.f20474i2;
    }

    public float getYChartMax() {
        return this.f20474i2.G;
    }

    public float getYChartMin() {
        return this.f20474i2.H;
    }

    public float getYRange() {
        return this.f20474i2.I;
    }

    /* access modifiers changed from: protected */
    public void o() {
        super.o();
        YAxis yAxis = this.f20474i2;
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        yAxis.n(((q) this.f20422b).C(axisDependency), ((q) this.f20422b).A(axisDependency));
        this.f20429i.n(0.0f, (float) ((j) ((q) this.f20422b).w()).f1());
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f20422b != null) {
            if (this.f20429i.f()) {
                s sVar = this.f20477w2;
                XAxis xAxis = this.f20429i;
                sVar.a(xAxis.H, xAxis.G, false);
            }
            this.f20477w2.g(canvas);
            if (this.V1) {
                this.f20438r.c(canvas);
            }
            if (this.f20474i2.f() && this.f20474i2.Q()) {
                this.f20476v2.j(canvas);
            }
            this.f20438r.b(canvas);
            if (W()) {
                this.f20438r.d(canvas, this.A);
            }
            if (this.f20474i2.f() && !this.f20474i2.Q()) {
                this.f20476v2.j(canvas);
            }
            this.f20476v2.g(canvas);
            this.f20438r.f(canvas);
            this.f20437q.f(canvas);
            u(canvas);
            v(canvas);
        }
    }

    public void setDrawWeb(boolean z10) {
        this.V1 = z10;
    }

    public void setSkipWebLineCount(int i10) {
        this.f20472b2 = Math.max(0, i10);
    }

    public void setWebAlpha(int i10) {
        this.f20479y1 = i10;
    }

    public void setWebColor(int i10) {
        this.f20475v1 = i10;
    }

    public void setWebColorInner(int i10) {
        this.f20478x1 = i10;
    }

    public void setWebLineWidth(float f10) {
        this.f20471b1 = k.e(f10);
    }

    public void setWebLineWidthInner(float f10) {
        this.f20473i1 = k.e(f10);
    }
}
