package com.github.mikephil.charting.jobs;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.h;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;

@SuppressLint({"NewApi"})
public class c extends b implements Animator.AnimatorListener {

    /* renamed from: t  reason: collision with root package name */
    private static h<c> f20661t;

    /* renamed from: m  reason: collision with root package name */
    protected float f20662m;

    /* renamed from: n  reason: collision with root package name */
    protected float f20663n;

    /* renamed from: o  reason: collision with root package name */
    protected float f20664o;

    /* renamed from: p  reason: collision with root package name */
    protected float f20665p;

    /* renamed from: q  reason: collision with root package name */
    protected YAxis f20666q;

    /* renamed from: r  reason: collision with root package name */
    protected float f20667r;

    /* renamed from: s  reason: collision with root package name */
    protected Matrix f20668s = new Matrix();

    static {
        c cVar = r0;
        c cVar2 = new c((l) null, (View) null, (i) null, (YAxis) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0);
        f20661t = h.a(8, cVar);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @SuppressLint({"NewApi"})
    public c(l lVar, View view, i iVar, YAxis yAxis, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, long j10) {
        super(lVar, f11, f12, iVar, view, f13, f14, j10);
        this.f20664o = f15;
        this.f20665p = f16;
        this.f20662m = f17;
        this.f20663n = f18;
        this.f20657i.addListener(this);
        this.f20666q = yAxis;
        this.f20667r = f10;
    }

    public static c j(l lVar, View view, i iVar, YAxis yAxis, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, long j10) {
        c b10 = f20661t.b();
        b10.f20671d = lVar;
        b10.f20672e = f11;
        b10.f20673f = f12;
        b10.f20674g = iVar;
        b10.f20675h = view;
        b10.f20659k = f13;
        b10.f20660l = f14;
        b10.f20666q = yAxis;
        b10.f20667r = f10;
        b10.h();
        b10.f20657i.setDuration(j10);
        return b10;
    }

    /* access modifiers changed from: protected */
    public h.a a() {
        return new c((l) null, (View) null, (i) null, (YAxis) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0);
    }

    public void g() {
    }

    public void onAnimationCancel(Animator animator) {
    }

    public void onAnimationEnd(Animator animator) {
        ((BarLineChartBase) this.f20675h).p();
        this.f20675h.postInvalidate();
    }

    public void onAnimationRepeat(Animator animator) {
    }

    public void onAnimationStart(Animator animator) {
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f10 = this.f20659k;
        float f11 = this.f20658j;
        float f12 = f10 + ((this.f20672e - f10) * f11);
        float f13 = this.f20660l;
        float f14 = f13 + ((this.f20673f - f13) * f11);
        Matrix matrix = this.f20668s;
        this.f20671d.g0(f12, f14, matrix);
        this.f20671d.S(matrix, this.f20675h, false);
        float x10 = this.f20666q.I / this.f20671d.x();
        float w10 = this.f20667r / this.f20671d.w();
        float[] fArr = this.f20670c;
        float f15 = this.f20662m;
        float f16 = this.f20658j;
        fArr[0] = f15 + (((this.f20664o - (w10 / 2.0f)) - f15) * f16);
        float f17 = this.f20663n;
        fArr[1] = f17 + (((this.f20665p + (x10 / 2.0f)) - f17) * f16);
        this.f20674g.o(fArr);
        this.f20671d.i0(this.f20670c, matrix);
        this.f20671d.S(matrix, this.f20675h, true);
    }
}
