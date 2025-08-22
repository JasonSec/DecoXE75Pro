package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

public class d {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 1;
    public static final int D = 2;
    public static final int E = 4;
    public static final int F = 8;
    public static final int G = 15;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 3;
    private static final int K = 20;
    private static final int L = 256;
    private static final int M = 600;
    private static final Interpolator N = new a();

    /* renamed from: x  reason: collision with root package name */
    private static final String f10179x = "ViewDragHelper";

    /* renamed from: y  reason: collision with root package name */
    public static final int f10180y = -1;

    /* renamed from: z  reason: collision with root package name */
    public static final int f10181z = 0;

    /* renamed from: a  reason: collision with root package name */
    private int f10182a;

    /* renamed from: b  reason: collision with root package name */
    private int f10183b;

    /* renamed from: c  reason: collision with root package name */
    private int f10184c = -1;

    /* renamed from: d  reason: collision with root package name */
    private float[] f10185d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f10186e;

    /* renamed from: f  reason: collision with root package name */
    private float[] f10187f;

    /* renamed from: g  reason: collision with root package name */
    private float[] f10188g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f10189h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f10190i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f10191j;

    /* renamed from: k  reason: collision with root package name */
    private int f10192k;

    /* renamed from: l  reason: collision with root package name */
    private VelocityTracker f10193l;

    /* renamed from: m  reason: collision with root package name */
    private float f10194m;

    /* renamed from: n  reason: collision with root package name */
    private float f10195n;

    /* renamed from: o  reason: collision with root package name */
    private int f10196o;

    /* renamed from: p  reason: collision with root package name */
    private final int f10197p;

    /* renamed from: q  reason: collision with root package name */
    private int f10198q;

    /* renamed from: r  reason: collision with root package name */
    private OverScroller f10199r;

    /* renamed from: s  reason: collision with root package name */
    private final c f10200s;

    /* renamed from: t  reason: collision with root package name */
    private View f10201t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f10202u;

    /* renamed from: v  reason: collision with root package name */
    private final ViewGroup f10203v;

    /* renamed from: w  reason: collision with root package name */
    private final Runnable f10204w = new b();

