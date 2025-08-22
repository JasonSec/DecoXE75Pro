package com.github.mikephil.charting.listener;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.c;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import m2.b;
import m2.e;

public class a extends ChartTouchListener<BarLineChartBase<? extends c<? extends b<? extends Entry>>>> {

    /* renamed from: m  reason: collision with root package name */
    private Matrix f20693m = new Matrix();

    /* renamed from: n  reason: collision with root package name */
    private Matrix f20694n = new Matrix();

    /* renamed from: o  reason: collision with root package name */
    private g f20695o = g.c(0.0f, 0.0f);

    /* renamed from: p  reason: collision with root package name */
    private g f20696p = g.c(0.0f, 0.0f);

    /* renamed from: q  reason: collision with root package name */
    private float f20697q = 1.0f;

    /* renamed from: r  reason: collision with root package name */
    private float f20698r = 1.0f;

    /* renamed from: s  reason: collision with root package name */
    private float f20699s = 1.0f;

    /* renamed from: t  reason: collision with root package name */
    private e f20700t;

    /* renamed from: u  reason: collision with root package name */
    private VelocityTracker f20701u;

    /* renamed from: v  reason: collision with root package name */
    private long f20702v = 0;

    /* renamed from: w  reason: collision with root package name */
    private g f20703w = g.c(0.0f, 0.0f);

    /* renamed from: x  reason: collision with root package name */
    private g f20704x = g.c(0.0f, 0.0f);

    /* renamed from: y  reason: collision with root package name */
    private float f20705y;

    /* renamed from: z  reason: collision with root package name */
    private float f20706z;

    public a(BarLineChartBase<? extends c<? extends b<? extends Entry>>> barLineChartBase, Matrix matrix, float f10) {
        super(barLineChartBase);
        this.f20693m = matrix;
        this.f20705y = k.e(f10);
        this.f20706z = k.e(3.5f);
    }

