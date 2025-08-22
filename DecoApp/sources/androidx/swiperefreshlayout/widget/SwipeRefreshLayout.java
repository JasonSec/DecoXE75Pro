package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.i1;
import androidx.core.view.j1;
import androidx.core.view.m1;
import androidx.core.view.n1;
import androidx.core.widget.o;

public class SwipeRefreshLayout extends ViewGroup implements m1, i1 {
    private static final int[] E3 = {16842766};
    private static final int O2 = 200;
    public static final int Q = 0;
    public static final int S = 1;
    private static final float V1 = 2.0f;
    private static final int V2 = -328966;
    public static final int W = -1;
    @VisibleForTesting

    /* renamed from: b1  reason: collision with root package name */
    static final int f14366b1 = 40;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f14367b2 = -1;
    @VisibleForTesting

    /* renamed from: i1  reason: collision with root package name */
    static final int f14368i1 = 56;

    /* renamed from: i2  reason: collision with root package name */
    private static final float f14369i2 = 0.5f;

    /* renamed from: v1  reason: collision with root package name */
    private static final String f14370v1 = "SwipeRefreshLayout";

    /* renamed from: v2  reason: collision with root package name */
    private static final float f14371v2 = 0.8f;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f14372w2 = 150;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f14373w3 = 64;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f14374x1 = 255;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f14375x2 = 300;

    /* renamed from: y1  reason: collision with root package name */
    private static final int f14376y1 = 76;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f14377y2 = 200;
    int A;
    CircularProgressDrawable B;
    private Animation C;
    private Animation D;
    private Animation E;
    private Animation F;
    private Animation G;
    boolean H;
    private int I;
    boolean J;
    private i K;
    private Animation.AnimationListener L;
    private final Animation M;
    private final Animation P;

    /* renamed from: a  reason: collision with root package name */
    private View f14378a;

    /* renamed from: b  reason: collision with root package name */
    j f14379b;

    /* renamed from: c  reason: collision with root package name */
    boolean f14380c;

    /* renamed from: d  reason: collision with root package name */
    private int f14381d;

    /* renamed from: e  reason: collision with root package name */
    private float f14382e;

    /* renamed from: f  reason: collision with root package name */
    private float f14383f;

    /* renamed from: g  reason: collision with root package name */
    private final n1 f14384g;

    /* renamed from: h  reason: collision with root package name */
    private final j1 f14385h;

    /* renamed from: i  reason: collision with root package name */
    private final int[] f14386i;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f14387j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f14388k;

    /* renamed from: l  reason: collision with root package name */
    private int f14389l;

    /* renamed from: m  reason: collision with root package name */
    int f14390m;

    /* renamed from: n  reason: collision with root package name */
    private float f14391n;

    /* renamed from: o  reason: collision with root package name */
    private float f14392o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f14393p;

    /* renamed from: q  reason: collision with root package name */
    private int f14394q;

    /* renamed from: r  reason: collision with root package name */
    boolean f14395r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f14396s;

    /* renamed from: t  reason: collision with root package name */
    private final DecelerateInterpolator f14397t;

    /* renamed from: u  reason: collision with root package name */
    a f14398u;

    /* renamed from: v  reason: collision with root package name */
    private int f14399v;

    /* renamed from: w  reason: collision with root package name */
    protected int f14400w;

    /* renamed from: x  reason: collision with root package name */
    float f14401x;

    /* renamed from: y  reason: collision with root package name */
    protected int f14402y;

    /* renamed from: z  reason: collision with root package name */
    int f14403z;