    class a implements Interpolator {
        a() {
        }

        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            d.this.R(0);
        }
    }

    public static abstract class c {
        public int a(@NonNull View view, int i10, int i11) {
            return 0;
        }

        public int b(@NonNull View view, int i10, int i11) {
            return 0;
        }

        public int c(int i10) {
            return i10;
        }

        public int d(@NonNull View view) {
            return 0;
        }

        public int e(@NonNull View view) {
            return 0;
        }

        public void f(int i10, int i11) {
        }

        public boolean g(int i10) {
            return false;
        }

        public void h(int i10, int i11) {
        }

        public void i(@NonNull View view, int i10) {
        }

        public void j(int i10) {
        }

        public void k(@NonNull View view, int i10, int i11, @Px int i12, @Px int i13) {
        }

        public void l(@NonNull View view, float f10, float f11) {
        }

        public abstract boolean m(@NonNull View view, int i10);
    }

    private d(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (cVar != null) {
            this.f10203v = viewGroup;
            this.f10200s = cVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f10197p = i10;
            this.f10196o = i10;
            this.f10183b = viewConfiguration.getScaledTouchSlop();
            this.f10194m = (float) viewConfiguration.getScaledMaximumFlingVelocity();
            this.f10195n = (float) viewConfiguration.getScaledMinimumFlingVelocity();
            this.f10199r = new OverScroller(context, N);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    private int C(int i10, int i11) {
        int i12 = i10 < this.f10203v.getLeft() + this.f10196o ? 1 : 0;
        if (i11 < this.f10203v.getTop() + this.f10196o) {
            i12 |= 4;
        }
        if (i10 > this.f10203v.getRight() - this.f10196o) {
            i12 |= 2;
        }
        return i11 > this.f10203v.getBottom() - this.f10196o ? i12 | 8 : i12;
    }

    private boolean K(int i10) {
        if (J(i10)) {
            return true;
        }
        Log.e(f10179x, "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void N() {
        this.f10193l.computeCurrentVelocity(1000, this.f10194m);
        r(i(this.f10193l.getXVelocity(this.f10184c), this.f10195n, this.f10194m), i(this.f10193l.getYVelocity(this.f10184c), this.f10195n, this.f10194m));
    }

    private void O(float f10, float f11, int i10) {
        boolean e10 = e(f10, f11, i10, 1);
        if (e(f11, f10, i10, 4)) {
            e10 |= true;
        }
        if (e(f10, f11, i10, 2)) {
            e10 |= true;
        }
        if (e(f11, f10, i10, 8)) {
            e10 |= true;
        }
        if (e10) {
            int[] iArr = this.f10190i;
            iArr[i10] = iArr[i10] | e10;
            this.f10200s.f(e10 ? 1 : 0, i10);
        }
    }

    private void P(float f10, float f11, int i10) {
        u(i10);
        float[] fArr = this.f10185d;
        this.f10187f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f10186e;
        this.f10188g[i10] = f11;
        fArr2[i10] = f11;
        this.f10189h[i10] = C((int) f10, (int) f11);
        this.f10192k |= 1 << i10;
    }

    private void Q(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (K(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f10187f[pointerId] = x10;
                this.f10188g[pointerId] = y10;
            }
        }
    }

    private boolean e(float f10, float f11, int i10, int i11) {
        float abs = Math.abs(f10);
        float abs2 = Math.abs(f11);
        if ((this.f10189h[i10] & i11) != i11 || (this.f10198q & i11) == 0 || (this.f10191j[i10] & i11) == i11 || (this.f10190i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f10183b;
        if (abs <= ((float) i12) && abs2 <= ((float) i12)) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f10200s.g(i11)) {
            return (this.f10190i[i10] & i11) == 0 && abs > ((float) this.f10183b);
        }
        int[] iArr = this.f10191j;
        iArr[i10] = iArr[i10] | i11;
        return false;
    }

    private boolean h(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f10200s.d(view) > 0;
        boolean z11 = this.f10200s.e(view) > 0;
        if (!z10 || !z11) {
            return z10 ? Math.abs(f10) > ((float) this.f10183b) : z11 && Math.abs(f11) > ((float) this.f10183b);
        }
        int i10 = this.f10183b;
        return (f10 * f10) + (f11 * f11) > ((float) (i10 * i10));
    }

    private float i(float f10, float f11, float f12) {
        float abs = Math.abs(f10);
        if (abs < f11) {
            return 0.0f;
        }
        return abs > f12 ? f10 > 0.0f ? f12 : -f12 : f10;
    }

    private int j(int i10, int i11, int i12) {
        int abs = Math.abs(i10);
        if (abs < i11) {
            return 0;
        }
        return abs > i12 ? i10 > 0 ? i12 : -i12 : i10;
    }

    private void k() {
        float[] fArr = this.f10185d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f10186e, 0.0f);
            Arrays.fill(this.f10187f, 0.0f);
            Arrays.fill(this.f10188g, 0.0f);
            Arrays.fill(this.f10189h, 0);
            Arrays.fill(this.f10190i, 0);
            Arrays.fill(this.f10191j, 0);
            this.f10192k = 0;
        }
    }

    private void l(int i10) {
        if (this.f10185d != null && J(i10)) {
            this.f10185d[i10] = 0.0f;
            this.f10186e[i10] = 0.0f;
            this.f10187f[i10] = 0.0f;
            this.f10188g[i10] = 0.0f;
            this.f10189h[i10] = 0;
            this.f10190i[i10] = 0;
            this.f10191j[i10] = 0;
            this.f10192k = (~(1 << i10)) & this.f10192k;
        }
    }

    private int m(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f10203v.getWidth();
        float f10 = (float) (width / 2);
        float s10 = f10 + (s(Math.min(1.0f, ((float) Math.abs(i10)) / ((float) width))) * f10);
        int abs = Math.abs(i11);
        return Math.min(abs > 0 ? Math.round(Math.abs(s10 / ((float) abs)) * 1000.0f) * 4 : (int) (((((float) Math.abs(i10)) / ((float) i12)) + 1.0f) * 256.0f), 600);
    }

    private int n(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int j10 = j(i12, (int) this.f10195n, (int) this.f10194m);
        int j11 = j(i13, (int) this.f10195n, (int) this.f10194m);
        int abs = Math.abs(i10);
        int abs2 = Math.abs(i11);
        int abs3 = Math.abs(j10);
        int abs4 = Math.abs(j11);
        int i14 = abs3 + abs4;
        int i15 = abs + abs2;
        if (j10 != 0) {
            f11 = (float) abs3;
            f10 = (float) i14;
        } else {
            f11 = (float) abs;
            f10 = (float) i15;
        }
        float f14 = f11 / f10;
        if (j11 != 0) {
            f13 = (float) abs4;
            f12 = (float) i14;
        } else {
            f13 = (float) abs2;
            f12 = (float) i15;
        }
        float f15 = f13 / f12;
        return (int) ((((float) m(i10, j10, this.f10200s.d(view))) * f14) + (((float) m(i11, j11, this.f10200s.e(view))) * f15));
    }

    public static d p(@NonNull ViewGroup viewGroup, float f10, @NonNull c cVar) {
        d q10 = q(viewGroup, cVar);
        q10.f10183b = (int) (((float) q10.f10183b) * (1.0f / f10));
        return q10;
    }

    public static d q(@NonNull ViewGroup viewGroup, @NonNull c cVar) {
        return new d(viewGroup.getContext(), viewGroup, cVar);
    }

    private void r(float f10, float f11) {
        this.f10202u = true;
        this.f10200s.l(this.f10201t, f10, f11);
        this.f10202u = false;
        if (this.f10182a == 1) {
            R(0);
        }
    }

    private float s(float f10) {
        return (float) Math.sin((double) ((f10 - 0.5f) * 0.47123894f));
    }

    private void t(int i10, int i11, int i12, int i13) {
        int left = this.f10201t.getLeft();
        int top = this.f10201t.getTop();
        if (i12 != 0) {
            i10 = this.f10200s.a(this.f10201t, i10, i12);
            ViewCompat.e1(this.f10201t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f10200s.b(this.f10201t, i11, i13);
            ViewCompat.f1(this.f10201t, i11 - top);
        }
        int i15 = i11;
        if (i12 != 0 || i13 != 0) {
            this.f10200s.k(this.f10201t, i14, i15, i14 - left, i15 - top);
        }
    }

    private void u(int i10) {
        float[] fArr = this.f10185d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f10186e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f10187f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f10188g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f10189h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f10190i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f10191j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f10185d = fArr2;
            this.f10186e = fArr3;
            this.f10187f = fArr4;
            this.f10188g = fArr5;
            this.f10189h = iArr;
            this.f10190i = iArr2;
            this.f10191j = iArr3;
        }
    }

    private boolean x(int i10, int i11, int i12, int i13) {
        int left = this.f10201t.getLeft();
        int top = this.f10201t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f10199r.abortAnimation();
            R(0);
            return false;
        }
        this.f10199r.startScroll(left, top, i14, i15, n(this.f10201t, i14, i15, i12, i13));
        R(2);
        return true;
    }

    @Px
    public int A() {
        return this.f10197p;
    }

    @Px
    public int B() {
        return this.f10196o;
    }

    public float D() {
        return this.f10195n;
    }

    @Px
    public int E() {
        return this.f10183b;
    }

    public int F() {
        return this.f10182a;
    }

    public boolean G(int i10, int i11) {
        return L(this.f10201t, i10, i11);
    }

    public boolean H(int i10) {
        int length = this.f10189h.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (I(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean I(int i10, int i11) {
        return J(i11) && (i10 & this.f10189h[i11]) != 0;
    }

    public boolean J(int i10) {
        return ((1 << i10) & this.f10192k) != 0;
    }

    public boolean L(@Nullable View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public void M(@NonNull MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            c();
        }
        if (this.f10193l == null) {
            this.f10193l = VelocityTracker.obtain();
        }
        this.f10193l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f10182a != 1) {
                        int pointerCount = motionEvent.getPointerCount();
                        while (i11 < pointerCount) {
                            int pointerId = motionEvent.getPointerId(i11);
                            if (K(pointerId)) {
                                float x10 = motionEvent.getX(i11);
                                float y10 = motionEvent.getY(i11);
                                float f10 = x10 - this.f10185d[pointerId];
                                float f11 = y10 - this.f10186e[pointerId];
                                O(f10, f11, pointerId);
                                if (this.f10182a != 1) {
                                    View v10 = v((int) x10, (int) y10);
                                    if (h(v10, f10, f11) && Y(v10, pointerId)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i11++;
                        }
                    } else if (K(this.f10184c)) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f10184c);
                        float x11 = motionEvent.getX(findPointerIndex);
                        float y11 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f10187f;
                        int i12 = this.f10184c;
                        int i13 = (int) (x11 - fArr[i12]);
                        int i14 = (int) (y11 - this.f10188g[i12]);
                        t(this.f10201t.getLeft() + i13, this.f10201t.getTop() + i14, i13, i14);
                    } else {
                        return;
                    }
                    Q(motionEvent);
                    return;
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x12 = motionEvent.getX(actionIndex);
                        float y12 = motionEvent.getY(actionIndex);
                        P(x12, y12, pointerId2);
                        if (this.f10182a == 0) {
                            Y(v((int) x12, (int) y12), pointerId2);
                            int i15 = this.f10189h[pointerId2];
                            int i16 = this.f10198q;
                            if ((i15 & i16) != 0) {
                                this.f10200s.h(i15 & i16, pointerId2);
                                return;
                            }
                            return;
                        } else if (G((int) x12, (int) y12)) {
                            Y(this.f10201t, pointerId2);
                            return;
                        } else {
                            return;
                        }
                    } else if (actionMasked == 6) {
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        if (this.f10182a == 1 && pointerId3 == this.f10184c) {
                            int pointerCount2 = motionEvent.getPointerCount();
                            while (true) {
                                if (i11 >= pointerCount2) {
                                    i10 = -1;
                                    break;
                                }
                                int pointerId4 = motionEvent.getPointerId(i11);
                                if (pointerId4 != this.f10184c) {
                                    View v11 = v((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                                    View view = this.f10201t;
                                    if (v11 == view && Y(view, pointerId4)) {
                                        i10 = this.f10184c;
                                        break;
                                    }
                                }
                                i11++;
                            }
                            if (i10 == -1) {
                                N();
                            }
                        }
                        l(pointerId3);
                        return;
                    } else {
                        return;
                    }
                } else if (this.f10182a == 1) {
                    r(0.0f, 0.0f);
                }
            } else if (this.f10182a == 1) {
                N();
            }
            c();
            return;
        }
        float x13 = motionEvent.getX();
        float y13 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View v12 = v((int) x13, (int) y13);
        P(x13, y13, pointerId5);
        Y(v12, pointerId5);
        int i17 = this.f10189h[pointerId5];
        int i18 = this.f10198q;
        if ((i17 & i18) != 0) {
            this.f10200s.h(i17 & i18, pointerId5);
        }
    }

    /* access modifiers changed from: package-private */
    public void R(int i10) {
        this.f10203v.removeCallbacks(this.f10204w);
        if (this.f10182a != i10) {
            this.f10182a = i10;
            this.f10200s.j(i10);
            if (this.f10182a == 0) {
                this.f10201t = null;
            }
        }
    }

    public void S(@Px @IntRange(from = 0) int i10) {
        this.f10196o = i10;
    }

    public void T(int i10) {
        this.f10198q = i10;
    }

    public void U(float f10) {
        this.f10195n = f10;
    }

    public boolean V(int i10, int i11) {
        if (this.f10202u) {
            return x(i10, i11, (int) this.f10193l.getXVelocity(this.f10184c), (int) this.f10193l.getYVelocity(this.f10184c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00dd, code lost:
        if (r12 != r11) goto L_0x00e6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean W(@androidx.annotation.NonNull android.view.MotionEvent r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r17.getActionMasked()
            int r3 = r17.getActionIndex()
            if (r2 != 0) goto L_0x0011
            r16.c()
        L_0x0011:
            android.view.VelocityTracker r4 = r0.f10193l
            if (r4 != 0) goto L_0x001b
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r0.f10193l = r4
        L_0x001b:
            android.view.VelocityTracker r4 = r0.f10193l
            r4.addMovement(r1)
            r4 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0104
            if (r2 == r6) goto L_0x00ff
            if (r2 == r4) goto L_0x0070
            r7 = 3
            if (r2 == r7) goto L_0x00ff
            r7 = 5
            if (r2 == r7) goto L_0x003c
            r4 = 6
            if (r2 == r4) goto L_0x0034
        L_0x0031:
            r5 = 0
            goto L_0x0135
        L_0x0034:
            int r1 = r1.getPointerId(r3)
            r0.l(r1)
            goto L_0x0031
        L_0x003c:
            int r2 = r1.getPointerId(r3)
            float r7 = r1.getX(r3)
            float r1 = r1.getY(r3)
            r0.P(r7, r1, r2)
            int r3 = r0.f10182a
            if (r3 != 0) goto L_0x0060
            int[] r1 = r0.f10189h
            r1 = r1[r2]
            int r3 = r0.f10198q
            r4 = r1 & r3
            if (r4 == 0) goto L_0x0031
            androidx.customview.widget.d$c r4 = r0.f10200s
            r1 = r1 & r3
            r4.h(r1, r2)
            goto L_0x0031
        L_0x0060:
            if (r3 != r4) goto L_0x0031
            int r3 = (int) r7
            int r1 = (int) r1
            android.view.View r1 = r0.v(r3, r1)
            android.view.View r3 = r0.f10201t
            if (r1 != r3) goto L_0x0031
            r0.Y(r1, r2)
            goto L_0x0031
        L_0x0070:
            float[] r2 = r0.f10185d
            if (r2 == 0) goto L_0x0031
            float[] r2 = r0.f10186e
            if (r2 != 0) goto L_0x0079
            goto L_0x0031
        L_0x0079:
            int r2 = r17.getPointerCount()
            r3 = 0
        L_0x007e:
            if (r3 >= r2) goto L_0x00fa
            int r4 = r1.getPointerId(r3)
            boolean r7 = r0.K(r4)
            if (r7 != 0) goto L_0x008c
            goto L_0x00f7
        L_0x008c:
            float r7 = r1.getX(r3)
            float r8 = r1.getY(r3)
            float[] r9 = r0.f10185d
            r9 = r9[r4]
            float r9 = r7 - r9
            float[] r10 = r0.f10186e
            r10 = r10[r4]
            float r10 = r8 - r10
            int r7 = (int) r7
            int r8 = (int) r8
            android.view.View r7 = r0.v(r7, r8)
            if (r7 == 0) goto L_0x00b0
            boolean r8 = r0.h(r7, r9, r10)
            if (r8 == 0) goto L_0x00b0
            r8 = r6
            goto L_0x00b1
        L_0x00b0:
            r8 = 0
        L_0x00b1:
            if (r8 == 0) goto L_0x00e6
            int r11 = r7.getLeft()
            int r12 = (int) r9
            int r13 = r11 + r12
            androidx.customview.widget.d$c r14 = r0.f10200s
            int r12 = r14.a(r7, r13, r12)
            int r13 = r7.getTop()
            int r14 = (int) r10
            int r15 = r13 + r14
            androidx.customview.widget.d$c r5 = r0.f10200s
            int r5 = r5.b(r7, r15, r14)
            androidx.customview.widget.d$c r14 = r0.f10200s
            int r14 = r14.d(r7)
            androidx.customview.widget.d$c r15 = r0.f10200s
            int r15 = r15.e(r7)
            if (r14 == 0) goto L_0x00df
            if (r14 <= 0) goto L_0x00e6
            if (r12 != r11) goto L_0x00e6
        L_0x00df:
            if (r15 == 0) goto L_0x00fa
            if (r15 <= 0) goto L_0x00e6
            if (r5 != r13) goto L_0x00e6
            goto L_0x00fa
        L_0x00e6:
            r0.O(r9, r10, r4)
            int r5 = r0.f10182a
            if (r5 != r6) goto L_0x00ee
            goto L_0x00fa
        L_0x00ee:
            if (r8 == 0) goto L_0x00f7
            boolean r4 = r0.Y(r7, r4)
            if (r4 == 0) goto L_0x00f7
            goto L_0x00fa
        L_0x00f7:
            int r3 = r3 + 1
            goto L_0x007e
        L_0x00fa:
            r16.Q(r17)
            goto L_0x0031
        L_0x00ff:
            r16.c()
            goto L_0x0031
        L_0x0104:
            float r2 = r17.getX()
            float r3 = r17.getY()
            r5 = 0
            int r1 = r1.getPointerId(r5)
            r0.P(r2, r3, r1)
            int r2 = (int) r2
            int r3 = (int) r3
            android.view.View r2 = r0.v(r2, r3)
            android.view.View r3 = r0.f10201t
            if (r2 != r3) goto L_0x0125
            int r3 = r0.f10182a
            if (r3 != r4) goto L_0x0125
            r0.Y(r2, r1)
        L_0x0125:
            int[] r2 = r0.f10189h
            r2 = r2[r1]
            int r3 = r0.f10198q
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0135
            androidx.customview.widget.d$c r4 = r0.f10200s
            r2 = r2 & r3
            r4.h(r2, r1)
        L_0x0135:
            int r1 = r0.f10182a
            if (r1 != r6) goto L_0x013a
            r5 = r6
        L_0x013a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.d.W(android.view.MotionEvent):boolean");
    }

    public boolean X(@NonNull View view, int i10, int i11) {
        this.f10201t = view;
        this.f10184c = -1;
        boolean x10 = x(i10, i11, 0, 0);
        if (!x10 && this.f10182a == 0 && this.f10201t != null) {
            this.f10201t = null;
        }
        return x10;
    }

    /* access modifiers changed from: package-private */
    public boolean Y(View view, int i10) {
        if (view == this.f10201t && this.f10184c == i10) {
            return true;
        }
        if (view == null || !this.f10200s.m(view, i10)) {
            return false;
        }
        this.f10184c = i10;
        d(view, i10);
        return true;
    }

    public void a() {
        c();
        if (this.f10182a == 2) {
            int currX = this.f10199r.getCurrX();
            int currY = this.f10199r.getCurrY();
            this.f10199r.abortAnimation();
            int currX2 = this.f10199r.getCurrX();
            int currY2 = this.f10199r.getCurrY();
            this.f10200s.k(this.f10201t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        R(0);
    }

    /* access modifiers changed from: protected */
    public boolean b(@NonNull View view, boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        View view2 = view;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i15 = i12 + scrollX;
                if (i15 >= childAt.getLeft() && i15 < childAt.getRight() && (i14 = i13 + scrollY) >= childAt.getTop() && i14 < childAt.getBottom()) {
                    if (b(childAt, true, i10, i11, i15 - childAt.getLeft(), i14 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        return z10 && (view.canScrollHorizontally(-i10) || view.canScrollVertically(-i11));
    }

    public void c() {
        this.f10184c = -1;
        k();
        VelocityTracker velocityTracker = this.f10193l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10193l = null;
        }
    }

    public void d(@NonNull View view, int i10) {
        if (view.getParent() == this.f10203v) {
            this.f10201t = view;
            this.f10184c = i10;
            this.f10200s.i(view, i10);
            R(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f10203v + ")");
    }

    public boolean f(int i10) {
        int length = this.f10185d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (g(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(int i10, int i11) {
        if (!J(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f10187f[i11] - this.f10185d[i11];
        float f11 = this.f10188g[i11] - this.f10186e[i11];
        if (!z10 || !z11) {
            return z10 ? Math.abs(f10) > ((float) this.f10183b) : z11 && Math.abs(f11) > ((float) this.f10183b);
        }
        int i12 = this.f10183b;
        return (f10 * f10) + (f11 * f11) > ((float) (i12 * i12));
    }

    public boolean o(boolean z10) {
        if (this.f10182a == 2) {
            boolean computeScrollOffset = this.f10199r.computeScrollOffset();
            int currX = this.f10199r.getCurrX();
            int currY = this.f10199r.getCurrY();
            int left = currX - this.f10201t.getLeft();
            int top = currY - this.f10201t.getTop();
            if (left != 0) {
                ViewCompat.e1(this.f10201t, left);
            }
            if (top != 0) {
                ViewCompat.f1(this.f10201t, top);
            }
            if (!(left == 0 && top == 0)) {
                this.f10200s.k(this.f10201t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f10199r.getFinalX() && currY == this.f10199r.getFinalY()) {
                this.f10199r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z10) {
                    this.f10203v.post(this.f10204w);
                } else {
                    R(0);
                }
            }
        }
        return this.f10182a == 2;
    }

    @Nullable
    public View v(int i10, int i11) {
        for (int childCount = this.f10203v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f10203v.getChildAt(this.f10200s.c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void w(int i10, int i11, int i12, int i13) {
        if (this.f10202u) {
            this.f10199r.fling(this.f10201t.getLeft(), this.f10201t.getTop(), (int) this.f10193l.getXVelocity(this.f10184c), (int) this.f10193l.getYVelocity(this.f10184c), i10, i12, i11, i13);
            R(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    public int y() {
        return this.f10184c;
    }

    @Nullable
    public View z() {
        return this.f10201t;
    }
}
