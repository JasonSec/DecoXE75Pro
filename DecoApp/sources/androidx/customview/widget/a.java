package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.m;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.k0;
import androidx.core.view.accessibility.l0;
import androidx.customview.widget.b;
import java.util.ArrayList;
import java.util.List;

public abstract class a extends androidx.core.view.a {

    /* renamed from: n  reason: collision with root package name */
    public static final int f10158n = Integer.MIN_VALUE;

    /* renamed from: o  reason: collision with root package name */
    public static final int f10159o = -1;

    /* renamed from: p  reason: collision with root package name */
    private static final String f10160p = "android.view.View";

    /* renamed from: q  reason: collision with root package name */
    private static final Rect f10161q = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: r  reason: collision with root package name */
    private static final b.a<f0> f10162r = new C0083a();

    /* renamed from: s  reason: collision with root package name */
    private static final b.C0084b<m<f0>, f0> f10163s = new b();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f10164d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    private final Rect f10165e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    private final Rect f10166f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    private final int[] f10167g = new int[2];

    /* renamed from: h  reason: collision with root package name */
    private final AccessibilityManager f10168h;

    /* renamed from: i  reason: collision with root package name */
    private final View f10169i;

    /* renamed from: j  reason: collision with root package name */
    private c f10170j;

    /* renamed from: k  reason: collision with root package name */
    int f10171k = Integer.MIN_VALUE;

    /* renamed from: l  reason: collision with root package name */
    int f10172l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    private int f10173m = Integer.MIN_VALUE;

    /* renamed from: androidx.customview.widget.a$a  reason: collision with other inner class name */
    class C0083a implements b.a<f0> {
        C0083a() {
        }

        /* renamed from: b */
        public void a(f0 f0Var, Rect rect) {
            f0Var.s(rect);
        }
    }

    class b implements b.C0084b<m<f0>, f0> {
        b() {
        }

        /* renamed from: b */
        public f0 a(m<f0> mVar, int i10) {
            return mVar.A(i10);
        }

        /* renamed from: c */
        public int size(m<f0> mVar) {
            return mVar.z();
        }
    }

    private class c extends k0 {
        c() {
        }

        public f0 b(int i10) {
            return f0.I0(a.this.h0(i10));
        }

        public f0 d(int i10) {
            int i11 = i10 == 2 ? a.this.f10171k : a.this.f10172l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.p0(i10, i11, bundle);
        }
    }

