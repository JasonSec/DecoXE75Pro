package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.util.m;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.m0;
import androidx.core.view.i1;
import androidx.core.view.o1;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.j;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import v2.a;

public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    static final int A = 2;
    static final int B = 4;
    static final int C = 8;
    private static final int D = a.n.Widget_Design_AppBarLayout;
    private static final int E = -1;

    /* renamed from: y  reason: collision with root package name */
    static final int f22535y = 0;

    /* renamed from: z  reason: collision with root package name */
    static final int f22536z = 1;

    /* renamed from: a  reason: collision with root package name */
    private int f22537a;

    /* renamed from: b  reason: collision with root package name */
    private int f22538b;

    /* renamed from: c  reason: collision with root package name */
    private int f22539c;

    /* renamed from: d  reason: collision with root package name */
    private int f22540d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f22541e;

    /* renamed from: f  reason: collision with root package name */
    private int f22542f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private WindowInsetsCompat f22543g;

    /* renamed from: h  reason: collision with root package name */
    private List<b> f22544h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f22545i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f22546j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f22547k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f22548l;
    @IdRes

    /* renamed from: m  reason: collision with root package name */
    private int f22549m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private WeakReference<View> f22550n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private final ColorStateList f22551o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private ValueAnimator f22552p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f22553q;

    /* renamed from: r  reason: collision with root package name */
    private final List<e> f22554r;

    /* renamed from: s  reason: collision with root package name */
    private final long f22555s;

    /* renamed from: t  reason: collision with root package name */
    private final TimeInterpolator f22556t;

    /* renamed from: u  reason: collision with root package name */
    private int[] f22557u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private Drawable f22558v;

    /* renamed from: w  reason: collision with root package name */
    private final float f22559w;

    /* renamed from: x  reason: collision with root package name */
    private Behavior f22560x;

    protected static class BaseBehavior<T extends AppBarLayout> extends e<T> {

        /* renamed from: x  reason: collision with root package name */
        private static final int f22561x = 600;

        /* renamed from: y  reason: collision with root package name */
        private static final double f22562y = 0.1d;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public int f22563q;

        /* renamed from: r  reason: collision with root package name */
        private int f22564r;

        /* renamed from: s  reason: collision with root package name */
        private ValueAnimator f22565s;

        /* renamed from: t  reason: collision with root package name */
        private SavedState f22566t;
        @Nullable

        /* renamed from: u  reason: collision with root package name */
        private WeakReference<View> f22567u;

        /* renamed from: v  reason: collision with root package name */
        private e f22568v;
        /* access modifiers changed from: private */

        /* renamed from: w  reason: collision with root package name */
        public boolean f22569w;

        protected static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* renamed from: c  reason: collision with root package name */
            boolean f22570c;

            /* renamed from: d  reason: collision with root package name */
            boolean f22571d;

            /* renamed from: e  reason: collision with root package name */
            int f22572e;

            /* renamed from: f  reason: collision with root package name */
            float f22573f;

            /* renamed from: g  reason: collision with root package name */
            boolean f22574g;

            class a implements Parcelable.ClassLoaderCreator<SavedState> {
                a() {
                }

                @Nullable
                /* renamed from: a */
                public SavedState createFromParcel(@NonNull Parcel parcel) {
                    return new SavedState(parcel, (ClassLoader) null);
                }

                @NonNull
                /* renamed from: b */
                public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }

                @NonNull
                /* renamed from: c */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }
            }

            public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                boolean z10 = true;
                this.f22570c = parcel.readByte() != 0;
                this.f22571d = parcel.readByte() != 0;
                this.f22572e = parcel.readInt();
                this.f22573f = parcel.readFloat();
                this.f22574g = parcel.readByte() == 0 ? false : z10;
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }

            public void writeToParcel(@NonNull Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f22570c ? (byte) 1 : 0);
                parcel.writeByte(this.f22571d ? (byte) 1 : 0);
                parcel.writeInt(this.f22572e);
                parcel.writeFloat(this.f22573f);
                parcel.writeByte(this.f22574g ? (byte) 1 : 0);
            }
        }

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f22575a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f22576b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f22575a = coordinatorLayout;
                this.f22576b = appBarLayout;
            }

            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                BaseBehavior.this.a0(this.f22575a, this.f22576b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        class b extends androidx.core.view.a {
            b() {
            }

            public void C(View view, @NonNull f0 f0Var) {
                super.C(view, f0Var);
                f0Var.I1(BaseBehavior.this.f22569w);
                f0Var.Z0(ScrollView.class.getName());
            }
        }

        class c implements m0 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f22579a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f22580b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ View f22581c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f22582d;

            c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
                this.f22579a = coordinatorLayout;
                this.f22580b = appBarLayout;
                this.f22581c = view;
                this.f22582d = i10;
            }

            public boolean perform(@NonNull View view, @Nullable m0.a aVar) {
                BaseBehavior.this.u(this.f22579a, this.f22580b, this.f22581c, 0, this.f22582d, new int[]{0, 0}, 1);
                return true;
            }
        }

        class d implements m0 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f22584a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f22585b;

            d(AppBarLayout appBarLayout, boolean z10) {
                this.f22584a = appBarLayout;
                this.f22585b = z10;
            }

            public boolean perform(@NonNull View view, @Nullable m0.a aVar) {
                this.f22584a.setExpanded(this.f22585b);
                return true;
            }
        }

        public static abstract class e<T extends AppBarLayout> {
            public abstract boolean a(@NonNull T t10);
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private boolean N0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10) {
            List<View> s10 = coordinatorLayout.s(t10);
            int size = s10.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.c f10 = ((CoordinatorLayout.e) s10.get(i10).getLayoutParams()).f();
                if (f10 instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) f10).V() != 0;
                }
            }
            return false;
        }

        private void O0(CoordinatorLayout coordinatorLayout, @NonNull T t10) {
            int topInset = t10.getTopInset() + t10.getPaddingTop();
            int X = X() - topInset;
            int s02 = s0(t10, X);
            if (s02 >= 0) {
                View childAt = t10.getChildAt(s02);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int c10 = layoutParams.c();
                if ((c10 & 17) == 17) {
                    int i10 = -childAt.getTop();
                    int i11 = -childAt.getBottom();
                    if (s02 == 0 && ViewCompat.U(t10) && ViewCompat.U(childAt)) {
                        i10 -= t10.getTopInset();
                    }
                    if (n0(c10, 2)) {
                        i11 += ViewCompat.e0(childAt);
                    } else if (n0(c10, 5)) {
                        int e02 = ViewCompat.e0(childAt) + i11;
                        if (X < e02) {
                            i10 = e02;
                        } else {
                            i11 = e02;
                        }
                    }
                    if (n0(c10, 32)) {
                        i10 += layoutParams.topMargin;
                        i11 -= layoutParams.bottomMargin;
                    }
                    i0(coordinatorLayout, t10, x.a.e(k0(X, i11, i10) + topInset, -t10.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void P0(CoordinatorLayout coordinatorLayout, @NonNull T t10) {
            View t02;
            ViewCompat.r1(coordinatorLayout, f0.a.f9734r.b());
            ViewCompat.r1(coordinatorLayout, f0.a.f9735s.b());
            if (t10.getTotalScrollRange() != 0 && (t02 = t0(coordinatorLayout)) != null && o0(t10)) {
                if (!ViewCompat.G0(coordinatorLayout)) {
                    ViewCompat.B1(coordinatorLayout, new b());
                }
                this.f22569w = g0(coordinatorLayout, t10, t02);
            }
        }

        private void Q0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10, int i10, int i11, boolean z10) {
            View r02 = r0(t10, i10);
            boolean z11 = false;
            if (r02 != null) {
                int c10 = ((LayoutParams) r02.getLayoutParams()).c();
                if ((c10 & 1) != 0) {
                    int e02 = ViewCompat.e0(r02);
                    if (i11 <= 0 || (c10 & 12) == 0 ? !((c10 & 2) == 0 || (-i10) < (r02.getBottom() - e02) - t10.getTopInset()) : (-i10) >= (r02.getBottom() - e02) - t10.getTopInset()) {
                        z11 = true;
                    }
                }
            }
            if (t10.r()) {
                z11 = t10.I(q0(coordinatorLayout));
            }
            boolean F = t10.F(z11);
            if (z10 || (F && N0(coordinatorLayout, t10))) {
                t10.jumpDrawablesToCurrentState();
            }
        }

        private boolean g0(CoordinatorLayout coordinatorLayout, @NonNull T t10, @NonNull View view) {
            boolean z10 = false;
            if (X() != (-t10.getTotalScrollRange())) {
                h0(coordinatorLayout, t10, f0.a.f9734r, false);
                z10 = true;
            }
            if (X() != 0) {
                if (view.canScrollVertically(-1)) {
                    int i10 = -t10.getDownNestedPreScrollRange();
                    if (i10 != 0) {
                        ViewCompat.u1(coordinatorLayout, f0.a.f9735s, (CharSequence) null, new c(coordinatorLayout, t10, view, i10));
                        return true;
                    }
                } else {
                    h0(coordinatorLayout, t10, f0.a.f9735s, true);
                    return true;
                }
            }
            return z10;
        }

        private void h0(CoordinatorLayout coordinatorLayout, @NonNull T t10, @NonNull f0.a aVar, boolean z10) {
            ViewCompat.u1(coordinatorLayout, aVar, (CharSequence) null, new d(t10, z10));
        }

        private void i0(CoordinatorLayout coordinatorLayout, @NonNull T t10, int i10, float f10) {
            int abs = Math.abs(X() - i10);
            float abs2 = Math.abs(f10);
            j0(coordinatorLayout, t10, i10, abs2 > 0.0f ? Math.round((((float) abs) / abs2) * 1000.0f) * 3 : (int) (((((float) abs) / ((float) t10.getHeight())) + 1.0f) * 150.0f));
        }

        private void j0(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11) {
            int X = X();
            if (X == i10) {
                ValueAnimator valueAnimator = this.f22565s;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f22565s.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f22565s;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f22565s = valueAnimator3;
                valueAnimator3.setInterpolator(com.google.android.material.animation.b.f22515e);
                this.f22565s.addUpdateListener(new a(coordinatorLayout, t10));
            } else {
                valueAnimator2.cancel();
            }
            this.f22565s.setDuration((long) Math.min(i11, 600));
            this.f22565s.setIntValues(new int[]{X, i10});
            this.f22565s.start();
        }

        private int k0(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        private boolean m0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10, @NonNull View view) {
            return t10.n() && coordinatorLayout.getHeight() - view.getHeight() <= t10.getHeight();
        }

        private static boolean n0(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        private boolean o0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((LayoutParams) appBarLayout.getChildAt(i10).getLayoutParams()).f22599a != 0) {
                    return true;
                }
            }
            return false;
        }

        private void p0(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19 || keyCode == 280 || keyCode == 92) {
                    if (((double) view.getScrollY()) < ((double) view.getMeasuredHeight()) * f22562y) {
                        appBarLayout.setExpanded(true);
                    }
                } else if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                    appBarLayout.setExpanded(false);
                }
            }
        }

        @Nullable
        private View q0(@NonNull CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof i1) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        @Nullable
        private static View r0(@NonNull AppBarLayout appBarLayout, int i10) {
            int abs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int s0(@NonNull T t10, int i10) {
            int childCount = t10.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (n0(layoutParams.c(), 32)) {
                    top -= layoutParams.topMargin;
                    bottom += layoutParams.bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        @Nullable
        private View t0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.e) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int w0(@NonNull T t10, int i10) {
            int abs = Math.abs(i10);
            int childCount = t10.getChildCount();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    break;
                }
                View childAt = t10.getChildAt(i12);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator d10 = layoutParams.d();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i12++;
                } else if (d10 != null) {
                    int c10 = layoutParams.c();
                    if ((c10 & 1) != 0) {
                        i11 = 0 + childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                        if ((c10 & 2) != 0) {
                            i11 -= ViewCompat.e0(childAt);
                        }
                    }
                    if (ViewCompat.U(childAt)) {
                        i11 -= t10.getTopInset();
                    }
                    if (i11 > 0) {
                        float f10 = (float) i11;
                        return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * d10.getInterpolation(((float) (abs - childAt.getTop())) / f10)));
                    }
                }
            }
            return i10;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ boolean y0(View view, AppBarLayout appBarLayout, View view2, KeyEvent keyEvent) {
            p0(keyEvent, view, appBarLayout);
            return false;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ boolean z0(View view, AppBarLayout appBarLayout, View view2, int i10, KeyEvent keyEvent) {
            p0(keyEvent, view, appBarLayout);
            return false;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: A0 */
        public void Y(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10) {
            O0(coordinatorLayout, t10);
            if (t10.r()) {
                t10.F(t10.I(q0(coordinatorLayout)));
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:32:0x00a8  */
        /* renamed from: B0 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r8, @androidx.annotation.NonNull T r9, int r10) {
            /*
                r7 = this;
                boolean r10 = super.p(r8, r9, r10)
                int r0 = r9.getPendingAction()
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState r1 = r7.f22566t
                r2 = 0
                if (r1 == 0) goto L_0x0054
                r3 = r0 & 8
                if (r3 != 0) goto L_0x0054
                boolean r0 = r1.f22570c
                if (r0 == 0) goto L_0x001e
                int r0 = r9.getTotalScrollRange()
                int r0 = -r0
            L_0x001a:
                r7.a0(r8, r9, r0)
                goto L_0x0076
            L_0x001e:
                boolean r0 = r1.f22571d
                if (r0 == 0) goto L_0x0026
            L_0x0022:
                r7.a0(r8, r9, r2)
                goto L_0x0076
            L_0x0026:
                int r0 = r1.f22572e
                android.view.View r0 = r9.getChildAt(r0)
                int r1 = r0.getBottom()
                int r1 = -r1
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState r3 = r7.f22566t
                boolean r3 = r3.f22574g
                if (r3 == 0) goto L_0x0041
                int r0 = androidx.core.view.ViewCompat.e0(r0)
                int r3 = r9.getTopInset()
                int r0 = r0 + r3
                goto L_0x004f
            L_0x0041:
                int r0 = r0.getHeight()
                float r0 = (float) r0
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState r3 = r7.f22566t
                float r3 = r3.f22573f
                float r0 = r0 * r3
                int r0 = java.lang.Math.round(r0)
            L_0x004f:
                int r1 = r1 + r0
                r7.a0(r8, r9, r1)
                goto L_0x0076
            L_0x0054:
                if (r0 == 0) goto L_0x0076
                r1 = r0 & 4
                r3 = 1
                if (r1 == 0) goto L_0x005d
                r1 = r3
                goto L_0x005e
            L_0x005d:
                r1 = r2
            L_0x005e:
                r4 = r0 & 2
                r5 = 0
                if (r4 == 0) goto L_0x006e
                int r0 = r9.getUpNestedPreScrollRange()
                int r0 = -r0
                if (r1 == 0) goto L_0x001a
                r7.i0(r8, r9, r0, r5)
                goto L_0x0076
            L_0x006e:
                r0 = r0 & r3
                if (r0 == 0) goto L_0x0076
                if (r1 == 0) goto L_0x0022
                r7.i0(r8, r9, r2, r5)
            L_0x0076:
                r9.A()
                r0 = 0
                r7.f22566t = r0
                int r0 = r7.K()
                int r1 = r9.getTotalScrollRange()
                int r1 = -r1
                int r0 = x.a.e(r0, r1, r2)
                r7.Q(r0)
                int r4 = r7.K()
                r5 = 0
                r6 = 1
                r1 = r7
                r2 = r8
                r3 = r9
                r1.Q0(r2, r3, r4, r5, r6)
                int r0 = r7.K()
                r9.v(r0)
                r7.P0(r8, r9)
                android.view.View r8 = r7.q0(r8)
                if (r8 == 0) goto L_0x00bf
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 28
                if (r0 < r1) goto L_0x00b7
                com.google.android.material.appbar.c r0 = new com.google.android.material.appbar.c
                r0.<init>(r7, r8, r9)
                r8.addOnUnhandledKeyEventListener(r0)
                goto L_0x00bf
            L_0x00b7:
                com.google.android.material.appbar.d r0 = new com.google.android.material.appbar.d
                r0.<init>(r7, r8, r9)
                r8.setOnKeyListener(r0)
            L_0x00bf:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.p(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int):boolean");
        }

        /* renamed from: C0 */
        public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10, int i10, int i11, int i12, int i13) {
            if (((CoordinatorLayout.e) t10.getLayoutParams()).height != -2) {
                return super.q(coordinatorLayout, t10, i10, i11, i12, i13);
            }
            coordinatorLayout.L(t10, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
            return true;
        }

        /* renamed from: D0 */
        public void u(CoordinatorLayout coordinatorLayout, @NonNull T t10, View view, int i10, int i11, int[] iArr, int i12) {
            int i13;
            int i14;
            if (i11 != 0) {
                if (i11 < 0) {
                    i14 = -t10.getTotalScrollRange();
                    i13 = t10.getDownNestedPreScrollRange() + i14;
                } else {
                    i14 = -t10.getUpNestedPreScrollRange();
                    i13 = 0;
                }
                int i15 = i14;
                int i16 = i13;
                if (i15 != i16) {
                    iArr[1] = Z(coordinatorLayout, t10, i11, i15, i16);
                }
            }
            if (t10.r()) {
                t10.F(t10.I(view));
            }
        }

        /* renamed from: E0 */
        public void x(CoordinatorLayout coordinatorLayout, @NonNull T t10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            if (i13 < 0) {
                iArr[1] = Z(coordinatorLayout, t10, i13, -t10.getDownNestedScrollRange(), 0);
            }
            if (i13 == 0) {
                P0(coordinatorLayout, t10);
            }
        }

        /* renamed from: F0 */
        public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                J0((SavedState) parcelable, true);
                super.B(coordinatorLayout, t10, this.f22566t.b());
                return;
            }
            super.B(coordinatorLayout, t10, parcelable);
            this.f22566t = null;
        }

        /* renamed from: G0 */
        public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10) {
            Parcelable C = super.C(coordinatorLayout, t10);
            SavedState K0 = K0(C, t10);
            return K0 == null ? C : K0;
        }

        /* renamed from: H0 */
        public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10, @NonNull View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t10.r() || m0(coordinatorLayout, t10, view));
            if (z10 && (valueAnimator = this.f22565s) != null) {
                valueAnimator.cancel();
            }
            this.f22567u = null;
            this.f22564r = i11;
            return z10;
        }

        /* renamed from: I0 */
        public void G(CoordinatorLayout coordinatorLayout, @NonNull T t10, View view, int i10) {
            if (this.f22564r == 0 || i10 == 1) {
                O0(coordinatorLayout, t10);
                if (t10.r()) {
                    t10.F(t10.I(view));
                }
            }
            this.f22567u = new WeakReference<>(view);
        }

        /* access modifiers changed from: package-private */
        public void J0(@Nullable SavedState savedState, boolean z10) {
            if (this.f22566t == null || z10) {
                this.f22566t = savedState;
            }
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public SavedState K0(@Nullable Parcelable parcelable, @NonNull T t10) {
            int K = K();
            int childCount = t10.getChildCount();
            boolean z10 = false;
            int i10 = 0;
            while (i10 < childCount) {
                View childAt = t10.getChildAt(i10);
                int bottom = childAt.getBottom() + K;
                if (childAt.getTop() + K > 0 || bottom < 0) {
                    i10++;
                } else {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f10156b;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z11 = K == 0;
                    savedState.f22571d = z11;
                    savedState.f22570c = !z11 && (-K) >= t10.getTotalScrollRange();
                    savedState.f22572e = i10;
                    if (bottom == ViewCompat.e0(childAt) + t10.getTopInset()) {
                        z10 = true;
                    }
                    savedState.f22574g = z10;
                    savedState.f22573f = ((float) bottom) / ((float) childAt.getHeight());
                    return savedState;
                }
            }
            return null;
        }

        public void L0(@Nullable e eVar) {
            this.f22568v = eVar;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: M0 */
        public int b0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t10, int i10, int i11, int i12) {
            int X = X();
            int i13 = 0;
            if (i11 == 0 || X < i11 || X > i12) {
                this.f22563q = 0;
            } else {
                int e10 = x.a.e(i10, i11, i12);
                if (X != e10) {
                    int w02 = t10.l() ? w0(t10, e10) : e10;
                    boolean Q = Q(w02);
                    int i14 = X - e10;
                    this.f22563q = e10 - w02;
                    int i15 = 1;
                    if (Q) {
                        while (i13 < t10.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) t10.getChildAt(i13).getLayoutParams();
                            c b10 = layoutParams.b();
                            if (!(b10 == null || (layoutParams.c() & 1) == 0)) {
                                b10.a(t10, t10.getChildAt(i13), (float) K());
                            }
                            i13++;
                        }
                    }
                    if (!Q && t10.l()) {
                        coordinatorLayout.j(t10);
                    }
                    t10.v(K());
                    if (e10 < X) {
                        i15 = -1;
                    }
                    Q0(coordinatorLayout, t10, e10, i15, false);
                    i13 = i14;
                }
            }
            P0(coordinatorLayout, t10);
            return i13;
        }

        /* access modifiers changed from: package-private */
        public int X() {
            return K() + this.f22563q;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: l0 */
        public boolean S(T t10) {
            e eVar = this.f22568v;
            if (eVar != null) {
                return eVar.a(t10);
            }
            WeakReference<View> weakReference = this.f22567u;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return view != null && view.isShown() && !view.canScrollVertically(-1);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: u0 */
        public int V(@NonNull T t10) {
            return -t10.getDownNestedScrollRange();
        }

        /* access modifiers changed from: package-private */
        /* renamed from: v0 */
        public int W(@NonNull T t10) {
            return t10.getTotalScrollRange();
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        public boolean x0() {
            ValueAnimator valueAnimator = this.f22565s;
            return valueAnimator != null && valueAnimator.isRunning();
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {

        public static abstract class a extends BaseBehavior.e<AppBarLayout> {
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public /* bridge */ /* synthetic */ boolean B0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10) {
            return super.p(coordinatorLayout, appBarLayout, i10);
        }

        public /* bridge */ /* synthetic */ boolean C0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.q(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        public /* bridge */ /* synthetic */ void D0(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.u(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        public /* bridge */ /* synthetic */ void E0(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.x(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        public /* bridge */ /* synthetic */ void F0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, Parcelable parcelable) {
            super.B(coordinatorLayout, appBarLayout, parcelable);
        }

        public /* bridge */ /* synthetic */ Parcelable G0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout) {
            return super.C(coordinatorLayout, appBarLayout);
        }

        public /* bridge */ /* synthetic */ boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.H(coordinatorLayout, view, motionEvent);
        }

        public /* bridge */ /* synthetic */ boolean H0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull View view, View view2, int i10, int i11) {
            return super.E(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        public /* bridge */ /* synthetic */ void I0(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i10) {
            super.G(coordinatorLayout, appBarLayout, view, i10);
        }

        public /* bridge */ /* synthetic */ int J() {
            return super.J();
        }

        public /* bridge */ /* synthetic */ int K() {
            return super.K();
        }

        public /* bridge */ /* synthetic */ boolean L() {
            return super.L();
        }

        public /* bridge */ /* synthetic */ void L0(@Nullable BaseBehavior.e eVar) {
            super.L0(eVar);
        }

        public /* bridge */ /* synthetic */ boolean M() {
            return super.M();
        }

        public /* bridge */ /* synthetic */ void O(boolean z10) {
            super.O(z10);
        }

        public /* bridge */ /* synthetic */ boolean P(int i10) {
            return super.P(i10);
        }

        public /* bridge */ /* synthetic */ boolean Q(int i10) {
            return super.Q(i10);
        }

        public /* bridge */ /* synthetic */ void R(boolean z10) {
            super.R(z10);
        }

        public /* bridge */ /* synthetic */ boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.o(coordinatorLayout, view, motionEvent);
        }
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: d  reason: collision with root package name */
        public static final int f22587d = 0;

        /* renamed from: e  reason: collision with root package name */
        public static final int f22588e = 1;

        /* renamed from: f  reason: collision with root package name */
        public static final int f22589f = 2;

        /* renamed from: g  reason: collision with root package name */
        public static final int f22590g = 4;

        /* renamed from: h  reason: collision with root package name */
        public static final int f22591h = 8;

        /* renamed from: i  reason: collision with root package name */
        public static final int f22592i = 16;

        /* renamed from: j  reason: collision with root package name */
        public static final int f22593j = 32;

        /* renamed from: k  reason: collision with root package name */
        static final int f22594k = 5;

        /* renamed from: l  reason: collision with root package name */
        static final int f22595l = 17;

        /* renamed from: m  reason: collision with root package name */
        static final int f22596m = 10;

        /* renamed from: n  reason: collision with root package name */
        public static final int f22597n = 0;

        /* renamed from: o  reason: collision with root package name */
        public static final int f22598o = 1;

        /* renamed from: a  reason: collision with root package name */
        int f22599a = 1;

        /* renamed from: b  reason: collision with root package name */
        private c f22600b;

        /* renamed from: c  reason: collision with root package name */
        Interpolator f22601c;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface ScrollEffect {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface ScrollFlags {
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(int i10, int i11, float f10) {
            super(i10, i11, f10);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.AppBarLayout_Layout);
            this.f22599a = obtainStyledAttributes.getInt(a.o.AppBarLayout_Layout_layout_scrollFlags, 0);
            f(obtainStyledAttributes.getInt(a.o.AppBarLayout_Layout_layout_scrollEffect, 0));
            int i10 = a.o.AppBarLayout_Layout_layout_scrollInterpolator;
            if (obtainStyledAttributes.hasValue(i10)) {
                this.f22601c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i10, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        @RequiresApi(19)
        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
        }

        @RequiresApi(19)
        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super(layoutParams);
            this.f22599a = layoutParams.f22599a;
            this.f22600b = layoutParams.f22600b;
            this.f22601c = layoutParams.f22601c;
        }

        @Nullable
        private c a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new d();
        }

        @Nullable
        public c b() {
            return this.f22600b;
        }

        public int c() {
            return this.f22599a;
        }

        public Interpolator d() {
            return this.f22601c;
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            int i10 = this.f22599a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        public void f(int i10) {
            this.f22600b = a(i10);
        }

        public void g(@Nullable c cVar) {
            this.f22600b = cVar;
        }

        public void h(int i10) {
            this.f22599a = i10;
        }

        public void i(Interpolator interpolator) {
            this.f22601c = interpolator;
        }
    }

    public interface OnOffsetChangedListener extends b<AppBarLayout> {
        void onOffsetChanged(AppBarLayout appBarLayout, int i10);
    }

    public static class ScrollingViewBehavior extends f {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.ScrollingViewBehavior_Layout);
            Z(obtainStyledAttributes.getDimensionPixelSize(a.o.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        private static int c0(@NonNull AppBarLayout appBarLayout) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.e) appBarLayout.getLayoutParams()).f();
            if (f10 instanceof BaseBehavior) {
                return ((BaseBehavior) f10).X();
            }
            return 0;
        }

        private void d0(@NonNull View view, @NonNull View view2) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.e) view2.getLayoutParams()).f();
            if (f10 instanceof BaseBehavior) {
                ViewCompat.f1(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) f10).f22563q) + X()) - T(view2));
            }
        }

        private void e0(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.r()) {
                    appBarLayout.F(appBarLayout.I(view));
                }
            }
        }

        public boolean A(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull Rect rect, boolean z10) {
            AppBarLayout b02 = S(coordinatorLayout.q(view));
            if (b02 != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f22668i;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    b02.setExpanded(false, !z10);
                    return true;
                }
            }
            return false;
        }

        public /* bridge */ /* synthetic */ int J() {
            return super.J();
        }

        public /* bridge */ /* synthetic */ int K() {
            return super.K();
        }

        public /* bridge */ /* synthetic */ boolean L() {
            return super.L();
        }

        public /* bridge */ /* synthetic */ boolean M() {
            return super.M();
        }

        public /* bridge */ /* synthetic */ void O(boolean z10) {
            super.O(z10);
        }

        public /* bridge */ /* synthetic */ boolean P(int i10) {
            return super.P(i10);
        }

        public /* bridge */ /* synthetic */ boolean Q(int i10) {
            return super.Q(i10);
        }

        public /* bridge */ /* synthetic */ void R(boolean z10) {
            super.R(z10);
        }

        /* access modifiers changed from: package-private */
        public float U(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int c02 = c0(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + c02 > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (((float) c02) / ((float) i10)) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* access modifiers changed from: package-private */
        public int W(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.W(view);
        }

        public /* bridge */ /* synthetic */ void Z(int i10) {
            super.Z(i10);
        }

        /* access modifiers changed from: package-private */
        @Nullable
        /* renamed from: b0 */
        public AppBarLayout S(@NonNull List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            d0(view, view2);
            e0(view, view2);
            return false;
        }

        public void m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            if (view2 instanceof AppBarLayout) {
                ViewCompat.r1(coordinatorLayout, f0.a.f9734r.b());
                ViewCompat.r1(coordinatorLayout, f0.a.f9735s.b());
                ViewCompat.B1(coordinatorLayout, (androidx.core.view.a) null);
            }
        }

        public /* bridge */ /* synthetic */ boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            return super.p(coordinatorLayout, view, i10);
        }

        public /* bridge */ /* synthetic */ boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12, int i13) {
            return super.q(coordinatorLayout, view, i10, i11, i12, i13);
        }
    }

    class a implements o1 {
        a() {
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            return AppBarLayout.this.w(windowInsetsCompat);
        }
    }

    public interface b<T extends AppBarLayout> {
        void onOffsetChanged(T t10, int i10);
    }

    public static abstract class c {
        public abstract void a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f10);
    }

    public static class d extends c {

        /* renamed from: c  reason: collision with root package name */
        private static final float f22603c = 0.3f;

        /* renamed from: a  reason: collision with root package name */
        private final Rect f22604a = new Rect();

        /* renamed from: b  reason: collision with root package name */
        private final Rect f22605b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        public void a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f10) {
            b(this.f22604a, appBarLayout, view);
            float abs = ((float) this.f22604a.top) - Math.abs(f10);
            if (abs <= 0.0f) {
                float d10 = 1.0f - x.a.d(Math.abs(abs / ((float) this.f22604a.height())), 0.0f, 1.0f);
                float height = (-abs) - ((((float) this.f22604a.height()) * 0.3f) * (1.0f - (d10 * d10)));
                view.setTranslationY(height);
                view.getDrawingRect(this.f22605b);
                this.f22605b.offset(0, (int) (-height));
                ViewCompat.M1(view, this.f22605b);
                return;
            }
            ViewCompat.M1(view, (Rect) null);
            view.setTranslationY(0.0f);
        }
    }

    public interface e {
        void a(@Dimension float f10, @ColorInt int i10);
    }

    public AppBarLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.appBarLayoutStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AppBarLayout(@androidx.annotation.NonNull android.content.Context r10, @androidx.annotation.Nullable android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            int r4 = D
            android.content.Context r10 = d3.a.c(r10, r11, r12, r4)
            r9.<init>(r10, r11, r12)
            r10 = -1
            r9.f22538b = r10
            r9.f22539c = r10
            r9.f22540d = r10
            r6 = 0
            r9.f22542f = r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.f22554r = r0
            android.content.Context r7 = r9.getContext()
            r0 = 1
            r9.setOrientation(r0)
            int r8 = android.os.Build.VERSION.SDK_INT
            android.view.ViewOutlineProvider r0 = r9.getOutlineProvider()
            android.view.ViewOutlineProvider r1 = android.view.ViewOutlineProvider.BACKGROUND
            if (r0 != r1) goto L_0x002f
            com.google.android.material.appbar.i.a(r9)
        L_0x002f:
            com.google.android.material.appbar.i.c(r9, r11, r12, r4)
            int[] r2 = v2.a.o.AppBarLayout
            int[] r5 = new int[r6]
            r0 = r7
            r1 = r11
            r3 = r12
            android.content.res.TypedArray r11 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r12 = v2.a.o.AppBarLayout_android_background
            android.graphics.drawable.Drawable r12 = r11.getDrawable(r12)
            androidx.core.view.ViewCompat.I1(r9, r12)
            int r12 = v2.a.o.AppBarLayout_liftOnScrollColor
            android.content.res.ColorStateList r12 = com.google.android.material.resources.c.a(r7, r11, r12)
            r9.f22551o = r12
            android.graphics.drawable.Drawable r0 = r9.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.ColorDrawable
            if (r0 == 0) goto L_0x0078
            android.graphics.drawable.Drawable r0 = r9.getBackground()
            android.graphics.drawable.ColorDrawable r0 = (android.graphics.drawable.ColorDrawable) r0
            com.google.android.material.shape.MaterialShapeDrawable r1 = new com.google.android.material.shape.MaterialShapeDrawable
            r1.<init>()
            int r0 = r0.getColor()
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.o0(r0)
            if (r12 == 0) goto L_0x0072
            r9.o(r1)
            goto L_0x0075
        L_0x0072:
            r9.p(r7, r1)
        L_0x0075:
            androidx.core.view.ViewCompat.I1(r9, r1)
        L_0x0078:
            int r12 = v2.a.c.motionDurationMedium2
            android.content.res.Resources r0 = r9.getResources()
            int r1 = v2.a.i.app_bar_elevation_anim_duration
            int r0 = r0.getInteger(r1)
            int r12 = c3.a.f(r7, r12, r0)
            long r0 = (long) r12
            r9.f22555s = r0
            int r12 = v2.a.c.motionEasingStandardInterpolator
            android.animation.TimeInterpolator r0 = com.google.android.material.animation.b.f22511a
            android.animation.TimeInterpolator r12 = c3.a.g(r7, r12, r0)
            r9.f22556t = r12
            int r12 = v2.a.o.AppBarLayout_expanded
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto L_0x00a4
            boolean r12 = r11.getBoolean(r12, r6)
            r9.B(r12, r6, r6)
        L_0x00a4:
            int r12 = v2.a.o.AppBarLayout_elevation
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto L_0x00b4
            int r12 = r11.getDimensionPixelSize(r12, r6)
            float r12 = (float) r12
            com.google.android.material.appbar.i.b(r9, r12)
        L_0x00b4:
            r12 = 26
            if (r8 < r12) goto L_0x00d6
            int r12 = v2.a.o.AppBarLayout_android_keyboardNavigationCluster
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto L_0x00c7
            boolean r12 = r11.getBoolean(r12, r6)
            r9.setKeyboardNavigationCluster(r12)
        L_0x00c7:
            int r12 = v2.a.o.AppBarLayout_android_touchscreenBlocksFocus
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto L_0x00d6
            boolean r12 = r11.getBoolean(r12, r6)
            r9.setTouchscreenBlocksFocus(r12)
        L_0x00d6:
            android.content.res.Resources r12 = r9.getResources()
            int r0 = v2.a.f.design_appbar_elevation
            float r12 = r12.getDimension(r0)
            r9.f22559w = r12
            int r12 = v2.a.o.AppBarLayout_liftOnScroll
            boolean r12 = r11.getBoolean(r12, r6)
            r9.f22548l = r12
            int r12 = v2.a.o.AppBarLayout_liftOnScrollTargetViewId
            int r10 = r11.getResourceId(r12, r10)
            r9.f22549m = r10
            int r10 = v2.a.o.AppBarLayout_statusBarForeground
            android.graphics.drawable.Drawable r10 = r11.getDrawable(r10)
            r9.setStatusBarForeground(r10)
            r11.recycle()
            com.google.android.material.appbar.AppBarLayout$a r10 = new com.google.android.material.appbar.AppBarLayout$a
            r10.<init>()
            androidx.core.view.ViewCompat.a2(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void B(boolean z10, boolean z11, boolean z12) {
        int i10 = 0;
        int i11 = (z10 ? 1 : 2) | (z11 ? 4 : 0);
        if (z12) {
            i10 = 8;
        }
        this.f22542f = i11 | i10;
        requestLayout();
    }

    private boolean D(boolean z10) {
        if (this.f22546j == z10) {
            return false;
        }
        this.f22546j = z10;
        refreshDrawableState();
        return true;
    }

    private boolean H() {
        return this.f22558v != null && getTopInset() > 0;
    }

    private boolean J() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return childAt.getVisibility() != 8 && !ViewCompat.U(childAt);
    }

    private void K(float f10, float f11) {
        ValueAnimator valueAnimator = this.f22552p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f10, f11});
        this.f22552p = ofFloat;
        ofFloat.setDuration(this.f22555s);
        this.f22552p.setInterpolator(this.f22556t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f22553q;
        if (animatorUpdateListener != null) {
            this.f22552p.addUpdateListener(animatorUpdateListener);
        }
        this.f22552p.start();
    }

    private void L() {
        setWillNotDraw(!H());
    }

    private void g() {
        WeakReference<View> weakReference = this.f22550n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f22550n = null;
    }

    @Nullable
    private View h(@Nullable View view) {
        int i10;
        if (this.f22550n == null && (i10 = this.f22549m) != -1) {
            View findViewById = view != null ? view.findViewById(i10) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f22549m);
            }
            if (findViewById != null) {
                this.f22550n = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f22550n;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean m() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((LayoutParams) getChildAt(i10).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void o(MaterialShapeDrawable materialShapeDrawable) {
        materialShapeDrawable.setAlpha(this.f22547k ? 255 : 0);
        materialShapeDrawable.o0(this.f22551o);
        this.f22553q = new a(this, materialShapeDrawable);
    }

    private void p(Context context, MaterialShapeDrawable materialShapeDrawable) {
        materialShapeDrawable.Z(context);
        this.f22553q = new b(this, materialShapeDrawable);
    }

    private void q() {
        Behavior behavior = this.f22560x;
        BaseBehavior.SavedState K0 = (behavior == null || this.f22538b == -1 || this.f22542f != 0) ? null : behavior.K0(AbsSavedState.f10156b, this);
        this.f22538b = -1;
        this.f22539c = -1;
        this.f22540d = -1;
        if (K0 != null) {
            this.f22560x.J0(K0, false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        int floatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.setAlpha(floatValue);
        for (e next : this.f22554r) {
            if (materialShapeDrawable.y() != null) {
                next.a(0.0f, materialShapeDrawable.y().withAlpha(floatValue).getDefaultColor());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.n0(floatValue);
        Drawable drawable = this.f22558v;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).n0(floatValue);
        }
        for (e a10 : this.f22554r) {
            a10.a(floatValue, materialShapeDrawable.D());
        }
    }

    /* access modifiers changed from: package-private */
    public void A() {
        this.f22542f = 0;
    }

    public boolean C(boolean z10) {
        this.f22545i = true;
        return D(z10);
    }

    public boolean E(boolean z10) {
        return G(z10, true);
    }

    /* access modifiers changed from: package-private */
    public boolean F(boolean z10) {
        return G(z10, !this.f22545i);
    }

    /* access modifiers changed from: package-private */
    public boolean G(boolean z10, boolean z11) {
        if (!z11 || this.f22547k == z10) {
            return false;
        }
        this.f22547k = z10;
        refreshDrawableState();
        if (!this.f22548l || !(getBackground() instanceof MaterialShapeDrawable)) {
            return true;
        }
        float f10 = 0.0f;
        if (this.f22551o != null) {
            float f11 = z10 ? 0.0f : 255.0f;
            if (z10) {
                f10 = 255.0f;
            }
            K(f11, f10);
            return true;
        }
        float f12 = z10 ? 0.0f : this.f22559w;
        if (z10) {
            f10 = this.f22559w;
        }
        K(f12, f10);
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean I(@Nullable View view) {
        View h10 = h(view);
        if (h10 != null) {
            view = h10;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    public void c(@NonNull e eVar) {
        this.f22554r.add(eVar);
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void d(@Nullable b bVar) {
        if (this.f22544h == null) {
            this.f22544h = new ArrayList();
        }
        if (bVar != null && !this.f22544h.contains(bVar)) {
            this.f22544h.add(bVar);
        }
    }

    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (H()) {
            int save = canvas.save();
            canvas.translate(0.0f, (float) (-this.f22537a));
            this.f22558v.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f22558v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public void e(OnOffsetChangedListener onOffsetChangedListener) {
        d(onOffsetChangedListener);
    }

    public void f() {
        this.f22554r.clear();
    }

    @NonNull
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f22560x = behavior;
        return behavior;
    }

    /* access modifiers changed from: package-private */
    public int getDownNestedPreScrollRange() {
        int i10;
        int e02;
        int i11 = this.f22539c;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.f22599a;
                if ((i13 & 5) == 5) {
                    int i14 = layoutParams.topMargin + layoutParams.bottomMargin;
                    if ((i13 & 8) != 0) {
                        e02 = ViewCompat.e0(childAt);
                    } else if ((i13 & 2) != 0) {
                        e02 = measuredHeight - ViewCompat.e0(childAt);
                    } else {
                        i10 = i14 + measuredHeight;
                        if (childCount == 0 && ViewCompat.U(childAt)) {
                            i10 = Math.min(i10, measuredHeight - getTopInset());
                        }
                        i12 += i10;
                    }
                    i10 = i14 + e02;
                    i10 = Math.min(i10, measuredHeight - getTopInset());
                    i12 += i10;
                } else if (i12 > 0) {
                    break;
                }
            }
        }
        int max = Math.max(0, i12);
        this.f22539c = max;
        return max;
    }

    /* access modifiers changed from: package-private */
    public int getDownNestedScrollRange() {
        int i10 = this.f22540d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                int i13 = layoutParams.f22599a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight;
                if ((i13 & 2) != 0) {
                    i12 -= ViewCompat.e0(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f22540d = max;
        return max;
    }

    @IdRes
    public int getLiftOnScrollTargetViewId() {
        return this.f22549m;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int e02 = ViewCompat.e0(this);
        if (e02 == 0) {
            int childCount = getChildCount();
            e02 = childCount >= 1 ? ViewCompat.e0(getChildAt(childCount - 1)) : 0;
            if (e02 == 0) {
                return getHeight() / 3;
            }
        }
        return (e02 * 2) + topInset;
    }

    /* access modifiers changed from: package-private */
    public int getPendingAction() {
        return this.f22542f;
    }

    @Nullable
    public Drawable getStatusBarForeground() {
        return this.f22558v;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.f22543g;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.r();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f22538b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.f22599a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight + layoutParams.topMargin + layoutParams.bottomMargin;
                if (i11 == 0 && ViewCompat.U(childAt)) {
                    i12 -= getTopInset();
                }
                if ((i13 & 2) != 0) {
                    i12 -= ViewCompat.e0(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f22538b = max;
        return max;
    }

    /* access modifiers changed from: package-private */
    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* access modifiers changed from: protected */
    /* renamed from: i */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    /* renamed from: j */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    /* renamed from: k */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return this.f22541e;
    }

    /* access modifiers changed from: package-private */
    public boolean n() {
        return getTotalScrollRange() != 0;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        if (this.f22557u == null) {
            this.f22557u = new int[4];
        }
        int[] iArr = this.f22557u;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f22546j;
        int i11 = a.c.state_liftable;
        if (!z10) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (!z10 || !this.f22547k) ? -a.c.state_lifted : a.c.state_lifted;
        int i12 = a.c.state_collapsible;
        if (!z10) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (!z10 || !this.f22547k) ? -a.c.state_collapsed : a.c.state_collapsed;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (ViewCompat.U(this) && J()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                ViewCompat.f1(getChildAt(childCount), topInset);
            }
        }
        q();
        this.f22541e = false;
        int childCount2 = getChildCount();
        int i14 = 0;
        while (true) {
            if (i14 >= childCount2) {
                break;
            } else if (((LayoutParams) getChildAt(i14).getLayoutParams()).d() != null) {
                this.f22541e = true;
                break;
            } else {
                i14++;
            }
        }
        Drawable drawable = this.f22558v;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f22545i) {
            if (!this.f22548l && !m()) {
                z11 = false;
            }
            D(z11);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && ViewCompat.U(this) && J()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = x.a.e(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        q();
    }

    public boolean r() {
        return this.f22548l;
    }

    public boolean s() {
        return this.f22547k;
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        j.d(this, f10);
    }

    public void setExpanded(boolean z10) {
        setExpanded(z10, ViewCompat.U0(this));
    }

    public void setExpanded(boolean z10, boolean z11) {
        B(z10, z11, true);
    }

    public void setLiftOnScroll(boolean z10) {
        this.f22548l = z10;
    }

    public void setLiftOnScrollTargetView(@Nullable View view) {
        this.f22549m = -1;
        if (view == null) {
            g();
        } else {
            this.f22550n = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(@IdRes int i10) {
        this.f22549m = i10;
        g();
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f22545i = z10;
    }

    public void setOrientation(int i10) {
        if (i10 == 1) {
            super.setOrientation(i10);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f22558v;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f22558v = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f22558v.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.d.m(this.f22558v, ViewCompat.Z(this));
                this.f22558v.setVisible(getVisibility() == 0, false);
                this.f22558v.setCallback(this);
            }
            L();
            ViewCompat.n1(this);
        }
    }

    public void setStatusBarForegroundColor(@ColorInt int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(@DrawableRes int i10) {
        setStatusBarForeground(e.a.b(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        i.b(this, f10);
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f22558v;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    /* access modifiers changed from: package-private */
    public void v(int i10) {
        this.f22537a = i10;
        if (!willNotDraw()) {
            ViewCompat.n1(this);
        }
        List<b> list = this.f22544h;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f22544h.get(i11);
                if (bVar != null) {
                    bVar.onOffsetChanged(this, i10);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f22558v;
    }

    /* access modifiers changed from: package-private */
    public WindowInsetsCompat w(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.U(this) ? windowInsetsCompat : null;
        if (!m.a(this.f22543g, windowInsetsCompat2)) {
            this.f22543g = windowInsetsCompat2;
            L();
            requestLayout();
        }
        return windowInsetsCompat;
    }

    public boolean x(@NonNull e eVar) {
        return this.f22554r.remove(eVar);
    }

    public void y(@Nullable b bVar) {
        List<b> list = this.f22544h;
        if (list != null && bVar != null) {
            list.remove(bVar);
        }
    }

    public void z(OnOffsetChangedListener onOffsetChangedListener) {
        y(onOffsetChangedListener);
    }
}
