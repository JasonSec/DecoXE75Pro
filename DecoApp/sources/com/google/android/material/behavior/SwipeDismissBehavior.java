package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.m0;
import androidx.customview.widget.d;

public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: q  reason: collision with root package name */
    public static final int f22774q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final int f22775r = 1;

    /* renamed from: s  reason: collision with root package name */
    public static final int f22776s = 2;

    /* renamed from: t  reason: collision with root package name */
    public static final int f22777t = 0;

    /* renamed from: u  reason: collision with root package name */
    public static final int f22778u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final int f22779v = 2;

    /* renamed from: w  reason: collision with root package name */
    private static final float f22780w = 0.5f;

    /* renamed from: x  reason: collision with root package name */
    private static final float f22781x = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    private static final float f22782y = 0.5f;

    /* renamed from: f  reason: collision with root package name */
    androidx.customview.widget.d f22783f;

    /* renamed from: g  reason: collision with root package name */
    c f22784g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f22785h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f22786i;

    /* renamed from: j  reason: collision with root package name */
    private float f22787j = 0.0f;

    /* renamed from: k  reason: collision with root package name */
    private boolean f22788k;

    /* renamed from: l  reason: collision with root package name */
    int f22789l = 2;

    /* renamed from: m  reason: collision with root package name */
    float f22790m = 0.5f;

    /* renamed from: n  reason: collision with root package name */
    float f22791n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    float f22792o = 0.5f;

    /* renamed from: p  reason: collision with root package name */
    private final d.c f22793p = new a();

    class a extends d.c {

        /* renamed from: d  reason: collision with root package name */
        private static final int f22794d = -1;

        /* renamed from: a  reason: collision with root package name */
        private int f22795a;

        /* renamed from: b  reason: collision with root package name */
        private int f22796b = -1;

        a() {
        }

        private boolean n(@NonNull View view, float f10) {
            int i10 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
            if (i10 != 0) {
                boolean z10 = ViewCompat.Z(view) == 1;
                int i11 = SwipeDismissBehavior.this.f22789l;
                if (i11 == 2) {
                    return true;
                }
                if (i11 == 0) {
                    if (z10) {
                        if (f10 >= 0.0f) {
                            return false;
                        }
                    } else if (i10 <= 0) {
                        return false;
                    }
                    return true;
                } else if (i11 != 1) {
                    return false;
                } else {
                    if (z10) {
                        if (i10 <= 0) {
                            return false;
                        }
                    } else if (f10 >= 0.0f) {
                        return false;
                    }
                    return true;
                }
            } else {
                return Math.abs(view.getLeft() - this.f22795a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f22790m);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
            if (r5 != false) goto L_0x001c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
            if (r5 != false) goto L_0x0012;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x001c, code lost:
            r5 = r2.f22795a;
            r3 = r3.getWidth() + r5;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int a(@androidx.annotation.NonNull android.view.View r3, int r4, int r5) {
            /*
                r2 = this;
                int r5 = androidx.core.view.ViewCompat.Z(r3)
                r0 = 1
                if (r5 != r0) goto L_0x0009
                r5 = r0
                goto L_0x000a
            L_0x0009:
                r5 = 0
            L_0x000a:
                com.google.android.material.behavior.SwipeDismissBehavior r1 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r1 = r1.f22789l
                if (r1 != 0) goto L_0x0024
                if (r5 == 0) goto L_0x001c
            L_0x0012:
                int r5 = r2.f22795a
                int r3 = r3.getWidth()
                int r5 = r5 - r3
                int r3 = r2.f22795a
                goto L_0x0037
            L_0x001c:
                int r5 = r2.f22795a
                int r3 = r3.getWidth()
                int r3 = r3 + r5
                goto L_0x0037
            L_0x0024:
                if (r1 != r0) goto L_0x0029
                if (r5 == 0) goto L_0x0012
                goto L_0x001c
            L_0x0029:
                int r5 = r2.f22795a
                int r0 = r3.getWidth()
                int r5 = r5 - r0
                int r0 = r2.f22795a
                int r3 = r3.getWidth()
                int r3 = r3 + r0
            L_0x0037:
                int r3 = com.google.android.material.behavior.SwipeDismissBehavior.M(r5, r4, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.a(android.view.View, int, int):int");
        }

        public int b(@NonNull View view, int i10, int i11) {
            return view.getTop();
        }

        public int d(@NonNull View view) {
            return view.getWidth();
        }

        public void i(@NonNull View view, int i10) {
            this.f22796b = i10;
            this.f22795a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                boolean unused = SwipeDismissBehavior.this.f22786i = true;
                parent.requestDisallowInterceptTouchEvent(true);
                boolean unused2 = SwipeDismissBehavior.this.f22786i = false;
            }
        }

        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f22784g;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        public void k(@NonNull View view, int i10, int i11, int i12, int i13) {
            float width = ((float) view.getWidth()) * SwipeDismissBehavior.this.f22791n;
            float width2 = ((float) view.getWidth()) * SwipeDismissBehavior.this.f22792o;
            float abs = (float) Math.abs(i10 - this.f22795a);
            if (abs <= width) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.L(0.0f, 1.0f - SwipeDismissBehavior.O(width, width2, abs), 1.0f));
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0012, code lost:
            r4 = r3.getLeft();
            r0 = r2.f22795a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void l(@androidx.annotation.NonNull android.view.View r3, float r4, float r5) {
            /*
                r2 = this;
                r5 = -1
                r2.f22796b = r5
                int r5 = r3.getWidth()
                boolean r0 = r2.n(r3, r4)
                if (r0 == 0) goto L_0x0023
                r0 = 0
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto L_0x001d
                int r4 = r3.getLeft()
                int r0 = r2.f22795a
                if (r4 >= r0) goto L_0x001b
                goto L_0x001d
            L_0x001b:
                int r0 = r0 + r5
                goto L_0x0021
            L_0x001d:
                int r4 = r2.f22795a
                int r0 = r4 - r5
            L_0x0021:
                r4 = 1
                goto L_0x0026
            L_0x0023:
                int r0 = r2.f22795a
                r4 = 0
            L_0x0026:
                com.google.android.material.behavior.SwipeDismissBehavior r5 = com.google.android.material.behavior.SwipeDismissBehavior.this
                androidx.customview.widget.d r5 = r5.f22783f
                int r1 = r3.getTop()
                boolean r5 = r5.V(r0, r1)
                if (r5 == 0) goto L_0x003f
                com.google.android.material.behavior.SwipeDismissBehavior$d r5 = new com.google.android.material.behavior.SwipeDismissBehavior$d
                com.google.android.material.behavior.SwipeDismissBehavior r0 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r5.<init>(r3, r4)
                androidx.core.view.ViewCompat.p1(r3, r5)
                goto L_0x004a
            L_0x003f:
                if (r4 == 0) goto L_0x004a
                com.google.android.material.behavior.SwipeDismissBehavior r4 = com.google.android.material.behavior.SwipeDismissBehavior.this
                com.google.android.material.behavior.SwipeDismissBehavior$c r4 = r4.f22784g
                if (r4 == 0) goto L_0x004a
                r4.a(r3)
            L_0x004a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.l(android.view.View, float, float):void");
        }

        public boolean m(View view, int i10) {
            int i11 = this.f22796b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.K(view);
        }
    }

    class b implements m0 {
        b() {
        }

        public boolean perform(@NonNull View view, @Nullable m0.a aVar) {
            boolean z10 = false;
            if (!SwipeDismissBehavior.this.K(view)) {
                return false;
            }
            boolean z11 = ViewCompat.Z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f22789l;
            if ((i10 == 0 && z11) || (i10 == 1 && !z11)) {
                z10 = true;
            }
            int width = view.getWidth();
            if (z10) {
                width = -width;
            }
            ViewCompat.e1(view, width);
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f22784g;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i10);
    }

    private class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final View f22799a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f22800b;

        d(View view, boolean z10) {
            this.f22799a = view;
            this.f22800b = z10;
        }

        public void run() {
            c cVar;
            androidx.customview.widget.d dVar = SwipeDismissBehavior.this.f22783f;
            if (dVar != null && dVar.o(true)) {
                ViewCompat.p1(this.f22799a, this);
            } else if (this.f22800b && (cVar = SwipeDismissBehavior.this.f22784g) != null) {
                cVar.a(this.f22799a);
            }
        }
    }

    static float L(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int M(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void N(ViewGroup viewGroup) {
        if (this.f22783f == null) {
            this.f22783f = this.f22788k ? androidx.customview.widget.d.p(viewGroup, this.f22787j, this.f22793p) : androidx.customview.widget.d.q(viewGroup, this.f22793p);
        }
    }

    static float O(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void X(View view) {
        ViewCompat.r1(view, 1048576);
        if (K(view)) {
            ViewCompat.u1(view, f0.a.f9742z, (CharSequence) null, new b());
        }
    }

    public boolean H(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (this.f22783f == null) {
            return false;
        }
        if (this.f22786i && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f22783f.M(motionEvent);
        return true;
    }

    public boolean K(@NonNull View view) {
        return true;
    }

    public int P() {
        androidx.customview.widget.d dVar = this.f22783f;
        if (dVar != null) {
            return dVar.F();
        }
        return 0;
    }

    @VisibleForTesting
    @Nullable
    public c Q() {
        return this.f22784g;
    }

    public void R(float f10) {
        this.f22790m = L(0.0f, f10, 1.0f);
    }

    public void S(float f10) {
        this.f22792o = L(0.0f, f10, 1.0f);
    }

    public void T(@Nullable c cVar) {
        this.f22784g = cVar;
    }

    public void U(float f10) {
        this.f22787j = f10;
        this.f22788k = true;
    }

    public void V(float f10) {
        this.f22791n = L(0.0f, f10, 1.0f);
    }

    public void W(int i10) {
        this.f22789l = i10;
    }

    public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        boolean z10 = this.f22785h;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z10 = coordinatorLayout.D(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f22785h = z10;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f22785h = false;
        }
        if (!z10) {
            return false;
        }
        N(coordinatorLayout);
        return !this.f22786i && this.f22783f.W(motionEvent);
    }

    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        boolean p10 = super.p(coordinatorLayout, v10, i10);
        if (ViewCompat.V(v10) == 0) {
            ViewCompat.R1(v10, 1);
            X(v10);
        }
        return p10;
    }
}
