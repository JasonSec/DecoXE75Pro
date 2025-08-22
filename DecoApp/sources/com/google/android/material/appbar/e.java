package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;

abstract class e<V extends View> extends g<V> {

    /* renamed from: p  reason: collision with root package name */
    private static final int f22657p = -1;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Runnable f22658i;

    /* renamed from: j  reason: collision with root package name */
    OverScroller f22659j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f22660k;

    /* renamed from: l  reason: collision with root package name */
    private int f22661l = -1;

    /* renamed from: m  reason: collision with root package name */
    private int f22662m;

    /* renamed from: n  reason: collision with root package name */
    private int f22663n = -1;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private VelocityTracker f22664o;

    private class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final CoordinatorLayout f22665a;

        /* renamed from: b  reason: collision with root package name */
        private final V f22666b;

        a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f22665a = coordinatorLayout;
            this.f22666b = v10;
        }

        public void run() {
            OverScroller overScroller;
            if (this.f22666b != null && (overScroller = e.this.f22659j) != null) {
                if (overScroller.computeScrollOffset()) {
                    e eVar = e.this;
                    eVar.a0(this.f22665a, this.f22666b, eVar.f22659j.getCurrY());
                    ViewCompat.p1(this.f22666b, this);
                    return;
                }
                e.this.Y(this.f22665a, this.f22666b);
            }
        }
    }

    public e() {
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void T() {
        if (this.f22664o == null) {
            this.f22664o = VelocityTracker.obtain();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008c A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean H(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r12, @androidx.annotation.NonNull V r13, @androidx.annotation.NonNull android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L_0x004e
            r4 = 2
            if (r0 == r4) goto L_0x002d
            r12 = 3
            if (r0 == r12) goto L_0x0072
            r12 = 6
            if (r0 == r12) goto L_0x0013
            goto L_0x004c
        L_0x0013:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L_0x001b
            r12 = r2
            goto L_0x001c
        L_0x001b:
            r12 = r3
        L_0x001c:
            int r13 = r14.getPointerId(r12)
            r11.f22661l = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.f22662m = r12
            goto L_0x004c
        L_0x002d:
            int r0 = r11.f22661l
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L_0x0036
            return r3
        L_0x0036:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.f22662m
            int r7 = r1 - r0
            r11.f22662m = r0
            int r8 = r11.V(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.Z(r5, r6, r7, r8, r9)
        L_0x004c:
            r12 = r3
            goto L_0x0081
        L_0x004e:
            android.view.VelocityTracker r0 = r11.f22664o
            if (r0 == 0) goto L_0x0072
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f22664o
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f22664o
            int r4 = r11.f22661l
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.W(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.U(r6, r7, r8, r9, r10)
            r12 = r2
            goto L_0x0073
        L_0x0072:
            r12 = r3
        L_0x0073:
            r11.f22660k = r3
            r11.f22661l = r1
            android.view.VelocityTracker r13 = r11.f22664o
            if (r13 == 0) goto L_0x0081
            r13.recycle()
            r13 = 0
            r11.f22664o = r13
        L_0x0081:
            android.view.VelocityTracker r13 = r11.f22664o
            if (r13 == 0) goto L_0x0088
            r13.addMovement(r14)
        L_0x0088:
            boolean r13 = r11.f22660k
            if (r13 != 0) goto L_0x0090
            if (r12 == 0) goto L_0x008f
            goto L_0x0090
        L_0x008f:
            r2 = r3
        L_0x0090:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.e.H(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean S(V v10) {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final boolean U(CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10, int i11, float f10) {
        V v11 = v10;
        Runnable runnable = this.f22658i;
        if (runnable != null) {
            v10.removeCallbacks(runnable);
            this.f22658i = null;
        }
        if (this.f22659j == null) {
            this.f22659j = new OverScroller(v10.getContext());
        }
        this.f22659j.fling(0, K(), 0, Math.round(f10), 0, 0, i10, i11);
        if (this.f22659j.computeScrollOffset()) {
            CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
            a aVar = new a(coordinatorLayout, v10);
            this.f22658i = aVar;
            ViewCompat.p1(v10, aVar);
            return true;
        }
        CoordinatorLayout coordinatorLayout3 = coordinatorLayout;
        Y(coordinatorLayout, v10);
        return false;
    }

    /* access modifiers changed from: package-private */
    public int V(@NonNull V v10) {
        return -v10.getHeight();
    }

    /* access modifiers changed from: package-private */
    public int W(@NonNull V v10) {
        return v10.getHeight();
    }

    /* access modifiers changed from: package-private */
    public int X() {
        return K();
    }

    /* access modifiers changed from: package-private */
    public void Y(CoordinatorLayout coordinatorLayout, V v10) {
    }

    /* access modifiers changed from: package-private */
    public final int Z(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        return b0(coordinatorLayout, v10, X() - i10, i11, i12);
    }

    /* access modifiers changed from: package-private */
    public int a0(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        return b0(coordinatorLayout, v10, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* access modifiers changed from: package-private */
    public int b0(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int e10;
        int K = K();
        if (i11 == 0 || K < i11 || K > i12 || K == (e10 = x.a.e(i10, i11, i12))) {
            return 0;
        }
        Q(e10);
        return K - e10;
    }

    public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f22663n < 0) {
            this.f22663n = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f22660k) {
            int i10 = this.f22661l;
            if (i10 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y10 - this.f22662m) > this.f22663n) {
                this.f22662m = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f22661l = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = S(v10) && coordinatorLayout.D(v10, x10, y11);
            this.f22660k = z10;
            if (z10) {
                this.f22662m = y11;
                this.f22661l = motionEvent.getPointerId(0);
                T();
                OverScroller overScroller = this.f22659j;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f22659j.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f22664o;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
