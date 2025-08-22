package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.q;
import androidx.transition.Transition;
import androidx.transition.a;
import androidx.transition.d0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class Visibility extends Transition {
    public static final int V1 = 1;

    /* renamed from: b2  reason: collision with root package name */
    public static final int f14471b2 = 2;

    /* renamed from: i2  reason: collision with root package name */
    private static final String[] f14472i2 = {f14473v1, f14474x1};

    /* renamed from: v1  reason: collision with root package name */
    static final String f14473v1 = "android:visibility:visibility";

    /* renamed from: x1  reason: collision with root package name */
    private static final String f14474x1 = "android:visibility:parent";

    /* renamed from: y1  reason: collision with root package name */
    private static final String f14475y1 = "android:visibility:screenLocation";

    /* renamed from: i1  reason: collision with root package name */
    private int f14476i1 = 3;

    @SuppressLint({"UniqueConstants"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    class a extends j0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f14477a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f14478b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f14479c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f14477a = viewGroup;
            this.f14478b = view;
            this.f14479c = view2;
        }

        public void a(@NonNull Transition transition) {
            if (this.f14478b.getParent() == null) {
                x0.b(this.f14477a).c(this.f14478b);
            } else {
                Visibility.this.cancel();
            }
        }

        public void c(@NonNull Transition transition) {
            x0.b(this.f14477a).d(this.f14478b);
        }

        public void d(@NonNull Transition transition) {
            this.f14479c.setTag(d0.g.save_overlay_view, (Object) null);
            x0.b(this.f14477a).d(this.f14478b);
            transition.l0(this);
        }
    }

    private static class b extends AnimatorListenerAdapter implements Transition.g, a.C0140a {

        /* renamed from: a  reason: collision with root package name */
        private final View f14481a;

        /* renamed from: b  reason: collision with root package name */
        private final int f14482b;

        /* renamed from: c  reason: collision with root package name */
        private final ViewGroup f14483c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f14484d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f14485e;

        /* renamed from: f  reason: collision with root package name */
        boolean f14486f = false;

        b(View view, int i10, boolean z10) {
            this.f14481a = view;
            this.f14482b = i10;
            this.f14483c = (ViewGroup) view.getParent();
            this.f14484d = z10;
            g(true);
        }

        private void f() {
            if (!this.f14486f) {
                c1.i(this.f14481a, this.f14482b);
                ViewGroup viewGroup = this.f14483c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z10) {
            ViewGroup viewGroup;
            if (this.f14484d && this.f14485e != z10 && (viewGroup = this.f14483c) != null) {
                this.f14485e = z10;
                x0.d(viewGroup, z10);
            }
        }

        public void a(@NonNull Transition transition) {
            g(true);
        }

        public void b(@NonNull Transition transition) {
        }

        public void c(@NonNull Transition transition) {
            g(false);
        }

        public void d(@NonNull Transition transition) {
            f();
            transition.l0(this);
        }

        public void e(@NonNull Transition transition) {
        }

        public void onAnimationCancel(Animator animator) {
            this.f14486f = true;
        }

        public void onAnimationEnd(Animator animator) {
            f();
        }

        public void onAnimationPause(Animator animator) {
            if (!this.f14486f) {
                c1.i(this.f14481a, this.f14482b);
            }
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationResume(Animator animator) {
            if (!this.f14486f) {
                c1.i(this.f14481a, 0);
            }
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f14487a;

        /* renamed from: b  reason: collision with root package name */
        boolean f14488b;

        /* renamed from: c  reason: collision with root package name */
        int f14489c;

        /* renamed from: d  reason: collision with root package name */
        int f14490d;

        /* renamed from: e  reason: collision with root package name */
        ViewGroup f14491e;

        /* renamed from: f  reason: collision with root package name */
        ViewGroup f14492f;

        c() {
        }
    }

    public Visibility() {
    }

    @SuppressLint({"RestrictedApi"})
    public Visibility(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14576e);
        int k10 = q.k(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (k10 != 0) {
            M0(k10);
        }
    }

    private void E0(p0 p0Var) {
        p0Var.f14718a.put(f14473v1, Integer.valueOf(p0Var.f14719b.getVisibility()));
        p0Var.f14718a.put(f14474x1, p0Var.f14719b.getParent());
        int[] iArr = new int[2];
        p0Var.f14719b.getLocationOnScreen(iArr);
        p0Var.f14718a.put(f14475y1, iArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0075, code lost:
        if (r9 == 0) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007f, code lost:
        if (r0.f14491e == null) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0091, code lost:
        if (r0.f14489c == 0) goto L_0x0093;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private androidx.transition.Visibility.c G0(androidx.transition.p0 r8, androidx.transition.p0 r9) {
        /*
            r7 = this;
            androidx.transition.Visibility$c r0 = new androidx.transition.Visibility$c
            r0.<init>()
            r1 = 0
            r0.f14487a = r1
            r0.f14488b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L_0x0033
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f14718a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x0033
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f14718a
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0.f14489c = r6
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f14718a
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f14491e = r6
            goto L_0x0037
        L_0x0033:
            r0.f14489c = r4
            r0.f14491e = r3
        L_0x0037:
            if (r9 == 0) goto L_0x005a
            java.util.Map<java.lang.String, java.lang.Object> r6 = r9.f14718a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x005a
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f14718a
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.f14490d = r3
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f14718a
            java.lang.Object r2 = r3.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f14492f = r2
            goto L_0x005e
        L_0x005a:
            r0.f14490d = r4
            r0.f14492f = r3
        L_0x005e:
            r2 = 1
            if (r8 == 0) goto L_0x0082
            if (r9 == 0) goto L_0x0082
            int r8 = r0.f14489c
            int r9 = r0.f14490d
            if (r8 != r9) goto L_0x0070
            android.view.ViewGroup r3 = r0.f14491e
            android.view.ViewGroup r4 = r0.f14492f
            if (r3 != r4) goto L_0x0070
            return r0
        L_0x0070:
            if (r8 == r9) goto L_0x0078
            if (r8 != 0) goto L_0x0075
            goto L_0x0093
        L_0x0075:
            if (r9 != 0) goto L_0x0096
            goto L_0x0088
        L_0x0078:
            android.view.ViewGroup r8 = r0.f14492f
            if (r8 != 0) goto L_0x007d
            goto L_0x0093
        L_0x007d:
            android.view.ViewGroup r8 = r0.f14491e
            if (r8 != 0) goto L_0x0096
            goto L_0x0088
        L_0x0082:
            if (r8 != 0) goto L_0x008d
            int r8 = r0.f14490d
            if (r8 != 0) goto L_0x008d
        L_0x0088:
            r0.f14488b = r2
        L_0x008a:
            r0.f14487a = r2
            goto L_0x0096
        L_0x008d:
            if (r9 != 0) goto L_0x0096
            int r8 = r0.f14489c
            if (r8 != 0) goto L_0x0096
        L_0x0093:
            r0.f14488b = r1
            goto L_0x008a
        L_0x0096:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.G0(androidx.transition.p0, androidx.transition.p0):androidx.transition.Visibility$c");
    }

    public int F0() {
        return this.f14476i1;
    }

    public boolean H0(p0 p0Var) {
        if (p0Var == null) {
            return false;
        }
        return ((Integer) p0Var.f14718a.get(f14473v1)).intValue() == 0 && ((View) p0Var.f14718a.get(f14474x1)) != null;
    }

    @Nullable
    public Animator I0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        return null;
    }

    @Nullable
    public Animator J0(ViewGroup viewGroup, p0 p0Var, int i10, p0 p0Var2, int i11) {
        if ((this.f14476i1 & 1) != 1 || p0Var2 == null) {
            return null;
        }
        if (p0Var == null) {
            View view = (View) p0Var2.f14719b.getParent();
            if (G0(L(view, false), W(view, false)).f14487a) {
                return null;
            }
        }
        return I0(viewGroup, p0Var2.f14719b, p0Var, p0Var2);
    }

    @Nullable
    public Animator K0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0089, code lost:
        if (r0.f14458v != false) goto L_0x008b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.animation.Animator L0(android.view.ViewGroup r18, androidx.transition.p0 r19, int r20, androidx.transition.p0 r21, int r22) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r21
            r4 = r22
            int r5 = r0.f14476i1
            r6 = 2
            r5 = r5 & r6
            r7 = 0
            if (r5 == r6) goto L_0x0012
            return r7
        L_0x0012:
            if (r2 != 0) goto L_0x0015
            return r7
        L_0x0015:
            android.view.View r5 = r2.f14719b
            if (r3 == 0) goto L_0x001c
            android.view.View r8 = r3.f14719b
            goto L_0x001d
        L_0x001c:
            r8 = r7
        L_0x001d:
            int r9 = androidx.transition.d0.g.save_overlay_view
            java.lang.Object r10 = r5.getTag(r9)
            android.view.View r10 = (android.view.View) r10
            r11 = 0
            r12 = 1
            if (r10 == 0) goto L_0x002d
            r8 = r7
            r13 = r12
            goto L_0x0095
        L_0x002d:
            if (r8 == 0) goto L_0x0040
            android.view.ViewParent r10 = r8.getParent()
            if (r10 != 0) goto L_0x0036
            goto L_0x0040
        L_0x0036:
            r10 = 4
            if (r4 != r10) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            if (r5 != r8) goto L_0x0045
        L_0x003c:
            r10 = r8
            r13 = r11
            r8 = r7
            goto L_0x0048
        L_0x0040:
            if (r8 == 0) goto L_0x0045
            r10 = r7
            r13 = r11
            goto L_0x0048
        L_0x0045:
            r8 = r7
            r10 = r8
            r13 = r12
        L_0x0048:
            if (r13 == 0) goto L_0x008f
            android.view.ViewParent r13 = r5.getParent()
            if (r13 != 0) goto L_0x0051
            goto L_0x008b
        L_0x0051:
            android.view.ViewParent r13 = r5.getParent()
            boolean r13 = r13 instanceof android.view.View
            if (r13 == 0) goto L_0x008f
            android.view.ViewParent r13 = r5.getParent()
            android.view.View r13 = (android.view.View) r13
            androidx.transition.p0 r14 = r0.W(r13, r12)
            androidx.transition.p0 r15 = r0.L(r13, r12)
            androidx.transition.Visibility$c r14 = r0.G0(r14, r15)
            boolean r14 = r14.f14487a
            if (r14 != 0) goto L_0x0074
            android.view.View r8 = androidx.transition.o0.a(r1, r5, r13)
            goto L_0x008f
        L_0x0074:
            int r14 = r13.getId()
            android.view.ViewParent r13 = r13.getParent()
            if (r13 != 0) goto L_0x008f
            r13 = -1
            if (r14 == r13) goto L_0x008f
            android.view.View r13 = r1.findViewById(r14)
            if (r13 == 0) goto L_0x008f
            boolean r13 = r0.f14458v
            if (r13 == 0) goto L_0x008f
        L_0x008b:
            r8 = r10
            r13 = r11
            r10 = r5
            goto L_0x0095
        L_0x008f:
            r13 = r11
            r16 = r10
            r10 = r8
            r8 = r16
        L_0x0095:
            if (r10 == 0) goto L_0x00e5
            if (r13 != 0) goto L_0x00c9
            java.util.Map<java.lang.String, java.lang.Object> r4 = r2.f14718a
            java.lang.String r7 = "android:visibility:screenLocation"
            java.lang.Object r4 = r4.get(r7)
            int[] r4 = (int[]) r4
            r7 = r4[r11]
            r4 = r4[r12]
            int[] r6 = new int[r6]
            r1.getLocationOnScreen(r6)
            r8 = r6[r11]
            int r7 = r7 - r8
            int r8 = r10.getLeft()
            int r7 = r7 - r8
            r10.offsetLeftAndRight(r7)
            r6 = r6[r12]
            int r4 = r4 - r6
            int r6 = r10.getTop()
            int r4 = r4 - r6
            r10.offsetTopAndBottom(r4)
            androidx.transition.u0 r4 = androidx.transition.x0.b(r18)
            r4.c(r10)
        L_0x00c9:
            android.animation.Animator r2 = r0.K0(r1, r10, r2, r3)
            if (r13 != 0) goto L_0x00e4
            if (r2 != 0) goto L_0x00d9
            androidx.transition.u0 r1 = androidx.transition.x0.b(r18)
            r1.d(r10)
            goto L_0x00e4
        L_0x00d9:
            r5.setTag(r9, r10)
            androidx.transition.Visibility$a r3 = new androidx.transition.Visibility$a
            r3.<init>(r1, r10, r5)
            r0.a(r3)
        L_0x00e4:
            return r2
        L_0x00e5:
            if (r8 == 0) goto L_0x0107
            int r5 = r8.getVisibility()
            androidx.transition.c1.i(r8, r11)
            android.animation.Animator r1 = r0.K0(r1, r8, r2, r3)
            if (r1 == 0) goto L_0x0103
            androidx.transition.Visibility$b r2 = new androidx.transition.Visibility$b
            r2.<init>(r8, r4, r12)
            r1.addListener(r2)
            androidx.transition.a.a(r1, r2)
            r0.a(r2)
            goto L_0x0106
        L_0x0103:
            androidx.transition.c1.i(r8, r5)
        L_0x0106:
            return r1
        L_0x0107:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.L0(android.view.ViewGroup, androidx.transition.p0, int, androidx.transition.p0, int):android.animation.Animator");
    }

    public void M0(int i10) {
        if ((i10 & -4) == 0) {
            this.f14476i1 = i10;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Nullable
    public String[] V() {
        return f14472i2;
    }

    public boolean X(@Nullable p0 p0Var, @Nullable p0 p0Var2) {
        if (p0Var == null && p0Var2 == null) {
            return false;
        }
        if (p0Var != null && p0Var2 != null && p0Var2.f14718a.containsKey(f14473v1) != p0Var.f14718a.containsKey(f14473v1)) {
            return false;
        }
        c G0 = G0(p0Var, p0Var2);
        if (G0.f14487a) {
            return G0.f14489c == 0 || G0.f14490d == 0;
        }
        return false;
    }

    public void k(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    @Nullable
    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        c G0 = G0(p0Var, p0Var2);
        if (!G0.f14487a) {
            return null;
        }
        if (G0.f14491e == null && G0.f14492f == null) {
            return null;
        }
        if (G0.f14488b) {
            return J0(viewGroup, p0Var, G0.f14489c, p0Var2, G0.f14490d);
        }
        return L0(viewGroup, p0Var, G0.f14489c, p0Var2, G0.f14490d);
    }
}
