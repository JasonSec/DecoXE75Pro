package androidx.drawerlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.v1;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.m0;
import androidx.core.view.d0;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import f0.a;
import java.util.ArrayList;
import java.util.List;

public class DrawerLayout extends ViewGroup implements androidx.customview.widget.c {
    private static final String L = "DrawerLayout";
    private static final int[] M = {16843828};
    private static final boolean O2 = true;
    public static final int P = 0;
    public static final int Q = 1;
    public static final int S = 2;
    private static final int V1 = 160;
    private static final String V2 = "androidx.drawerlayout.widget.DrawerLayout";
    public static final int W = 0;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f10999b1 = 1;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f11000b2 = 400;

    /* renamed from: i1  reason: collision with root package name */
    public static final int f11001i1 = 2;

    /* renamed from: i2  reason: collision with root package name */
    private static final boolean f11002i2 = false;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f11003v1 = 3;

    /* renamed from: v2  reason: collision with root package name */
    private static final boolean f11004v2 = true;

    /* renamed from: w2  reason: collision with root package name */
    private static final float f11005w2 = 1.0f;

    /* renamed from: w3  reason: collision with root package name */
    private static boolean f11006w3 = false;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f11007x1 = 64;

    /* renamed from: x2  reason: collision with root package name */
    static final int[] f11008x2 = {16842931};

    /* renamed from: y1  reason: collision with root package name */
    private static final int f11009y1 = -1728053248;

    /* renamed from: y2  reason: collision with root package name */
    static final boolean f11010y2 = true;
    private CharSequence A;
    private Object B;
    private boolean C;
    private Drawable D;
    private Drawable E;
    private Drawable F;
    private Drawable G;
    private final ArrayList<View> H;
    private Rect I;
    private Matrix J;
    private final m0 K;

    /* renamed from: a  reason: collision with root package name */
    private final d f11011a;

    /* renamed from: b  reason: collision with root package name */
    private float f11012b;

    /* renamed from: c  reason: collision with root package name */
    private int f11013c;

    /* renamed from: d  reason: collision with root package name */
    private int f11014d;

    /* renamed from: e  reason: collision with root package name */
    private float f11015e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f11016f;

    /* renamed from: g  reason: collision with root package name */
    private final androidx.customview.widget.d f11017g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.customview.widget.d f11018h;

    /* renamed from: i  reason: collision with root package name */
    private final h f11019i;

    /* renamed from: j  reason: collision with root package name */
    private final h f11020j;

    /* renamed from: k  reason: collision with root package name */
    private int f11021k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f11022l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f11023m;

    /* renamed from: n  reason: collision with root package name */
    private int f11024n;

    /* renamed from: o  reason: collision with root package name */
    private int f11025o;

    /* renamed from: p  reason: collision with root package name */
    private int f11026p;

    /* renamed from: q  reason: collision with root package name */
    private int f11027q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f11028r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private e f11029s;

    /* renamed from: t  reason: collision with root package name */
    private List<e> f11030t;

    /* renamed from: u  reason: collision with root package name */
    private float f11031u;

    /* renamed from: v  reason: collision with root package name */
    private float f11032v;

    /* renamed from: w  reason: collision with root package name */
    private Drawable f11033w;

    /* renamed from: x  reason: collision with root package name */
    private Drawable f11034x;

    /* renamed from: y  reason: collision with root package name */
    private Drawable f11035y;

    /* renamed from: z  reason: collision with root package name */
    private CharSequence f11036z;

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        int f11037c = 0;

        /* renamed from: d  reason: collision with root package name */
        int f11038d;

        /* renamed from: e  reason: collision with root package name */
        int f11039e;

        /* renamed from: f  reason: collision with root package name */
        int f11040f;

