package androidx.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.l0;
import androidx.core.view.h1;
import androidx.core.view.j1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.u1;
import java.util.ArrayList;
import t.a;

public class NestedScrollView extends FrameLayout implements l1, h1, u1 {
    static final int B = 250;
    static final float C = 0.5f;
    private static final String D = "NestedScrollView";
    private static final int E = 250;
    private static final float F = 0.015f;
    private static final float G = 0.35f;
    private static final float H = ((float) (Math.log(0.78d) / Math.log(0.9d)));
    private static final float I = 4.0f;
    private static final int J = -1;
    private static final a K = new a();
    private static final int[] L = {16843130};
    private c A;

    /* renamed from: a  reason: collision with root package name */
    private final float f10022a;

    /* renamed from: b  reason: collision with root package name */
    private long f10023b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f10024c;

    /* renamed from: d  reason: collision with root package name */
    private OverScroller f10025d;
    @VisibleForTesting
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: e  reason: collision with root package name */
    public EdgeEffect f10026e;
    @VisibleForTesting
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: f  reason: collision with root package name */
    public EdgeEffect f10027f;

    /* renamed from: g  reason: collision with root package name */
    private int f10028g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10029h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10030i;

    /* renamed from: j  reason: collision with root package name */
    private View f10031j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f10032k;

    /* renamed from: l  reason: collision with root package name */
    private VelocityTracker f10033l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f10034m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f10035n;

    /* renamed from: o  reason: collision with root package name */
    private int f10036o;

    /* renamed from: p  reason: collision with root package name */
    private int f10037p;

    /* renamed from: q  reason: collision with root package name */
    private int f10038q;

    /* renamed from: r  reason: collision with root package name */
    private int f10039r;

    /* renamed from: s  reason: collision with root package name */
    private final int[] f10040s;

    /* renamed from: t  reason: collision with root package name */
    private final int[] f10041t;

    /* renamed from: u  reason: collision with root package name */
    private int f10042u;

    /* renamed from: v  reason: collision with root package name */
    private int f10043v;

    /* renamed from: w  reason: collision with root package name */
    private SavedState f10044w;

    /* renamed from: x  reason: collision with root package name */
    private final n1 f10045x;

    /* renamed from: y  reason: collision with root package name */
    private final j1 f10046y;

