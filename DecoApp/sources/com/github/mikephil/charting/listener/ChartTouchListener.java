package com.github.mikephil.charting.listener;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.highlight.d;

public abstract class ChartTouchListener<T extends Chart<?>> extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

    /* renamed from: f  reason: collision with root package name */
    protected static final int f20681f = 0;

    /* renamed from: g  reason: collision with root package name */
    protected static final int f20682g = 1;

    /* renamed from: h  reason: collision with root package name */
    protected static final int f20683h = 2;

    /* renamed from: i  reason: collision with root package name */
    protected static final int f20684i = 3;

    /* renamed from: j  reason: collision with root package name */
    protected static final int f20685j = 4;

    /* renamed from: k  reason: collision with root package name */
    protected static final int f20686k = 5;

    /* renamed from: l  reason: collision with root package name */
    protected static final int f20687l = 6;

    /* renamed from: a  reason: collision with root package name */
    protected ChartGesture f20688a = ChartGesture.NONE;

    /* renamed from: b  reason: collision with root package name */
    protected int f20689b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected d f20690c;

    /* renamed from: d  reason: collision with root package name */
    protected GestureDetector f20691d;

    /* renamed from: e  reason: collision with root package name */
    protected T f20692e;

    public enum ChartGesture {
        NONE,
        DRAG,
        X_ZOOM,
        Y_ZOOM,
        PINCH_ZOOM,
        ROTATE,
        SINGLE_TAP,
        DOUBLE_TAP,
        LONG_PRESS,
        FLING
    }

    public ChartTouchListener(T t10) {
        this.f20692e = t10;
        this.f20691d = new GestureDetector(t10.getContext(), this);
    }

    protected static float a(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f11;
        float f15 = f12 - f13;
        return (float) Math.sqrt((double) ((f14 * f14) + (f15 * f15)));
    }

    public void b(MotionEvent motionEvent) {
        b onChartGestureListener = this.f20692e.getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.e(motionEvent, this.f20688a);
        }
    }

    public ChartGesture c() {
        return this.f20688a;
    }

    public int d() {
        return this.f20689b;
    }

    /* access modifiers changed from: protected */
    public void e(d dVar, MotionEvent motionEvent) {
        if (dVar == null || dVar.a(this.f20690c)) {
            this.f20692e.F((d) null, true);
            this.f20690c = null;
            return;
        }
        this.f20692e.F(dVar, true);
        this.f20690c = dVar;
    }

    public void f(d dVar) {
        this.f20690c = dVar;
    }

    public void g(MotionEvent motionEvent) {
        b onChartGestureListener = this.f20692e.getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.a(motionEvent, this.f20688a);
        }
    }
}
