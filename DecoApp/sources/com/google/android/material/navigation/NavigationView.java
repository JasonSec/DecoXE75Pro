package com.google.android.material.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.h;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.e1;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d0;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.k0;
import com.google.android.material.internal.r;
import com.google.android.material.internal.s;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.j;
import com.google.android.material.shape.n;
import com.google.android.material.shape.o;
import d.a;
import v2.a;

public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: u  reason: collision with root package name */
    private static final int[] f24283u = {16842912};

    /* renamed from: v  reason: collision with root package name */
    private static final int[] f24284v = {-16842910};

    /* renamed from: w  reason: collision with root package name */
    private static final int f24285w = a.n.Widget_Design_NavigationView;

    /* renamed from: x  reason: collision with root package name */
    private static final int f24286x = 1;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final r f24287h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final s f24288i;

    /* renamed from: j  reason: collision with root package name */
    c f24289j;

    /* renamed from: k  reason: collision with root package name */
    private final int f24290k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final int[] f24291l;

    /* renamed from: m  reason: collision with root package name */
    private MenuInflater f24292m;

    /* renamed from: n  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f24293n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f24294o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f24295p;

    /* renamed from: q  reason: collision with root package name */
    private int f24296q;
    @Px

    /* renamed from: r  reason: collision with root package name */
    private int f24297r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private Path f24298s;

    /* renamed from: t  reason: collision with root package name */
    private final RectF f24299t;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public Bundle f24300c;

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

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f24300c = parcel.readBundle(classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f24300c);
        }
    }

    class a implements f.a {
        a() {
        }

        public boolean a(f fVar, MenuItem menuItem) {
            c cVar = NavigationView.this.f24289j;
            return cVar != null && cVar.a(menuItem);
        }

        public void b(f fVar) {
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f24291l);
            boolean z10 = true;
            boolean z11 = NavigationView.this.f24291l[1] == 0;
            NavigationView.this.f24288i.F(z11);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z11 && navigationView2.m());
            NavigationView.this.setDrawLeftInsetForeground(NavigationView.this.f24291l[0] == 0 || NavigationView.this.f24291l[0] + NavigationView.this.getWidth() == 0);
            Activity a10 = com.google.android.material.internal.c.a(NavigationView.this.getContext());
            if (a10 != null) {
                Rect b10 = k0.b(a10);
                boolean z12 = b10.height() - NavigationView.this.getHeight() == NavigationView.this.f24291l[1];
                boolean z13 = Color.alpha(a10.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = NavigationView.this;
                navigationView3.setDrawBottomInsetForeground(z12 && z13 && navigationView3.l());
                if (!(b10.width() == NavigationView.this.f24291l[0] || b10.width() - NavigationView.this.getWidth() == NavigationView.this.f24291l[0])) {
                    z10 = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z10);
            }
        }
    }

    public interface c {
        boolean a(@NonNull MenuItem menuItem);
    }

    public NavigationView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.navigationViewStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public NavigationView(@androidx.annotation.NonNull android.content.Context r17, @androidx.annotation.Nullable android.util.AttributeSet r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r7 = r18
            r8 = r19
            int r9 = f24285w
            r1 = r17
            android.content.Context r1 = d3.a.c(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            com.google.android.material.internal.s r10 = new com.google.android.material.internal.s
            r10.<init>()
            r0.f24288i = r10
            r1 = 2
            int[] r1 = new int[r1]
            r0.f24291l = r1
            r11 = 1
            r0.f24294o = r11
            r0.f24295p = r11
            r12 = 0
            r0.f24296q = r12
            r0.f24297r = r12
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f24299t = r1
            android.content.Context r13 = r16.getContext()
            com.google.android.material.internal.r r14 = new com.google.android.material.internal.r
            r14.<init>(r13)
            r0.f24287h = r14
            int[] r3 = v2.a.o.NavigationView
            int[] r6 = new int[r12]
            r1 = r13
            r2 = r18
            r4 = r19
            r5 = r9
            androidx.appcompat.widget.e1 r1 = com.google.android.material.internal.b0.l(r1, r2, r3, r4, r5, r6)
            int r2 = v2.a.o.NavigationView_android_background
            boolean r3 = r1.C(r2)
            if (r3 == 0) goto L_0x0056
            android.graphics.drawable.Drawable r2 = r1.h(r2)
            androidx.core.view.ViewCompat.I1(r0, r2)
        L_0x0056:
            int r2 = v2.a.o.NavigationView_drawerLayoutCornerSize
            int r2 = r1.g(r2, r12)
            r0.f24297r = r2
            int r2 = v2.a.o.NavigationView_android_layout_gravity
            int r2 = r1.o(r2, r12)
            r0.f24296q = r2
            android.graphics.drawable.Drawable r2 = r16.getBackground()
            if (r2 == 0) goto L_0x0074
            android.graphics.drawable.Drawable r2 = r16.getBackground()
            boolean r2 = r2 instanceof android.graphics.drawable.ColorDrawable
            if (r2 == 0) goto L_0x009c
        L_0x0074:
            com.google.android.material.shape.n$b r2 = com.google.android.material.shape.n.e(r13, r7, r8, r9)
            com.google.android.material.shape.n r2 = r2.m()
            android.graphics.drawable.Drawable r3 = r16.getBackground()
            com.google.android.material.shape.MaterialShapeDrawable r4 = new com.google.android.material.shape.MaterialShapeDrawable
            r4.<init>((com.google.android.material.shape.n) r2)
            boolean r2 = r3 instanceof android.graphics.drawable.ColorDrawable
            if (r2 == 0) goto L_0x0096
            android.graphics.drawable.ColorDrawable r3 = (android.graphics.drawable.ColorDrawable) r3
            int r2 = r3.getColor()
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r4.o0(r2)
        L_0x0096:
            r4.Z(r13)
            androidx.core.view.ViewCompat.I1(r0, r4)
        L_0x009c:
            int r2 = v2.a.o.NavigationView_elevation
            boolean r3 = r1.C(r2)
            if (r3 == 0) goto L_0x00ac
            int r2 = r1.g(r2, r12)
            float r2 = (float) r2
            r0.setElevation(r2)
        L_0x00ac:
            int r2 = v2.a.o.NavigationView_android_fitsSystemWindows
            boolean r2 = r1.a(r2, r12)
            r0.setFitsSystemWindows(r2)
            int r2 = v2.a.o.NavigationView_android_maxWidth
            int r2 = r1.g(r2, r12)
            r0.f24290k = r2
            int r2 = v2.a.o.NavigationView_subheaderColor
            boolean r3 = r1.C(r2)
            r4 = 0
            if (r3 == 0) goto L_0x00cb
            android.content.res.ColorStateList r2 = r1.d(r2)
            goto L_0x00cc
        L_0x00cb:
            r2 = r4
        L_0x00cc:
            int r3 = v2.a.o.NavigationView_subheaderTextAppearance
            boolean r5 = r1.C(r3)
            if (r5 == 0) goto L_0x00d9
            int r3 = r1.u(r3, r12)
            goto L_0x00da
        L_0x00d9:
            r3 = r12
        L_0x00da:
            r5 = 16842808(0x1010038, float:2.3693715E-38)
            if (r3 != 0) goto L_0x00e5
            if (r2 != 0) goto L_0x00e5
            android.content.res.ColorStateList r2 = r0.e(r5)
        L_0x00e5:
            int r6 = v2.a.o.NavigationView_itemIconTint
            boolean r7 = r1.C(r6)
            if (r7 == 0) goto L_0x00f2
            android.content.res.ColorStateList r5 = r1.d(r6)
            goto L_0x00f6
        L_0x00f2:
            android.content.res.ColorStateList r5 = r0.e(r5)
        L_0x00f6:
            int r6 = v2.a.o.NavigationView_itemTextAppearance
            boolean r7 = r1.C(r6)
            if (r7 == 0) goto L_0x0103
            int r6 = r1.u(r6, r12)
            goto L_0x0104
        L_0x0103:
            r6 = r12
        L_0x0104:
            int r7 = v2.a.o.NavigationView_itemIconSize
            boolean r8 = r1.C(r7)
            if (r8 == 0) goto L_0x0113
            int r7 = r1.g(r7, r12)
            r0.setItemIconSize(r7)
        L_0x0113:
            int r7 = v2.a.o.NavigationView_itemTextColor
            boolean r8 = r1.C(r7)
            if (r8 == 0) goto L_0x0120
            android.content.res.ColorStateList r7 = r1.d(r7)
            goto L_0x0121
        L_0x0120:
            r7 = r4
        L_0x0121:
            if (r6 != 0) goto L_0x012c
            if (r7 != 0) goto L_0x012c
            r7 = 16842806(0x1010036, float:2.369371E-38)
            android.content.res.ColorStateList r7 = r0.e(r7)
        L_0x012c:
            int r8 = v2.a.o.NavigationView_itemBackground
            android.graphics.drawable.Drawable r8 = r1.h(r8)
            if (r8 != 0) goto L_0x0156
            boolean r9 = r0.i(r1)
            if (r9 == 0) goto L_0x0156
            android.graphics.drawable.Drawable r8 = r0.f(r1)
            int r9 = v2.a.o.NavigationView_itemRippleColor
            android.content.res.ColorStateList r9 = com.google.android.material.resources.c.b(r13, r1, r9)
            if (r9 == 0) goto L_0x0156
            android.graphics.drawable.Drawable r15 = r0.g(r1, r4)
            android.graphics.drawable.RippleDrawable r11 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r9 = com.google.android.material.ripple.b.e(r9)
            r11.<init>(r9, r4, r15)
            r10.L(r11)
        L_0x0156:
            int r4 = v2.a.o.NavigationView_itemHorizontalPadding
            boolean r9 = r1.C(r4)
            if (r9 == 0) goto L_0x0165
            int r4 = r1.g(r4, r12)
            r0.setItemHorizontalPadding(r4)
        L_0x0165:
            int r4 = v2.a.o.NavigationView_itemVerticalPadding
            boolean r9 = r1.C(r4)
            if (r9 == 0) goto L_0x0174
            int r4 = r1.g(r4, r12)
            r0.setItemVerticalPadding(r4)
        L_0x0174:
            int r4 = v2.a.o.NavigationView_dividerInsetStart
            int r4 = r1.g(r4, r12)
            r0.setDividerInsetStart(r4)
            int r4 = v2.a.o.NavigationView_dividerInsetEnd
            int r4 = r1.g(r4, r12)
            r0.setDividerInsetEnd(r4)
            int r4 = v2.a.o.NavigationView_subheaderInsetStart
            int r4 = r1.g(r4, r12)
            r0.setSubheaderInsetStart(r4)
            int r4 = v2.a.o.NavigationView_subheaderInsetEnd
            int r4 = r1.g(r4, r12)
            r0.setSubheaderInsetEnd(r4)
            int r4 = v2.a.o.NavigationView_topInsetScrimEnabled
            boolean r9 = r0.f24294o
            boolean r4 = r1.a(r4, r9)
            r0.setTopInsetScrimEnabled(r4)
            int r4 = v2.a.o.NavigationView_bottomInsetScrimEnabled
            boolean r9 = r0.f24295p
            boolean r4 = r1.a(r4, r9)
            r0.setBottomInsetScrimEnabled(r4)
            int r4 = v2.a.o.NavigationView_itemIconPadding
            int r4 = r1.g(r4, r12)
            int r9 = v2.a.o.NavigationView_itemMaxLines
            r11 = 1
            int r9 = r1.o(r9, r11)
            r0.setItemMaxLines(r9)
            com.google.android.material.navigation.NavigationView$a r9 = new com.google.android.material.navigation.NavigationView$a
            r9.<init>()
            r14.X(r9)
            r10.J(r11)
            r10.l(r13, r14)
            if (r3 == 0) goto L_0x01d1
            r10.Y(r3)
        L_0x01d1:
            r10.V(r2)
            r10.P(r5)
            int r2 = r16.getOverScrollMode()
            r10.U(r2)
            if (r6 == 0) goto L_0x01e3
            r10.R(r6)
        L_0x01e3:
            r10.S(r7)
            r10.K(r8)
            r10.N(r4)
            r14.b(r10)
            androidx.appcompat.view.menu.n r2 = r10.g(r0)
            android.view.View r2 = (android.view.View) r2
            r0.addView(r2)
            int r2 = v2.a.o.NavigationView_menu
            boolean r3 = r1.C(r2)
            if (r3 == 0) goto L_0x0207
            int r2 = r1.u(r2, r12)
            r0.k(r2)
        L_0x0207:
            int r2 = v2.a.o.NavigationView_headerLayout
            boolean r3 = r1.C(r2)
            if (r3 == 0) goto L_0x0216
            int r2 = r1.u(r2, r12)
            r0.j(r2)
        L_0x0216:
            r1.I()
            r16.p()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Nullable
    private ColorStateList e(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList a10 = e.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(a.b.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = a10.getDefaultColor();
        int[] iArr = f24284v;
        return new ColorStateList(new int[][]{iArr, f24283u, FrameLayout.EMPTY_STATE_SET}, new int[]{a10.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    @NonNull
    private Drawable f(@NonNull e1 e1Var) {
        return g(e1Var, com.google.android.material.resources.c.b(getContext(), e1Var, a.o.NavigationView_itemShapeFillColor));
    }

    @NonNull
    private Drawable g(@NonNull e1 e1Var, @Nullable ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(n.b(getContext(), e1Var.u(a.o.NavigationView_itemShapeAppearance, 0), e1Var.u(a.o.NavigationView_itemShapeAppearanceOverlay, 0)).m());
        materialShapeDrawable.o0(colorStateList);
        return new InsetDrawable(materialShapeDrawable, e1Var.g(a.o.NavigationView_itemShapeInsetStart, 0), e1Var.g(a.o.NavigationView_itemShapeInsetTop, 0), e1Var.g(a.o.NavigationView_itemShapeInsetEnd, 0), e1Var.g(a.o.NavigationView_itemShapeInsetBottom, 0));
    }

    private MenuInflater getMenuInflater() {
        if (this.f24292m == null) {
            this.f24292m = new h(getContext());
        }
        return this.f24292m;
    }

    private boolean i(@NonNull e1 e1Var) {
        return e1Var.C(a.o.NavigationView_itemShapeAppearance) || e1Var.C(a.o.NavigationView_itemShapeAppearanceOverlay);
    }

    private void n(@Px int i10, @Px int i11) {
        if (!(getParent() instanceof DrawerLayout) || this.f24297r <= 0 || !(getBackground() instanceof MaterialShapeDrawable)) {
            this.f24298s = null;
            this.f24299t.setEmpty();
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = (MaterialShapeDrawable) getBackground();
        n.b v10 = materialShapeDrawable.getShapeAppearanceModel().v();
        if (d0.d(this.f24296q, ViewCompat.Z(this)) == 3) {
            v10.P((float) this.f24297r);
            v10.C((float) this.f24297r);
        } else {
            v10.K((float) this.f24297r);
            v10.x((float) this.f24297r);
        }
        materialShapeDrawable.setShapeAppearanceModel(v10.m());
        if (this.f24298s == null) {
            this.f24298s = new Path();
        }
        this.f24298s.reset();
        this.f24299t.set(0.0f, 0.0f, (float) i10, (float) i11);
        o.k().d(materialShapeDrawable.getShapeAppearanceModel(), materialShapeDrawable.z(), this.f24299t, this.f24298s);
        invalidate();
    }

    private void p() {
        this.f24293n = new b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f24293n);
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(@NonNull WindowInsetsCompat windowInsetsCompat) {
        this.f24288i.n(windowInsetsCompat);
    }

    public void d(@NonNull View view) {
        this.f24288i.m(view);
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(@NonNull Canvas canvas) {
        if (this.f24298s == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f24298s);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f24288i.o();
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f24288i.p();
    }

    @Px
    public int getDividerInsetStart() {
        return this.f24288i.q();
    }

    public int getHeaderCount() {
        return this.f24288i.r();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f24288i.t();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f24288i.u();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f24288i.v();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f24288i.y();
    }

    public int getItemMaxLines() {
        return this.f24288i.w();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f24288i.x();
    }

    @Px
    public int getItemVerticalPadding() {
        return this.f24288i.z();
    }

    @NonNull
    public Menu getMenu() {
        return this.f24287h;
    }

    @Px
    public int getSubheaderInsetEnd() {
        return this.f24288i.A();
    }

    @Px
    public int getSubheaderInsetStart() {
        return this.f24288i.B();
    }

    public View h(int i10) {
        return this.f24288i.s(i10);
    }

    public View j(@LayoutRes int i10) {
        return this.f24288i.C(i10);
    }

    public void k(int i10) {
        this.f24288i.Z(true);
        getMenuInflater().inflate(i10, this.f24287h);
        this.f24288i.Z(false);
        this.f24288i.i(false);
    }

    public boolean l() {
        return this.f24295p;
    }

    public boolean m() {
        return this.f24294o;
    }

    public void o(@NonNull View view) {
        this.f24288i.E(view);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f24293n);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i12 = this.f24290k;
            }
            super.onMeasure(i10, i11);
        }
        i12 = Math.min(View.MeasureSpec.getSize(i10), this.f24290k);
        i10 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        super.onMeasure(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        this.f24287h.U(savedState.f24300c);
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f24300c = bundle;
        this.f24287h.W(bundle);
        return savedState;
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        n(i10, i11);
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.f24295p = z10;
    }

    public void setCheckedItem(@IdRes int i10) {
        MenuItem findItem = this.f24287h.findItem(i10);
        if (findItem != null) {
            this.f24288i.G((i) findItem);
        }
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.f24287h.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f24288i.G((i) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    public void setDividerInsetEnd(@Px int i10) {
        this.f24288i.H(i10);
    }

    public void setDividerInsetStart(@Px int i10) {
        this.f24288i.I(i10);
    }

    public void setElevation(float f10) {
        super.setElevation(f10);
        j.d(this, f10);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f24288i.K(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i10) {
        setItemBackground(ContextCompat.getDrawable(getContext(), i10));
    }

    public void setItemHorizontalPadding(@Dimension int i10) {
        this.f24288i.M(i10);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i10) {
        this.f24288i.M(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconPadding(@Dimension int i10) {
        this.f24288i.N(i10);
    }

    public void setItemIconPaddingResource(int i10) {
        this.f24288i.N(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconSize(@Dimension int i10) {
        this.f24288i.O(i10);
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f24288i.P(colorStateList);
    }

    public void setItemMaxLines(int i10) {
        this.f24288i.Q(i10);
    }

    public void setItemTextAppearance(@StyleRes int i10) {
        this.f24288i.R(i10);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f24288i.S(colorStateList);
    }

    public void setItemVerticalPadding(@Px int i10) {
        this.f24288i.T(i10);
    }

    public void setItemVerticalPaddingResource(@DimenRes int i10) {
        this.f24288i.T(getResources().getDimensionPixelSize(i10));
    }

    public void setNavigationItemSelectedListener(@Nullable c cVar) {
        this.f24289j = cVar;
    }

    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        s sVar = this.f24288i;
        if (sVar != null) {
            sVar.U(i10);
        }
    }

    public void setSubheaderInsetEnd(@Px int i10) {
        this.f24288i.W(i10);
    }

    public void setSubheaderInsetStart(@Px int i10) {
        this.f24288i.X(i10);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.f24294o = z10;
    }
}
