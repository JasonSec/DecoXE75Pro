package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.v1;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.m0;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import v2.a;

public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    @VisibleForTesting
    static final int A0 = 500;
    private static final float B0 = 0.5f;
    private static final float C0 = 0.1f;
    private static final int D0 = 500;
    private static final int E0 = -1;
    private static final int F0 = 0;
    @VisibleForTesting
    static final int G0 = 1;
    private static final int H0 = a.n.Widget_Design_BottomSheet_Modal;

    /* renamed from: m0  reason: collision with root package name */
    public static final int f22868m0 = 1;

    /* renamed from: n0  reason: collision with root package name */
    public static final int f22869n0 = 2;

    /* renamed from: o0  reason: collision with root package name */
    public static final int f22870o0 = 3;

    /* renamed from: p0  reason: collision with root package name */
    public static final int f22871p0 = 4;

    /* renamed from: q0  reason: collision with root package name */
    public static final int f22872q0 = 5;

    /* renamed from: r0  reason: collision with root package name */
    public static final int f22873r0 = 6;

    /* renamed from: s0  reason: collision with root package name */
    public static final int f22874s0 = -1;

    /* renamed from: t0  reason: collision with root package name */
    public static final int f22875t0 = 1;

    /* renamed from: u0  reason: collision with root package name */
    public static final int f22876u0 = 2;

    /* renamed from: v0  reason: collision with root package name */
    public static final int f22877v0 = 4;

    /* renamed from: w0  reason: collision with root package name */
    public static final int f22878w0 = 8;

    /* renamed from: x0  reason: collision with root package name */
    public static final int f22879x0 = -1;

    /* renamed from: y0  reason: collision with root package name */
    public static final int f22880y0 = 0;

    /* renamed from: z0  reason: collision with root package name */
    private static final String f22881z0 = "BottomSheetBehavior";
    /* access modifiers changed from: private */
    public boolean A;
    /* access modifiers changed from: private */
    public int B;
    /* access modifiers changed from: private */
    public int C;
    private boolean D;
    private n E;
    private boolean F;
    private final BottomSheetBehavior<V>.defpackage.g G = new g(this, (a) null);
    @Nullable
    private ValueAnimator H;
    int I;
    int J;
    int K;
    float L = 0.5f;
    int M;
    float N = -1.0f;
    boolean O;
    /* access modifiers changed from: private */
    public boolean P;
    /* access modifiers changed from: private */
    public boolean Q = true;
    int R = 4;
    int S = 4;
    @Nullable
    androidx.customview.widget.d T;
    private boolean U;
    private int V;
    private boolean W;
    private float X = 0.1f;
    private int Y;
    int Z;

    /* renamed from: a0  reason: collision with root package name */
    int f22882a0;
    @Nullable

    /* renamed from: b0  reason: collision with root package name */
    WeakReference<V> f22883b0;
    @Nullable

    /* renamed from: c0  reason: collision with root package name */
    WeakReference<View> f22884c0;
    @Nullable

    /* renamed from: d0  reason: collision with root package name */
    WeakReference<View> f22885d0;
    @NonNull

    /* renamed from: e0  reason: collision with root package name */
    private final ArrayList<f> f22886e0 = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private int f22887f = 0;
    @Nullable

    /* renamed from: f0  reason: collision with root package name */
    private VelocityTracker f22888f0;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f22889g = true;

    /* renamed from: g0  reason: collision with root package name */
    int f22890g0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f22891h = false;

    /* renamed from: h0  reason: collision with root package name */
    private int f22892h0;

    /* renamed from: i  reason: collision with root package name */
    private float f22893i;

    /* renamed from: i0  reason: collision with root package name */
    boolean f22894i0;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f22895j;
    @Nullable

    /* renamed from: j0  reason: collision with root package name */
    private Map<View, Integer> f22896j0;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f22897k;
    @VisibleForTesting

    /* renamed from: k0  reason: collision with root package name */
    final SparseIntArray f22898k0 = new SparseIntArray();

    /* renamed from: l  reason: collision with root package name */
    private boolean f22899l;

    /* renamed from: l0  reason: collision with root package name */
    private final d.c f22900l0 = new d();

    /* renamed from: m  reason: collision with root package name */
    private int f22901m;

    /* renamed from: n  reason: collision with root package name */
    private int f22902n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public MaterialShapeDrawable f22903o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f22904p;

    /* renamed from: q  reason: collision with root package name */
    private int f22905q = -1;

    /* renamed from: r  reason: collision with root package name */
    private int f22906r = -1;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public int f22907s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f22908t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f22909u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f22910v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public boolean f22911w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f22912x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public boolean f22913y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public boolean f22914z;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface SaveFlags {
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        final int f22915c;

        /* renamed from: d  reason: collision with root package name */
        int f22916d;

        /* renamed from: e  reason: collision with root package name */
        boolean f22917e;

        /* renamed from: f  reason: collision with root package name */
        boolean f22918f;

        /* renamed from: g  reason: collision with root package name */
        boolean f22919g;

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

        public SavedState(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22915c = parcel.readInt();
            this.f22916d = parcel.readInt();
            boolean z10 = false;
            this.f22917e = parcel.readInt() == 1;
            this.f22918f = parcel.readInt() == 1;
            this.f22919g = parcel.readInt() == 1 ? true : z10;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i10) {
            super(parcelable);
            this.f22915c = i10;
        }

        public SavedState(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f22915c = bottomSheetBehavior.R;
            this.f22916d = bottomSheetBehavior.f22897k;
            this.f22917e = bottomSheetBehavior.f22889g;
            this.f22918f = bottomSheetBehavior.O;
            this.f22919g = bottomSheetBehavior.P;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22915c);
            parcel.writeInt(this.f22916d);
            parcel.writeInt(this.f22917e ? 1 : 0);
            parcel.writeInt(this.f22918f ? 1 : 0);
            parcel.writeInt(this.f22919g ? 1 : 0);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface StableState {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f22920a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f22921b;

        a(View view, int i10) {
            this.f22920a = view;
            this.f22921b = i10;
        }

        public void run() {
            BottomSheetBehavior.this.t1(this.f22920a, this.f22921b, false);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f22903o != null) {
                BottomSheetBehavior.this.f22903o.p0(floatValue);
            }
        }
    }

    class c implements j0.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f22924a;

        c(boolean z10) {
            this.f22924a = z10;
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, j0.f fVar) {
            boolean z10;
            int i10;
            int i11;
            int i12;
            v1 f10 = windowInsetsCompat.f(WindowInsetsCompat.Type.i());
            v1 f11 = windowInsetsCompat.f(WindowInsetsCompat.Type.f());
            int unused = BottomSheetBehavior.this.C = f10.f8997b;
            boolean q10 = j0.q(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f22909u) {
                int unused2 = BottomSheetBehavior.this.B = windowInsetsCompat.o();
                paddingBottom = fVar.f24128d + BottomSheetBehavior.this.B;
            }
            if (BottomSheetBehavior.this.f22910v) {
                paddingLeft = (q10 ? fVar.f24127c : fVar.f24125a) + f10.f8996a;
            }
            if (BottomSheetBehavior.this.f22911w) {
                paddingRight = (q10 ? fVar.f24125a : fVar.f24127c) + f10.f8998c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (!BottomSheetBehavior.this.f22913y || marginLayoutParams.leftMargin == (i12 = f10.f8996a)) {
                z10 = false;
            } else {
                marginLayoutParams.leftMargin = i12;
                z10 = true;
            }
            if (BottomSheetBehavior.this.f22914z && marginLayoutParams.rightMargin != (i11 = f10.f8998c)) {
                marginLayoutParams.rightMargin = i11;
                z10 = true;
            }
            if (!BottomSheetBehavior.this.A || marginLayoutParams.topMargin == (i10 = f10.f8997b)) {
                z11 = z10;
            } else {
                marginLayoutParams.topMargin = i10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f22924a) {
                int unused3 = BottomSheetBehavior.this.f22907s = f11.f8999d;
            }
            if (BottomSheetBehavior.this.f22909u || this.f22924a) {
                BottomSheetBehavior.this.y1(false);
            }
            return windowInsetsCompat;
        }
    }

    class d extends d.c {

        /* renamed from: a  reason: collision with root package name */
        private long f22926a;

        d() {
        }

        private boolean n(@NonNull View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f22882a0 + bottomSheetBehavior.t0()) / 2;
        }

        public int a(@NonNull View view, int i10, int i11) {
            return view.getLeft();
        }

        public int b(@NonNull View view, int i10, int i11) {
            return x.a.e(i10, BottomSheetBehavior.this.t0(), e(view));
        }

        public int e(@NonNull View view) {
            return BottomSheetBehavior.this.j0() ? BottomSheetBehavior.this.f22882a0 : BottomSheetBehavior.this.M;
        }

        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.Q) {
                BottomSheetBehavior.this.l1(1);
            }
        }

        public void k(@NonNull View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.p0(i11);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x003b, code lost:
            if (r9 > r7.f22927b.K) goto L_0x012a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0090, code lost:
            if (java.lang.Math.abs(r8.getTop() - r7.f22927b.t0()) < java.lang.Math.abs(r8.getTop() - r7.f22927b.K)) goto L_0x0010;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00cf, code lost:
            if (r7.f22927b.r1() == false) goto L_0x012a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f1, code lost:
            if (java.lang.Math.abs(r9 - r7.f22927b.J) < java.lang.Math.abs(r9 - r7.f22927b.M)) goto L_0x0010;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x010d, code lost:
            if (r7.f22927b.r1() != false) goto L_0x00ad;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0127, code lost:
            if (r7.f22927b.r1() == false) goto L_0x012a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0034, code lost:
            if (r10.o1(r0, (((float) r9) * 100.0f) / ((float) r10.f22882a0)) != false) goto L_0x0010;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void l(@androidx.annotation.NonNull android.view.View r8, float r9, float r10) {
            /*
                r7 = this;
                r0 = 0
                int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                r2 = 6
                r3 = 3
                r4 = 4
                if (r1 >= 0) goto L_0x003f
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r9 = r9.f22889g
                if (r9 == 0) goto L_0x0013
            L_0x0010:
                r2 = r3
                goto L_0x012a
            L_0x0013:
                int r9 = r8.getTop()
                long r0 = java.lang.System.currentTimeMillis()
                long r5 = r7.f22926a
                long r0 = r0 - r5
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r10 = r10.r1()
                if (r10 == 0) goto L_0x0037
                float r9 = (float) r9
                r10 = 1120403456(0x42c80000, float:100.0)
                float r9 = r9 * r10
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r2 = r10.f22882a0
                float r2 = (float) r2
                float r9 = r9 / r2
                boolean r9 = r10.o1(r0, r9)
                if (r9 == 0) goto L_0x00ad
                goto L_0x0010
            L_0x0037:
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r10 = r10.K
                if (r9 <= r10) goto L_0x0010
                goto L_0x012a
            L_0x003f:
                com.google.android.material.bottomsheet.BottomSheetBehavior r1 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r5 = r1.O
                if (r5 == 0) goto L_0x0094
                boolean r1 = r1.q1(r8, r10)
                if (r1 == 0) goto L_0x0094
                float r9 = java.lang.Math.abs(r9)
                float r0 = java.lang.Math.abs(r10)
                int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r9 >= 0) goto L_0x0062
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r9 = r9.f22895j
                float r9 = (float) r9
                int r9 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
                if (r9 > 0) goto L_0x0068
            L_0x0062:
                boolean r9 = r7.n(r8)
                if (r9 == 0) goto L_0x006b
            L_0x0068:
                r2 = 5
                goto L_0x012a
            L_0x006b:
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r9 = r9.f22889g
                if (r9 == 0) goto L_0x0074
                goto L_0x0010
            L_0x0074:
                int r9 = r8.getTop()
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r10 = r10.t0()
                int r9 = r9 - r10
                int r9 = java.lang.Math.abs(r9)
                int r10 = r8.getTop()
                com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r0 = r0.K
                int r10 = r10 - r0
                int r10 = java.lang.Math.abs(r10)
                if (r9 >= r10) goto L_0x012a
                goto L_0x0010
            L_0x0094:
                int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r0 == 0) goto L_0x00d2
                float r9 = java.lang.Math.abs(r9)
                float r10 = java.lang.Math.abs(r10)
                int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                if (r9 <= 0) goto L_0x00a5
                goto L_0x00d2
            L_0x00a5:
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r9 = r9.f22889g
                if (r9 == 0) goto L_0x00b0
            L_0x00ad:
                r2 = r4
                goto L_0x012a
            L_0x00b0:
                int r9 = r8.getTop()
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r10 = r10.K
                int r10 = r9 - r10
                int r10 = java.lang.Math.abs(r10)
                com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r0 = r0.M
                int r9 = r9 - r0
                int r9 = java.lang.Math.abs(r9)
                if (r10 >= r9) goto L_0x00ad
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r9 = r9.r1()
                if (r9 == 0) goto L_0x012a
                goto L_0x00ad
            L_0x00d2:
                int r9 = r8.getTop()
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r10 = r10.f22889g
                if (r10 == 0) goto L_0x00f5
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r10 = r10.J
                int r10 = r9 - r10
                int r10 = java.lang.Math.abs(r10)
                com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r0 = r0.M
                int r9 = r9 - r0
                int r9 = java.lang.Math.abs(r9)
                if (r10 >= r9) goto L_0x00ad
                goto L_0x0010
            L_0x00f5:
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r0 = r10.K
                if (r9 >= r0) goto L_0x0110
                int r10 = r10.M
                int r10 = r9 - r10
                int r10 = java.lang.Math.abs(r10)
                if (r9 >= r10) goto L_0x0107
                goto L_0x0010
            L_0x0107:
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r9 = r9.r1()
                if (r9 == 0) goto L_0x012a
                goto L_0x00ad
            L_0x0110:
                int r10 = r9 - r0
                int r10 = java.lang.Math.abs(r10)
                com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r0 = r0.M
                int r9 = r9 - r0
                int r9 = java.lang.Math.abs(r9)
                if (r10 >= r9) goto L_0x00ad
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r9 = r9.r1()
                if (r9 == 0) goto L_0x012a
                goto L_0x00ad
            L_0x012a:
                com.google.android.material.bottomsheet.BottomSheetBehavior r9 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r10 = r9.s1()
                r9.t1(r8, r2, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.d.l(android.view.View, float, float):void");
        }

        public boolean m(@NonNull View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.R;
            if (i11 == 1 || bottomSheetBehavior.f22894i0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f22890g0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f22885d0;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f22926a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f22883b0;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements m0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f22928a;

        e(int i10) {
            this.f22928a = i10;
        }

        public boolean perform(@NonNull View view, @Nullable m0.a aVar) {
            BottomSheetBehavior.this.b(this.f22928a);
            return true;
        }
    }

    public static abstract class f {
        /* access modifiers changed from: package-private */
        public void a(@NonNull View view) {
        }

        public abstract void b(@NonNull View view, float f10);

        public abstract void c(@NonNull View view, int i10);
    }

    private class g {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f22930a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f22931b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f22932c;

        class a implements Runnable {
            a() {
            }

            public void run() {
                boolean unused = g.this.f22931b = false;
                androidx.customview.widget.d dVar = BottomSheetBehavior.this.T;
                if (dVar == null || !dVar.o(true)) {
                    g gVar = g.this;
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    if (bottomSheetBehavior.R == 2) {
                        bottomSheetBehavior.l1(gVar.f22930a);
                        return;
                    }
                    return;
                }
                g gVar2 = g.this;
                gVar2.c(gVar2.f22930a);
            }
        }

        private g() {
            this.f22932c = new a();
        }

        /* synthetic */ g(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }

        /* access modifiers changed from: package-private */
        public void c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f22883b0;
            if (weakReference != null && weakReference.get() != null) {
                this.f22930a = i10;
                if (!this.f22931b) {
                    ViewCompat.p1((View) BottomSheetBehavior.this.f22883b0.get(), this.f22932c);
                    this.f22931b = true;
                }
            }
        }
    }

    public BottomSheetBehavior() {
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        int i10;
        this.f22902n = context.getResources().getDimensionPixelSize(a.f.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.BottomSheetBehavior_Layout);
        int i11 = a.o.BottomSheetBehavior_Layout_backgroundTint;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f22904p = com.google.android.material.resources.c.a(context, obtainStyledAttributes, i11);
        }
        if (obtainStyledAttributes.hasValue(a.o.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.E = n.e(context, attributeSet, a.c.bottomSheetStyle, H0).m();
        }
        m0(context);
        n0();
        this.N = obtainStyledAttributes.getDimension(a.o.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i12 = a.o.BottomSheetBehavior_Layout_android_maxWidth;
        if (obtainStyledAttributes.hasValue(i12)) {
            f1(obtainStyledAttributes.getDimensionPixelSize(i12, -1));
        }
        int i13 = a.o.BottomSheetBehavior_Layout_android_maxHeight;
        if (obtainStyledAttributes.hasValue(i13)) {
            e1(obtainStyledAttributes.getDimensionPixelSize(i13, -1));
        }
        int i14 = a.o.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i14);
        if (peekValue == null || (i10 = peekValue.data) != -1) {
            g1(obtainStyledAttributes.getDimensionPixelSize(i14, -1));
        } else {
            g1(i10);
        }
        c1(obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_behavior_hideable, false));
        Z0(obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        Y0(obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        k1(obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        W0(obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_behavior_draggable, true));
        i1(obtainStyledAttributes.getInt(a.o.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        a1(obtainStyledAttributes.getFloat(a.o.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i15 = a.o.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i15);
        X0((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(i15, 0) : peekValue2.data);
        j1(obtainStyledAttributes.getInt(a.o.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500));
        this.f22909u = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f22910v = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f22911w = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f22912x = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.f22913y = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.f22914z = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.A = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.D = obtainStyledAttributes.getBoolean(a.o.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        obtainStyledAttributes.recycle();
        this.f22893i = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    private int F0(int i10) {
        if (i10 == 3) {
            return t0();
        }
        if (i10 == 4) {
            return this.M;
        }
        if (i10 == 5) {
            return this.f22882a0;
        }
        if (i10 == 6) {
            return this.K;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    private float G0() {
        VelocityTracker velocityTracker = this.f22888f0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f22893i);
        return this.f22888f0.getYVelocity(this.f22890g0);
    }

    private boolean I0() {
        return this.R == 3 && (this.D || t0() == 0);
    }

    private boolean N0(V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && ViewCompat.O0(v10);
    }

    private void Q0(View view, f0.a aVar, int i10) {
        ViewCompat.u1(view, aVar, (CharSequence) null, l0(i10));
    }

    private void R0() {
        this.f22890g0 = -1;
        VelocityTracker velocityTracker = this.f22888f0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f22888f0 = null;
        }
    }

    private void S0(@NonNull SavedState savedState) {
        int i10 = this.f22887f;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.f22897k = savedState.f22916d;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.f22889g = savedState.f22917e;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.O = savedState.f22918f;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.P = savedState.f22919g;
            }
        }
    }

    private void T0(V v10, Runnable runnable) {
        if (N0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    private int c0(View view, @StringRes int i10, int i11) {
        return ViewCompat.c(view, view.getResources().getString(i10), l0(i11));
    }

    private void e0() {
        int g02 = g0();
        if (this.f22889g) {
            this.M = Math.max(this.f22882a0 - g02, this.J);
        } else {
            this.M = this.f22882a0 - g02;
        }
    }

    private void f0() {
        this.K = (int) (((float) this.f22882a0) * (1.0f - this.L));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        r0 = r3.f22907s;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int g0() {
        /*
            r3 = this;
            boolean r0 = r3.f22899l
            if (r0 == 0) goto L_0x001d
            int r0 = r3.f22901m
            int r1 = r3.f22882a0
            int r2 = r3.Z
            int r2 = r2 * 9
            int r2 = r2 / 16
            int r1 = r1 - r2
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r3.Y
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r3.B
            int r0 = r0 + r1
            return r0
        L_0x001d:
            boolean r0 = r3.f22908t
            if (r0 != 0) goto L_0x0033
            boolean r0 = r3.f22909u
            if (r0 != 0) goto L_0x0033
            int r0 = r3.f22907s
            if (r0 <= 0) goto L_0x0033
            int r1 = r3.f22897k
            int r2 = r3.f22902n
            int r0 = r0 + r2
            int r0 = java.lang.Math.max(r1, r0)
            return r0
        L_0x0033:
            int r0 = r3.f22897k
            int r1 = r3.B
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.g0():int");
    }

    private float i0(int i10) {
        float f10;
        float f11;
        int i11 = this.M;
        if (i10 > i11 || i11 == t0()) {
            int i12 = this.M;
            f10 = (float) (i12 - i10);
            f11 = (float) (this.f22882a0 - i12);
        } else {
            int i13 = this.M;
            f10 = (float) (i13 - i10);
            f11 = (float) (i13 - t0());
        }
        return f10 / f11;
    }

    /* access modifiers changed from: private */
    public boolean j0() {
        return L0() && M0();
    }

    private void k0(View view, int i10) {
        if (view != null) {
            ViewCompat.r1(view, 524288);
            ViewCompat.r1(view, 262144);
            ViewCompat.r1(view, 1048576);
            int i11 = this.f22898k0.get(i10, -1);
            if (i11 != -1) {
                ViewCompat.r1(view, i11);
                this.f22898k0.delete(i10);
            }
        }
    }

    private m0 l0(int i10) {
        return new e(i10);
    }

    private void m0(@NonNull Context context) {
        if (this.E != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.E);
            this.f22903o = materialShapeDrawable;
            materialShapeDrawable.Z(context);
            ColorStateList colorStateList = this.f22904p;
            if (colorStateList != null) {
                this.f22903o.o0(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16842801, typedValue, true);
            this.f22903o.setTint(typedValue.data);
        }
    }

    private void n0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.H = ofFloat;
        ofFloat.setDuration(500);
        this.H.addUpdateListener(new b());
    }

    private void n1(@NonNull View view) {
        boolean z10 = Build.VERSION.SDK_INT >= 29 && !K0() && !this.f22899l;
        if (this.f22909u || this.f22910v || this.f22911w || this.f22913y || this.f22914z || this.A || z10) {
            j0.f(view, new c(z10));
        }
    }

    private boolean p1() {
        return this.T != null && (this.Q || this.R == 1);
    }

    @NonNull
    public static <V extends View> BottomSheetBehavior<V> r0(@NonNull V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.e) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.e) layoutParams).f();
            if (f10 instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) f10;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    private int s0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    /* access modifiers changed from: private */
    public void t1(View view, int i10, boolean z10) {
        int F02 = F0(i10);
        androidx.customview.widget.d dVar = this.T;
        if (dVar != null && (!z10 ? dVar.X(view, view.getLeft(), F02) : dVar.V(view.getLeft(), F02))) {
            l1(2);
            w1(i10, true);
            this.G.c(i10);
            return;
        }
        l1(i10);
    }

    private void u1() {
        WeakReference<V> weakReference = this.f22883b0;
        if (weakReference != null) {
            v1((View) weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.f22884c0;
        if (weakReference2 != null) {
            v1(weakReference2.get(), 1);
        }
    }

    private void v1(View view, int i10) {
        f0.a aVar;
        if (view != null) {
            k0(view, i10);
            int i11 = 6;
            if (!this.f22889g && this.R != 6) {
                this.f22898k0.put(i10, c0(view, a.m.bottomsheet_action_expand_halfway, 6));
            }
            if (this.O && M0() && this.R != 5) {
                Q0(view, f0.a.f9742z, 5);
            }
            int i12 = this.R;
            if (i12 == 3) {
                if (this.f22889g) {
                    i11 = 4;
                }
                aVar = f0.a.f9741y;
            } else if (i12 == 4) {
                if (this.f22889g) {
                    i11 = 3;
                }
                aVar = f0.a.f9740x;
            } else if (i12 == 6) {
                Q0(view, f0.a.f9741y, 4);
                Q0(view, f0.a.f9740x, 3);
                return;
            } else {
                return;
            }
            Q0(view, aVar, i11);
        }
    }

    private void w1(int i10, boolean z10) {
        boolean I0;
        ValueAnimator valueAnimator;
        if (i10 != 2 && this.F != (I0 = I0()) && this.f22903o != null) {
            this.F = I0;
            float f10 = 0.0f;
            if (!z10 || (valueAnimator = this.H) == null) {
                ValueAnimator valueAnimator2 = this.H;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.H.cancel();
                }
                MaterialShapeDrawable materialShapeDrawable = this.f22903o;
                if (!this.F) {
                    f10 = 1.0f;
                }
                materialShapeDrawable.p0(f10);
            } else if (valueAnimator.isRunning()) {
                this.H.reverse();
            } else {
                if (!I0) {
                    f10 = 1.0f;
                }
                this.H.setFloatValues(new float[]{1.0f - f10, f10});
                this.H.start();
            }
        }
    }

    private void x1(boolean z10) {
        Map<View, Integer> map;
        int intValue;
        WeakReference<V> weakReference = this.f22883b0;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z10) {
                    if (this.f22896j0 == null) {
                        this.f22896j0 = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i10 = 0; i10 < childCount; i10++) {
                    V childAt = coordinatorLayout.getChildAt(i10);
                    if (childAt != this.f22883b0.get()) {
                        if (z10) {
                            this.f22896j0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            if (this.f22891h) {
                                intValue = 4;
                            }
                        } else if (this.f22891h && (map = this.f22896j0) != null && map.containsKey(childAt)) {
                            intValue = this.f22896j0.get(childAt).intValue();
                        }
                        ViewCompat.R1(childAt, intValue);
                    }
                }
                if (!z10) {
                    this.f22896j0 = null;
                } else if (this.f22891h) {
                    ((View) this.f22883b0.get()).sendAccessibilityEvent(8);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void y1(boolean z10) {
        View view;
        if (this.f22883b0 != null) {
            e0();
            if (this.R == 4 && (view = (View) this.f22883b0.get()) != null) {
                if (z10) {
                    b(4);
                } else {
                    view.requestLayout();
                }
            }
        }
    }

    public int A0() {
        if (this.f22899l) {
            return -1;
        }
        return this.f22897k;
    }

    public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.B(coordinatorLayout, v10, savedState.b());
        S0(savedState);
        int i10 = savedState.f22915c;
        if (i10 == 1 || i10 == 2) {
            i10 = 4;
        }
        this.R = i10;
        this.S = i10;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public int B0() {
        return this.f22901m;
    }

    @NonNull
    public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10) {
        return new SavedState(super.C(coordinatorLayout, v10), (BottomSheetBehavior<?>) this);
    }

    public int C0() {
        return this.f22887f;
    }

    public int D0() {
        return this.f22895j;
    }

    public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10, int i11) {
        this.V = 0;
        this.W = false;
        return (i10 & 2) != 0;
    }

    public boolean E0() {
        return this.P;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0035, code lost:
        if (r4.getTop() <= r2.K) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0065, code lost:
        if (java.lang.Math.abs(r3 - r2.J) < java.lang.Math.abs(r3 - r2.M)) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007b, code lost:
        if (r1() != false) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008b, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.M)) goto L_0x00a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a7, code lost:
        if (java.lang.Math.abs(r3 - r2.K) < java.lang.Math.abs(r3 - r2.M)) goto L_0x00a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void G(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r3, @androidx.annotation.NonNull V r4, @androidx.annotation.NonNull android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.t0()
            r0 = 3
            if (r3 != r6) goto L_0x000f
            r2.l1(r0)
            return
        L_0x000f:
            boolean r3 = r2.O0()
            if (r3 == 0) goto L_0x0024
            java.lang.ref.WeakReference<android.view.View> r3 = r2.f22885d0
            if (r3 == 0) goto L_0x0023
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L_0x0023
            boolean r3 = r2.W
            if (r3 != 0) goto L_0x0024
        L_0x0023:
            return
        L_0x0024:
            int r3 = r2.V
            r5 = 6
            if (r3 <= 0) goto L_0x0039
            boolean r3 = r2.f22889g
            if (r3 == 0) goto L_0x002f
            goto L_0x00aa
        L_0x002f:
            int r3 = r4.getTop()
            int r6 = r2.K
            if (r3 <= r6) goto L_0x00aa
            goto L_0x00a9
        L_0x0039:
            boolean r3 = r2.O
            if (r3 == 0) goto L_0x0049
            float r3 = r2.G0()
            boolean r3 = r2.q1(r4, r3)
            if (r3 == 0) goto L_0x0049
            r0 = 5
            goto L_0x00aa
        L_0x0049:
            int r3 = r2.V
            r6 = 4
            if (r3 != 0) goto L_0x008e
            int r3 = r4.getTop()
            boolean r1 = r2.f22889g
            if (r1 == 0) goto L_0x0068
            int r5 = r2.J
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.M
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L_0x0092
            goto L_0x00aa
        L_0x0068:
            int r1 = r2.K
            if (r3 >= r1) goto L_0x007e
            int r1 = r2.M
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L_0x0077
            goto L_0x00aa
        L_0x0077:
            boolean r3 = r2.r1()
            if (r3 == 0) goto L_0x00a9
            goto L_0x0092
        L_0x007e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.M
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L_0x0092
            goto L_0x00a9
        L_0x008e:
            boolean r3 = r2.f22889g
            if (r3 == 0) goto L_0x0094
        L_0x0092:
            r0 = r6
            goto L_0x00aa
        L_0x0094:
            int r3 = r4.getTop()
            int r0 = r2.K
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.M
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L_0x0092
        L_0x00a9:
            r0 = r5
        L_0x00aa:
            r3 = 0
            r2.t1(r4, r0, r3)
            r2.W = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.G(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    public boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.R == 1 && actionMasked == 0) {
            return true;
        }
        if (p1()) {
            this.T.M(motionEvent);
        }
        if (actionMasked == 0) {
            R0();
        }
        if (this.f22888f0 == null) {
            this.f22888f0 = VelocityTracker.obtain();
        }
        this.f22888f0.addMovement(motionEvent);
        if (p1() && actionMasked == 2 && !this.U && Math.abs(((float) this.f22892h0) - motionEvent.getY()) > ((float) this.T.E())) {
            this.T.d(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.U;
    }

    public boolean H0() {
        return this.Q;
    }

    public boolean J0() {
        return this.f22889g;
    }

    public boolean K0() {
        return this.f22908t;
    }

    public boolean L0() {
        return this.O;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean M0() {
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean O0() {
        return true;
    }

    public void P0(@NonNull f fVar) {
        this.f22886e0.remove(fVar);
    }

    /* access modifiers changed from: package-private */
    public void U0(@Nullable View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.f22884c0) == null) {
            this.f22884c0 = new WeakReference<>(view);
            v1(view, 1);
            return;
        }
        k0(weakReference.get(), 1);
        this.f22884c0 = null;
    }

    @Deprecated
    public void V0(f fVar) {
        Log.w(f22881z0, "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        this.f22886e0.clear();
        if (fVar != null) {
            this.f22886e0.add(fVar);
        }
    }

    public void W0(boolean z10) {
        this.Q = z10;
    }

    public void X0(int i10) {
        if (i10 >= 0) {
            this.I = i10;
            w1(this.R, true);
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    public void Y0(boolean z10) {
        if (this.f22889g != z10) {
            this.f22889g = z10;
            if (this.f22883b0 != null) {
                e0();
            }
            l1((!this.f22889g || this.R != 6) ? this.R : 3);
            w1(this.R, true);
            u1();
        }
    }

    public void Z0(boolean z10) {
        this.f22908t = z10;
    }

    public void a1(@FloatRange(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.L = f10;
        if (this.f22883b0 != null) {
            f0();
        }
    }

    public void b(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        } else if (this.O || i10 != 5) {
            int i11 = (i10 != 6 || !this.f22889g || F0(i10) > this.J) ? i10 : 3;
            WeakReference<V> weakReference = this.f22883b0;
            if (weakReference == null || weakReference.get() == null) {
                l1(i10);
                return;
            }
            View view = (View) this.f22883b0.get();
            T0(view, new a(view, i11));
        } else {
            Log.w(f22881z0, "Cannot set state: " + i10);
        }
    }

    public void b1(float f10) {
        this.X = f10;
    }

    public void c1(boolean z10) {
        if (this.O != z10) {
            this.O = z10;
            if (!z10 && this.R == 5) {
                b(4);
            }
            u1();
        }
    }

    public void d0(@NonNull f fVar) {
        if (!this.f22886e0.contains(fVar)) {
            this.f22886e0.add(fVar);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void d1(boolean z10) {
        this.O = z10;
    }

    public void e1(@Px int i10) {
        this.f22906r = i10;
    }

    public void f1(@Px int i10) {
        this.f22905q = i10;
    }

    public void g1(int i10) {
        h1(i10, false);
    }

    public int getState() {
        return this.R;
    }

    public float h0() {
        WeakReference<V> weakReference = this.f22883b0;
        if (weakReference == null || weakReference.get() == null) {
            return -1.0f;
        }
        return i0(((View) this.f22883b0.get()).getTop());
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h1(int r4, boolean r5) {
        /*
            r3 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r4 != r0) goto L_0x000c
            boolean r4 = r3.f22899l
            if (r4 != 0) goto L_0x0015
            r3.f22899l = r1
            goto L_0x001f
        L_0x000c:
            boolean r0 = r3.f22899l
            if (r0 != 0) goto L_0x0017
            int r0 = r3.f22897k
            if (r0 == r4) goto L_0x0015
            goto L_0x0017
        L_0x0015:
            r1 = r2
            goto L_0x001f
        L_0x0017:
            r3.f22899l = r2
            int r4 = java.lang.Math.max(r2, r4)
            r3.f22897k = r4
        L_0x001f:
            if (r1 == 0) goto L_0x0024
            r3.y1(r5)
        L_0x0024:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.h1(int, boolean):void");
    }

    public void i1(int i10) {
        this.f22887f = i10;
    }

    public void j1(int i10) {
        this.f22895j = i10;
    }

    public void k(@NonNull CoordinatorLayout.e eVar) {
        super.k(eVar);
        this.f22883b0 = null;
        this.T = null;
    }

    public void k1(boolean z10) {
        this.P = z10;
    }

    /* access modifiers changed from: package-private */
    public void l1(int i10) {
        View view;
        if (this.R != i10) {
            this.R = i10;
            if (i10 == 4 || i10 == 3 || i10 == 6 || (this.O && i10 == 5)) {
                this.S = i10;
            }
            WeakReference<V> weakReference = this.f22883b0;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                if (i10 == 3) {
                    x1(true);
                } else if (i10 == 6 || i10 == 5 || i10 == 4) {
                    x1(false);
                }
                w1(i10, true);
                for (int i11 = 0; i11 < this.f22886e0.size(); i11++) {
                    this.f22886e0.get(i11).c(view, i10);
                }
                u1();
            }
        }
    }

    public void m1(boolean z10) {
        this.f22891h = z10;
    }

    public void n() {
        super.n();
        this.f22883b0 = null;
        this.T = null;
    }

    public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        androidx.customview.widget.d dVar;
        if (!v10.isShown() || !this.Q) {
            this.U = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            R0();
        }
        if (this.f22888f0 == null) {
            this.f22888f0 = VelocityTracker.obtain();
        }
        this.f22888f0.addMovement(motionEvent);
        View view = null;
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f22892h0 = (int) motionEvent.getY();
            if (this.R != 2) {
                WeakReference<View> weakReference = this.f22885d0;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.D(view2, x10, this.f22892h0)) {
                    this.f22890g0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f22894i0 = true;
                }
            }
            this.U = this.f22890g0 == -1 && !coordinatorLayout.D(v10, x10, this.f22892h0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f22894i0 = false;
            this.f22890g0 = -1;
            if (this.U) {
                this.U = false;
                return false;
            }
        }
        if (!this.U && (dVar = this.T) != null && dVar.W(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f22885d0;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.U && this.R != 1 && !coordinatorLayout.D(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.T != null && Math.abs(((float) this.f22892h0) - motionEvent.getY()) > ((float) this.T.E());
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void o0() {
        this.H = null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean o1(long j10, @FloatRange(from = 0.0d, to = 100.0d) float f10) {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ee A[LOOP:0: B:48:0x00e6->B:50:0x00ee, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean p(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r5, @androidx.annotation.NonNull V r6, int r7) {
        /*
            r4 = this;
            boolean r0 = androidx.core.view.ViewCompat.U(r5)
            r1 = 1
            if (r0 == 0) goto L_0x0010
            boolean r0 = androidx.core.view.ViewCompat.U(r6)
            if (r0 != 0) goto L_0x0010
            r6.setFitsSystemWindows(r1)
        L_0x0010:
            java.lang.ref.WeakReference<V> r0 = r4.f22883b0
            if (r0 != 0) goto L_0x005e
            android.content.res.Resources r0 = r5.getResources()
            int r2 = v2.a.f.design_bottom_sheet_peek_height_min
            int r0 = r0.getDimensionPixelSize(r2)
            r4.f22901m = r0
            r4.n1(r6)
            com.google.android.material.bottomsheet.c r0 = new com.google.android.material.bottomsheet.c
            r0.<init>(r6)
            androidx.core.view.ViewCompat.y2(r6, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r6)
            r4.f22883b0 = r0
            com.google.android.material.shape.MaterialShapeDrawable r0 = r4.f22903o
            if (r0 == 0) goto L_0x004b
            androidx.core.view.ViewCompat.I1(r6, r0)
            com.google.android.material.shape.MaterialShapeDrawable r0 = r4.f22903o
            float r2 = r4.N
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0047
            float r2 = androidx.core.view.ViewCompat.R(r6)
        L_0x0047:
            r0.n0(r2)
            goto L_0x0052
        L_0x004b:
            android.content.res.ColorStateList r0 = r4.f22904p
            if (r0 == 0) goto L_0x0052
            androidx.core.view.ViewCompat.J1(r6, r0)
        L_0x0052:
            r4.u1()
            int r0 = androidx.core.view.ViewCompat.V(r6)
            if (r0 != 0) goto L_0x005e
            androidx.core.view.ViewCompat.R1(r6, r1)
        L_0x005e:
            androidx.customview.widget.d r0 = r4.T
            if (r0 != 0) goto L_0x006a
            androidx.customview.widget.d$c r0 = r4.f22900l0
            androidx.customview.widget.d r0 = androidx.customview.widget.d.q(r5, r0)
            r4.T = r0
        L_0x006a:
            int r0 = r6.getTop()
            r5.K(r6, r7)
            int r7 = r5.getWidth()
            r4.Z = r7
            int r5 = r5.getHeight()
            r4.f22882a0 = r5
            int r5 = r6.getHeight()
            r4.Y = r5
            int r7 = r4.f22882a0
            int r5 = r7 - r5
            int r2 = r4.C
            if (r5 >= r2) goto L_0x0096
            boolean r5 = r4.f22912x
            if (r5 == 0) goto L_0x0092
            r4.Y = r7
            goto L_0x0096
        L_0x0092:
            int r5 = r7 - r2
            r4.Y = r5
        L_0x0096:
            int r5 = r4.Y
            int r7 = r7 - r5
            r5 = 0
            int r7 = java.lang.Math.max(r5, r7)
            r4.J = r7
            r4.f0()
            r4.e0()
            int r7 = r4.R
            r2 = 3
            if (r7 != r2) goto L_0x00b3
            int r7 = r4.t0()
        L_0x00af:
            androidx.core.view.ViewCompat.f1(r6, r7)
            goto L_0x00d6
        L_0x00b3:
            r2 = 6
            if (r7 != r2) goto L_0x00b9
            int r7 = r4.K
            goto L_0x00af
        L_0x00b9:
            boolean r2 = r4.O
            if (r2 == 0) goto L_0x00c3
            r2 = 5
            if (r7 != r2) goto L_0x00c3
            int r7 = r4.f22882a0
            goto L_0x00af
        L_0x00c3:
            r2 = 4
            if (r7 != r2) goto L_0x00c9
            int r7 = r4.M
            goto L_0x00af
        L_0x00c9:
            if (r7 == r1) goto L_0x00ce
            r2 = 2
            if (r7 != r2) goto L_0x00d6
        L_0x00ce:
            int r7 = r6.getTop()
            int r0 = r0 - r7
            androidx.core.view.ViewCompat.f1(r6, r0)
        L_0x00d6:
            int r7 = r4.R
            r4.w1(r7, r5)
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            android.view.View r0 = r4.q0(r6)
            r7.<init>(r0)
            r4.f22885d0 = r7
        L_0x00e6:
            java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior$f> r7 = r4.f22886e0
            int r7 = r7.size()
            if (r5 >= r7) goto L_0x00fc
            java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior$f> r7 = r4.f22886e0
            java.lang.Object r7 = r7.get(r5)
            com.google.android.material.bottomsheet.BottomSheetBehavior$f r7 = (com.google.android.material.bottomsheet.BottomSheetBehavior.f) r7
            r7.a(r6)
            int r5 = r5 + 1
            goto L_0x00e6
        L_0x00fc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.p(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    /* access modifiers changed from: package-private */
    public void p0(int i10) {
        View view = (View) this.f22883b0.get();
        if (view != null && !this.f22886e0.isEmpty()) {
            float i02 = i0(i10);
            for (int i11 = 0; i11 < this.f22886e0.size(); i11++) {
                this.f22886e0.get(i11).b(view, i02);
            }
        }
    }

    public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(s0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f22905q, marginLayoutParams.width), s0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f22906r, marginLayoutParams.height));
        return true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @Nullable
    public View q0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (ViewCompat.W0(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View q02 = q0(viewGroup.getChildAt(i10));
                if (q02 != null) {
                    return q02;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean q1(@NonNull View view, float f10) {
        if (this.P) {
            return true;
        }
        if (!M0() || view.getTop() < this.M) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f10 * this.X)) - ((float) this.M)) / ((float) g0()) > 0.5f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean r1() {
        return false;
    }

    public boolean s(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, float f10, float f11) {
        WeakReference<View> weakReference;
        if (!O0() || (weakReference = this.f22885d0) == null || view != weakReference.get()) {
            return false;
        }
        return this.R != 3 || super.s(coordinatorLayout, v10, view, f10, f11);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean s1() {
        return true;
    }

    public int t0() {
        if (this.f22889g) {
            return this.J;
        }
        return Math.max(this.I, this.f22912x ? 0 : this.C);
    }

    public void u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        int i13;
        if (i12 != 1) {
            WeakReference<View> weakReference = this.f22885d0;
            View view2 = weakReference != null ? weakReference.get() : null;
            if (!O0() || view == view2) {
                int top = v10.getTop();
                int i14 = top - i11;
                if (i11 <= 0) {
                    if (i11 < 0 && !view.canScrollVertically(-1)) {
                        if (i14 > this.M && !j0()) {
                            int i15 = top - this.M;
                            iArr[1] = i15;
                            ViewCompat.f1(v10, -i15);
                            i13 = 4;
                        } else if (this.Q) {
                            iArr[1] = i11;
                            ViewCompat.f1(v10, -i11);
                            l1(1);
                        } else {
                            return;
                        }
                    }
                    p0(v10.getTop());
                    this.V = i11;
                    this.W = true;
                } else if (i14 < t0()) {
                    int t02 = top - t0();
                    iArr[1] = t02;
                    ViewCompat.f1(v10, -t02);
                    i13 = 3;
                } else if (this.Q) {
                    iArr[1] = i11;
                    ViewCompat.f1(v10, -i11);
                    l1(1);
                    p0(v10.getTop());
                    this.V = i11;
                    this.W = true;
                } else {
                    return;
                }
                l1(i13);
                p0(v10.getTop());
                this.V = i11;
                this.W = true;
            }
        }
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float u0() {
        return this.L;
    }

    public float v0() {
        return this.X;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int w0() {
        return this.S;
    }

    public void x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
    }

    /* access modifiers changed from: package-private */
    public MaterialShapeDrawable x0() {
        return this.f22903o;
    }

    @Px
    public int y0() {
        return this.f22906r;
    }

    @Px
    public int z0() {
        return this.f22905q;
    }
}
