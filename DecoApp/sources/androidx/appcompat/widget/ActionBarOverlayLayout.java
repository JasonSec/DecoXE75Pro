package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.m;
import androidx.core.graphics.v1;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.k1;
import androidx.core.view.l1;
import androidx.core.view.m1;
import androidx.core.view.n1;
import d.a;

@SuppressLint({"UnknownNullness"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ActionBarOverlayLayout extends ViewGroup implements a0, m1, k1, l1 {
    private static final String F = "ActionBarOverlayLayout";
    private static final int G = 600;
    static final int[] H = {a.b.actionBarSize, 16842841};
    ViewPropertyAnimator A;
    final AnimatorListenerAdapter B;
    private final Runnable C;
    private final Runnable D;
    private final n1 E;

    /* renamed from: a  reason: collision with root package name */
    private int f928a;

    /* renamed from: b  reason: collision with root package name */
    private int f929b;

    /* renamed from: c  reason: collision with root package name */
    private ContentFrameLayout f930c;

    /* renamed from: d  reason: collision with root package name */
    ActionBarContainer f931d;

    /* renamed from: e  reason: collision with root package name */
    private b0 f932e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f933f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f934g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f935h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f936i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f937j;

    /* renamed from: k  reason: collision with root package name */
    boolean f938k;

    /* renamed from: l  reason: collision with root package name */
    private int f939l;

    /* renamed from: m  reason: collision with root package name */
    private int f940m;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f941n;

    /* renamed from: o  reason: collision with root package name */
    private final Rect f942o;

    /* renamed from: p  reason: collision with root package name */
    private final Rect f943p;

    /* renamed from: q  reason: collision with root package name */
    private final Rect f944q;

    /* renamed from: r  reason: collision with root package name */
    private final Rect f945r;

    /* renamed from: s  reason: collision with root package name */
    private final Rect f946s;

    /* renamed from: t  reason: collision with root package name */
    private final Rect f947t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    private WindowInsetsCompat f948u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    private WindowInsetsCompat f949v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    private WindowInsetsCompat f950w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    private WindowInsetsCompat f951x;

    /* renamed from: y  reason: collision with root package name */
    private d f952y;

    /* renamed from: z  reason: collision with root package name */
    private OverScroller f953z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f938k = false;
        }

        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f938k = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f931d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f931d.animate().translationY((float) (-ActionBarOverlayLayout.this.f931d.getHeight())).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    public interface d {
        void a();

        void b(int i10);

        void c();

        void d(boolean z10);

        void e();

        void f();
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f929b = 0;
        this.f941n = new Rect();
        this.f942o = new Rect();
        this.f943p = new Rect();
        this.f944q = new Rect();
        this.f945r = new Rect();
        this.f946s = new Rect();
        this.f947t = new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.f9600c;
        this.f948u = windowInsetsCompat;
        this.f949v = windowInsetsCompat;
        this.f950w = windowInsetsCompat;
        this.f951x = windowInsetsCompat;
        this.B = new a();
        this.C = new b();
        this.D = new c();
        s(context);
        this.E = new n1(this);
    }

    private void A() {
        q();
        this.C.run();
    }

    private boolean B(float f10) {
        this.f953z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f953z.getFinalY() > this.f931d.getHeight();
    }

    private void b() {
        q();
        this.D.run();
    }

    private boolean m(@NonNull View view, @NonNull Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        int i10;
        int i11;
        int i12;
        int i13;
        e eVar = (e) view.getLayoutParams();
        if (!z10 || eVar.leftMargin == (i13 = rect.left)) {
            z14 = false;
        } else {
            eVar.leftMargin = i13;
            z14 = true;
        }
        if (z11 && eVar.topMargin != (i12 = rect.top)) {
            eVar.topMargin = i12;
            z14 = true;
        }
        if (z13 && eVar.rightMargin != (i11 = rect.right)) {
            eVar.rightMargin = i11;
            z14 = true;
        }
        if (!z12 || eVar.bottomMargin == (i10 = rect.bottom)) {
            return z14;
        }
        eVar.bottomMargin = i10;
        return true;
    }

    private b0 p(View view) {
        if (view instanceof b0) {
            return (b0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void s(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(H);
        boolean z10 = false;
        this.f928a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f933f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z10 = true;
        }
        this.f934g = z10;
        this.f953z = new OverScroller(context);
    }

    private void x() {
        q();
        postDelayed(this.D, 600);
    }

    private void y() {
        q();
        postDelayed(this.C, 600);
    }

    public boolean a() {
        z();
        return this.f932e.a();
    }

    public boolean c() {
        z();
        return this.f932e.c();
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public boolean d() {
        z();
        return this.f932e.d();
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f933f != null && !this.f934g) {
            int bottom = this.f931d.getVisibility() == 0 ? (int) (((float) this.f931d.getBottom()) + this.f931d.getTranslationY() + 0.5f) : 0;
            this.f933f.setBounds(0, bottom, getWidth(), this.f933f.getIntrinsicHeight() + bottom);
            this.f933f.draw(canvas);
        }
    }

    public boolean e() {
        z();
        return this.f932e.e();
    }

    public boolean f() {
        z();
        return this.f932e.f();
    }

    /* access modifiers changed from: protected */
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public boolean g() {
        z();
        return this.f932e.g();
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f931d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        return this.E.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f932e.getTitle();
    }

    public boolean h() {
        z();
        return this.f932e.h();
    }

    public void i(SparseArray<Parcelable> sparseArray) {
        z();
        this.f932e.F(sparseArray);
    }

    public void j(int i10) {
        z();
        if (i10 == 2) {
            this.f932e.w();
        } else if (i10 == 5) {
            this.f932e.P();
        } else if (i10 == 109) {
            setOverlayMode(true);
        }
    }

    public void k() {
        z();
        this.f932e.A();
    }

    public void l(SparseArray<Parcelable> sparseArray) {
        z();
        this.f932e.L(sparseArray);
    }

    /* access modifiers changed from: protected */
    /* renamed from: n */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    /* renamed from: o */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void o0(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        q0(view, i10, i11, i12, i13, i14);
    }

    @RequiresApi(21)
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        z();
        WindowInsetsCompat L = WindowInsetsCompat.L(windowInsets, this);
        boolean m10 = m(this.f931d, new Rect(L.p(), L.r(), L.q(), L.o()), true, true, false, true);
        ViewCompat.o(this, L, this.f941n);
        Rect rect = this.f941n;
        WindowInsetsCompat x10 = L.x(rect.left, rect.top, rect.right, rect.bottom);
        this.f948u = x10;
        boolean z10 = true;
        if (!this.f949v.equals(x10)) {
            this.f949v = this.f948u;
            m10 = true;
        }
        if (!this.f942o.equals(this.f941n)) {
            this.f942o.set(this.f941n);
        } else {
            z10 = m10;
        }
        if (z10) {
            requestLayout();
        }
        return L.a().c().b().J();
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s(getContext());
        ViewCompat.v1(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = eVar.leftMargin + paddingLeft;
                int i16 = eVar.topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        WindowInsetsCompat windowInsetsCompat;
        z();
        measureChildWithMargins(this.f931d, i10, 0, i11, 0);
        e eVar = (e) this.f931d.getLayoutParams();
        int max = Math.max(0, this.f931d.getMeasuredWidth() + eVar.leftMargin + eVar.rightMargin);
        int max2 = Math.max(0, this.f931d.getMeasuredHeight() + eVar.topMargin + eVar.bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f931d.getMeasuredState());
        boolean z10 = (ViewCompat.C0(this) & 256) != 0;
        if (z10) {
            i12 = this.f928a;
            if (this.f936i && this.f931d.getTabContainer() != null) {
                i12 += this.f928a;
            }
        } else {
            i12 = this.f931d.getVisibility() != 8 ? this.f931d.getMeasuredHeight() : 0;
        }
        this.f943p.set(this.f941n);
        WindowInsetsCompat windowInsetsCompat2 = this.f948u;
        this.f950w = windowInsetsCompat2;
        if (this.f935h || z10) {
            windowInsetsCompat = new WindowInsetsCompat.b(this.f950w).h(v1.d(windowInsetsCompat2.p(), this.f950w.r() + i12, this.f950w.q(), this.f950w.o() + 0)).a();
        } else {
            Rect rect = this.f943p;
            rect.top += i12;
            rect.bottom += 0;
            windowInsetsCompat = windowInsetsCompat2.x(0, i12, 0, 0);
        }
        this.f950w = windowInsetsCompat;
        m(this.f930c, this.f943p, true, true, true, true);
        if (!this.f951x.equals(this.f950w)) {
            WindowInsetsCompat windowInsetsCompat3 = this.f950w;
            this.f951x = windowInsetsCompat3;
            ViewCompat.p(this.f930c, windowInsetsCompat3);
        }
        measureChildWithMargins(this.f930c, i10, 0, i11, 0);
        e eVar2 = (e) this.f930c.getLayoutParams();
        int max3 = Math.max(max, this.f930c.getMeasuredWidth() + eVar2.leftMargin + eVar2.rightMargin);
        int max4 = Math.max(max2, this.f930c.getMeasuredHeight() + eVar2.topMargin + eVar2.bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f930c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, combineMeasuredStates2 << 16));
    }

    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f937j || !z10) {
            return false;
        }
        if (B(f11)) {
            b();
        } else {
            A();
        }
        this.f938k = true;
        return true;
    }

    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f939l + i11;
        this.f939l = i14;
        setActionBarHideOffset(i14);
    }

    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.E.b(view, view2, i10);
        this.f939l = getActionBarHideOffset();
        q();
        d dVar = this.f952y;
        if (dVar != null) {
            dVar.f();
        }
    }

    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f931d.getVisibility() != 0) {
            return false;
        }
        return this.f937j;
    }

    public void onStopNestedScroll(View view) {
        if (this.f937j && !this.f938k) {
            if (this.f939l <= this.f931d.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.f952y;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        z();
        int i11 = this.f940m ^ i10;
        this.f940m = i10;
        boolean z10 = false;
        boolean z11 = (i10 & 4) == 0;
        if ((i10 & 256) != 0) {
            z10 = true;
        }
        d dVar = this.f952y;
        if (dVar != null) {
            dVar.d(!z10);
            if (z11 || !z10) {
                this.f952y.a();
            } else {
                this.f952y.e();
            }
        }
        if ((i11 & 256) != 0 && this.f952y != null) {
            ViewCompat.v1(this);
        }
    }

    /* access modifiers changed from: protected */
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f929b = i10;
        d dVar = this.f952y;
        if (dVar != null) {
            dVar.b(i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void q() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public void q0(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    public void r(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    public boolean r0(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    public void setActionBarHideOffset(int i10) {
        q();
        this.f931d.setTranslationY((float) (-Math.max(0, Math.min(i10, this.f931d.getHeight()))));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f952y = dVar;
        if (getWindowToken() != null) {
            this.f952y.b(this.f929b);
            int i10 = this.f940m;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                ViewCompat.v1(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f936i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f937j) {
            this.f937j = z10;
            if (!z10) {
                q();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i10) {
        z();
        this.f932e.setIcon(i10);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f932e.setIcon(drawable);
    }

    public void setLogo(int i10) {
        z();
        this.f932e.setLogo(i10);
    }

    public void setMenu(Menu menu, m.a aVar) {
        z();
        this.f932e.setMenu(menu, aVar);
    }

    public void setMenuPrepared() {
        z();
        this.f932e.setMenuPrepared();
    }

    public void setOverlayMode(boolean z10) {
        this.f935h = z10;
        this.f934g = z10 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f932e.setWindowCallback(callback);
    }

    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f932e.setWindowTitle(charSequence);
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void t(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    public void u(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    public boolean v() {
        return this.f937j;
    }

    public boolean w() {
        return this.f935h;
    }

    /* access modifiers changed from: package-private */
    public void z() {
        if (this.f930c == null) {
            this.f930c = (ContentFrameLayout) findViewById(a.g.action_bar_activity_content);
            this.f931d = (ActionBarContainer) findViewById(a.g.action_bar_container);
            this.f932e = p(findViewById(a.g.action_bar));
        }
    }
}