        /* renamed from: g  reason: collision with root package name */
        int f11041g;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f11037c = parcel.readInt();
            this.f11038d = parcel.readInt();
            this.f11039e = parcel.readInt();
            this.f11040f = parcel.readInt();
            this.f11041g = parcel.readInt();
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f11037c);
            parcel.writeInt(this.f11038d);
            parcel.writeInt(this.f11039e);
            parcel.writeInt(this.f11040f);
            parcel.writeInt(this.f11041g);
        }
    }

    class a implements m0 {
        a() {
        }

        public boolean perform(@NonNull View view, @Nullable m0.a aVar) {
            if (!DrawerLayout.this.D(view) || DrawerLayout.this.r(view) == 2) {
                return false;
            }
            DrawerLayout.this.f(view);
            return true;
        }
    }

    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    class c extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        private final Rect f11044d = new Rect();

        c() {
        }

        private void J(f0 f0Var, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (DrawerLayout.A(childAt)) {
                    f0Var.c(childAt);
                }
            }
        }

        private void K(f0 f0Var, f0 f0Var2) {
            Rect rect = this.f11044d;
            f0Var2.t(rect);
            f0Var.V0(rect);
            f0Var.a2(f0Var2.E0());
            f0Var.A1(f0Var2.O());
            f0Var.Z0(f0Var2.w());
            f0Var.d1(f0Var2.A());
            f0Var.j1(f0Var2.q0());
            f0Var.m1(f0Var2.s0());
            f0Var.R0(f0Var2.i0());
            f0Var.J1(f0Var2.A0());
            f0Var.a(f0Var2.p());
        }

        public void B(View view, AccessibilityEvent accessibilityEvent) {
            super.B(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.V2);
        }

        public void C(View view, f0 f0Var) {
            if (DrawerLayout.f11010y2) {
                super.C(view, f0Var);
            } else {
                f0 I0 = f0.I0(f0Var);
                super.C(view, I0);
                f0Var.L1(view);
                ViewParent l02 = ViewCompat.l0(view);
                if (l02 instanceof View) {
                    f0Var.C1((View) l02);
                }
                K(f0Var, I0);
                I0.L0();
                J(f0Var, (ViewGroup) view);
            }
            f0Var.Z0(DrawerLayout.V2);
            f0Var.l1(false);
            f0Var.m1(false);
            f0Var.N0(f0.a.f9722f);
            f0Var.N0(f0.a.f9723g);
        }

        public boolean E(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f11010y2 || DrawerLayout.A(view)) {
                return super.E(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        public boolean w(View view, AccessibilityEvent accessibilityEvent) {
            CharSequence s10;
            if (accessibilityEvent.getEventType() != 32) {
                return super.w(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View p10 = DrawerLayout.this.p();
            if (p10 == null || (s10 = DrawerLayout.this.s(DrawerLayout.this.t(p10))) == null) {
                return true;
            }
            text.add(s10);
            return true;
        }
    }

    static final class d extends androidx.core.view.a {
        d() {
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            if (!DrawerLayout.A(view)) {
                f0Var.C1((View) null);
            }
        }
    }

    public interface e {
        void a(@NonNull View view);

        void b(@NonNull View view);

        void c(int i10);

        void d(@NonNull View view, float f10);
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* renamed from: e  reason: collision with root package name */
        private static final int f11046e = 1;

        /* renamed from: f  reason: collision with root package name */
        private static final int f11047f = 2;

        /* renamed from: g  reason: collision with root package name */
        private static final int f11048g = 4;

        /* renamed from: a  reason: collision with root package name */
        public int f11049a;

        /* renamed from: b  reason: collision with root package name */
        float f11050b;

        /* renamed from: c  reason: collision with root package name */
        boolean f11051c;

        /* renamed from: d  reason: collision with root package name */
        int f11052d;

        public f(int i10, int i11) {
            super(i10, i11);
            this.f11049a = 0;
        }

        public f(int i10, int i11, int i12) {
            this(i10, i11);
            this.f11049a = i12;
        }

        public f(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f11049a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f11008x2);
            this.f11049a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public f(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f11049a = 0;
        }

        public f(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f11049a = 0;
        }

        public f(@NonNull f fVar) {
            super(fVar);
            this.f11049a = 0;
            this.f11049a = fVar.f11049a;
        }
    }

    public static abstract class g implements e {
        public void a(View view) {
        }

        public void b(View view) {
        }

        public void c(int i10) {
        }

        public void d(View view, float f10) {
        }
    }

    private class h extends d.c {

        /* renamed from: a  reason: collision with root package name */
        private final int f11053a;

        /* renamed from: b  reason: collision with root package name */
        private androidx.customview.widget.d f11054b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f11055c = new a();

        class a implements Runnable {
            a() {
            }

            public void run() {
                h.this.o();
            }
        }

        h(int i10) {
            this.f11053a = i10;
        }

        private void n() {
            int i10 = 3;
            if (this.f11053a == 3) {
                i10 = 5;
            }
            View n10 = DrawerLayout.this.n(i10);
            if (n10 != null) {
                DrawerLayout.this.f(n10);
            }
        }

        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            if (DrawerLayout.this.c(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = DrawerLayout.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i10, width));
        }

        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        public int d(View view) {
            if (DrawerLayout.this.E(view)) {
                return view.getWidth();
            }
            return 0;
        }

        public void f(int i10, int i11) {
            DrawerLayout drawerLayout;
            int i12;
            if ((i10 & 1) == 1) {
                drawerLayout = DrawerLayout.this;
                i12 = 3;
            } else {
                drawerLayout = DrawerLayout.this;
                i12 = 5;
            }
            View n10 = drawerLayout.n(i12);
            if (n10 != null && DrawerLayout.this.r(n10) == 0) {
                this.f11054b.d(n10, i11);
            }
        }

        public boolean g(int i10) {
            return false;
        }

        public void h(int i10, int i11) {
            DrawerLayout.this.postDelayed(this.f11055c, 160);
        }

        public void i(View view, int i10) {
            ((f) view.getLayoutParams()).f11051c = false;
            n();
        }

        public void j(int i10) {
            DrawerLayout.this.V(i10, this.f11054b.z());
        }

        public void k(View view, int i10, int i11, int i12, int i13) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.c(view, 3) ? (float) (i10 + width) : (float) (DrawerLayout.this.getWidth() - i10)) / ((float) width);
            DrawerLayout.this.S(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        public void l(View view, float f10, float f11) {
            int i10;
            float u10 = DrawerLayout.this.u(view);
            int width = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                int i11 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
                i10 = (i11 > 0 || (i11 == 0 && u10 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && u10 > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f11054b.V(i10, view.getTop());
            DrawerLayout.this.invalidate();
        }

        public boolean m(View view, int i10) {
            return DrawerLayout.this.E(view) && DrawerLayout.this.c(view, this.f11053a) && DrawerLayout.this.r(view) == 0;
        }

        /* access modifiers changed from: package-private */
        public void o() {
            View view;
            int i10;
            int B = this.f11054b.B();
            int i11 = 0;
            boolean z10 = this.f11053a == 3;
            if (z10) {
                view = DrawerLayout.this.n(3);
                if (view != null) {
                    i11 = -view.getWidth();
                }
                i10 = i11 + B;
            } else {
                view = DrawerLayout.this.n(5);
                i10 = DrawerLayout.this.getWidth() - B;
            }
            if (view == null) {
                return;
            }
            if (((z10 && view.getLeft() < i10) || (!z10 && view.getLeft() > i10)) && DrawerLayout.this.r(view) == 0) {
                this.f11054b.X(view, i10, view.getTop());
                ((f) view.getLayoutParams()).f11051c = true;
                DrawerLayout.this.invalidate();
                n();
                DrawerLayout.this.b();
            }
        }

        public void p() {
            DrawerLayout.this.removeCallbacks(this.f11055c);
        }

        public void q(androidx.customview.widget.d dVar) {
            this.f11054b = dVar;
        }
    }

    static {
        boolean z10 = true;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29) {
            z10 = false;
        }
        f11006w3 = z10;
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.C0161a.drawerLayoutStyle);
    }

    /* JADX INFO: finally extract failed */
    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11011a = new d();
        this.f11014d = -1728053248;
        this.f11016f = new Paint();
        this.f11023m = true;
        this.f11024n = 3;
        this.f11025o = 3;
        this.f11026p = 3;
        this.f11027q = 3;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.K = new a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f11013c = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        h hVar = new h(3);
        this.f11019i = hVar;
        h hVar2 = new h(5);
        this.f11020j = hVar2;
        androidx.customview.widget.d p10 = androidx.customview.widget.d.p(this, 1.0f, hVar);
        this.f11017g = p10;
        p10.T(1);
        p10.U(f11);
        hVar.q(p10);
        androidx.customview.widget.d p11 = androidx.customview.widget.d.p(this, 1.0f, hVar2);
        this.f11018h = p11;
        p11.T(2);
        p11.U(f11);
        hVar2.q(p11);
        setFocusableInTouchMode(true);
        ViewCompat.R1(this, 1);
        ViewCompat.B1(this, new c());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.U(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(M);
            try {
                this.f11033w = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.j.DrawerLayout, i10, 0);
        try {
            int i11 = a.j.DrawerLayout_elevation;
            this.f11012b = obtainStyledAttributes2.hasValue(i11) ? obtainStyledAttributes2.getDimension(i11, 0.0f) : getResources().getDimension(a.c.def_drawer_elevation);
            obtainStyledAttributes2.recycle();
            this.H = new ArrayList<>();
        } catch (Throwable th2) {
            obtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    static boolean A(View view) {
        return (ViewCompat.V(view) == 4 || ViewCompat.V(view) == 2) ? false : true;
    }

    private boolean H(float f10, float f11, View view) {
        if (this.I == null) {
            this.I = new Rect();
        }
        view.getHitRect(this.I);
        return this.I.contains((int) f10, (int) f11);
    }

    private void I(Drawable drawable, int i10) {
        if (drawable != null && androidx.core.graphics.drawable.d.h(drawable)) {
            androidx.core.graphics.drawable.d.m(drawable, i10);
        }
    }

    private Drawable P() {
        int Z = ViewCompat.Z(this);
        if (Z == 0) {
            Drawable drawable = this.D;
            if (drawable != null) {
                I(drawable, Z);
                return this.D;
            }
        } else {
            Drawable drawable2 = this.E;
            if (drawable2 != null) {
                I(drawable2, Z);
                return this.E;
            }
        }
        return this.F;
    }

    private Drawable Q() {
        int Z = ViewCompat.Z(this);
        if (Z == 0) {
            Drawable drawable = this.E;
            if (drawable != null) {
                I(drawable, Z);
                return this.E;
            }
        } else {
            Drawable drawable2 = this.D;
            if (drawable2 != null) {
                I(drawable2, Z);
                return this.D;
            }
        }
        return this.G;
    }

    private void R() {
        if (!O2) {
            this.f11034x = P();
            this.f11035y = Q();
        }
    }

    private void T(View view) {
        f0.a aVar = f0.a.f9742z;
        ViewCompat.r1(view, aVar.b());
        if (D(view) && r(view) != 2) {
            ViewCompat.u1(view, aVar, (CharSequence) null, this.K);
        }
    }

    private void U(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            ViewCompat.R1(childAt, ((z10 || E(childAt)) && (!z10 || childAt != view)) ? 4 : 1);
        }
    }

    private boolean m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent v10 = v(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(v10);
            v10.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = (float) (getScrollX() - view.getLeft());
        float scrollY = (float) (getScrollY() - view.getTop());
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    private MotionEvent v(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation((float) (getScrollX() - view.getLeft()), (float) (getScrollY() - view.getTop()));
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.J == null) {
                this.J = new Matrix();
            }
            matrix.invert(this.J);
            obtain.transform(this.J);
        }
        return obtain;
    }

    static String w(int i10) {
        return (i10 & 3) == 3 ? "LEFT" : (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    private static boolean x(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean y() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((f) getChildAt(i10).getLayoutParams()).f11051c) {
                return true;
            }
        }
        return false;
    }

    private boolean z() {
        return p() != null;
    }

    /* access modifiers changed from: package-private */
    public boolean B(View view) {
        return ((f) view.getLayoutParams()).f11049a == 0;
    }

    public boolean C(int i10) {
        View n10 = n(i10);
        if (n10 != null) {
            return D(n10);
        }
        return false;
    }

    public boolean D(@NonNull View view) {
        if (E(view)) {
            return (((f) view.getLayoutParams()).f11052d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* access modifiers changed from: package-private */
    public boolean E(View view) {
        int d10 = d0.d(((f) view.getLayoutParams()).f11049a, ViewCompat.Z(view));
        return ((d10 & 3) == 0 && (d10 & 5) == 0) ? false : true;
    }

    public boolean F(int i10) {
        View n10 = n(i10);
        if (n10 != null) {
            return G(n10);
        }
        return false;
    }

    public boolean G(@NonNull View view) {
        if (E(view)) {
            return ((f) view.getLayoutParams()).f11050b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* access modifiers changed from: package-private */
    public void J(View view, float f10) {
        float u10 = u(view);
        float width = (float) view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (u10 * width));
        if (!c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        S(view, f10);
    }

    public void K(int i10) {
        L(i10, true);
    }

    public void L(int i10, boolean z10) {
        View n10 = n(i10);
        if (n10 != null) {
            N(n10, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void M(@NonNull View view) {
        N(view, true);
    }

    public void N(@NonNull View view, boolean z10) {
        if (E(view)) {
            f fVar = (f) view.getLayoutParams();
            if (this.f11023m) {
                fVar.f11050b = 1.0f;
                fVar.f11052d = 1;
                U(view, true);
                T(view);
            } else if (z10) {
                fVar.f11052d |= 2;
                if (c(view, 3)) {
                    this.f11017g.X(view, 0, view.getTop());
                } else {
                    this.f11018h.X(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                J(view, 1.0f);
                V(0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public void O(@NonNull e eVar) {
        List<e> list;
        if (eVar != null && (list = this.f11030t) != null) {
            list.remove(eVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void S(View view, float f10) {
        f fVar = (f) view.getLayoutParams();
        if (f10 != fVar.f11050b) {
            fVar.f11050b = f10;
            l(view, f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void V(int i10, View view) {
        int i11;
        int F2 = this.f11017g.F();
        int F3 = this.f11018h.F();
        if (F2 == 1 || F3 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (!(F2 == 2 || F3 == 2)) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((f) view.getLayoutParams()).f11050b;
            if (f10 == 0.0f) {
                j(view);
            } else if (f10 == 1.0f) {
                k(view);
            }
        }
        if (i11 != this.f11021k) {
            this.f11021k = i11;
            List<e> list = this.f11030t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f11030t.get(size).c(i11);
                }
            }
        }
    }

    public void a(@NonNull e eVar) {
        if (eVar != null) {
            if (this.f11030t == null) {
                this.f11030t = new ArrayList();
            }
            this.f11030t.add(eVar);
        }
    }

    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z10 = false;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (!E(childAt)) {
                    this.H.add(childAt);
                } else if (D(childAt)) {
                    childAt.addFocusables(arrayList, i10, i11);
                    z10 = true;
                }
            }
            if (!z10) {
                int size = this.H.size();
                for (int i13 = 0; i13 < size; i13++) {
                    View view = this.H.get(i13);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i10, i11);
                    }
                }
            }
            this.H.clear();
        }
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        ViewCompat.R1(view, (o() != null || E(view)) ? 4 : 1);
        if (!f11010y2) {
            ViewCompat.B1(view, this.f11011a);
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (!this.f11028r) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                getChildAt(i10).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.f11028r = true;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean c(View view, int i10) {
        return (t(view) & i10) == i10;
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public void close() {
        d(d0.f9814b);
    }

    public void computeScroll() {
        int childCount = getChildCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            f10 = Math.max(f10, ((f) getChildAt(i10).getLayoutParams()).f11050b);
        }
        this.f11015e = f10;
        boolean o10 = this.f11017g.o(true);
        boolean o11 = this.f11018h.o(true);
        if (o10 || o11) {
            ViewCompat.n1(this);
        }
    }

    public void d(int i10) {
        e(i10, true);
    }

    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f11015e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (H(x10, y10, childAt) && !B(childAt) && m(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean drawChild(Canvas canvas, View view, long j10) {
        Drawable drawable;
        Canvas canvas2 = canvas;
        View view2 = view;
        int height = getHeight();
        boolean B2 = B(view2);
        int width = getWidth();
        int save = canvas.save();
        int i10 = 0;
        if (B2) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view2 && childAt.getVisibility() == 0 && x(childAt) && E(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean drawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(save);
        float f10 = this.f11015e;
        if (f10 <= 0.0f || !B2) {
            if (this.f11034x != null && c(view2, 3)) {
                int intrinsicWidth = this.f11034x.getIntrinsicWidth();
                int right2 = view.getRight();
                float max = Math.max(0.0f, Math.min(((float) right2) / ((float) this.f11017g.B()), 1.0f));
                this.f11034x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
                this.f11034x.setAlpha((int) (max * 255.0f));
                drawable = this.f11034x;
            } else if (this.f11035y != null && c(view2, 5)) {
                int intrinsicWidth2 = this.f11035y.getIntrinsicWidth();
                int left2 = view.getLeft();
                float max2 = Math.max(0.0f, Math.min(((float) (getWidth() - left2)) / ((float) this.f11018h.B()), 1.0f));
                this.f11035y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
                this.f11035y.setAlpha((int) (max2 * 255.0f));
                drawable = this.f11035y;
            }
            drawable.draw(canvas);
        } else {
            int i13 = this.f11014d;
            this.f11016f.setColor((i13 & 16777215) | (((int) (((float) ((-16777216 & i13) >>> 24)) * f10)) << 24));
            canvas.drawRect((float) i10, 0.0f, (float) width, (float) getHeight(), this.f11016f);
        }
        return drawChild;
    }

    public void e(int i10, boolean z10) {
        View n10 = n(i10);
        if (n10 != null) {
            g(n10, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void f(@NonNull View view) {
        g(view, true);
    }

    public void g(@NonNull View view, boolean z10) {
        androidx.customview.widget.d dVar;
        int i10;
        if (E(view)) {
            f fVar = (f) view.getLayoutParams();
            if (this.f11023m) {
                fVar.f11050b = 0.0f;
                fVar.f11052d = 0;
            } else if (z10) {
                fVar.f11052d |= 4;
                if (c(view, 3)) {
                    dVar = this.f11017g;
                    i10 = -view.getWidth();
                } else {
                    dVar = this.f11018h;
                    i10 = getWidth();
                }
                dVar.X(view, i10, view.getTop());
            } else {
                J(view, 0.0f);
                V(0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (O2) {
            return this.f11012b;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f11033w;
    }

    public void h() {
        i(false);
    }

    /* access modifiers changed from: package-private */
    public void i(boolean z10) {
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (E(childAt) && (!z10 || fVar.f11051c)) {
                z11 |= c(childAt, 3) ? this.f11017g.X(childAt, -childAt.getWidth(), childAt.getTop()) : this.f11018h.X(childAt, getWidth(), childAt.getTop());
                fVar.f11051c = false;
            }
        }
        this.f11019i.p();
        this.f11020j.p();
        if (z11) {
            invalidate();
        }
    }

    public boolean isOpen() {
        return C(d0.f9814b);
    }

    /* access modifiers changed from: package-private */
    public void j(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f11052d & 1) == 1) {
            fVar.f11052d = 0;
            List<e> list = this.f11030t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f11030t.get(size).b(view);
                }
            }
            U(view, false);
            T(view);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f11052d & 1) == 0) {
            fVar.f11052d = 1;
            List<e> list = this.f11030t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f11030t.get(size).a(view);
                }
            }
            U(view, true);
            T(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void l(View view, float f10) {
        List<e> list = this.f11030t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f11030t.get(size).d(view, f10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public View n(int i10) {
        int d10 = d0.d(i10, ViewCompat.Z(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((t(childAt) & 7) == d10) {
                return childAt;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public View o() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((f) childAt.getLayoutParams()).f11052d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f11023m = true;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f11023m = true;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.C && this.f11033w != null) {
            Object obj = this.B;
            int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
            if (systemWindowInsetTop > 0) {
                this.f11033w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
                this.f11033w.draw(canvas);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004b, code lost:
        r7 = r6.f11017g.v((int) r0, (int) r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if (r0 != 3) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            androidx.customview.widget.d r1 = r6.f11017g
            boolean r1 = r1.W(r7)
            androidx.customview.widget.d r2 = r6.f11018h
            boolean r2 = r2.W(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0038
            if (r0 == r2) goto L_0x0031
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L_0x001e
            if (r0 == r4) goto L_0x0031
            goto L_0x0036
        L_0x001e:
            androidx.customview.widget.d r7 = r6.f11017g
            boolean r7 = r7.f(r4)
            if (r7 == 0) goto L_0x0036
            androidx.drawerlayout.widget.DrawerLayout$h r7 = r6.f11019i
            r7.p()
            androidx.drawerlayout.widget.DrawerLayout$h r7 = r6.f11020j
            r7.p()
            goto L_0x0036
        L_0x0031:
            r6.i(r2)
            r6.f11028r = r3
        L_0x0036:
            r7 = r3
            goto L_0x0060
        L_0x0038:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f11031u = r0
            r6.f11032v = r7
            float r4 = r6.f11015e
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x005d
            androidx.customview.widget.d r4 = r6.f11017g
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.v(r0, r7)
            if (r7 == 0) goto L_0x005d
            boolean r7 = r6.B(r7)
            if (r7 == 0) goto L_0x005d
            r7 = r2
            goto L_0x005e
        L_0x005d:
            r7 = r3
        L_0x005e:
            r6.f11028r = r3
        L_0x0060:
            if (r1 != 0) goto L_0x0070
            if (r7 != 0) goto L_0x0070
            boolean r7 = r6.y()
            if (r7 != 0) goto L_0x0070
            boolean r7 = r6.f11028r
            if (r7 == 0) goto L_0x006f
            goto L_0x0070
        L_0x006f:
            r2 = r3
        L_0x0070:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !z()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View p10 = p();
        if (p10 != null && r(p10) == 0) {
            h();
        }
        return p10 != null;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        int measuredHeight;
        int i15;
        int i16;
        boolean z11 = true;
        this.f11022l = true;
        int i17 = i12 - i10;
        int childCount = getChildCount();
        int i18 = 0;
        while (i18 < childCount) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (B(childAt)) {
                    int i19 = fVar.leftMargin;
                    childAt.layout(i19, fVar.topMargin, childAt.getMeasuredWidth() + i19, fVar.topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f11 = (float) measuredWidth;
                        i14 = (-measuredWidth) + ((int) (fVar.f11050b * f11));
                        f10 = ((float) (measuredWidth + i14)) / f11;
                    } else {
                        float f12 = (float) measuredWidth;
                        int i20 = i17 - ((int) (fVar.f11050b * f12));
                        f10 = ((float) (i17 - i20)) / f12;
                        i14 = i20;
                    }
                    boolean z12 = f10 != fVar.f11050b ? z11 : false;
                    int i21 = fVar.f11049a & 112;
                    if (i21 != 16) {
                        if (i21 != 80) {
                            measuredHeight = fVar.topMargin;
                            i15 = measuredWidth + i14;
                            i16 = measuredHeight2 + measuredHeight;
                        } else {
                            int i22 = i13 - i11;
                            measuredHeight = (i22 - fVar.bottomMargin) - childAt.getMeasuredHeight();
                            i15 = measuredWidth + i14;
                            i16 = i22 - fVar.bottomMargin;
                        }
                        childAt.layout(i14, measuredHeight, i15, i16);
                    } else {
                        int i23 = i13 - i11;
                        int i24 = (i23 - measuredHeight2) / 2;
                        int i25 = fVar.topMargin;
                        if (i24 < i25) {
                            i24 = i25;
                        } else {
                            int i26 = i24 + measuredHeight2;
                            int i27 = fVar.bottomMargin;
                            if (i26 > i23 - i27) {
                                i24 = (i23 - i27) - measuredHeight2;
                            }
                        }
                        childAt.layout(i14, i24, measuredWidth + i14, measuredHeight2 + i24);
                    }
                    if (z12) {
                        S(childAt, f10);
                    }
                    int i28 = fVar.f11050b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i28) {
                        childAt.setVisibility(i28);
                    }
                }
            }
            i18++;
            z11 = true;
        }
        if (f11006w3 && (rootWindowInsets = getRootWindowInsets()) != null) {
            v1 n10 = WindowInsetsCompat.K(rootWindowInsets).n();
            androidx.customview.widget.d dVar = this.f11017g;
            dVar.S(Math.max(dVar.A(), n10.f8996a));
            androidx.customview.widget.d dVar2 = this.f11018h;
            dVar2.S(Math.max(dVar2.A(), n10.f8998c));
        }
        this.f11022l = false;
        this.f11023m = false;
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (!(mode == 1073741824 && mode2 == 1073741824)) {
            if (isInEditMode()) {
                if (mode == 0) {
                    size = 300;
                }
                if (mode2 == 0) {
                    size2 = 300;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.B != null && ViewCompat.U(this);
        int Z = ViewCompat.Z(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z10) {
                    int d10 = d0.d(fVar.f11049a, Z);
                    boolean U = ViewCompat.U(childAt);
                    WindowInsets windowInsets = (WindowInsets) this.B;
                    if (U) {
                        if (d10 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (d10 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        if (d10 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (d10 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        fVar.leftMargin = windowInsets.getSystemWindowInsetLeft();
                        fVar.topMargin = windowInsets.getSystemWindowInsetTop();
                        fVar.rightMargin = windowInsets.getSystemWindowInsetRight();
                        fVar.bottomMargin = windowInsets.getSystemWindowInsetBottom();
                    }
                }
                if (B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - fVar.leftMargin) - fVar.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - fVar.topMargin) - fVar.bottomMargin, 1073741824));
                } else if (E(childAt)) {
                    if (O2) {
                        float R = ViewCompat.R(childAt);
                        float f10 = this.f11012b;
                        if (R != f10) {
                            ViewCompat.N1(childAt, f10);
                        }
                    }
                    int t10 = t(childAt) & 7;
                    boolean z13 = t10 == 3;
                    if ((!z13 || !z11) && (z13 || !z12)) {
                        if (z13) {
                            z11 = true;
                        } else {
                            z12 = true;
                        }
                        childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f11013c + fVar.leftMargin + fVar.rightMargin, fVar.width), ViewGroup.getChildMeasureSpec(i11, fVar.topMargin + fVar.bottomMargin, fVar.height));
                    } else {
                        throw new IllegalStateException("Child drawer has absolute gravity " + w(t10) + " but this " + L + " already has a drawer view along that edge");
                    }
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
            int i13 = i10;
            int i14 = i11;
        }
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        View n10;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        int i10 = savedState.f11037c;
        if (!(i10 == 0 || (n10 = n(i10)) == null)) {
            M(n10);
        }
        int i11 = savedState.f11038d;
        if (i11 != 3) {
            setDrawerLockMode(i11, 3);
        }
        int i12 = savedState.f11039e;
        if (i12 != 3) {
            setDrawerLockMode(i12, 5);
        }
        int i13 = savedState.f11040f;
        if (i13 != 3) {
            setDrawerLockMode(i13, (int) d0.f9814b);
        }
        int i14 = savedState.f11041g;
        if (i14 != 3) {
            setDrawerLockMode(i14, (int) d0.f9815c);
        }
    }

    public void onRtlPropertiesChanged(int i10) {
        R();
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            }
            f fVar = (f) getChildAt(i10).getLayoutParams();
            int i11 = fVar.f11052d;
            boolean z10 = true;
            boolean z11 = i11 == 1;
            if (i11 != 2) {
                z10 = false;
            }
            if (z11 || z10) {
                savedState.f11037c = fVar.f11049a;
            } else {
                i10++;
            }
        }
        savedState.f11038d = this.f11024n;
        savedState.f11039e = this.f11025o;
        savedState.f11040f = this.f11026p;
        savedState.f11041g = this.f11027q;
        return savedState;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0056, code lost:
        if (r(r7) != 2) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.customview.widget.d r0 = r6.f11017g
            r0.M(r7)
            androidx.customview.widget.d r0 = r6.f11018h
            r0.M(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x005d
            if (r0 == r2) goto L_0x001e
            r7 = 3
            if (r0 == r7) goto L_0x001a
            goto L_0x006b
        L_0x001a:
            r6.i(r2)
            goto L_0x0069
        L_0x001e:
            float r0 = r7.getX()
            float r7 = r7.getY()
            androidx.customview.widget.d r3 = r6.f11017g
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.v(r4, r5)
            if (r3 == 0) goto L_0x0058
            boolean r3 = r6.B(r3)
            if (r3 == 0) goto L_0x0058
            float r3 = r6.f11031u
            float r0 = r0 - r3
            float r3 = r6.f11032v
            float r7 = r7 - r3
            androidx.customview.widget.d r3 = r6.f11017g
            int r3 = r3.E()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L_0x0058
            android.view.View r7 = r6.o()
            if (r7 == 0) goto L_0x0058
            int r7 = r6.r(r7)
            r0 = 2
            if (r7 != r0) goto L_0x0059
        L_0x0058:
            r1 = r2
        L_0x0059:
            r6.i(r1)
            goto L_0x006b
        L_0x005d:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f11031u = r0
            r6.f11032v = r7
        L_0x0069:
            r6.f11028r = r1
        L_0x006b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void open() {
        K(d0.f9814b);
    }

    /* access modifiers changed from: package-private */
    public View p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (E(childAt) && G(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int q(int i10) {
        int Z = ViewCompat.Z(this);
        if (i10 == 3) {
            int i11 = this.f11024n;
            if (i11 != 3) {
                return i11;
            }
            int i12 = Z == 0 ? this.f11026p : this.f11027q;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        } else if (i10 == 5) {
            int i13 = this.f11025o;
            if (i13 != 3) {
                return i13;
            }
            int i14 = Z == 0 ? this.f11027q : this.f11026p;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        } else if (i10 == 8388611) {
            int i15 = this.f11026p;
            if (i15 != 3) {
                return i15;
            }
            int i16 = Z == 0 ? this.f11024n : this.f11025o;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        } else if (i10 != 8388613) {
            return 0;
        } else {
            int i17 = this.f11027q;
            if (i17 != 3) {
                return i17;
            }
            int i18 = Z == 0 ? this.f11025o : this.f11024n;
            if (i18 != 3) {
                return i18;
            }
            return 0;
        }
    }

    public int r(@NonNull View view) {
        if (E(view)) {
            return q(((f) view.getLayoutParams()).f11049a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            i(true);
        }
    }

    public void requestLayout() {
        if (!this.f11022l) {
            super.requestLayout();
        }
    }

    @Nullable
    public CharSequence s(int i10) {
        int d10 = d0.d(i10, ViewCompat.Z(this));
        if (d10 == 3) {
            return this.f11036z;
        }
        if (d10 == 5) {
            return this.A;
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setChildInsets(Object obj, boolean z10) {
        this.B = obj;
        this.C = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f10) {
        this.f11012b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (E(childAt)) {
                ViewCompat.N1(childAt, this.f11012b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.f11029s;
        if (eVar2 != null) {
            O(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f11029s = eVar;
    }

    public void setDrawerLockMode(int i10) {
        setDrawerLockMode(i10, 3);
        setDrawerLockMode(i10, 5);
    }

    public void setDrawerLockMode(int i10, int i11) {
        View n10;
        int d10 = d0.d(i11, ViewCompat.Z(this));
        if (i11 == 3) {
            this.f11024n = i10;
        } else if (i11 == 5) {
            this.f11025o = i10;
        } else if (i11 == 8388611) {
            this.f11026p = i10;
        } else if (i11 == 8388613) {
            this.f11027q = i10;
        }
        if (i10 != 0) {
            (d10 == 3 ? this.f11017g : this.f11018h).c();
        }
        if (i10 == 1) {
            View n11 = n(d10);
            if (n11 != null) {
                f(n11);
            }
        } else if (i10 == 2 && (n10 = n(d10)) != null) {
            M(n10);
        }
    }

    public void setDrawerLockMode(int i10, @NonNull View view) {
        if (E(view)) {
            setDrawerLockMode(i10, ((f) view.getLayoutParams()).f11049a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void setDrawerShadow(@DrawableRes int i10, int i11) {
        setDrawerShadow(ContextCompat.getDrawable(getContext(), i10), i11);
    }

    public void setDrawerShadow(Drawable drawable, int i10) {
        if (!O2) {
            if ((i10 & d0.f9814b) == 8388611) {
                this.D = drawable;
            } else if ((i10 & d0.f9815c) == 8388613) {
                this.E = drawable;
            } else if ((i10 & 3) == 3) {
                this.F = drawable;
            } else if ((i10 & 5) == 5) {
                this.G = drawable;
            } else {
                return;
            }
            R();
            invalidate();
        }
    }

    public void setDrawerTitle(int i10, @Nullable CharSequence charSequence) {
        int d10 = d0.d(i10, ViewCompat.Z(this));
        if (d10 == 3) {
            this.f11036z = charSequence;
        } else if (d10 == 5) {
            this.A = charSequence;
        }
    }

    public void setScrimColor(@ColorInt int i10) {
        this.f11014d = i10;
        invalidate();
    }

    public void setStatusBarBackground(int i10) {
        this.f11033w = i10 != 0 ? ContextCompat.getDrawable(getContext(), i10) : null;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f11033w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i10) {
        this.f11033w = new ColorDrawable(i10);
        invalidate();
    }

    /* access modifiers changed from: package-private */
    public int t(View view) {
        return d0.d(((f) view.getLayoutParams()).f11049a, ViewCompat.Z(this));
    }

    /* access modifiers changed from: package-private */
    public float u(View view) {
        return ((f) view.getLayoutParams()).f11050b;
    }
}
