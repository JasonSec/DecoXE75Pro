package com.github.mikephil.charting.jobs;

import android.graphics.Matrix;
import android.view.View;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.h;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;

public class f extends e {

    /* renamed from: m  reason: collision with root package name */
    private static h<f> f20676m;

    /* renamed from: i  reason: collision with root package name */
    protected float f20677i;

    /* renamed from: j  reason: collision with root package name */
    protected float f20678j;

    /* renamed from: k  reason: collision with root package name */
    protected YAxis.AxisDependency f20679k;

    /* renamed from: l  reason: collision with root package name */
    protected Matrix f20680l = new Matrix();

    static {
        h<f> a10 = h.a(1, new f((l) null, 0.0f, 0.0f, 0.0f, 0.0f, (i) null, (YAxis.AxisDependency) null, (View) null));
        f20676m = a10;
        a10.l(0.5f);
    }

    public f(l lVar, float f10, float f11, float f12, float f13, i iVar, YAxis.AxisDependency axisDependency, View view) {
        super(lVar, f12, f13, iVar, view);
        this.f20677i = f10;
        this.f20678j = f11;
        this.f20679k = axisDependency;
    }

    public static f d(l lVar, float f10, float f11, float f12, float f13, i iVar, YAxis.AxisDependency axisDependency, View view) {
        f b10 = f20676m.b();
        b10.f20672e = f12;
        b10.f20673f = f13;
        b10.f20677i = f10;
        b10.f20678j = f11;
        b10.f20671d = lVar;
        b10.f20674g = iVar;
        b10.f20679k = axisDependency;
        b10.f20675h = view;
        return b10;
    }

    public static void e(f fVar) {
        f20676m.g(fVar);
    }

    /* access modifiers changed from: protected */
    public h.a a() {
        return new f((l) null, 0.0f, 0.0f, 0.0f, 0.0f, (i) null, (YAxis.AxisDependency) null, (View) null);
    }

    public void run() {
        Matrix matrix = this.f20680l;
        this.f20671d.m0(this.f20677i, this.f20678j, matrix);
        this.f20671d.S(matrix, this.f20675h, false);
        float x10 = ((BarLineChartBase) this.f20675h).f(this.f20679k).I / this.f20671d.x();
        float w10 = ((BarLineChartBase) this.f20675h).getXAxis().I / this.f20671d.w();
        float[] fArr = this.f20670c;
        fArr[0] = this.f20672e - (w10 / 2.0f);
        fArr[1] = this.f20673f + (x10 / 2.0f);
        this.f20674g.o(fArr);
        this.f20671d.i0(this.f20670c, matrix);
        this.f20671d.S(matrix, this.f20675h, false);
        ((BarLineChartBase) this.f20675h).p();
        this.f20675h.postInvalidate();
        e(this);
    }
}
