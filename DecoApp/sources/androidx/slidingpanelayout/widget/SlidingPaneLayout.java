package androidx.slidingpanelayout.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.v1;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver;
import androidx.transition.k0;
import androidx.window.layout.l;
import androidx.window.layout.q;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SlidingPaneLayout extends ViewGroup implements androidx.customview.widget.c {
    private static final String B = "SlidingPaneLayout";
    private static final int C = 400;
    private static final String D = "androidx.slidingpanelayout.widget.SlidingPaneLayout";
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 3;
    private static boolean I = (Build.VERSION.SDK_INT >= 29);
    private boolean A;

    /* renamed from: a  reason: collision with root package name */
    private int f14223a;

    /* renamed from: b  reason: collision with root package name */
    private int f14224b;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f14225c;

    /* renamed from: d  reason: collision with root package name */
    private Drawable f14226d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f14227e;

    /* renamed from: f  reason: collision with root package name */
    View f14228f;

    /* renamed from: g  reason: collision with root package name */
    float f14229g;

    /* renamed from: h  reason: collision with root package name */
    private float f14230h;

    /* renamed from: i  reason: collision with root package name */
    int f14231i;

    /* renamed from: j  reason: collision with root package name */
    boolean f14232j;

    /* renamed from: k  reason: collision with root package name */
    private int f14233k;

    /* renamed from: l  reason: collision with root package name */
    private float f14234l;

    /* renamed from: m  reason: collision with root package name */
    private float f14235m;

    /* renamed from: n  reason: collision with root package name */
    private final List<f> f14236n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private f f14237o;

    /* renamed from: p  reason: collision with root package name */
    final androidx.customview.widget.d f14238p;

    /* renamed from: q  reason: collision with root package name */
    boolean f14239q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f14240r;

    /* renamed from: s  reason: collision with root package name */
    private final Rect f14241s;

    /* renamed from: t  reason: collision with root package name */
    final ArrayList<c> f14242t;

    /* renamed from: u  reason: collision with root package name */
    private int f14243u;

    /* renamed from: v  reason: collision with root package name */
    l f14244v;

    /* renamed from: w  reason: collision with root package name */
    private FoldingFeatureObserver.a f14245w;

    /* renamed from: x  reason: collision with root package name */
    private FoldingFeatureObserver f14246x;

    /* renamed from: y  reason: collision with root package name */
    private Method f14247y;

    /* renamed from: z  reason: collision with root package name */
    private Field f14248z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        boolean f14249c;

        /* renamed from: d  reason: collision with root package name */
        int f14250d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f14249c = parcel.readInt() != 0;
            this.f14250d = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f14249c ? 1 : 0);
            parcel.writeInt(this.f14250d);
        }
    }

    class a implements FoldingFeatureObserver.a {
        a() {
        }

        public void a(@NonNull l lVar) {
            SlidingPaneLayout.this.f14244v = lVar;
            androidx.transition.g gVar = new androidx.transition.g();
            gVar.u0(300);
            gVar.w0(androidx.core.view.animation.b.b(0.2f, 0.0f, 0.0f, 1.0f));
            k0.b(SlidingPaneLayout.this, gVar);
            SlidingPaneLayout.this.requestLayout();
        }
    }

    class b extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        private final Rect f14252d = new Rect();

        b() {
        }

        private void J(f0 f0Var, f0 f0Var2) {
            Rect rect = this.f14252d;
            f0Var2.t(rect);
            f0Var.V0(rect);
            f0Var.a2(f0Var2.E0());
            f0Var.A1(f0Var2.O());
            f0Var.Z0(f0Var2.w());
            f0Var.d1(f0Var2.A());
            f0Var.j1(f0Var2.q0());
            f0Var.a1(f0Var2.l0());
            f0Var.l1(f0Var2.r0());
            f0Var.m1(f0Var2.s0());
            f0Var.R0(f0Var2.i0());
            f0Var.J1(f0Var2.A0());
            f0Var.w1(f0Var2.v0());
            f0Var.a(f0Var2.p());
            f0Var.y1(f0Var2.M());
        }

        public void B(View view, AccessibilityEvent accessibilityEvent) {
            super.B(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.D);
        }

        public void C(View view, f0 f0Var) {
            f0 I0 = f0.I0(f0Var);
            super.C(view, I0);
            J(f0Var, I0);
            I0.L0();
            f0Var.Z0(SlidingPaneLayout.D);
            f0Var.L1(view);
            ViewParent l02 = ViewCompat.l0(view);
            if (l02 instanceof View) {
                f0Var.C1((View) l02);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i10);
                if (!K(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.R1(childAt, 1);
                    f0Var.c(childAt);
                }
            }
        }

        public boolean E(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!K(view)) {
                return super.E(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        public boolean K(View view) {
            return SlidingPaneLayout.this.m(view);
        }
    }

    private class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final View f14254a;

        c(View view) {
            this.f14254a = view;
        }

        public void run() {
            if (this.f14254a.getParent() == SlidingPaneLayout.this) {
                this.f14254a.setLayerType(0, (Paint) null);
                SlidingPaneLayout.this.l(this.f14254a);
            }
            SlidingPaneLayout.this.f14242t.remove(this);
        }
    }

    private class d extends d.c {
        d() {
        }

        private boolean n() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.f14232j || slidingPaneLayout.getLockMode() == 3) {
                return false;
            }
            if (!SlidingPaneLayout.this.isOpen() || SlidingPaneLayout.this.getLockMode() != 1) {
                return SlidingPaneLayout.this.isOpen() || SlidingPaneLayout.this.getLockMode() != 2;
            }
            return false;
        }

        public int a(View view, int i10, int i11) {
            e eVar = (e) SlidingPaneLayout.this.f14228f.getLayoutParams();
            if (SlidingPaneLayout.this.n()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + eVar.rightMargin) + SlidingPaneLayout.this.f14228f.getWidth());
                return Math.max(Math.min(i10, width), width - SlidingPaneLayout.this.f14231i);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + eVar.leftMargin;
            return Math.min(Math.max(i10, paddingLeft), SlidingPaneLayout.this.f14231i + paddingLeft);
        }

        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        public int d(View view) {
            return SlidingPaneLayout.this.f14231i;
        }

        public void f(int i10, int i11) {
            if (n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f14238p.d(slidingPaneLayout.f14228f, i11);
            }
        }

        public void h(int i10, int i11) {
            if (n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f14238p.d(slidingPaneLayout.f14228f, i11);
            }
        }

        public void i(View view, int i10) {
            SlidingPaneLayout.this.v();
        }

        public void j(int i10) {
            SlidingPaneLayout slidingPaneLayout;
            boolean z10;
            if (SlidingPaneLayout.this.f14238p.F() == 0) {
                SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                if (slidingPaneLayout2.f14229g == 1.0f) {
                    slidingPaneLayout2.A(slidingPaneLayout2.f14228f);
                    SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
                    slidingPaneLayout3.f(slidingPaneLayout3.f14228f);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z10 = false;
                } else {
                    slidingPaneLayout2.g(slidingPaneLayout2.f14228f);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z10 = true;
                }
                slidingPaneLayout.f14239q = z10;
            }
        }

        public void k(View view, int i10, int i11, int i12, int i13) {
            SlidingPaneLayout.this.q(i10);
            SlidingPaneLayout.this.invalidate();
        }

        public void l(View view, float f10, float f11) {
            int i10;
            e eVar = (e) view.getLayoutParams();
            if (SlidingPaneLayout.this.n()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + eVar.rightMargin;
                if (f10 < 0.0f || (f10 == 0.0f && SlidingPaneLayout.this.f14229g > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f14231i;
                }
                i10 = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f14228f.getWidth();
            } else {
                i10 = eVar.leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i11 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
                if (i11 > 0 || (i11 == 0 && SlidingPaneLayout.this.f14229g > 0.5f)) {
                    i10 += SlidingPaneLayout.this.f14231i;
                }
            }
            SlidingPaneLayout.this.f14238p.V(i10, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        public boolean m(View view, int i10) {
            if (!n()) {
                return false;
            }
            return ((e) view.getLayoutParams()).f14259b;
        }
    }

    public static class e extends ViewGroup.MarginLayoutParams {

        /* renamed from: e  reason: collision with root package name */
        private static final int[] f14257e = {16843137};

        /* renamed from: a  reason: collision with root package name */
        public float f14258a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        boolean f14259b;

        /* renamed from: c  reason: collision with root package name */
        boolean f14260c;

        /* renamed from: d  reason: collision with root package name */
        Paint f14261d;

        public e() {
            super(-1, -1);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f14257e);
            this.f14258a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }

        public e(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public e(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public e(@NonNull e eVar) {
            super(eVar);
            this.f14258a = eVar.f14258a;
        }
    }

    public interface f {
        void a(@NonNull View view);

        void b(@NonNull View view);

        void c(@NonNull View view, float f10);
    }

    public static class g implements f {
        public void a(@NonNull View view) {
        }

        public void b(@NonNull View view) {
        }

        public void c(@NonNull View view, float f10) {
        }
    }

    private static class h extends FrameLayout {
        h(View view) {
            super(view.getContext());
            addView(view);
        }

        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    public SlidingPaneLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14223a = 0;
        this.f14229g = 1.0f;
        this.f14236n = new CopyOnWriteArrayList();
        this.f14240r = true;
        this.f14241s = new Rect();
        this.f14242t = new ArrayList<>();
        this.f14245w = new a();
        float f10 = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        ViewCompat.B1(this, new b());
        ViewCompat.R1(this, 1);
        androidx.customview.widget.d p10 = androidx.customview.widget.d.p(this, 0.5f, new d());
        this.f14238p = p10;
        p10.U(f10 * 400.0f);
        setFoldingFeatureObserver(new FoldingFeatureObserver(q.b(context), ContextCompat.getMainExecutor(context)));
    }

    private static boolean B(View view) {
        return view.isOpaque();
    }

    private boolean e(int i10) {
        if (!this.f14227e) {
            this.f14239q = false;
        }
        if (!this.f14240r && !y(1.0f, i10)) {
            return false;
        }
        this.f14239q = false;
        return true;
    }

    private v1 getSystemGestureInsets() {
        WindowInsetsCompat o02;
        if (!I || (o02 = ViewCompat.o0(this)) == null) {
            return null;
        }
        return o02.n();
    }

    @Nullable
    private static Activity i(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private static Rect j(@NonNull l lVar, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], view.getWidth() + i10, iArr[1] + view.getWidth());
        Rect rect2 = new Rect(lVar.getBounds());
        boolean intersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !intersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    private static int k(View view) {
        return view instanceof h ? ViewCompat.f0(((h) view).getChildAt(0)) : ViewCompat.f0(view);
    }

    private static int p(@NonNull View view, int i10, int i11) {
        e eVar = (e) view.getLayoutParams();
        return eVar.width == 0 && (eVar.f14258a > 0.0f ? 1 : (eVar.f14258a == 0.0f ? 0 : -1)) > 0 ? ViewGroup.getChildMeasureSpec(i10, i11, eVar.height) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824);
    }

    private boolean s(int i10) {
        if (!this.f14227e) {
            this.f14239q = true;
        }
        if (!this.f14240r && !y(0.0f, i10)) {
            return false;
        }
        this.f14239q = true;
        return true;
    }

    private void setFoldingFeatureObserver(FoldingFeatureObserver foldingFeatureObserver) {
        this.f14246x = foldingFeatureObserver;
        foldingFeatureObserver.f(this.f14245w);
    }

    private void t(float f10) {
        boolean n10 = n();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != this.f14228f) {
                int i11 = this.f14233k;
                this.f14230h = f10;
                int i12 = ((int) ((1.0f - this.f14230h) * ((float) i11))) - ((int) ((1.0f - f10) * ((float) i11)));
                if (n10) {
                    i12 = -i12;
                }
                childAt.offsetLeftAndRight(i12);
            }
        }
    }

    private ArrayList<Rect> z() {
        Rect j10;
        l lVar = this.f14244v;
        if (lVar == null || !lVar.a() || this.f14244v.getBounds().left == 0 || this.f14244v.getBounds().top != 0 || (j10 = j(this.f14244v, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), j10.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList<>(Arrays.asList(new Rect[]{rect, new Rect(Math.min(width, j10.right), getPaddingTop(), width, getHeight() - getPaddingBottom())}));
    }

    /* access modifiers changed from: package-private */
    public void A(View view) {
        int i10;
        int i11;
        int i12;
        int i13;
        View childAt;
        boolean z10;
        View view2 = view;
        boolean n10 = n();
        int width = n10 ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = n10 ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !B(view)) {
            i13 = 0;
            i12 = 0;
            i11 = 0;
            i10 = 0;
        } else {
            i13 = view.getLeft();
            i12 = view.getRight();
            i11 = view.getTop();
            i10 = view.getBottom();
        }
        int childCount = getChildCount();
        int i14 = 0;
        while (true) {
            if (i14 < childCount && (childAt = getChildAt(i14)) != view2) {
                if (childAt.getVisibility() == 8) {
                    z10 = n10;
                } else {
                    z10 = n10;
                    childAt.setVisibility((Math.max(n10 ? paddingLeft : width, childAt.getLeft()) < i13 || Math.max(paddingTop, childAt.getTop()) < i11 || Math.min(n10 ? width : paddingLeft, childAt.getRight()) > i12 || Math.min(height, childAt.getBottom()) > i10) ? 0 : 4);
                }
                i14++;
                view2 = view;
                n10 = z10;
            } else {
                return;
            }
        }
    }

    public void a(@NonNull f fVar) {
        this.f14236n.add(fVar);
    }

    public void addView(@NonNull View view, int i10, @Nullable ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new h(view), i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    /* access modifiers changed from: protected */
    public boolean b(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        View view2 = view;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom()) {
                    if (b(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z10) {
            if (view.canScrollHorizontally(n() ? i10 : -i10)) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public boolean c() {
        return this.f14227e;
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    public void close() {
        d();
    }

    public void computeScroll() {
        if (!this.f14238p.o(true)) {
            return;
        }
        if (!this.f14227e) {
            this.f14238p.a();
        } else {
            ViewCompat.n1(this);
        }
    }

    public boolean d() {
        return e(0);
    }

    public void draw(Canvas canvas) {
        int i10;
        int i11;
        super.draw(canvas);
        Drawable drawable = n() ? this.f14226d : this.f14225c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt != null && drawable != null) {
            int top = childAt.getTop();
            int bottom = childAt.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (n()) {
                i11 = childAt.getRight();
                i10 = intrinsicWidth + i11;
            } else {
                int left = childAt.getLeft();
                int i12 = left - intrinsicWidth;
                i10 = left;
                i11 = i12;
            }
            drawable.setBounds(i11, top, i10, bottom);
            drawable.draw(canvas);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        /*
            r4 = this;
            boolean r0 = r4.n()
            boolean r1 = r4.isOpen()
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x0020
            androidx.customview.widget.d r0 = r4.f14238p
            r1 = 1
            r0.T(r1)
            androidx.core.graphics.v1 r0 = r4.getSystemGestureInsets()
            if (r0 == 0) goto L_0x003b
            androidx.customview.widget.d r1 = r4.f14238p
            int r2 = r1.A()
            int r0 = r0.f8996a
            goto L_0x0034
        L_0x0020:
            androidx.customview.widget.d r0 = r4.f14238p
            r1 = 2
            r0.T(r1)
            androidx.core.graphics.v1 r0 = r4.getSystemGestureInsets()
            if (r0 == 0) goto L_0x003b
            androidx.customview.widget.d r1 = r4.f14238p
            int r2 = r1.A()
            int r0 = r0.f8998c
        L_0x0034:
            int r0 = java.lang.Math.max(r2, r0)
            r1.S(r0)
        L_0x003b:
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            androidx.slidingpanelayout.widget.SlidingPaneLayout$e r0 = (androidx.slidingpanelayout.widget.SlidingPaneLayout.e) r0
            int r1 = r5.save()
            boolean r2 = r4.f14227e
            if (r2 == 0) goto L_0x0082
            boolean r0 = r0.f14259b
            if (r0 != 0) goto L_0x0082
            android.view.View r0 = r4.f14228f
            if (r0 == 0) goto L_0x0082
            android.graphics.Rect r0 = r4.f14241s
            r5.getClipBounds(r0)
            boolean r0 = r4.n()
            if (r0 == 0) goto L_0x006d
            android.graphics.Rect r0 = r4.f14241s
            int r2 = r0.left
            android.view.View r3 = r4.f14228f
            int r3 = r3.getRight()
            int r2 = java.lang.Math.max(r2, r3)
            r0.left = r2
            goto L_0x007d
        L_0x006d:
            android.graphics.Rect r0 = r4.f14241s
            int r2 = r0.right
            android.view.View r3 = r4.f14228f
            int r3 = r3.getLeft()
            int r2 = java.lang.Math.min(r2, r3)
            r0.right = r2
        L_0x007d:
            android.graphics.Rect r0 = r4.f14241s
            r5.clipRect(r0)
        L_0x0082:
            boolean r6 = super.drawChild(r5, r6, r7)
            r5.restoreToCount(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull View view) {
        for (f b10 : this.f14236n) {
            b10.b(view);
        }
        sendAccessibilityEvent(32);
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull View view) {
        for (f a10 : this.f14236n) {
            a10.a(view);
        }
        sendAccessibilityEvent(32);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @ColorInt
    @Deprecated
    public int getCoveredFadeColor() {
        return this.f14224b;
    }

    public final int getLockMode() {
        return this.f14243u;
    }

    @Px
    public int getParallaxDistance() {
        return this.f14233k;
    }

    @ColorInt
    @Deprecated
    public int getSliderFadeColor() {
        return this.f14223a;
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull View view) {
        for (f c10 : this.f14236n) {
            c10.c(view, this.f14229g);
        }
    }

    public boolean isOpen() {
        return !this.f14227e || this.f14229g == 0.0f;
    }

    /* access modifiers changed from: package-private */
    public void l(View view) {
        ViewCompat.V1(view, ((e) view.getLayoutParams()).f14261d);
    }

    /* access modifiers changed from: package-private */
    public boolean m(View view) {
        if (view == null) {
            return false;
        }
        return this.f14227e && ((e) view.getLayoutParams()).f14260c && this.f14229g > 0.0f;
    }

    /* access modifiers changed from: package-private */
    public boolean n() {
        return ViewCompat.Z(this) == 1;
    }

    public boolean o() {
        return this.f14227e;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        Activity i10;
        super.onAttachedToWindow();
        this.f14240r = true;
        if (this.f14246x != null && (i10 = i(getContext())) != null) {
            this.f14246x.e(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14240r = true;
        FoldingFeatureObserver foldingFeatureObserver = this.f14246x;
        if (foldingFeatureObserver != null) {
            foldingFeatureObserver.g();
        }
        int size = this.f14242t.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f14242t.get(i10).run();
        }
        this.f14242t.clear();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f14227e && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f14239q = this.f14238p.L(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f14227e || (this.f14232j && actionMasked != 0)) {
            this.f14238p.c();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.f14238p.c();
            return false;
        } else {
            if (actionMasked == 0) {
                this.f14232j = false;
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                this.f14234l = x10;
                this.f14235m = y10;
                if (this.f14238p.L(this.f14228f, (int) x10, (int) y10) && m(this.f14228f)) {
                    z10 = true;
                    return this.f14238p.W(motionEvent) || z10;
                }
            } else if (actionMasked == 2) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                float abs = Math.abs(x11 - this.f14234l);
                float abs2 = Math.abs(y11 - this.f14235m);
                if (abs > ((float) this.f14238p.E()) && abs2 > abs) {
                    this.f14238p.c();
                    this.f14232j = true;
                    return false;
                }
            }
            z10 = false;
            if (this.f14238p.W(motionEvent)) {
                return true;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean n10 = n();
        int i19 = i12 - i10;
        int paddingRight = n10 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = n10 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f14240r) {
            this.f14229g = (!this.f14227e || !this.f14239q) ? 1.0f : 0.0f;
        }
        int i20 = paddingRight;
        int i21 = 0;
        while (i21 < childCount) {
            View childAt = getChildAt(i21);
            if (childAt.getVisibility() == 8) {
                i14 = i20;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (eVar.f14259b) {
                    int i22 = i19 - paddingLeft;
                    int min = (Math.min(paddingRight, i22) - i20) - (eVar.leftMargin + eVar.rightMargin);
                    this.f14231i = min;
                    int i23 = n10 ? eVar.rightMargin : eVar.leftMargin;
                    eVar.f14260c = ((i20 + i23) + min) + (measuredWidth / 2) > i22;
                    int i24 = (int) (((float) min) * this.f14229g);
                    this.f14229g = ((float) i24) / ((float) min);
                    i14 = i20 + i23 + i24;
                    i15 = 0;
                } else if (!this.f14227e || (i18 = this.f14233k) == 0) {
                    i14 = paddingRight;
                    i15 = 0;
                } else {
                    i15 = (int) ((1.0f - this.f14229g) * ((float) i18));
                    i14 = paddingRight;
                }
                if (n10) {
                    i16 = (i19 - i14) + i15;
                    i17 = i16 - measuredWidth;
                } else {
                    i17 = i14 - i15;
                    i16 = i17 + measuredWidth;
                }
                childAt.layout(i17, paddingTop, i16, childAt.getMeasuredHeight() + paddingTop);
                l lVar = this.f14244v;
                paddingRight += childAt.getWidth() + Math.abs((lVar == null || lVar.b() != l.b.f15427c || !this.f14244v.a()) ? 0 : this.f14244v.getBounds().width());
            }
            i21++;
            i20 = i14;
        }
        if (this.f14240r) {
            if (this.f14227e && this.f14233k != 0) {
                t(this.f14229g);
            }
            A(this.f14228f);
        }
        this.f14240r = false;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = i11;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        boolean z10 = false;
        if (mode2 != Integer.MIN_VALUE) {
            i13 = mode2 != 1073741824 ? 0 : (size2 - getPaddingTop()) - getPaddingBottom();
            i12 = i13;
        } else {
            i12 = (size2 - getPaddingTop()) - getPaddingBottom();
            i13 = 0;
        }
        int max = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e(B, "onMeasure: More than two child views are not supported.");
        }
        this.f14228f = null;
        int i19 = 0;
        boolean z11 = false;
        int i20 = max;
        float f10 = 0.0f;
        while (true) {
            i14 = 8;
            if (i19 >= childCount) {
                break;
            }
            View childAt = getChildAt(i19);
            e eVar = (e) childAt.getLayoutParams();
            int i21 = size;
            if (childAt.getVisibility() == 8) {
                eVar.f14260c = z10;
            } else {
                float f11 = eVar.f14258a;
                if (f11 > 0.0f) {
                    f10 += f11;
                    if (eVar.width == 0) {
                    }
                }
                int max2 = Math.max(max - (eVar.leftMargin + eVar.rightMargin), z10 ? 1 : 0);
                int i22 = eVar.width;
                if (i22 == -2) {
                    i17 = View.MeasureSpec.makeMeasureSpec(max2, mode == 0 ? mode : Integer.MIN_VALUE);
                } else {
                    i17 = i22 == -1 ? View.MeasureSpec.makeMeasureSpec(max2, mode) : View.MeasureSpec.makeMeasureSpec(i22, 1073741824);
                }
                childAt.measure(i17, ViewGroup.getChildMeasureSpec(i18, getPaddingTop() + getPaddingBottom(), eVar.height));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i13) {
                    if (mode2 == Integer.MIN_VALUE) {
                        i13 = Math.min(measuredHeight, i12);
                    } else if (mode2 == 0) {
                        i13 = measuredHeight;
                    }
                }
                i20 -= measuredWidth;
                if (i19 != 0) {
                    boolean z12 = i20 < 0;
                    eVar.f14259b = z12;
                    z11 |= z12;
                    if (z12) {
                        this.f14228f = childAt;
                    }
                }
            }
            i19++;
            size = i21;
            z10 = false;
        }
        int i23 = size;
        int i24 = i20;
        if (z11 || f10 > 0.0f) {
            int i25 = 0;
            while (i25 < childCount) {
                View childAt2 = getChildAt(i25);
                if (childAt2.getVisibility() != i14) {
                    e eVar2 = (e) childAt2.getLayoutParams();
                    int measuredWidth2 = eVar2.width == 0 && (eVar2.f14258a > 0.0f ? 1 : (eVar2.f14258a == 0.0f ? 0 : -1)) > 0 ? 0 : childAt2.getMeasuredWidth();
                    if (z11) {
                        i15 = max - (eVar2.leftMargin + eVar2.rightMargin);
                        i16 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    } else if (eVar2.f14258a > 0.0f) {
                        i15 = measuredWidth2 + ((int) ((eVar2.f14258a * ((float) Math.max(0, i24))) / f10));
                        i16 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    } else {
                        i15 = measuredWidth2;
                        i16 = 0;
                    }
                    int p10 = p(childAt2, i18, getPaddingTop() + getPaddingBottom());
                    if (measuredWidth2 != i15) {
                        childAt2.measure(i16, p10);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > i13) {
                            if (mode2 == Integer.MIN_VALUE) {
                                measuredHeight2 = Math.min(measuredHeight2, i12);
                            } else if (mode2 != 0) {
                            }
                            i13 = measuredHeight2;
                        }
                    }
                }
                i25++;
                i14 = 8;
            }
        }
        ArrayList<Rect> z13 = z();
        if (z13 != null && !z11) {
            for (int i26 = 0; i26 < childCount; i26++) {
                View childAt3 = getChildAt(i26);
                if (childAt3.getVisibility() != 8) {
                    Rect rect = z13.get(i26);
                    e eVar3 = (e) childAt3.getLayoutParams();
                    int i27 = eVar3.leftMargin + eVar3.rightMargin;
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), 1073741824);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), Integer.MIN_VALUE), makeMeasureSpec);
                    if ((childAt3.getMeasuredWidthAndState() & 16777216) == 1 || (k(childAt3) != 0 && rect.width() < k(childAt3))) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(max - i27, 1073741824), makeMeasureSpec);
                        if (i26 != 0) {
                            eVar3.f14259b = true;
                            this.f14228f = childAt3;
                            z11 = true;
                        }
                    } else {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), makeMeasureSpec);
                    }
                }
            }
        }
        setMeasuredDimension(i23, i13 + getPaddingTop() + getPaddingBottom());
        this.f14227e = z11;
        if (this.f14238p.F() != 0 && !z11) {
            this.f14238p.a();
        }
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        if (savedState.f14249c) {
            r();
        } else {
            d();
        }
        this.f14239q = savedState.f14249c;
        setLockMode(savedState.f14250d);
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f14249c = o() ? isOpen() : this.f14239q;
        savedState.f14250d = this.f14243u;
        return savedState;
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            this.f14240r = true;
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f14227e) {
            return super.onTouchEvent(motionEvent);
        }
        this.f14238p.M(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f14234l = x10;
            this.f14235m = y10;
        } else if (actionMasked == 1 && m(this.f14228f)) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            float f10 = x11 - this.f14234l;
            float f11 = y11 - this.f14235m;
            int E2 = this.f14238p.E();
            if ((f10 * f10) + (f11 * f11) < ((float) (E2 * E2)) && this.f14238p.L(this.f14228f, (int) x11, (int) y11)) {
                e(0);
            }
        }
        return true;
    }

    public void open() {
        r();
    }

    /* access modifiers changed from: package-private */
    public void q(int i10) {
        if (this.f14228f == null) {
            this.f14229g = 0.0f;
            return;
        }
        boolean n10 = n();
        e eVar = (e) this.f14228f.getLayoutParams();
        int width = this.f14228f.getWidth();
        if (n10) {
            i10 = (getWidth() - i10) - width;
        }
        float paddingRight = ((float) (i10 - ((n10 ? getPaddingRight() : getPaddingLeft()) + (n10 ? eVar.rightMargin : eVar.leftMargin)))) / ((float) this.f14231i);
        this.f14229g = paddingRight;
        if (this.f14233k != 0) {
            t(paddingRight);
        }
        h(this.f14228f);
    }

    public boolean r() {
        return s(0);
    }

    public void removeView(@NonNull View view) {
        if (view.getParent() instanceof h) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.f14227e) {
            this.f14239q = view == this.f14228f;
        }
    }

    @Deprecated
    public void setCoveredFadeColor(@ColorInt int i10) {
        this.f14224b = i10;
    }

    public final void setLockMode(int i10) {
        this.f14243u = i10;
    }

    @Deprecated
    public void setPanelSlideListener(@Nullable f fVar) {
        f fVar2 = this.f14237o;
        if (fVar2 != null) {
            u(fVar2);
        }
        if (fVar != null) {
            a(fVar);
        }
        this.f14237o = fVar;
    }

    public void setParallaxDistance(@Px int i10) {
        this.f14233k = i10;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.f14225c = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.f14226d = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i10) {
        setShadowDrawableLeft(getResources().getDrawable(i10));
    }

    public void setShadowResourceLeft(int i10) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), i10));
    }

    public void setShadowResourceRight(int i10) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), i10));
    }

    @Deprecated
    public void setSliderFadeColor(@ColorInt int i10) {
        this.f14223a = i10;
    }

    public void u(@NonNull f fVar) {
        this.f14236n.remove(fVar);
    }

    /* access modifiers changed from: package-private */
    public void v() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Deprecated
    public void w() {
        d();
    }

    @Deprecated
    public void x() {
        r();
    }

    /* access modifiers changed from: package-private */
    public boolean y(float f10, int i10) {
        int i11;
        if (!this.f14227e) {
            return false;
        }
        boolean n10 = n();
        e eVar = (e) this.f14228f.getLayoutParams();
        if (n10) {
            i11 = (int) (((float) getWidth()) - ((((float) (getPaddingRight() + eVar.rightMargin)) + (f10 * ((float) this.f14231i))) + ((float) this.f14228f.getWidth())));
        } else {
            i11 = (int) (((float) (getPaddingLeft() + eVar.leftMargin)) + (f10 * ((float) this.f14231i)));
        }
        androidx.customview.widget.d dVar = this.f14238p;
        View view = this.f14228f;
        if (!dVar.X(view, i11, view.getTop())) {
            return false;
        }
        v();
        ViewCompat.n1(this);
        return true;
    }
}
