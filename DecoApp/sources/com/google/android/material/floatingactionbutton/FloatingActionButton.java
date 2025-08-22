package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.k;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.v1;
import androidx.core.widget.e0;
import com.google.android.material.animation.i;
import com.google.android.material.animation.l;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.d;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import com.google.android.material.stateful.ExtendableSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import v2.a;

public class FloatingActionButton extends VisibilityAwareImageButton implements v1, e0, a3.a, r, CoordinatorLayout.b {

    /* renamed from: r  reason: collision with root package name */
    private static final String f23834r = "FloatingActionButton";

    /* renamed from: s  reason: collision with root package name */
    private static final String f23835s = "expandableWidgetHelper";

    /* renamed from: t  reason: collision with root package name */
    private static final int f23836t = a.n.Widget_Design_FloatingActionButton;

    /* renamed from: u  reason: collision with root package name */
    public static final int f23837u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final int f23838v = 0;

    /* renamed from: w  reason: collision with root package name */
    public static final int f23839w = -1;

    /* renamed from: x  reason: collision with root package name */
    public static final int f23840x = 0;

    /* renamed from: y  reason: collision with root package name */
    private static final int f23841y = 470;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f23842b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private PorterDuff.Mode f23843c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private ColorStateList f23844d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private PorterDuff.Mode f23845e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private ColorStateList f23846f;

    /* renamed from: g  reason: collision with root package name */
    private int f23847g;

    /* renamed from: h  reason: collision with root package name */
    private int f23848h;

    /* renamed from: i  reason: collision with root package name */
    private int f23849i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f23850j;

    /* renamed from: k  reason: collision with root package name */
    private int f23851k;

    /* renamed from: l  reason: collision with root package name */
    boolean f23852l;

    /* renamed from: m  reason: collision with root package name */
    final Rect f23853m;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f23854n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private final k f23855o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    private final a3.c f23856p;

    /* renamed from: q  reason: collision with root package name */
    private d f23857q;

    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* renamed from: i  reason: collision with root package name */
        private static final boolean f23858i = true;

        /* renamed from: f  reason: collision with root package name */
        private Rect f23859f;

        /* renamed from: g  reason: collision with root package name */
        private b f23860g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f23861h;

        public BaseBehavior() {
            this.f23861h = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.FloatingActionButton_Behavior_Layout);
            this.f23861h = obtainStyledAttributes.getBoolean(a.o.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }

        private static boolean L(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.e) {
                return ((CoordinatorLayout.e) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private void M(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f23853m;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.e eVar = (CoordinatorLayout.e) floatingActionButton.getLayoutParams();
                int i10 = 0;
                int i11 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - eVar.rightMargin ? rect.right : floatingActionButton.getLeft() <= eVar.leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - eVar.bottomMargin) {
                    i10 = rect.bottom;
                } else if (floatingActionButton.getTop() <= eVar.topMargin) {
                    i10 = -rect.top;
                }
                if (i10 != 0) {
                    ViewCompat.f1(floatingActionButton, i10);
                }
                if (i11 != 0) {
                    ViewCompat.e1(floatingActionButton, i11);
                }
            }
        }