    /* renamed from: z  reason: collision with root package name */
    private float f10047z;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        public int f10048a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f10048a = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f10048a + "}";
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10048a);
        }
    }

    static class a extends androidx.core.view.a {
        a() {
        }

        public void B(View view, AccessibilityEvent accessibilityEvent) {
            super.B(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            l0.N(accessibilityEvent, nestedScrollView.getScrollX());
            l0.P(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        public void C(View view, f0 f0Var) {
            int scrollRange;
            super.C(view, f0Var);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            f0Var.Z0(ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                f0Var.I1(true);
                if (nestedScrollView.getScrollY() > 0) {
                    f0Var.b(f0.a.f9735s);
                    f0Var.b(f0.a.D);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    f0Var.b(f0.a.f9734r);
                    f0Var.b(f0.a.F);
                }
            }
        }

        public boolean F(View view, int i10, Bundle bundle) {
            if (super.F(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i10 != 4096) {
                if (i10 == 8192 || i10 == 16908344) {
                    int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.S(0, max, true);
                    return true;
                } else if (i10 != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.S(0, min, true);
            return true;
        }
    }

    @RequiresApi(21)
    static class b {
        private b() {
        }

        @DoNotInline
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    public interface c {
        void a(@NonNull NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13);
    }

    public NestedScrollView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.C0184a.nestedScrollViewStyle);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10024c = new Rect();
        this.f10029h = true;
        this.f10030i = false;
        this.f10031j = null;
        this.f10032k = false;
        this.f10035n = true;
        this.f10039r = -1;
        this.f10040s = new int[2];
        this.f10041t = new int[2];
        this.f10026e = i.a(context, attributeSet);
        this.f10027f = i.a(context, attributeSet);
        this.f10022a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        s();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, L, i10, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f10045x = new n1(this);
        this.f10046y = new j1(this);
        setNestedScrollingEnabled(true);
        ViewCompat.B1(this, K);
    }

    private boolean A(View view, int i10, int i11) {
        view.getDrawingRect(this.f10024c);
        offsetDescendantRectToMyCoords(view, this.f10024c);
        return this.f10024c.bottom + i10 >= getScrollY() && this.f10024c.top - i10 <= getScrollY() + i11;
    }

    private void B(int i10, int i11, @Nullable int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f10046y.e(0, scrollY2, 0, i10 - scrollY2, (int[]) null, i11, iArr);
    }

    private void C(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f10039r) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f10028g = (int) motionEvent.getY(i10);
            this.f10039r = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f10033l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void F() {
        VelocityTracker velocityTracker = this.f10033l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10033l = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x005d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int G(int r4, float r5) {
        /*
            r3 = this;
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r4 = (float) r4
            int r0 = r3.getHeight()
            float r0 = (float) r0
            float r4 = r4 / r0
            android.widget.EdgeEffect r0 = r3.f10026e
            float r0 = androidx.core.widget.i.d(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x0031
            android.widget.EdgeEffect r0 = r3.f10026e
            float r4 = -r4
            float r4 = androidx.core.widget.i.j(r0, r4, r5)
            float r4 = -r4
            android.widget.EdgeEffect r5 = r3.f10026e
            float r5 = androidx.core.widget.i.d(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x002f
            android.widget.EdgeEffect r5 = r3.f10026e
        L_0x002c:
            r5.onRelease()
        L_0x002f:
            r1 = r4
            goto L_0x0051
        L_0x0031:
            android.widget.EdgeEffect r0 = r3.f10027f
            float r0 = androidx.core.widget.i.d(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x0051
            android.widget.EdgeEffect r0 = r3.f10027f
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r5
            float r4 = androidx.core.widget.i.j(r0, r4, r2)
            android.widget.EdgeEffect r5 = r3.f10027f
            float r5 = androidx.core.widget.i.d(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x002f
            android.widget.EdgeEffect r5 = r3.f10027f
            goto L_0x002c
        L_0x0051:
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = java.lang.Math.round(r1)
            if (r4 == 0) goto L_0x0060
            r3.invalidate()
        L_0x0060:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.G(int, float):int");
    }

    private void H(boolean z10) {
        if (z10) {
            startNestedScroll(2, 1);
        } else {
            stopNestedScroll(1);
        }
        this.f10043v = getScrollY();
        ViewCompat.n1(this);
    }

    private boolean I(int i10, int i11, int i12) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z10 = false;
        boolean z11 = i10 == 33;
        View l10 = l(z11, i11, i12);
        if (l10 == null) {
            l10 = this;
        }
        if (i11 < scrollY || i12 > i13) {
            h(z11 ? i11 - scrollY : i12 - i13);
            z10 = true;
        }
        if (l10 != findFocus()) {
            l10.requestFocus(i10);
        }
        return z10;
    }

    private void J(View view) {
        view.getDrawingRect(this.f10024c);
        offsetDescendantRectToMyCoords(view, this.f10024c);
        int f10 = f(this.f10024c);
        if (f10 != 0) {
            scrollBy(0, f10);
        }
    }

    private boolean K(Rect rect, boolean z10) {
        int f10 = f(rect);
        boolean z11 = f10 != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, f10);
            } else {
                M(0, f10);
            }
        }
        return z11;
    }

    private boolean L(@NonNull EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        return o(-i10) < i.d(edgeEffect) * ((float) getHeight());
    }

    private void O(int i10, int i11, int i12, boolean z10) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f10023b > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f10025d;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i12);
                H(z10);
            } else {
                if (!this.f10025d.isFinished()) {
                    a();
                }
                scrollBy(i10, i11);
            }
            this.f10023b = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    private boolean T(MotionEvent motionEvent) {
        boolean z10;
        if (i.d(this.f10026e) != 0.0f) {
            i.j(this.f10026e, 0.0f, motionEvent.getX() / ((float) getWidth()));
            z10 = true;
        } else {
            z10 = false;
        }
        if (i.d(this.f10027f) == 0.0f) {
            return z10;
        }
        i.j(this.f10027f, 0.0f, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    private void a() {
        this.f10025d.abortAnimation();
        stopNestedScroll(1);
    }

    private boolean c() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0) {
            return overScrollMode == 1 && getScrollRange() > 0;
        }
        return true;
    }

    private boolean d() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private static int e(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f10047z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f10047z = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f10047z;
    }

    private void h(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f10035n) {
            M(0, i10);
        } else {
            scrollBy(0, i10);
        }
    }

    private boolean i(int i10) {
        EdgeEffect edgeEffect;
        if (i.d(this.f10026e) != 0.0f) {
            if (L(this.f10026e, i10)) {
                edgeEffect = this.f10026e;
            } else {
                i10 = -i10;
                m(i10);
                return true;
            }
        } else if (i.d(this.f10027f) == 0.0f) {
            return false;
        } else {
            i10 = -i10;
            if (L(this.f10027f, i10)) {
                edgeEffect = this.f10027f;
            }
            m(i10);
            return true;
        }
        edgeEffect.onAbsorb(i10);
        return true;
    }

    private void j() {
        this.f10032k = false;
        F();
        stopNestedScroll(0);
        this.f10026e.onRelease();
        this.f10027f.onRelease();
    }

    private View l(boolean z10, int i10, int i11) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z12 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z11 = z12;
                } else {
                    boolean z13 = (z10 && top < view.getTop()) || (!z10 && bottom > view.getBottom());
                    if (z11) {
                        if (z12) {
                            if (!z13) {
                            }
                        }
                    } else if (z12) {
                        view = view2;
                        z11 = true;
                    } else if (!z13) {
                    }
                    view = view2;
                }
            }
        }
        return view;
    }

    private float o(int i10) {
        double log = Math.log((double) ((((float) Math.abs(i10)) * G) / (this.f10022a * F)));
        float f10 = H;
        return (float) (((double) (this.f10022a * F)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * log));
    }

    private boolean p(int i10, int i11) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i11 >= childAt.getTop() - scrollY && i11 < childAt.getBottom() - scrollY && i10 >= childAt.getLeft() && i10 < childAt.getRight();
    }

    private void q() {
        VelocityTracker velocityTracker = this.f10033l;
        if (velocityTracker == null) {
            this.f10033l = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void s() {
        this.f10025d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f10036o = viewConfiguration.getScaledTouchSlop();
        this.f10037p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10038q = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void v() {
        if (this.f10033l == null) {
            this.f10033l = VelocityTracker.obtain();
        }
    }

    private boolean x(View view) {
        return !A(view, 0, getHeight());
    }

    private static boolean z(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && z((View) parent, view2);
    }

    /* access modifiers changed from: package-private */
    public boolean D(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        boolean z11;
        boolean z12;
        int overScrollMode = getOverScrollMode();
        boolean z13 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z14 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        boolean z16 = overScrollMode == 0 || (overScrollMode == 1 && z14);
        int i18 = i12 + i10;
        int i19 = !z15 ? 0 : i16;
        int i20 = i13 + i11;
        int i21 = !z16 ? 0 : i17;
        int i22 = -i19;
        int i23 = i19 + i14;
        int i24 = -i21;
        int i25 = i21 + i15;
        if (i18 > i23) {
            i18 = i23;
            z11 = true;
        } else if (i18 < i22) {
            z11 = true;
            i18 = i22;
        } else {
            z11 = false;
        }
        if (i20 > i25) {
            i20 = i25;
            z12 = true;
        } else if (i20 < i24) {
            z12 = true;
            i20 = i24;
        } else {
            z12 = false;
        }
        if (z12 && !hasNestedScrollingParent(1)) {
            this.f10025d.springBack(i18, i20, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i18, i20, z11, z12);
        return z11 || z12;
    }

    public boolean E(int i10) {
        boolean z10 = i10 == 130;
        int height = getHeight();
        if (z10) {
            this.f10024c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f10024c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f10024c.top = getScrollY() - height;
            Rect rect2 = this.f10024c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f10024c;
        int i11 = rect3.top;
        int i12 = height + i11;
        rect3.bottom = i12;
        return I(i10, i11, i12);
    }

    public final void M(int i10, int i11) {
        O(i10, i11, 250, false);
    }

    public final void N(int i10, int i11, int i12) {
        O(i10, i11, i12, false);
    }

    public final void P(int i10, int i11) {
        R(i10, i11, 250, false);
    }

    public final void Q(int i10, int i11, int i12) {
        R(i10, i11, i12, false);
    }

    /* access modifiers changed from: package-private */
    public void R(int i10, int i11, int i12, boolean z10) {
        O(i10 - getScrollX(), i11 - getScrollY(), i12, z10);
    }

    /* access modifiers changed from: package-private */
    public void S(int i10, int i11, boolean z10) {
        R(i10, i11, 250, z10);
    }

    public void addView(@NonNull View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public boolean b(int i10) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !A(findNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            h(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f10024c);
            offsetDescendantRectToMyCoords(findNextFocus, this.f10024c);
            h(f(this.f10024c));
            findNextFocus.requestFocus(i10);
        }
        if (findFocus == null || !findFocus.isFocused() || !x(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    public void computeScroll() {
        EdgeEffect edgeEffect;
        if (!this.f10025d.isFinished()) {
            this.f10025d.computeScrollOffset();
            int currY = this.f10025d.getCurrY();
            int g10 = g(currY - this.f10043v);
            this.f10043v = currY;
            int[] iArr = this.f10041t;
            boolean z10 = false;
            iArr[1] = 0;
            dispatchNestedPreScroll(0, g10, iArr, (int[]) null, 1);
            int i10 = g10 - this.f10041t[1];
            int scrollRange = getScrollRange();
            if (i10 != 0) {
                int scrollY = getScrollY();
                D(0, i10, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
                int scrollY2 = getScrollY() - scrollY;
                int i11 = i10 - scrollY2;
                int[] iArr2 = this.f10041t;
                iArr2[1] = 0;
                dispatchNestedScroll(0, scrollY2, 0, i11, this.f10040s, 1, iArr2);
                i10 = i11 - this.f10041t[1];
            }
            if (i10 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    z10 = true;
                }
                if (z10) {
                    if (i10 < 0) {
                        if (this.f10026e.isFinished()) {
                            edgeEffect = this.f10026e;
                        }
                    } else if (this.f10027f.isFinished()) {
                        edgeEffect = this.f10027f;
                    }
                    edgeEffect.onAbsorb((int) this.f10025d.getCurrVelocity());
                }
                a();
            }
            if (!this.f10025d.isFinished()) {
                ViewCompat.n1(this);
            } else {
                stopNestedScroll(1);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || k(keyEvent);
    }

    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f10046y.a(f10, f11, z10);
    }

    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f10046y.b(f10, f11);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return dispatchNestedPreScroll(i10, i11, iArr, iArr2, 0);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        return this.f10046y.d(i10, i11, iArr, iArr2, i12);
    }

    public void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @NonNull int[] iArr2) {
        this.f10046y.e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr) {
        return this.f10046y.f(i10, i11, i12, i13, iArr);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14) {
        return this.f10046y.g(i10, i11, i12, i13, iArr, i14);
    }

    public void draw(@NonNull Canvas canvas) {
        int i10;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i11 = 0;
        if (!this.f10026e.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                i10 = getPaddingLeft() + 0;
            } else {
                i10 = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate((float) i10, (float) min);
            this.f10026e.setSize(width, height);
            if (this.f10026e.draw(canvas)) {
                ViewCompat.n1(this);
            }
            canvas.restoreToCount(save);
        }
        if (!this.f10027f.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (b.a(this)) {
                width2 -= getPaddingLeft() + getPaddingRight();
                i11 = 0 + getPaddingLeft();
            }
            if (b.a(this)) {
                height2 -= getPaddingTop() + getPaddingBottom();
                max -= getPaddingBottom();
            }
            canvas.translate((float) (i11 - width2), (float) max);
            canvas.rotate(180.0f, (float) width2, 0.0f);
            this.f10027f.setSize(width2, height2);
            if (this.f10027f.draw(canvas)) {
                ViewCompat.n1(this);
            }
            canvas.restoreToCount(save2);
        }
    }

    /* access modifiers changed from: protected */
    public int f(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i11) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        } else if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        } else {
            return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
        }
    }

    /* access modifiers changed from: package-private */
    public int g(int i10) {
        int height = getHeight();
        if (i10 > 0 && i.d(this.f10026e) != 0.0f) {
            int round = Math.round((((float) (-height)) / 4.0f) * i.j(this.f10026e, (((float) (-i10)) * 4.0f) / ((float) height), 0.5f));
            if (round != i10) {
                this.f10026e.finish();
            }
            return i10 - round;
        } else if (i10 >= 0 || i.d(this.f10027f) == 0.0f) {
            return i10;
        } else {
            float f10 = (float) height;
            int round2 = Math.round((f10 / 4.0f) * i.j(this.f10027f, (((float) i10) * 4.0f) / f10, 0.5f));
            if (round2 != i10) {
                this.f10027f.finish();
            }
            return i10 - round2;
        }
    }

    /* access modifiers changed from: protected */
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return ((float) bottom) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getHeight()) * 0.5f);
    }

    public int getNestedScrollAxes() {
        return this.f10045x.a();
    }

    /* access modifiers changed from: package-private */
    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    /* access modifiers changed from: protected */
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return ((float) scrollY) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    public boolean hasNestedScrollingParent(int i10) {
        return this.f10046y.l(i10);
    }

    public boolean isNestedScrollingEnabled() {
        return this.f10046y.m();
    }

    public boolean k(@NonNull KeyEvent keyEvent) {
        this.f10024c.setEmpty();
        int i10 = 130;
        if (!d()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
        } else if (keyEvent.getAction() != 0) {
            return false;
        } else {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return !keyEvent.isAltPressed() ? b(33) : n(33);
            }
            if (keyCode == 20) {
                return !keyEvent.isAltPressed() ? b(130) : n(130);
            }
            if (keyCode != 62) {
                return false;
            }
            if (keyEvent.isShiftPressed()) {
                i10 = 33;
            }
            E(i10);
            return false;
        }
    }

    public void m(int i10) {
        if (getChildCount() > 0) {
            this.f10025d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            H(true);
        }
    }

    /* access modifiers changed from: protected */
    public void measureChild(@NonNull View view, int i10, int i11) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    /* access modifiers changed from: protected */
    public void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public boolean n(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f10024c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f10024c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f10024c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f10024c;
        return I(i10, rect3.top, rect3.bottom);
    }

    public void o0(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        B(i13, i14, iArr);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10030i = false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v12, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v15, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onGenericMotionEvent(@androidx.annotation.NonNull android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getAction()
            r1 = 8
            r2 = 0
            if (r0 != r1) goto L_0x00a6
            boolean r0 = r8.f10032k
            if (r0 != 0) goto L_0x00a6
            r0 = 2
            boolean r0 = androidx.core.view.f1.l(r9, r0)
            r1 = 0
            if (r0 == 0) goto L_0x001c
            r0 = 9
        L_0x0017:
            float r0 = r9.getAxisValue(r0)
            goto L_0x0028
        L_0x001c:
            r0 = 4194304(0x400000, float:5.877472E-39)
            boolean r0 = androidx.core.view.f1.l(r9, r0)
            if (r0 == 0) goto L_0x0027
            r0 = 26
            goto L_0x0017
        L_0x0027:
            r0 = r1
        L_0x0028:
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x00a6
            float r1 = r8.getVerticalScrollFactorCompat()
            float r0 = r0 * r1
            int r0 = (int) r0
            int r1 = r8.getScrollRange()
            int r3 = r8.getScrollY()
            int r0 = r3 - r0
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 8194(0x2002, float:1.1482E-41)
            r6 = 1
            if (r0 >= 0) goto L_0x006d
            boolean r1 = r8.c()
            if (r1 == 0) goto L_0x0051
            boolean r9 = androidx.core.view.f1.l(r9, r5)
            if (r9 != 0) goto L_0x0051
            r9 = r6
            goto L_0x0052
        L_0x0051:
            r9 = r2
        L_0x0052:
            if (r9 == 0) goto L_0x006b
            android.widget.EdgeEffect r9 = r8.f10026e
            float r0 = (float) r0
            float r0 = -r0
            int r1 = r8.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            androidx.core.widget.i.j(r9, r0, r4)
            android.widget.EdgeEffect r9 = r8.f10026e
            r9.onRelease()
            r8.invalidate()
            r9 = r6
            goto L_0x009b
        L_0x006b:
            r9 = r2
            goto L_0x009b
        L_0x006d:
            if (r0 <= r1) goto L_0x0099
            boolean r7 = r8.c()
            if (r7 == 0) goto L_0x007d
            boolean r9 = androidx.core.view.f1.l(r9, r5)
            if (r9 != 0) goto L_0x007d
            r9 = r6
            goto L_0x007e
        L_0x007d:
            r9 = r2
        L_0x007e:
            if (r9 == 0) goto L_0x0096
            android.widget.EdgeEffect r9 = r8.f10027f
            int r0 = r0 - r1
            float r0 = (float) r0
            int r2 = r8.getHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            androidx.core.widget.i.j(r9, r0, r4)
            android.widget.EdgeEffect r9 = r8.f10027f
            r9.onRelease()
            r8.invalidate()
            r2 = r6
        L_0x0096:
            r9 = r2
            r2 = r1
            goto L_0x009b
        L_0x0099:
            r9 = r2
            r2 = r0
        L_0x009b:
            if (r2 == r3) goto L_0x00a5
            int r9 = r8.getScrollX()
            super.scrollTo(r9, r2)
            return r6
        L_0x00a5:
            return r9
        L_0x00a6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    public boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f10032k) {
            return true;
        }
        int i10 = action & 255;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = this.f10039r;
                    if (i11 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i11);
                        if (findPointerIndex == -1) {
                            Log.e(D, "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                        } else {
                            int y10 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y10 - this.f10028g) > this.f10036o && (2 & getNestedScrollAxes()) == 0) {
                                this.f10032k = true;
                                this.f10028g = y10;
                                v();
                                this.f10033l.addMovement(motionEvent);
                                this.f10042u = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i10 != 3) {
                    if (i10 == 6) {
                        C(motionEvent);
                    }
                }
            }
            this.f10032k = false;
            this.f10039r = -1;
            F();
            if (this.f10025d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.n1(this);
            }
            stopNestedScroll(0);
        } else {
            int y11 = (int) motionEvent.getY();
            if (!p((int) motionEvent.getX(), y11)) {
                if (!T(motionEvent) && this.f10025d.isFinished()) {
                    z10 = false;
                }
                this.f10032k = z10;
                F();
            } else {
                this.f10028g = y11;
                this.f10039r = motionEvent.getPointerId(0);
                q();
                this.f10033l.addMovement(motionEvent);
                this.f10025d.computeScrollOffset();
                if (!T(motionEvent) && this.f10025d.isFinished()) {
                    z10 = false;
                }
                this.f10032k = z10;
                startNestedScroll(2, 0);
            }
        }
        return this.f10032k;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = 0;
        this.f10029h = false;
        View view = this.f10031j;
        if (view != null && z(view, this)) {
            J(this.f10031j);
        }
        this.f10031j = null;
        if (!this.f10030i) {
            if (this.f10044w != null) {
                scrollTo(getScrollX(), this.f10044w.f10048a);
                this.f10044w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i14 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int e10 = e(scrollY, paddingTop, i14);
            if (e10 != scrollY) {
                scrollTo(getScrollX(), e10);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f10030i = true;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f10034m && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        m((int) f11);
        return true;
    }

    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    public void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        u(view, i10, i11, iArr, 0);
    }

    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13) {
        B(i13, 0, (int[]) null);
    }

    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10) {
        r(view, view2, i10, 0);
    }

    /* access modifiers changed from: protected */
    public void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        FocusFinder instance = FocusFinder.getInstance();
        View findNextFocus = rect == null ? instance.findNextFocus(this, (View) null, i10) : instance.findNextFocusFromRect(this, rect, i10);
        if (findNextFocus != null && !x(findNextFocus)) {
            return findNextFocus.requestFocus(i10, rect);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f10044w = savedState;
        requestLayout();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10048a = getScrollY();
        return savedState;
    }

    /* access modifiers changed from: protected */
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        c cVar = this.A;
        if (cVar != null) {
            cVar.a(this, i10, i11, i12, i13);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && A(findFocus, 0, i13)) {
            findFocus.getDrawingRect(this.f10024c);
            offsetDescendantRectToMyCoords(findFocus, this.f10024c);
            h(f(this.f10024c));
        }
    }

    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10) {
        return r0(view, view2, i10, 0);
    }

    public void onStopNestedScroll(@NonNull View view) {
        t(view, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0076, code lost:
        if (r10.f10025d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0220, code lost:
        if (r10.f10025d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L_0x0078;
     */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01d2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r24) {
        /*
            r23 = this;
            r10 = r23
            r11 = r24
            r23.v()
            int r0 = r24.getActionMasked()
            r12 = 0
            if (r0 != 0) goto L_0x0010
            r10.f10042u = r12
        L_0x0010:
            android.view.MotionEvent r13 = android.view.MotionEvent.obtain(r24)
            int r1 = r10.f10042u
            float r1 = (float) r1
            r2 = 0
            r13.offsetLocation(r2, r1)
            r1 = 2
            r14 = 1
            if (r0 == 0) goto L_0x0224
            r3 = -1
            if (r0 == r14) goto L_0x01d9
            if (r0 == r1) goto L_0x0082
            r1 = 3
            if (r0 == r1) goto L_0x0054
            r1 = 5
            if (r0 == r1) goto L_0x0041
            r1 = 6
            if (r0 == r1) goto L_0x002f
            goto L_0x0253
        L_0x002f:
            r23.C(r24)
            int r0 = r10.f10039r
            int r0 = r11.findPointerIndex(r0)
            float r0 = r11.getY(r0)
            int r0 = (int) r0
            r10.f10028g = r0
            goto L_0x0253
        L_0x0041:
            int r0 = r24.getActionIndex()
            float r1 = r11.getY(r0)
            int r1 = (int) r1
            r10.f10028g = r1
            int r0 = r11.getPointerId(r0)
            r10.f10039r = r0
            goto L_0x0253
        L_0x0054:
            boolean r0 = r10.f10032k
            if (r0 == 0) goto L_0x007b
            int r0 = r23.getChildCount()
            if (r0 <= 0) goto L_0x007b
            android.widget.OverScroller r15 = r10.f10025d
            int r16 = r23.getScrollX()
            int r17 = r23.getScrollY()
            r18 = 0
            r19 = 0
            r20 = 0
            int r21 = r23.getScrollRange()
            boolean r0 = r15.springBack(r16, r17, r18, r19, r20, r21)
            if (r0 == 0) goto L_0x007b
        L_0x0078:
            androidx.core.view.ViewCompat.n1(r23)
        L_0x007b:
            r10.f10039r = r3
            r23.j()
            goto L_0x0253
        L_0x0082:
            int r0 = r10.f10039r
            int r15 = r11.findPointerIndex(r0)
            if (r15 != r3) goto L_0x00a9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid pointerId="
            r0.append(r1)
            int r1 = r10.f10039r
            r0.append(r1)
            java.lang.String r1 = " in onTouchEvent"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "NestedScrollView"
            android.util.Log.e(r1, r0)
            goto L_0x0253
        L_0x00a9:
            float r0 = r11.getY(r15)
            int r6 = (int) r0
            int r0 = r10.f10028g
            int r0 = r0 - r6
            float r1 = r11.getX(r15)
            int r1 = r10.G(r0, r1)
            int r0 = r0 - r1
            boolean r1 = r10.f10032k
            if (r1 != 0) goto L_0x00d8
            int r1 = java.lang.Math.abs(r0)
            int r2 = r10.f10036o
            if (r1 <= r2) goto L_0x00d8
            android.view.ViewParent r1 = r23.getParent()
            if (r1 == 0) goto L_0x00cf
            r1.requestDisallowInterceptTouchEvent(r14)
        L_0x00cf:
            r10.f10032k = r14
            int r1 = r10.f10036o
            if (r0 <= 0) goto L_0x00d7
            int r0 = r0 - r1
            goto L_0x00d8
        L_0x00d7:
            int r0 = r0 + r1
        L_0x00d8:
            r7 = r0
            boolean r0 = r10.f10032k
            if (r0 == 0) goto L_0x0253
            r1 = 0
            int[] r3 = r10.f10041t
            int[] r4 = r10.f10040s
            r5 = 0
            r0 = r23
            r2 = r7
            boolean r0 = r0.dispatchNestedPreScroll(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x00fa
            int[] r0 = r10.f10041t
            r0 = r0[r14]
            int r7 = r7 - r0
            int r0 = r10.f10042u
            int[] r1 = r10.f10040s
            r1 = r1[r14]
            int r0 = r0 + r1
            r10.f10042u = r0
        L_0x00fa:
            r16 = r7
            int[] r0 = r10.f10040s
            r0 = r0[r14]
            int r6 = r6 - r0
            r10.f10028g = r6
            int r17 = r23.getScrollY()
            int r9 = r23.getScrollRange()
            int r0 = r23.getOverScrollMode()
            if (r0 == 0) goto L_0x0119
            if (r0 != r14) goto L_0x0116
            if (r9 <= 0) goto L_0x0116
            goto L_0x0119
        L_0x0116:
            r18 = r12
            goto L_0x011b
        L_0x0119:
            r18 = r14
        L_0x011b:
            r1 = 0
            r3 = 0
            int r4 = r23.getScrollY()
            r5 = 0
            r7 = 0
            r8 = 0
            r19 = 1
            r0 = r23
            r2 = r16
            r6 = r9
            r22 = r9
            r9 = r19
            boolean r0 = r0.D(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L_0x013d
            boolean r0 = r10.hasNestedScrollingParent(r12)
            if (r0 != 0) goto L_0x013d
            r8 = r14
            goto L_0x013e
        L_0x013d:
            r8 = r12
        L_0x013e:
            int r0 = r23.getScrollY()
            int r2 = r0 - r17
            int r4 = r16 - r2
            int[] r7 = r10.f10041t
            r7[r14] = r12
            r1 = 0
            r3 = 0
            int[] r5 = r10.f10040s
            r6 = 0
            r0 = r23
            r0.dispatchNestedScroll(r1, r2, r3, r4, r5, r6, r7)
            int r0 = r10.f10028g
            int[] r1 = r10.f10040s
            r1 = r1[r14]
            int r0 = r0 - r1
            r10.f10028g = r0
            int r0 = r10.f10042u
            int r0 = r0 + r1
            r10.f10042u = r0
            if (r18 == 0) goto L_0x01cf
            int[] r0 = r10.f10041t
            r0 = r0[r14]
            int r0 = r16 - r0
            int r1 = r17 + r0
            if (r1 >= 0) goto L_0x0193
            android.widget.EdgeEffect r1 = r10.f10026e
            int r0 = -r0
            float r0 = (float) r0
            int r2 = r23.getHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            float r2 = r11.getX(r15)
            int r3 = r23.getWidth()
            float r3 = (float) r3
            float r2 = r2 / r3
            androidx.core.widget.i.j(r1, r0, r2)
            android.widget.EdgeEffect r0 = r10.f10027f
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x01bb
            android.widget.EdgeEffect r0 = r10.f10027f
        L_0x018f:
            r0.onRelease()
            goto L_0x01bb
        L_0x0193:
            r2 = r22
            if (r1 <= r2) goto L_0x01bb
            android.widget.EdgeEffect r1 = r10.f10027f
            float r0 = (float) r0
            int r2 = r23.getHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            float r2 = r11.getX(r15)
            int r3 = r23.getWidth()
            float r3 = (float) r3
            float r2 = r2 / r3
            r3 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 - r2
            androidx.core.widget.i.j(r1, r0, r3)
            android.widget.EdgeEffect r0 = r10.f10026e
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x01bb
            android.widget.EdgeEffect r0 = r10.f10026e
            goto L_0x018f
        L_0x01bb:
            android.widget.EdgeEffect r0 = r10.f10026e
            boolean r0 = r0.isFinished()
            if (r0 == 0) goto L_0x01cb
            android.widget.EdgeEffect r0 = r10.f10027f
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x01cf
        L_0x01cb:
            androidx.core.view.ViewCompat.n1(r23)
            goto L_0x01d0
        L_0x01cf:
            r12 = r8
        L_0x01d0:
            if (r12 == 0) goto L_0x0253
            android.view.VelocityTracker r0 = r10.f10033l
            r0.clear()
            goto L_0x0253
        L_0x01d9:
            android.view.VelocityTracker r0 = r10.f10033l
            int r1 = r10.f10038q
            float r1 = (float) r1
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4, r1)
            int r1 = r10.f10039r
            float r0 = r0.getYVelocity(r1)
            int r0 = (int) r0
            int r1 = java.lang.Math.abs(r0)
            int r4 = r10.f10037p
            if (r1 < r4) goto L_0x0208
            boolean r1 = r10.i(r0)
            if (r1 != 0) goto L_0x007b
            int r0 = -r0
            float r1 = (float) r0
            boolean r4 = r10.dispatchNestedPreFling(r2, r1)
            if (r4 != 0) goto L_0x007b
            r10.dispatchNestedFling(r2, r1, r14)
            r10.m(r0)
            goto L_0x007b
        L_0x0208:
            android.widget.OverScroller r15 = r10.f10025d
            int r16 = r23.getScrollX()
            int r17 = r23.getScrollY()
            r18 = 0
            r19 = 0
            r20 = 0
            int r21 = r23.getScrollRange()
            boolean r0 = r15.springBack(r16, r17, r18, r19, r20, r21)
            if (r0 == 0) goto L_0x007b
            goto L_0x0078
        L_0x0224:
            int r0 = r23.getChildCount()
            if (r0 != 0) goto L_0x022b
            return r12
        L_0x022b:
            boolean r0 = r10.f10032k
            if (r0 == 0) goto L_0x0238
            android.view.ViewParent r0 = r23.getParent()
            if (r0 == 0) goto L_0x0238
            r0.requestDisallowInterceptTouchEvent(r14)
        L_0x0238:
            android.widget.OverScroller r0 = r10.f10025d
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x0243
            r23.a()
        L_0x0243:
            float r0 = r24.getY()
            int r0 = (int) r0
            r10.f10028g = r0
            int r0 = r11.getPointerId(r12)
            r10.f10039r = r0
            r10.startNestedScroll(r1, r12)
        L_0x0253:
            android.view.VelocityTracker r0 = r10.f10033l
            if (r0 == 0) goto L_0x025a
            r0.addMovement(r13)
        L_0x025a:
            r13.recycle()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void q0(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        B(i13, i14, (int[]) null);
    }

    public void r(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f10045x.c(view, view2, i10, i11);
        startNestedScroll(2, i11);
    }

    public boolean r0(@NonNull View view, @NonNull View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    public void requestChildFocus(View view, View view2) {
        if (!this.f10029h) {
            J(view2);
        } else {
            this.f10031j = view2;
        }
        super.requestChildFocus(view, view2);
    }

    public boolean requestChildRectangleOnScreen(@NonNull View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return K(rect, z10);
    }

    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (z10) {
            F();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public void requestLayout() {
        this.f10029h = true;
        super.requestLayout();
    }

    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int e10 = e(i10, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int e11 = e(i11, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (e10 != getScrollX() || e11 != getScrollY()) {
                super.scrollTo(e10, e11);
            }
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f10034m) {
            this.f10034m = z10;
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z10) {
        this.f10046y.p(z10);
    }

    public void setOnScrollChangeListener(@Nullable c cVar) {
        this.A = cVar;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f10035n = z10;
    }

    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public boolean startNestedScroll(int i10) {
        return startNestedScroll(i10, 0);
    }

    public boolean startNestedScroll(int i10, int i11) {
        return this.f10046y.s(i10, i11);
    }

    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public void stopNestedScroll(int i10) {
        this.f10046y.u(i10);
    }

    public void t(@NonNull View view, int i10) {
        this.f10045x.e(view, i10);
        stopNestedScroll(i10);
    }

    public void u(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        dispatchNestedPreScroll(i10, i11, iArr, (int[]) null, i12);
    }

    public boolean w() {
        return this.f10034m;
    }

    public boolean y() {
        return this.f10035n;
    }
}