    private static float k(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getX(0) - motionEvent.getX(1));
    }

    private static float l(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getY(0) - motionEvent.getY(1));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r0 = r2.f20700t;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean m() {
        /*
            r2 = this;
            m2.e r0 = r2.f20700t
            if (r0 != 0) goto L_0x000e
            T r0 = r2.f20692e
            com.github.mikephil.charting.charts.BarLineChartBase r0 = (com.github.mikephil.charting.charts.BarLineChartBase) r0
            boolean r0 = r0.m0()
            if (r0 != 0) goto L_0x0020
        L_0x000e:
            m2.e r0 = r2.f20700t
            if (r0 == 0) goto L_0x0022
            T r1 = r2.f20692e
            com.github.mikephil.charting.charts.BarLineChartBase r1 = (com.github.mikephil.charting.charts.BarLineChartBase) r1
            com.github.mikephil.charting.components.YAxis$AxisDependency r0 = r0.U()
            boolean r0 = r1.d(r0)
            if (r0 == 0) goto L_0x0022
        L_0x0020:
            r0 = 1
            goto L_0x0023
        L_0x0022:
            r0 = 0
        L_0x0023:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.listener.a.m():boolean");
    }

    private static void n(g gVar, MotionEvent motionEvent) {
        gVar.f20847c = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
        gVar.f20848d = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
    }

    private void o(MotionEvent motionEvent, float f10, float f11) {
        this.f20688a = ChartTouchListener.ChartGesture.DRAG;
        this.f20693m.set(this.f20694n);
        b onChartGestureListener = ((BarLineChartBase) this.f20692e).getOnChartGestureListener();
        if (m()) {
            if (this.f20692e instanceof HorizontalBarChart) {
                f10 = -f10;
            } else {
                f11 = -f11;
            }
        }
        this.f20693m.postTranslate(f10, f11);
        if (onChartGestureListener != null) {
            onChartGestureListener.d(motionEvent, f10, f11);
        }
    }

    private void p(MotionEvent motionEvent) {
        d x10 = ((BarLineChartBase) this.f20692e).x(motionEvent.getX(), motionEvent.getY());
        if (x10 != null && !x10.a(this.f20690c)) {
            this.f20690c = x10;
            ((BarLineChartBase) this.f20692e).F(x10, true);
        }
    }

    private void q(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() >= 2) {
            b onChartGestureListener = ((BarLineChartBase) this.f20692e).getOnChartGestureListener();
            float t10 = t(motionEvent);
            if (t10 > this.f20706z) {
                g gVar = this.f20696p;
                g j10 = j(gVar.f20847c, gVar.f20848d);
                l viewPortHandler = ((BarLineChartBase) this.f20692e).getViewPortHandler();
                int i10 = this.f20689b;
                boolean z10 = true;
                float f10 = 1.0f;
                if (i10 == 4) {
                    this.f20688a = ChartTouchListener.ChartGesture.PINCH_ZOOM;
                    float f11 = t10 / this.f20699s;
                    if (f11 >= 1.0f) {
                        z10 = false;
                    }
                    boolean c10 = z10 ? viewPortHandler.c() : viewPortHandler.a();
                    boolean d10 = z10 ? viewPortHandler.d() : viewPortHandler.b();
                    float f12 = ((BarLineChartBase) this.f20692e).y0() ? f11 : 1.0f;
                    if (((BarLineChartBase) this.f20692e).z0()) {
                        f10 = f11;
                    }
                    if (d10 || c10) {
                        this.f20693m.set(this.f20694n);
                        this.f20693m.postScale(f12, f10, j10.f20847c, j10.f20848d);
                        if (onChartGestureListener != null) {
                            onChartGestureListener.f(motionEvent, f12, f10);
                        }
                    }
                } else if (i10 == 2 && ((BarLineChartBase) this.f20692e).y0()) {
                    this.f20688a = ChartTouchListener.ChartGesture.X_ZOOM;
                    float k10 = k(motionEvent) / this.f20697q;
                    if (k10 >= 1.0f) {
                        z10 = false;
                    }
                    if (z10 ? viewPortHandler.c() : viewPortHandler.a()) {
                        this.f20693m.set(this.f20694n);
                        this.f20693m.postScale(k10, 1.0f, j10.f20847c, j10.f20848d);
                        if (onChartGestureListener != null) {
                            onChartGestureListener.f(motionEvent, k10, 1.0f);
                        }
                    }
                } else if (this.f20689b == 3 && ((BarLineChartBase) this.f20692e).z0()) {
                    this.f20688a = ChartTouchListener.ChartGesture.Y_ZOOM;
                    float l10 = l(motionEvent) / this.f20698r;
                    if (l10 >= 1.0f) {
                        z10 = false;
                    }
                    if (z10 ? viewPortHandler.d() : viewPortHandler.b()) {
                        this.f20693m.set(this.f20694n);
                        this.f20693m.postScale(1.0f, l10, j10.f20847c, j10.f20848d);
                        if (onChartGestureListener != null) {
                            onChartGestureListener.f(motionEvent, 1.0f, l10);
                        }
                    }
                }
                g.h(j10);
            }
        }
    }

    private void r(MotionEvent motionEvent) {
        this.f20694n.set(this.f20693m);
        this.f20695o.f20847c = motionEvent.getX();
        this.f20695o.f20848d = motionEvent.getY();
        this.f20700t = ((BarLineChartBase) this.f20692e).f0(motionEvent.getX(), motionEvent.getY());
    }

    private static float t(MotionEvent motionEvent) {
        float x10 = motionEvent.getX(0) - motionEvent.getX(1);
        float y10 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((double) ((x10 * x10) + (y10 * y10)));
    }

    public void h() {
        g gVar = this.f20704x;
        float f10 = 0.0f;
        if (gVar.f20847c != 0.0f || gVar.f20848d != 0.0f) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f20704x.f20847c *= ((BarLineChartBase) this.f20692e).getDragDecelerationFrictionCoef();
            this.f20704x.f20848d *= ((BarLineChartBase) this.f20692e).getDragDecelerationFrictionCoef();
            float f11 = ((float) (currentAnimationTimeMillis - this.f20702v)) / 1000.0f;
            g gVar2 = this.f20704x;
            float f12 = gVar2.f20847c * f11;
            float f13 = gVar2.f20848d * f11;
            g gVar3 = this.f20703w;
            float f14 = gVar3.f20847c + f12;
            gVar3.f20847c = f14;
            float f15 = gVar3.f20848d + f13;
            gVar3.f20848d = f15;
            MotionEvent obtain = MotionEvent.obtain(currentAnimationTimeMillis, currentAnimationTimeMillis, 2, f14, f15, 0);
            float f16 = ((BarLineChartBase) this.f20692e).r0() ? this.f20703w.f20847c - this.f20695o.f20847c : 0.0f;
            if (((BarLineChartBase) this.f20692e).s0()) {
                f10 = this.f20703w.f20848d - this.f20695o.f20848d;
            }
            o(obtain, f16, f10);
            obtain.recycle();
            this.f20693m = ((BarLineChartBase) this.f20692e).getViewPortHandler().S(this.f20693m, this.f20692e, false);
            this.f20702v = currentAnimationTimeMillis;
            if (((double) Math.abs(this.f20704x.f20847c)) >= 0.01d || ((double) Math.abs(this.f20704x.f20848d)) >= 0.01d) {
                k.K(this.f20692e);
                return;
            }
            ((BarLineChartBase) this.f20692e).p();
            ((BarLineChartBase) this.f20692e).postInvalidate();
            u();
        }
    }

    public Matrix i() {
        return this.f20693m;
    }

    public g j(float f10, float f11) {
        l viewPortHandler = ((BarLineChartBase) this.f20692e).getViewPortHandler();
        return g.c(f10 - viewPortHandler.P(), m() ? -(f11 - viewPortHandler.R()) : -((((float) ((BarLineChartBase) this.f20692e).getMeasuredHeight()) - f11) - viewPortHandler.O()));
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        this.f20688a = ChartTouchListener.ChartGesture.DOUBLE_TAP;
        b onChartGestureListener = ((BarLineChartBase) this.f20692e).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.h(motionEvent);
        }
        if (((BarLineChartBase) this.f20692e).p0() && ((c) ((BarLineChartBase) this.f20692e).getData()).r() > 0) {
            g j10 = j(motionEvent.getX(), motionEvent.getY());
            T t10 = this.f20692e;
            BarLineChartBase barLineChartBase = (BarLineChartBase) t10;
            float f10 = 1.4f;
            float f11 = ((BarLineChartBase) t10).y0() ? 1.4f : 1.0f;
            if (!((BarLineChartBase) this.f20692e).z0()) {
                f10 = 1.0f;
            }
            barLineChartBase.I0(f11, f10, j10.f20847c, j10.f20848d);
            if (((BarLineChartBase) this.f20692e).N()) {
                Log.i("BarlineChartTouch", "Double-Tap, Zooming In, x: " + j10.f20847c + ", y: " + j10.f20848d);
            }
            g.h(j10);
        }
        return super.onDoubleTap(motionEvent);
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.f20688a = ChartTouchListener.ChartGesture.FLING;
        b onChartGestureListener = ((BarLineChartBase) this.f20692e).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.b(motionEvent, motionEvent2, f10, f11);
        }
        return super.onFling(motionEvent, motionEvent2, f10, f11);
    }

    public void onLongPress(MotionEvent motionEvent) {
        this.f20688a = ChartTouchListener.ChartGesture.LONG_PRESS;
        b onChartGestureListener = ((BarLineChartBase) this.f20692e).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.g(motionEvent);
        }
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        this.f20688a = ChartTouchListener.ChartGesture.SINGLE_TAP;
        b onChartGestureListener = ((BarLineChartBase) this.f20692e).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.c(motionEvent);
        }
        if (!((BarLineChartBase) this.f20692e).M()) {
            return false;
        }
        e(((BarLineChartBase) this.f20692e).x(motionEvent.getX(), motionEvent.getY()), motionEvent);
        return super.onSingleTapUp(motionEvent);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (this.f20701u == null) {
            this.f20701u = VelocityTracker.obtain();
        }
        this.f20701u.addMovement(motionEvent);
        int i10 = 3;
        if (motionEvent.getActionMasked() == 3 && (velocityTracker = this.f20701u) != null) {
            velocityTracker.recycle();
            this.f20701u = null;
        }
        if (this.f20689b == 0) {
            this.f20691d.onTouchEvent(motionEvent);
        }
        if (!((BarLineChartBase) this.f20692e).q0() && !((BarLineChartBase) this.f20692e).y0() && !((BarLineChartBase) this.f20692e).z0()) {
            return true;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            boolean z10 = false;
            if (action == 1) {
                VelocityTracker velocityTracker2 = this.f20701u;
                int pointerId = motionEvent.getPointerId(0);
                velocityTracker2.computeCurrentVelocity(1000, (float) k.x());
                float yVelocity = velocityTracker2.getYVelocity(pointerId);
                float xVelocity = velocityTracker2.getXVelocity(pointerId);
                if ((Math.abs(xVelocity) > ((float) k.y()) || Math.abs(yVelocity) > ((float) k.y())) && this.f20689b == 1 && ((BarLineChartBase) this.f20692e).I()) {
                    u();
                    this.f20702v = AnimationUtils.currentAnimationTimeMillis();
                    this.f20703w.f20847c = motionEvent.getX();
                    this.f20703w.f20848d = motionEvent.getY();
                    g gVar = this.f20704x;
                    gVar.f20847c = xVelocity;
                    gVar.f20848d = yVelocity;
                    k.K(this.f20692e);
                }
                int i11 = this.f20689b;
                if (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5) {
                    ((BarLineChartBase) this.f20692e).p();
                    ((BarLineChartBase) this.f20692e).postInvalidate();
                }
                this.f20689b = 0;
                ((BarLineChartBase) this.f20692e).w();
                VelocityTracker velocityTracker3 = this.f20701u;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f20701u = null;
                }
            } else if (action == 2) {
                int i12 = this.f20689b;
                if (i12 == 1) {
                    ((BarLineChartBase) this.f20692e).t();
                    float f10 = 0.0f;
                    float x10 = ((BarLineChartBase) this.f20692e).r0() ? motionEvent.getX() - this.f20695o.f20847c : 0.0f;
                    if (((BarLineChartBase) this.f20692e).s0()) {
                        f10 = motionEvent.getY() - this.f20695o.f20848d;
                    }
                    o(motionEvent, x10, f10);
                } else if (i12 == 2 || i12 == 3 || i12 == 4) {
                    ((BarLineChartBase) this.f20692e).t();
                    if (((BarLineChartBase) this.f20692e).y0() || ((BarLineChartBase) this.f20692e).z0()) {
                        q(motionEvent);
                    }
                } else if (i12 == 0 && Math.abs(ChartTouchListener.a(motionEvent.getX(), this.f20695o.f20847c, motionEvent.getY(), this.f20695o.f20848d)) > this.f20705y && ((BarLineChartBase) this.f20692e).q0()) {
                    if (!((BarLineChartBase) this.f20692e).u0() || !((BarLineChartBase) this.f20692e).l0()) {
                        z10 = true;
                    }
                    if (z10) {
                        float abs = Math.abs(motionEvent.getX() - this.f20695o.f20847c);
                        float abs2 = Math.abs(motionEvent.getY() - this.f20695o.f20848d);
                        if ((((BarLineChartBase) this.f20692e).r0() || abs2 >= abs) && (((BarLineChartBase) this.f20692e).s0() || abs2 <= abs)) {
                            this.f20688a = ChartTouchListener.ChartGesture.DRAG;
                            this.f20689b = 1;
                        }
                    } else if (((BarLineChartBase) this.f20692e).v0()) {
                        this.f20688a = ChartTouchListener.ChartGesture.DRAG;
                        if (((BarLineChartBase) this.f20692e).v0()) {
                            p(motionEvent);
                        }
                    }
                }
            } else if (action == 3) {
                this.f20689b = 0;
            } else if (action != 5) {
                if (action == 6) {
                    k.M(motionEvent, this.f20701u);
                    this.f20689b = 5;
                }
            } else if (motionEvent.getPointerCount() >= 2) {
                ((BarLineChartBase) this.f20692e).t();
                r(motionEvent);
                this.f20697q = k(motionEvent);
                this.f20698r = l(motionEvent);
                float t10 = t(motionEvent);
                this.f20699s = t10;
                if (t10 > 10.0f) {
                    if (((BarLineChartBase) this.f20692e).x0()) {
                        this.f20689b = 4;
                    } else {
                        if (((BarLineChartBase) this.f20692e).y0() == ((BarLineChartBase) this.f20692e).z0() ? this.f20697q > this.f20698r : ((BarLineChartBase) this.f20692e).y0()) {
                            i10 = 2;
                        }
                        this.f20689b = i10;
                    }
                }
                n(this.f20696p, motionEvent);
            }
            b(motionEvent);
        } else {
            g(motionEvent);
            u();
            r(motionEvent);
        }
        this.f20693m = ((BarLineChartBase) this.f20692e).getViewPortHandler().S(this.f20693m, this.f20692e, true);
        return true;
    }

    public void s(float f10) {
        this.f20705y = k.e(f10);
    }

    public void u() {
        g gVar = this.f20704x;
        gVar.f20847c = 0.0f;
        gVar.f20848d = 0.0f;
    }
}