        private boolean R(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            return this.f23861h && ((CoordinatorLayout.e) floatingActionButton.getLayoutParams()).e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        private boolean S(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (!R(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f23859f == null) {
                this.f23859f = new Rect();
            }
            Rect rect = this.f23859f;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.p(this.f23860g, false);
                return true;
            }
            floatingActionButton.A(this.f23860g, false);
            return true;
        }

        private boolean T(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (!R(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((CoordinatorLayout.e) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.p(this.f23860g, false);
                return true;
            }
            floatingActionButton.A(this.f23860g, false);
            return true;
        }

        /* renamed from: J */
        public boolean e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            Rect rect2 = floatingActionButton.f23853m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public boolean K() {
            return this.f23861h;
        }

        /* renamed from: N */
        public boolean l(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                S(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!L(view)) {
                return false;
            } else {
                T(view, floatingActionButton);
                return false;
            }
        }

        /* renamed from: O */
        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i10) {
            List<View> q10 = coordinatorLayout.q(floatingActionButton);
            int size = q10.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = q10.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (L(view) && T(view, floatingActionButton)) {
                        break;
                    }
                } else if (S(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.K(floatingActionButton, i10);
            M(coordinatorLayout, floatingActionButton);
            return true;
        }

        public void P(boolean z10) {
            this.f23861h = z10;
        }

        @VisibleForTesting
        public void Q(b bVar) {
            this.f23860g = bVar;
        }

        public void k(@NonNull CoordinatorLayout.e eVar) {
            if (eVar.f8056h == 0) {
                eVar.f8056h = 80;
            }
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public /* bridge */ /* synthetic */ boolean J(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            return super.e(coordinatorLayout, floatingActionButton, rect);
        }

        public /* bridge */ /* synthetic */ boolean K() {
            return super.K();
        }

        public /* bridge */ /* synthetic */ boolean N(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            return super.l(coordinatorLayout, floatingActionButton, view);
        }

        public /* bridge */ /* synthetic */ boolean O(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i10) {
            return super.p(coordinatorLayout, floatingActionButton, i10);
        }

        public /* bridge */ /* synthetic */ void P(boolean z10) {
            super.P(z10);
        }

        @VisibleForTesting
        public /* bridge */ /* synthetic */ void Q(b bVar) {
            super.Q(bVar);
        }

        public /* bridge */ /* synthetic */ void k(@NonNull CoordinatorLayout.e eVar) {
            super.k(eVar);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Size {
    }

    class a implements d.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f23862a;

        a(b bVar) {
            this.f23862a = bVar;
        }

        public void a() {
            this.f23862a.b(FloatingActionButton.this);
        }

        public void b() {
            this.f23862a.a(FloatingActionButton.this);
        }
    }

    public static abstract class b {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b(FloatingActionButton floatingActionButton) {
        }
    }

    private class c implements com.google.android.material.shadow.b {
        c() {
        }

        public void a(int i10, int i11, int i12, int i13) {
            FloatingActionButton.this.f23853m.set(i10, i11, i12, i13);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i10 + floatingActionButton.f23850j, i11 + FloatingActionButton.this.f23850j, i12 + FloatingActionButton.this.f23850j, i13 + FloatingActionButton.this.f23850j);
        }

        public void b(@Nullable Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        public boolean c() {
            return FloatingActionButton.this.f23852l;
        }

        public float d() {
            return ((float) FloatingActionButton.this.getSizeDimension()) / 2.0f;
        }
    }

    class d<T extends FloatingActionButton> implements d.j {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final l<T> f23865a;

        d(@NonNull l<T> lVar) {
            this.f23865a = lVar;
        }

        public void a() {
            this.f23865a.b(FloatingActionButton.this);
        }

        public void b() {
            this.f23865a.a(FloatingActionButton.this);
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof d) && ((d) obj).f23865a.equals(this.f23865a);
        }

        public int hashCode() {
            return this.f23865a.hashCode();
        }
    }

    public FloatingActionButton(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.floatingActionButtonStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FloatingActionButton(@androidx.annotation.NonNull android.content.Context r11, @androidx.annotation.Nullable android.util.AttributeSet r12, int r13) {
        /*
            r10 = this;
            int r6 = f23836t
            android.content.Context r11 = d3.a.c(r11, r12, r13, r6)
            r10.<init>(r11, r12, r13)
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>()
            r10.f23853m = r11
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>()
            r10.f23854n = r11
            android.content.Context r11 = r10.getContext()
            int[] r2 = v2.a.o.FloatingActionButton
            r7 = 0
            int[] r5 = new int[r7]
            r0 = r11
            r1 = r12
            r3 = r13
            r4 = r6
            android.content.res.TypedArray r0 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r1 = v2.a.o.FloatingActionButton_backgroundTint
            android.content.res.ColorStateList r1 = com.google.android.material.resources.c.a(r11, r0, r1)
            r10.f23842b = r1
            int r1 = v2.a.o.FloatingActionButton_backgroundTintMode
            r2 = -1
            int r1 = r0.getInt(r1, r2)
            r3 = 0
            android.graphics.PorterDuff$Mode r1 = com.google.android.material.internal.j0.r(r1, r3)
            r10.f23843c = r1
            int r1 = v2.a.o.FloatingActionButton_rippleColor
            android.content.res.ColorStateList r1 = com.google.android.material.resources.c.a(r11, r0, r1)
            r10.f23846f = r1
            int r1 = v2.a.o.FloatingActionButton_fabSize
            int r1 = r0.getInt(r1, r2)
            r10.f23848h = r1
            int r1 = v2.a.o.FloatingActionButton_fabCustomSize
            int r1 = r0.getDimensionPixelSize(r1, r7)
            r10.f23849i = r1
            int r1 = v2.a.o.FloatingActionButton_borderWidth
            int r1 = r0.getDimensionPixelSize(r1, r7)
            r10.f23847g = r1
            int r1 = v2.a.o.FloatingActionButton_elevation
            r2 = 0
            float r1 = r0.getDimension(r1, r2)
            int r3 = v2.a.o.FloatingActionButton_hoveredFocusedTranslationZ
            float r3 = r0.getDimension(r3, r2)
            int r4 = v2.a.o.FloatingActionButton_pressedTranslationZ
            float r2 = r0.getDimension(r4, r2)
            int r4 = v2.a.o.FloatingActionButton_useCompatPadding
            boolean r4 = r0.getBoolean(r4, r7)
            r10.f23852l = r4
            android.content.res.Resources r4 = r10.getResources()
            int r5 = v2.a.f.mtrl_fab_min_touch_target
            int r4 = r4.getDimensionPixelSize(r5)
            int r5 = v2.a.o.FloatingActionButton_maxImageSize
            int r5 = r0.getDimensionPixelSize(r5, r7)
            r10.setMaxImageSize(r5)
            int r5 = v2.a.o.FloatingActionButton_showMotionSpec
            com.google.android.material.animation.i r5 = com.google.android.material.animation.i.c(r11, r0, r5)
            int r8 = v2.a.o.FloatingActionButton_hideMotionSpec
            com.google.android.material.animation.i r8 = com.google.android.material.animation.i.c(r11, r0, r8)
            com.google.android.material.shape.d r9 = com.google.android.material.shape.n.f24734m
            com.google.android.material.shape.n$b r11 = com.google.android.material.shape.n.g(r11, r12, r13, r6, r9)
            com.google.android.material.shape.n r11 = r11.m()
            int r6 = v2.a.o.FloatingActionButton_ensureMinTouchTargetSize
            boolean r6 = r0.getBoolean(r6, r7)
            int r7 = v2.a.o.FloatingActionButton_android_enabled
            r9 = 1
            boolean r7 = r0.getBoolean(r7, r9)
            r10.setEnabled(r7)
            r0.recycle()
            androidx.appcompat.widget.k r0 = new androidx.appcompat.widget.k
            r0.<init>(r10)
            r10.f23855o = r0
            r0.g(r12, r13)
            a3.c r12 = new a3.c
            r12.<init>(r10)
            r10.f23856p = r12
            com.google.android.material.floatingactionbutton.d r12 = r10.getImpl()
            r12.a0(r11)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            android.content.res.ColorStateList r12 = r10.f23842b
            android.graphics.PorterDuff$Mode r13 = r10.f23843c
            android.content.res.ColorStateList r0 = r10.f23846f
            int r7 = r10.f23847g
            r11.x(r12, r13, r0, r7)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            r11.W(r4)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            r11.Q(r1)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            r11.T(r3)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            r11.X(r2)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            r11.b0(r5)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            r11.S(r8)
            com.google.android.material.floatingactionbutton.d r11 = r10.getImpl()
            r11.R(r6)
            android.widget.ImageView$ScaleType r11 = android.widget.ImageView.ScaleType.MATRIX
            r10.setScaleType(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Nullable
    private d.k B(@Nullable b bVar) {
        if (bVar == null) {
            return null;
        }
        return new a(bVar);
    }

    private d getImpl() {
        if (this.f23857q == null) {
            this.f23857q = j();
        }
        return this.f23857q;
    }

    @NonNull
    private d j() {
        return new e(this, new c());
    }

    private int m(int i10) {
        int i11 = this.f23849i;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 == -1) {
            return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < f23841y ? m(1) : m(0);
        }
        return resources.getDimensionPixelSize(i10 != 1 ? a.f.design_fab_size_normal : a.f.design_fab_size_mini);
    }

    private void s(@NonNull Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f23853m;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    private void t() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f23844d;
            if (colorStateList == null) {
                androidx.core.graphics.drawable.d.c(drawable);
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f23845e;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(g.e(colorForState, mode));
        }
    }

    /* access modifiers changed from: package-private */
    public void A(@Nullable b bVar, boolean z10) {
        getImpl().f0(B(bVar), z10);
    }

    public boolean a(boolean z10) {
        return this.f23856p.f(z10);
    }

    public boolean b() {
        return this.f23856p.c();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().E(getDrawableState());
    }

    public void f(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().e(animatorListener);
    }

    public void g(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().f(animatorListener);
    }

    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.f23842b;
    }

    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f23843c;
    }

    @NonNull
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().n();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().q();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().t();
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().m();
    }

    @Px
    public int getCustomSize() {
        return this.f23849i;
    }

    public int getExpandedComponentIdHint() {
        return this.f23856p.b();
    }

    @Nullable
    public i getHideMotionSpec() {
        return getImpl().p();
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f23846f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f23846f;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return (n) androidx.core.util.r.l(getImpl().u());
    }

    @Nullable
    public i getShowMotionSpec() {
        return getImpl().v();
    }

    public int getSize() {
        return this.f23848h;
    }

    /* access modifiers changed from: package-private */
    public int getSizeDimension() {
        return m(this.f23848h);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.f23844d;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f23845e;
    }

    public boolean getUseCompatPadding() {
        return this.f23852l;
    }

    public void h(@NonNull l<? extends FloatingActionButton> lVar) {
        getImpl().g(new d(lVar));
    }

    public void i() {
        setCustomSize(0);
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().A();
    }

    @Deprecated
    public boolean k(@NonNull Rect rect) {
        if (!ViewCompat.U0(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        s(rect);
        return true;
    }

    public void l(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        s(rect);
    }

    public void n() {
        o((b) null);
    }

    public void o(@Nullable b bVar) {
        p(bVar, true);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().B();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().D();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f23850j = (sizeDimension - this.f23851k) / 2;
        getImpl().i0();
        int min = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f23853m;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.b());
        this.f23856p.d((Bundle) androidx.core.util.r.l(extendableSavedState.f25040c.get(f23835s)));
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(onSaveInstanceState);
        extendableSavedState.f25040c.put(f23835s, this.f23856p.e());
        return extendableSavedState;
    }

    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !k(this.f23854n) || this.f23854n.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void p(@Nullable b bVar, boolean z10) {
        getImpl().w(B(bVar), z10);
    }

    public boolean q() {
        return getImpl().y();
    }

    public boolean r() {
        return getImpl().z();
    }

    public void setBackgroundColor(int i10) {
        Log.i(f23834r, "Setting a custom background is not supported.");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        Log.i(f23834r, "Setting a custom background is not supported.");
    }

    public void setBackgroundResource(int i10) {
        Log.i(f23834r, "Setting a custom background is not supported.");
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.f23842b != colorStateList) {
            this.f23842b = colorStateList;
            getImpl().O(colorStateList);
        }
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f23843c != mode) {
            this.f23843c = mode;
            getImpl().P(mode);
        }
    }

    public void setCompatElevation(float f10) {
        getImpl().Q(f10);
    }

    public void setCompatElevationResource(@DimenRes int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        getImpl().T(f10);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        getImpl().X(f10);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(@Px int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        } else if (i10 != this.f23849i) {
            this.f23849i = i10;
            requestLayout();
        }
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        getImpl().j0(f10);
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().o()) {
            getImpl().R(z10);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(@IdRes int i10) {
        this.f23856p.g(i10);
    }

    public void setHideMotionSpec(@Nullable i iVar) {
        getImpl().S(iVar);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i10) {
        setHideMotionSpec(i.d(getContext(), i10));
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().h0();
            if (this.f23844d != null) {
                t();
            }
        }
    }

    public void setImageResource(@DrawableRes int i10) {
        this.f23855o.i(i10);
        t();
    }

    public void setMaxImageSize(int i10) {
        this.f23851k = i10;
        getImpl().V(i10);
    }

    public void setRippleColor(@ColorInt int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f23846f != colorStateList) {
            this.f23846f = colorStateList;
            getImpl().Y(this.f23846f);
        }
    }

    public void setScaleX(float f10) {
        super.setScaleX(f10);
        getImpl().I();
    }

    public void setScaleY(float f10) {
        super.setScaleY(f10);
        getImpl().I();
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setShadowPaddingEnabled(boolean z10) {
        getImpl().Z(z10);
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        getImpl().a0(nVar);
    }

    public void setShowMotionSpec(@Nullable i iVar) {
        getImpl().b0(iVar);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i10) {
        setShowMotionSpec(i.d(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f23849i = 0;
        if (i10 != this.f23848h) {
            this.f23848h = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.f23844d != colorStateList) {
            this.f23844d = colorStateList;
            t();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f23845e != mode) {
            this.f23845e = mode;
            t();
        }
    }

    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().J();
    }

    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().J();
    }

    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().J();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f23852l != z10) {
            this.f23852l = z10;
            getImpl().C();
        }
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public void u(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().K(animatorListener);
    }

    public void v(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().L(animatorListener);
    }

    public void w(@NonNull l<? extends FloatingActionButton> lVar) {
        getImpl().M(new d(lVar));
    }

    public boolean x() {
        return getImpl().o();
    }

    public void y() {
        z((b) null);
    }

    public void z(@Nullable b bVar) {
        A(bVar, true);
    }
}
