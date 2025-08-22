package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.p;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class l0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final float f1522a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1523b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1524c;

    /* renamed from: d  reason: collision with root package name */
    final View f1525d;

    /* renamed from: e  reason: collision with root package name */
    private Runnable f1526e;

    /* renamed from: f  reason: collision with root package name */
    private Runnable f1527f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1528g;

    /* renamed from: h  reason: collision with root package name */
    private int f1529h;

    /* renamed from: i  reason: collision with root package name */
    private final int[] f1530i = new int[2];

    private class a implements Runnable {
        a() {
        }

        public void run() {
            ViewParent parent = l0.this.f1525d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        public void run() {
            l0.this.e();
        }
    }

    public l0(View view) {
        this.f1525d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1522a = (float) ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1523b = tapTimeout;
        this.f1524c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1527f;
        if (runnable != null) {
            this.f1525d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1526e;
        if (runnable2 != null) {
            this.f1525d.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        i0 i0Var;
        View view = this.f1525d;
        p b10 = b();
        if (b10 == null || !b10.isShowing() || (i0Var = (i0) b10.p()) == null || !i0Var.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        i(view, obtainNoHistory);
        j(i0Var, obtainNoHistory);
        boolean f10 = i0Var.f(obtainNoHistory, this.f1529h);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return f10 && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0017, code lost:
        if (r1 != 3) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean g(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f1525d
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L_0x0041
            r3 = 1
            if (r1 == r3) goto L_0x003d
            r4 = 2
            if (r1 == r4) goto L_0x001a
            r6 = 3
            if (r1 == r6) goto L_0x003d
            goto L_0x006d
        L_0x001a:
            int r1 = r5.f1529h
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L_0x006d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f1522a
            boolean r6 = h(r0, r4, r6, r1)
            if (r6 != 0) goto L_0x006d
            r5.a()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L_0x003d:
            r5.a()
            goto L_0x006d
        L_0x0041:
            int r6 = r6.getPointerId(r2)
            r5.f1529h = r6
            java.lang.Runnable r6 = r5.f1526e
            if (r6 != 0) goto L_0x0052
            androidx.appcompat.widget.l0$a r6 = new androidx.appcompat.widget.l0$a
            r6.<init>()
            r5.f1526e = r6
        L_0x0052:
            java.lang.Runnable r6 = r5.f1526e
            int r1 = r5.f1523b
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f1527f
            if (r6 != 0) goto L_0x0065
            androidx.appcompat.widget.l0$b r6 = new androidx.appcompat.widget.l0$b
            r6.<init>()
            r5.f1527f = r6
        L_0x0065:
            java.lang.Runnable r6 = r5.f1527f
            int r1 = r5.f1524c
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L_0x006d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.l0.g(android.view.MotionEvent):boolean");
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1530i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation((float) iArr[0], (float) iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1530i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation((float) (-iArr[0]), (float) (-iArr[1]));
        return true;
    }

    public abstract p b();

    /* access modifiers changed from: protected */
    public boolean c() {
        p b10 = b();
        if (b10 == null || b10.isShowing()) {
            return true;
        }
        b10.a();
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean d() {
        p b10 = b();
        if (b10 == null || !b10.isShowing()) {
            return true;
        }
        b10.dismiss();
        return true;
    }

    /* access modifiers changed from: package-private */
    public void e() {
        a();
        View view = this.f1525d;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1528g = true;
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f1528g;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1525d.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1528g = z10;
        return z10 || z11;
    }

    public void onViewAttachedToWindow(View view) {
    }

    public void onViewDetachedFromWindow(View view) {
        this.f1528g = false;
        this.f1529h = -1;
        Runnable runnable = this.f1526e;
        if (runnable != null) {
            this.f1525d.removeCallbacks(runnable);
        }
    }
}