    class a implements Animation.AnimationListener {
        a() {
        }

        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f14380c) {
                swipeRefreshLayout.B.setAlpha(255);
                SwipeRefreshLayout.this.B.start();
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                if (swipeRefreshLayout2.H && (jVar = swipeRefreshLayout2.f14379b) != null) {
                    jVar.a();
                }
                SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                swipeRefreshLayout3.f14390m = swipeRefreshLayout3.f14398u.getTop();
                return;
            }
            swipeRefreshLayout.l();
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    class b extends Animation {
        b() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f10);
        }
    }

    class c extends Animation {
        c() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f10);
        }
    }

    class d extends Animation {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f14407a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f14408b;

        d(int i10, int i11) {
            this.f14407a = i10;
            this.f14408b = i11;
        }

        public void applyTransformation(float f10, Transformation transformation) {
            CircularProgressDrawable circularProgressDrawable = SwipeRefreshLayout.this.B;
            int i10 = this.f14407a;
            circularProgressDrawable.setAlpha((int) (((float) i10) + (((float) (this.f14408b - i10)) * f10)));
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f14395r) {
                swipeRefreshLayout.s((Animation.AnimationListener) null);
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    class f extends Animation {
        f() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = !swipeRefreshLayout.J ? swipeRefreshLayout.f14403z - Math.abs(swipeRefreshLayout.f14402y) : swipeRefreshLayout.f14403z;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i10 = swipeRefreshLayout2.f14400w;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i10 + ((int) (((float) (abs - i10)) * f10))) - swipeRefreshLayout2.f14398u.getTop());
            SwipeRefreshLayout.this.B.v(1.0f - f10);
        }
    }

    class g extends Animation {
        g() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.j(f10);
        }
    }

    class h extends Animation {
        h() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f11 = swipeRefreshLayout.f14401x;
            swipeRefreshLayout.setAnimationProgress(f11 + ((-f11) * f10));
            SwipeRefreshLayout.this.j(f10);
        }
    }

    public interface i {
        boolean a(@NonNull SwipeRefreshLayout swipeRefreshLayout, @Nullable View view);
    }

    public interface j {
        void a();
    }

    public SwipeRefreshLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14380c = false;
        this.f14382e = -1.0f;
        this.f14386i = new int[2];
        this.f14387j = new int[2];
        this.f14394q = -1;
        this.f14399v = -1;
        this.L = new a();
        this.M = new f();
        this.P = new g();
        this.f14381d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f14389l = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f14397t = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.I = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f14403z = i10;
        this.f14382e = (float) i10;
        this.f14384g = new n1(this);
        this.f14385h = new j1(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.I;
        this.f14390m = i11;
        this.f14402y = i11;
        j(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void a(int i10, Animation.AnimationListener animationListener) {
        this.f14400w = i10;
        this.M.reset();
        this.M.setDuration(200);
        this.M.setInterpolator(this.f14397t);
        if (animationListener != null) {
            this.f14398u.b(animationListener);
        }
        this.f14398u.clearAnimation();
        this.f14398u.startAnimation(this.M);
    }

    private void b(int i10, Animation.AnimationListener animationListener) {
        if (this.f14395r) {
            v(i10, animationListener);
            return;
        }
        this.f14400w = i10;
        this.P.reset();
        this.P.setDuration(200);
        this.P.setInterpolator(this.f14397t);
        if (animationListener != null) {
            this.f14398u.b(animationListener);
        }
        this.f14398u.clearAnimation();
        this.f14398u.startAnimation(this.P);
    }

    private void d() {
        this.f14398u = new a(getContext(), V2);
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getContext());
        this.B = circularProgressDrawable;
        circularProgressDrawable.F(1);
        this.f14398u.setImageDrawable(this.B);
        this.f14398u.setVisibility(8);
        addView(this.f14398u);
    }

    private void e() {
        if (this.f14378a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f14398u)) {
                    this.f14378a = childAt;
                    return;
                }
            }
        }
    }

    private void f(float f10) {
        if (f10 > this.f14382e) {
            m(true, true);
            return;
        }
        this.f14380c = false;
        this.B.C(0.0f, 0.0f);
        b(this.f14390m, !this.f14395r ? new e() : null);
        this.B.u(false);
    }

    private boolean g(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    private void i(float f10) {
        this.B.u(true);
        float min = Math.min(1.0f, Math.abs(f10 / this.f14382e));
        float max = (((float) Math.max(((double) min) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f10) - this.f14382e;
        int i10 = this.A;
        if (i10 <= 0) {
            i10 = this.J ? this.f14403z - this.f14402y : this.f14403z;
        }
        float f11 = (float) i10;
        double max2 = (double) (Math.max(0.0f, Math.min(abs, f11 * 2.0f) / f11) / 4.0f);
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i11 = this.f14402y + ((int) ((f11 * min) + (f11 * pow * 2.0f)));
        if (this.f14398u.getVisibility() != 0) {
            this.f14398u.setVisibility(0);
        }
        if (!this.f14395r) {
            this.f14398u.setScaleX(1.0f);
            this.f14398u.setScaleY(1.0f);
        }
        if (this.f14395r) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f14382e));
        }
        if (f10 < this.f14382e) {
            if (this.B.getAlpha() > 76 && !g(this.E)) {
                q();
            }
        } else if (this.B.getAlpha() < 255 && !g(this.F)) {
            p();
        }
        this.B.C(0.0f, Math.min(0.8f, max * 0.8f));
        this.B.v(Math.min(1.0f, max));
        this.B.z((((max * 0.4f) - 16.0f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f14390m);
    }

    private void k(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f14394q) {
            this.f14394q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void m(boolean z10, boolean z11) {
        if (this.f14380c != z10) {
            this.H = z11;
            e();
            this.f14380c = z10;
            if (z10) {
                a(this.f14390m, this.L);
            } else {
                s(this.L);
            }
        }
    }

    private Animation n(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300);
        this.f14398u.b((Animation.AnimationListener) null);
        this.f14398u.clearAnimation();
        this.f14398u.startAnimation(dVar);
        return dVar;
    }

    private void o(float f10) {
        float f11 = this.f14392o;
        int i10 = this.f14381d;
        if (f10 - f11 > ((float) i10) && !this.f14393p) {
            this.f14391n = f11 + ((float) i10);
            this.f14393p = true;
            this.B.setAlpha(76);
        }
    }

    private void p() {
        this.F = n(this.B.getAlpha(), 255);
    }

    private void q() {
        this.E = n(this.B.getAlpha(), 76);
    }

    private void setColorViewAlpha(int i10) {
        this.f14398u.getBackground().setAlpha(i10);
        this.B.setAlpha(i10);
    }

    private void v(int i10, Animation.AnimationListener animationListener) {
        this.f14400w = i10;
        this.f14401x = this.f14398u.getScaleX();
        h hVar = new h();
        this.G = hVar;
        hVar.setDuration(150);
        if (animationListener != null) {
            this.f14398u.b(animationListener);
        }
        this.f14398u.clearAnimation();
        this.f14398u.startAnimation(this.G);
    }

    private void w(Animation.AnimationListener animationListener) {
        this.f14398u.setVisibility(0);
        this.B.setAlpha(255);
        b bVar = new b();
        this.C = bVar;
        bVar.setDuration((long) this.f14389l);
        if (animationListener != null) {
            this.f14398u.b(animationListener);
        }
        this.f14398u.clearAnimation();
        this.f14398u.startAnimation(this.C);
    }

    public boolean c() {
        i iVar = this.K;
        if (iVar != null) {
            return iVar.a(this, this.f14378a);
        }
        View view = this.f14378a;
        return view instanceof ListView ? o.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f14385h.a(f10, f11, z10);
    }

    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f14385h.b(f10, f11);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f14385h.c(i10, i11, iArr, iArr2);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f14385h.f(i10, i11, i12, i13, iArr);
    }

    /* access modifiers changed from: protected */
    public int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f14399v;
        return i12 < 0 ? i11 : i11 == i10 + -1 ? i12 : i11 >= i12 ? i11 + 1 : i11;
    }

    public int getNestedScrollAxes() {
        return this.f14384g.a();
    }

    public int getProgressCircleDiameter() {
        return this.I;
    }

    public int getProgressViewEndOffset() {
        return this.f14403z;
    }

    public int getProgressViewStartOffset() {
        return this.f14402y;
    }

    public boolean h() {
        return this.f14380c;
    }

    public boolean hasNestedScrollingParent() {
        return this.f14385h.k();
    }

    public boolean isNestedScrollingEnabled() {
        return this.f14385h.m();
    }

    /* access modifiers changed from: package-private */
    public void j(float f10) {
        int i10 = this.f14400w;
        setTargetOffsetTopAndBottom((i10 + ((int) (((float) (this.f14402y - i10)) * f10))) - this.f14398u.getTop());
    }

    /* access modifiers changed from: package-private */
    public void l() {
        this.f14398u.clearAnimation();
        this.B.stop();
        this.f14398u.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f14395r) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f14402y - this.f14390m);
        }
        this.f14390m = this.f14398u.getTop();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f14396s && actionMasked == 0) {
            this.f14396s = false;
        }
        if (!isEnabled() || this.f14396s || c() || this.f14380c || this.f14388k) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i10 = this.f14394q;
                    if (i10 == -1) {
                        Log.e(f14370v1, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i10);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    o(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        k(motionEvent);
                    }
                }
            }
            this.f14393p = false;
            this.f14394q = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f14402y - this.f14398u.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f14394q = pointerId;
            this.f14393p = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f14392o = motionEvent.getY(findPointerIndex2);
        }
        return this.f14393p;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f14378a == null) {
                e();
            }
            View view = this.f14378a;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.f14398u.getMeasuredWidth();
                int measuredHeight2 = this.f14398u.getMeasuredHeight();
                int i14 = measuredWidth / 2;
                int i15 = measuredWidth2 / 2;
                int i16 = this.f14390m;
                this.f14398u.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
            }
        }
    }

    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f14378a == null) {
            e();
        }
        View view = this.f14378a;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.f14398u.measure(View.MeasureSpec.makeMeasureSpec(this.I, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
            this.f14399v = -1;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                if (getChildAt(i12) == this.f14398u) {
                    this.f14399v = i12;
                    return;
                }
            }
        }
    }

    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f14383f;
            if (f10 > 0.0f) {
                float f11 = (float) i11;
                if (f11 > f10) {
                    iArr[1] = i11 - ((int) f10);
                    this.f14383f = 0.0f;
                } else {
                    this.f14383f = f10 - f11;
                    iArr[1] = i11;
                }
                i(this.f14383f);
            }
        }
        if (this.J && i11 > 0 && this.f14383f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f14398u.setVisibility(8);
        }
        int[] iArr2 = this.f14386i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, (int[]) null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        dispatchNestedScroll(i10, i11, i12, i13, this.f14387j);
        int i14 = i13 + this.f14387j[1];
        if (i14 < 0 && !c()) {
            float abs = this.f14383f + ((float) Math.abs(i14));
            this.f14383f = abs;
            i(abs);
        }
    }

    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f14384g.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f14383f = 0.0f;
        this.f14388k = true;
    }

    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return isEnabled() && !this.f14396s && !this.f14380c && (i10 & 2) != 0;
    }

    public void onStopNestedScroll(View view) {
        this.f14384g.d(view);
        this.f14388k = false;
        float f10 = this.f14383f;
        if (f10 > 0.0f) {
            f(f10);
            this.f14383f = 0.0f;
        }
        stopNestedScroll();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f14396s && actionMasked == 0) {
            this.f14396s = false;
        }
        if (!isEnabled() || this.f14396s || c() || this.f14380c || this.f14388k) {
            return false;
        }
        if (actionMasked == 0) {
            this.f14394q = motionEvent.getPointerId(0);
            this.f14393p = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f14394q);
            if (findPointerIndex < 0) {
                Log.e(f14370v1, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f14393p) {
                this.f14393p = false;
                f((motionEvent.getY(findPointerIndex) - this.f14391n) * 0.5f);
            }
            this.f14394q = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f14394q);
            if (findPointerIndex2 < 0) {
                Log.e(f14370v1, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y10 = motionEvent.getY(findPointerIndex2);
            o(y10);
            if (this.f14393p) {
                float f10 = (y10 - this.f14391n) * 0.5f;
                if (f10 <= 0.0f) {
                    return false;
                }
                i(f10);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f14370v1, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f14394q = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                k(motionEvent);
            }
        }
        return true;
    }

    public void requestDisallowInterceptTouchEvent(boolean z10) {
        View view = this.f14378a;
        if (view == null || ViewCompat.W0(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    /* access modifiers changed from: package-private */
    public void s(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.D = cVar;
        cVar.setDuration(150);
        this.f14398u.b(animationListener);
        this.f14398u.clearAnimation();
        this.f14398u.startAnimation(this.D);
    }

    /* access modifiers changed from: package-private */
    public void setAnimationProgress(float f10) {
        this.f14398u.setScaleX(f10);
        this.f14398u.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        e();
        this.B.y(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = ContextCompat.getColor(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f14382e = (float) i10;
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!z10) {
            l();
        }
    }

    public void setNestedScrollingEnabled(boolean z10) {
        this.f14385h.p(z10);
    }

    public void setOnChildScrollUpCallback(@Nullable i iVar) {
        this.K = iVar;
    }

    public void setOnRefreshListener(@Nullable j jVar) {
        this.f14379b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i10) {
        this.f14398u.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i10) {
        setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), i10));
    }

    public void setProgressViewEndTarget(boolean z10, int i10) {
        this.f14403z = i10;
        this.f14395r = z10;
        this.f14398u.invalidate();
    }

    public void setProgressViewOffset(boolean z10, int i10, int i11) {
        this.f14395r = z10;
        this.f14402y = i10;
        this.f14403z = i11;
        this.J = true;
        l();
        this.f14380c = false;
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f14380c == z10) {
            m(z10, false);
            return;
        }
        this.f14380c = z10;
        setTargetOffsetTopAndBottom((!this.J ? this.f14403z + this.f14402y : this.f14403z) - this.f14390m);
        this.H = false;
        w(this.L);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.I = (int) (getResources().getDisplayMetrics().density * (i10 == 0 ? 56.0f : 40.0f));
            this.f14398u.setImageDrawable((Drawable) null);
            this.B.F(i10);
            this.f14398u.setImageDrawable(this.B);
        }
    }

    public void setSlingshotDistance(@Px int i10) {
        this.A = i10;
    }

    /* access modifiers changed from: package-private */
    public void setTargetOffsetTopAndBottom(int i10) {
        this.f14398u.bringToFront();
        ViewCompat.f1(this.f14398u, i10);
        this.f14390m = this.f14398u.getTop();
    }

    public boolean startNestedScroll(int i10) {
        return this.f14385h.r(i10);
    }

    public void stopNestedScroll() {
        this.f14385h.t();
    }
}