    public a(@NonNull View view) {
        if (view != null) {
            this.f10169i = view;
            this.f10168h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (ViewCompat.V(view) == 0) {
                ViewCompat.R1(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    private boolean J(int i10) {
        if (this.f10171k != i10) {
            return false;
        }
        this.f10171k = Integer.MIN_VALUE;
        this.f10169i.invalidate();
        u0(i10, 65536);
        return true;
    }

    private boolean L() {
        int i10 = this.f10172l;
        return i10 != Integer.MIN_VALUE && j0(i10, 16, (Bundle) null);
    }

    private AccessibilityEvent M(int i10, int i11) {
        return i10 != -1 ? N(i10, i11) : O(i11);
    }

    private AccessibilityEvent N(int i10, int i11) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i11);
        f0 h02 = h0(i10);
        obtain.getText().add(h02.V());
        obtain.setContentDescription(h02.A());
        obtain.setScrollable(h02.z0());
        obtain.setPassword(h02.x0());
        obtain.setEnabled(h02.q0());
        obtain.setChecked(h02.k0());
        l0(i10, obtain);
        if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
            obtain.setClassName(h02.w());
            l0.Y(obtain, this.f10169i, i10);
            obtain.setPackageName(this.f10169i.getContext().getPackageName());
            return obtain;
        }
        throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
    }

    private AccessibilityEvent O(int i10) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i10);
        this.f10169i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    @NonNull
    private f0 P(int i10) {
        f0 F0 = f0.F0();
        F0.j1(true);
        F0.l1(true);
        F0.Z0(f10160p);
        Rect rect = f10161q;
        F0.U0(rect);
        F0.V0(rect);
        F0.C1(this.f10169i);
        n0(i10, F0);
        if (F0.V() == null && F0.A() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        F0.s(this.f10165e);
        if (!this.f10165e.equals(rect)) {
            int p10 = F0.p();
            if ((p10 & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((p10 & 128) == 0) {
                F0.A1(this.f10169i.getContext().getPackageName());
                F0.M1(this.f10169i, i10);
                if (this.f10171k == i10) {
                    F0.R0(true);
                    F0.a(128);
                } else {
                    F0.R0(false);
                    F0.a(64);
                }
                boolean z10 = this.f10172l == i10;
                if (z10) {
                    F0.a(2);
                } else if (F0.r0()) {
                    F0.a(1);
                }
                F0.m1(z10);
                this.f10169i.getLocationOnScreen(this.f10167g);
                F0.t(this.f10164d);
                if (this.f10164d.equals(rect)) {
                    F0.s(this.f10164d);
                    if (F0.f9719b != -1) {
                        f0 F02 = f0.F0();
                        for (int i11 = F0.f9719b; i11 != -1; i11 = F02.f9719b) {
                            F02.D1(this.f10169i, -1);
                            F02.U0(f10161q);
                            n0(i11, F02);
                            F02.s(this.f10165e);
                            Rect rect2 = this.f10164d;
                            Rect rect3 = this.f10165e;
                            rect2.offset(rect3.left, rect3.top);
                        }
                        F02.L0();
                    }
                    this.f10164d.offset(this.f10167g[0] - this.f10169i.getScrollX(), this.f10167g[1] - this.f10169i.getScrollY());
                }
                if (this.f10169i.getLocalVisibleRect(this.f10166f)) {
                    this.f10166f.offset(this.f10167g[0] - this.f10169i.getScrollX(), this.f10167g[1] - this.f10169i.getScrollY());
                    if (this.f10164d.intersect(this.f10166f)) {
                        F0.V0(this.f10164d);
                        if (e0(this.f10164d)) {
                            F0.a2(true);
                        }
                    }
                }
                return F0;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    @NonNull
    private f0 Q() {
        f0 G0 = f0.G0(this.f10169i);
        ViewCompat.i1(this.f10169i, G0);
        ArrayList arrayList = new ArrayList();
        Z(arrayList);
        if (G0.v() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                G0.d(this.f10169i, ((Integer) arrayList.get(i10)).intValue());
            }
            return G0;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    private m<f0> U() {
        ArrayList arrayList = new ArrayList();
        Z(arrayList);
        m<f0> mVar = new m<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            mVar.p(((Integer) arrayList.get(i10)).intValue(), P(((Integer) arrayList.get(i10)).intValue()));
        }
        return mVar;
    }

    private void V(int i10, Rect rect) {
        h0(i10).s(rect);
    }

    private static Rect a0(@NonNull View view, int i10, @NonNull Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
        } else if (i10 == 33) {
            rect.set(0, height, width, height);
        } else if (i10 == 66) {
            rect.set(-1, 0, -1, height);
        } else if (i10 == 130) {
            rect.set(0, -1, width, -1);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return rect;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x002f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean e0(android.graphics.Rect r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x0032
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x000a
            goto L_0x0032
        L_0x000a:
            android.view.View r4 = r3.f10169i
            int r4 = r4.getWindowVisibility()
            if (r4 == 0) goto L_0x0013
            return r0
        L_0x0013:
            android.view.View r4 = r3.f10169i
        L_0x0015:
            android.view.ViewParent r4 = r4.getParent()
            boolean r1 = r4 instanceof android.view.View
            if (r1 == 0) goto L_0x002f
            android.view.View r4 = (android.view.View) r4
            float r1 = r4.getAlpha()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x002e
            int r1 = r4.getVisibility()
            if (r1 == 0) goto L_0x0015
        L_0x002e:
            return r0
        L_0x002f:
            if (r4 == 0) goto L_0x0032
            r0 = 1
        L_0x0032:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.a.e0(android.graphics.Rect):boolean");
    }

    private static int f0(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean g0(int i10, @Nullable Rect rect) {
        Object obj;
        m<f0> U = U();
        int i11 = this.f10172l;
        int i12 = Integer.MIN_VALUE;
        f0 i13 = i11 == Integer.MIN_VALUE ? null : U.i(i11);
        if (i10 == 1 || i10 == 2) {
            obj = b.d(U, f10163s, f10162r, i13, i10, ViewCompat.Z(this.f10169i) == 1, false);
        } else if (i10 == 17 || i10 == 33 || i10 == 66 || i10 == 130) {
            Rect rect2 = new Rect();
            int i14 = this.f10172l;
            if (i14 != Integer.MIN_VALUE) {
                V(i14, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                a0(this.f10169i, i10, rect2);
            }
            obj = b.c(U, f10163s, f10162r, i13, rect2, i10);
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        f0 f0Var = (f0) obj;
        if (f0Var != null) {
            i12 = U.o(U.l(f0Var));
        }
        return t0(i12);
    }

    private boolean q0(int i10, int i11, Bundle bundle) {
        return i11 != 1 ? i11 != 2 ? i11 != 64 ? i11 != 128 ? j0(i10, i11, bundle) : J(i10) : s0(i10) : K(i10) : t0(i10);
    }

    private boolean r0(int i10, Bundle bundle) {
        return ViewCompat.l1(this.f10169i, i10, bundle);
    }

    private boolean s0(int i10) {
        int i11;
        if (!this.f10168h.isEnabled() || !this.f10168h.isTouchExplorationEnabled() || (i11 = this.f10171k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            J(i11);
        }
        this.f10171k = i10;
        this.f10169i.invalidate();
        u0(i10, 32768);
        return true;
    }

    private void v0(int i10) {
        int i11 = this.f10173m;
        if (i11 != i10) {
            this.f10173m = i10;
            u0(i10, 128);
            u0(i11, 256);
        }
    }

    public void B(View view, AccessibilityEvent accessibilityEvent) {
        super.B(view, accessibilityEvent);
        k0(accessibilityEvent);
    }

    public void C(View view, f0 f0Var) {
        super.C(view, f0Var);
        m0(f0Var);
    }

    public final boolean K(int i10) {
        if (this.f10172l != i10) {
            return false;
        }
        this.f10172l = Integer.MIN_VALUE;
        o0(i10, false);
        u0(i10, 8);
        return true;
    }

    public final boolean R(@NonNull MotionEvent motionEvent) {
        if (!this.f10168h.isEnabled() || !this.f10168h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int Y = Y(motionEvent.getX(), motionEvent.getY());
            v0(Y);
            return Y != Integer.MIN_VALUE;
        } else if (action != 10 || this.f10173m == Integer.MIN_VALUE) {
            return false;
        } else {
            v0(Integer.MIN_VALUE);
            return true;
        }
    }

    public final boolean S(@NonNull KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 61) {
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        int f02 = f0(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z10 = false;
                        while (i10 < repeatCount && g0(f02, (Rect) null)) {
                            i10++;
                            z10 = true;
                        }
                        return z10;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            L();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return g0(2, (Rect) null);
        } else {
            if (keyEvent.hasModifiers(1)) {
                return g0(1, (Rect) null);
            }
            return false;
        }
    }

    public final int T() {
        return this.f10171k;
    }

    @Deprecated
    public int W() {
        return T();
    }

    public final int X() {
        return this.f10172l;
    }

    /* access modifiers changed from: protected */
    public abstract int Y(float f10, float f11);

    /* access modifiers changed from: protected */
    public abstract void Z(List<Integer> list);

    public final void b0() {
        d0(-1, 1);
    }

    public final void c0(int i10) {
        d0(i10, 0);
    }

    public final void d0(int i10, int i11) {
        ViewParent parent;
        if (i10 != Integer.MIN_VALUE && this.f10168h.isEnabled() && (parent = this.f10169i.getParent()) != null) {
            AccessibilityEvent M = M(i10, 2048);
            AccessibilityEventCompat.i(M, i11);
            parent.requestSendAccessibilityEvent(this.f10169i, M);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public f0 h0(int i10) {
        return i10 == -1 ? Q() : P(i10);
    }

    public final void i0(boolean z10, int i10, @Nullable Rect rect) {
        int i11 = this.f10172l;
        if (i11 != Integer.MIN_VALUE) {
            K(i11);
        }
        if (z10) {
            g0(i10, rect);
        }
    }

    /* access modifiers changed from: protected */
    public abstract boolean j0(int i10, int i11, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public void k0(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* access modifiers changed from: protected */
    public void l0(int i10, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* access modifiers changed from: protected */
    public void m0(@NonNull f0 f0Var) {
    }

    /* access modifiers changed from: protected */
    public abstract void n0(int i10, @NonNull f0 f0Var);

    /* access modifiers changed from: protected */
    public void o0(int i10, boolean z10) {
    }

    /* access modifiers changed from: package-private */
    public boolean p0(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? q0(i10, i11, bundle) : r0(i11, bundle);
    }

    public final boolean t0(int i10) {
        int i11;
        if ((!this.f10169i.isFocused() && !this.f10169i.requestFocus()) || (i11 = this.f10172l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            K(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f10172l = i10;
        o0(i10, true);
        u0(i10, 8);
        return true;
    }

    public final boolean u0(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f10168h.isEnabled() || (parent = this.f10169i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f10169i, M(i10, i11));
    }

    public k0 x(View view) {
        if (this.f10170j == null) {
            this.f10170j = new c();
        }
        return this.f10170j;
    }
}
