package com.github.mikephil.charting.listener;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.github.mikephil.charting.charts.PieRadarChartBase;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import java.util.ArrayList;

public class f extends ChartTouchListener<PieRadarChartBase<?>> {

    /* renamed from: m  reason: collision with root package name */
    private g f20707m = g.c(0.0f, 0.0f);

    /* renamed from: n  reason: collision with root package name */
    private float f20708n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<a> f20709o = new ArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    private long f20710p = 0;

    /* renamed from: q  reason: collision with root package name */
    private float f20711q = 0.0f;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        public long f20712a;

        /* renamed from: b  reason: collision with root package name */
        public float f20713b;

        public a(long j10, float f10) {
            this.f20712a = j10;
            this.f20713b = f10;
        }
    }

    public f(PieRadarChartBase<?> pieRadarChartBase) {
        super(pieRadarChartBase);
    }

    private float h() {
        if (this.f20709o.isEmpty()) {
            return 0.0f;
        }
        boolean z10 = false;
        a aVar = this.f20709o.get(0);
        ArrayList<a> arrayList = this.f20709o;
        a aVar2 = arrayList.get(arrayList.size() - 1);
        a aVar3 = aVar;
        for (int size = this.f20709o.size() - 1; size >= 0; size--) {
            aVar3 = this.f20709o.get(size);
            if (aVar3.f20713b != aVar2.f20713b) {
                break;
            }
        }
        float f10 = ((float) (aVar2.f20712a - aVar.f20712a)) / 1000.0f;
        if (f10 == 0.0f) {
            f10 = 0.1f;
        }
        float f11 = aVar2.f20713b;
        float f12 = aVar3.f20713b;
        if (f11 >= f12) {
            z10 = true;
        }
        if (((double) Math.abs(f11 - f12)) > 270.0d) {
            z10 = !z10;
        }
        float f13 = aVar2.f20713b;
        float f14 = aVar.f20713b;
        if (((double) (f13 - f14)) > 180.0d) {
            aVar.f20713b = (float) (((double) f14) + 360.0d);
        } else if (((double) (f14 - f13)) > 180.0d) {
            aVar2.f20713b = (float) (((double) f13) + 360.0d);
        }
        float abs = Math.abs((aVar2.f20713b - aVar.f20713b) / f10);
        return !z10 ? -abs : abs;
    }

    private void j() {
        this.f20709o.clear();
    }

    private void k(float f10, float f11) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f20709o.add(new a(currentAnimationTimeMillis, ((PieRadarChartBase) this.f20692e).Y(f10, f11)));
        for (int size = this.f20709o.size(); size - 2 > 0 && currentAnimationTimeMillis - this.f20709o.get(0).f20712a > 1000; size--) {
            this.f20709o.remove(0);
        }
    }

    public void i() {
        if (this.f20711q != 0.0f) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f20711q *= ((PieRadarChartBase) this.f20692e).getDragDecelerationFrictionCoef();
            T t10 = this.f20692e;
            ((PieRadarChartBase) t10).setRotationAngle(((PieRadarChartBase) t10).getRotationAngle() + (this.f20711q * (((float) (currentAnimationTimeMillis - this.f20710p)) / 1000.0f)));
            this.f20710p = currentAnimationTimeMillis;
            if (((double) Math.abs(this.f20711q)) >= 0.001d) {
                k.K(this.f20692e);
            } else {
                m();
            }
        }
    }

    public void l(float f10, float f11) {
        this.f20708n = ((PieRadarChartBase) this.f20692e).Y(f10, f11) - ((PieRadarChartBase) this.f20692e).getRawRotationAngle();
    }

    public void m() {
        this.f20711q = 0.0f;
    }

    public void n(float f10, float f11) {
        T t10 = this.f20692e;
        ((PieRadarChartBase) t10).setRotationAngle(((PieRadarChartBase) t10).Y(f10, f11) - this.f20708n);
    }

    public void onLongPress(MotionEvent motionEvent) {
        this.f20688a = ChartTouchListener.ChartGesture.LONG_PRESS;
        b onChartGestureListener = ((PieRadarChartBase) this.f20692e).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.g(motionEvent);
        }
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return true;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        this.f20688a = ChartTouchListener.ChartGesture.SINGLE_TAP;
        b onChartGestureListener = ((PieRadarChartBase) this.f20692e).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.c(motionEvent);
        }
        if (!((PieRadarChartBase) this.f20692e).M()) {
            return false;
        }
        e(((PieRadarChartBase) this.f20692e).x(motionEvent.getX(), motionEvent.getY()), motionEvent);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f20691d.onTouchEvent(motionEvent) && ((PieRadarChartBase) this.f20692e).c0()) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    if (((PieRadarChartBase) this.f20692e).I()) {
                        m();
                        k(x10, y10);
                        float h10 = h();
                        this.f20711q = h10;
                        if (h10 != 0.0f) {
                            this.f20710p = AnimationUtils.currentAnimationTimeMillis();
                            k.K(this.f20692e);
                        }
                    }
                    ((PieRadarChartBase) this.f20692e).w();
                    this.f20689b = 0;
                } else if (action == 2) {
                    if (((PieRadarChartBase) this.f20692e).I()) {
                        k(x10, y10);
                    }
                    if (this.f20689b == 0) {
                        g gVar = this.f20707m;
                        if (ChartTouchListener.a(x10, gVar.f20847c, y10, gVar.f20848d) > k.e(8.0f)) {
                            this.f20688a = ChartTouchListener.ChartGesture.ROTATE;
                            this.f20689b = 6;
                            ((PieRadarChartBase) this.f20692e).t();
                        }
                    }
                    if (this.f20689b == 6) {
                        n(x10, y10);
                        ((PieRadarChartBase) this.f20692e).invalidate();
                    }
                }
                b(motionEvent);
            } else {
                g(motionEvent);
                m();
                j();
                if (((PieRadarChartBase) this.f20692e).I()) {
                    k(x10, y10);
                }
                l(x10, y10);
                g gVar2 = this.f20707m;
                gVar2.f20847c = x10;
                gVar2.f20848d = y10;
            }
        }
        return true;
    }
}
