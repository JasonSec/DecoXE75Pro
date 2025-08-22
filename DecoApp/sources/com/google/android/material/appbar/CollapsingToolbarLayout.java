package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.util.m;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.o1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.x;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

public class CollapsingToolbarLayout extends FrameLayout {
    private static final int F = a.n.Widget_Design_CollapsingToolbar;
    private static final int G = 600;
    public static final int H = 0;
    public static final int I = 1;
    @Nullable
    WindowInsetsCompat A;
    private int B;
    private boolean C;
    private int D;
    private boolean E;

    /* renamed from: a  reason: collision with root package name */
    private boolean f22606a;

    /* renamed from: b  reason: collision with root package name */
    private int f22607b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private ViewGroup f22608c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View f22609d;

    /* renamed from: e  reason: collision with root package name */
    private View f22610e;

    /* renamed from: f  reason: collision with root package name */
    private int f22611f;

    /* renamed from: g  reason: collision with root package name */
    private int f22612g;

    /* renamed from: h  reason: collision with root package name */
    private int f22613h;

    /* renamed from: i  reason: collision with root package name */
    private int f22614i;

    /* renamed from: j  reason: collision with root package name */
    private final Rect f22615j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    final com.google.android.material.internal.b f22616k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    final z2.a f22617l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f22618m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f22619n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Drawable f22620o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    Drawable f22621p;

    /* renamed from: q  reason: collision with root package name */
    private int f22622q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f22623r;

    /* renamed from: s  reason: collision with root package name */
    private ValueAnimator f22624s;

    /* renamed from: t  reason: collision with root package name */
    private long f22625t;

    /* renamed from: u  reason: collision with root package name */
    private final TimeInterpolator f22626u;

    /* renamed from: v  reason: collision with root package name */
    private final TimeInterpolator f22627v;

    /* renamed from: w  reason: collision with root package name */
    private int f22628w;

    /* renamed from: x  reason: collision with root package name */
    private AppBarLayout.OnOffsetChangedListener f22629x;

    /* renamed from: y  reason: collision with root package name */
    int f22630y;

    /* renamed from: z  reason: collision with root package name */
    private int f22631z;

    private class OffsetUpdateListener implements AppBarLayout.OnOffsetChangedListener {
        OffsetUpdateListener() {
        }

        public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
            int i11;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f22630y = i10;
            WindowInsetsCompat windowInsetsCompat = collapsingToolbarLayout.A;
            int r10 = windowInsetsCompat != null ? windowInsetsCompat.r() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i12);
                c cVar = (c) childAt.getLayoutParams();
                h k10 = CollapsingToolbarLayout.k(childAt);
                int i13 = cVar.f22639a;
                if (i13 == 1) {
                    i11 = x.a.e(-i10, 0, CollapsingToolbarLayout.this.i(childAt));
                } else if (i13 != 2) {
                } else {
                    i11 = Math.round(((float) (-i10)) * cVar.f22640b);
                }
                k10.k(i11);
            }
            CollapsingToolbarLayout.this.y();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f22621p != null && r10 > 0) {
                ViewCompat.n1(collapsingToolbarLayout2);
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            int e02 = (height - ViewCompat.e0(CollapsingToolbarLayout.this)) - r10;
            float f10 = (float) e02;
            CollapsingToolbarLayout.this.f22616k.C0(Math.min(1.0f, ((float) (height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger())) / f10));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.f22616k.p0(collapsingToolbarLayout3.f22630y + e02);
            CollapsingToolbarLayout.this.f22616k.A0(((float) Math.abs(i10)) / f10);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TitleCollapseMode {
    }

    class a implements o1 {
        a() {
        }

        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            return CollapsingToolbarLayout.this.s(windowInsetsCompat);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public static class c extends FrameLayout.LayoutParams {

        /* renamed from: c  reason: collision with root package name */
        private static final float f22635c = 0.5f;

        /* renamed from: d  reason: collision with root package name */
        public static final int f22636d = 0;

        /* renamed from: e  reason: collision with root package name */
        public static final int f22637e = 1;

        /* renamed from: f  reason: collision with root package name */
        public static final int f22638f = 2;

        /* renamed from: a  reason: collision with root package name */
        int f22639a = 0;

        /* renamed from: b  reason: collision with root package name */
        float f22640b = 0.5f;

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(int i10, int i11, int i12) {
            super(i10, i11, i12);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.CollapsingToolbarLayout_Layout);
            this.f22639a = obtainStyledAttributes.getInt(a.o.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            d(obtainStyledAttributes.getFloat(a.o.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public c(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        @RequiresApi(19)
        public c(@NonNull FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
        }

        @RequiresApi(19)
        public c(@NonNull c cVar) {
            super(cVar);
            this.f22639a = cVar.f22639a;
            this.f22640b = cVar.f22640b;
        }

        public int a() {
            return this.f22639a;
        }

        public float b() {
            return this.f22640b;
        }

        public void c(int i10) {
            this.f22639a = i10;
        }

        public void d(float f10) {
            this.f22640b = f10;
        }
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface d extends x {
    }

    public CollapsingToolbarLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.collapsingToolbarLayoutStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CollapsingToolbarLayout(@androidx.annotation.NonNull android.content.Context r11, @androidx.annotation.Nullable android.util.AttributeSet r12, int r13) {
        /*
            r10 = this;
            int r4 = F
            android.content.Context r11 = d3.a.c(r11, r12, r13, r4)
            r10.<init>(r11, r12, r13)
            r11 = 1
            r10.f22606a = r11
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.f22615j = r0
            r6 = -1
            r10.f22628w = r6
            r7 = 0
            r10.B = r7
            r10.D = r7
            android.content.Context r8 = r10.getContext()
            com.google.android.material.internal.b r9 = new com.google.android.material.internal.b
            r9.<init>(r10)
            r10.f22616k = r9
            android.animation.TimeInterpolator r0 = com.google.android.material.animation.b.f22515e
            r9.N0(r0)
            r9.J0(r7)
            z2.a r0 = new z2.a
            r0.<init>(r8)
            r10.f22617l = r0
            int[] r2 = v2.a.o.CollapsingToolbarLayout
            int[] r5 = new int[r7]
            r0 = r8
            r1 = r12
            r3 = r13
            android.content.res.TypedArray r12 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleGravity
            r0 = 8388691(0x800053, float:1.175506E-38)
            int r13 = r12.getInt(r13, r0)
            r9.w0(r13)
            int r13 = v2.a.o.CollapsingToolbarLayout_collapsedTitleGravity
            r0 = 8388627(0x800013, float:1.175497E-38)
            int r13 = r12.getInt(r13, r0)
            r9.l0(r13)
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleMargin
            int r13 = r12.getDimensionPixelSize(r13, r7)
            r10.f22614i = r13
            r10.f22613h = r13
            r10.f22612g = r13
            r10.f22611f = r13
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleMarginStart
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x0074
            int r13 = r12.getDimensionPixelSize(r13, r7)
            r10.f22611f = r13
        L_0x0074:
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleMarginEnd
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x0082
            int r13 = r12.getDimensionPixelSize(r13, r7)
            r10.f22613h = r13
        L_0x0082:
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleMarginTop
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x0090
            int r13 = r12.getDimensionPixelSize(r13, r7)
            r10.f22612g = r13
        L_0x0090:
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleMarginBottom
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x009e
            int r13 = r12.getDimensionPixelSize(r13, r7)
            r10.f22614i = r13
        L_0x009e:
            int r13 = v2.a.o.CollapsingToolbarLayout_titleEnabled
            boolean r13 = r12.getBoolean(r13, r11)
            r10.f22618m = r13
            int r13 = v2.a.o.CollapsingToolbarLayout_title
            java.lang.CharSequence r13 = r12.getText(r13)
            r10.setTitle(r13)
            int r13 = v2.a.n.TextAppearance_Design_CollapsingToolbar_Expanded
            r9.t0(r13)
            int r13 = d.a.l.TextAppearance_AppCompat_Widget_ActionBar_Title
            r9.i0(r13)
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleTextAppearance
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x00c8
            int r13 = r12.getResourceId(r13, r7)
            r9.t0(r13)
        L_0x00c8:
            int r13 = v2.a.o.CollapsingToolbarLayout_collapsedTitleTextAppearance
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x00d7
            int r13 = r12.getResourceId(r13, r7)
            r9.i0(r13)
        L_0x00d7:
            int r13 = v2.a.o.CollapsingToolbarLayout_titleTextEllipsize
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x00ea
            int r13 = r12.getInt(r13, r6)
            android.text.TextUtils$TruncateAt r13 = r10.b(r13)
            r10.setTitleEllipsize(r13)
        L_0x00ea:
            int r13 = v2.a.o.CollapsingToolbarLayout_expandedTitleTextColor
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x00f9
            android.content.res.ColorStateList r13 = com.google.android.material.resources.c.a(r8, r12, r13)
            r9.v0(r13)
        L_0x00f9:
            int r13 = v2.a.o.CollapsingToolbarLayout_collapsedTitleTextColor
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x0108
            android.content.res.ColorStateList r13 = com.google.android.material.resources.c.a(r8, r12, r13)
            r9.k0(r13)
        L_0x0108:
            int r13 = v2.a.o.CollapsingToolbarLayout_scrimVisibleHeightTrigger
            int r13 = r12.getDimensionPixelSize(r13, r6)
            r10.f22628w = r13
            int r13 = v2.a.o.CollapsingToolbarLayout_maxLines
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x011f
            int r11 = r12.getInt(r13, r11)
            r9.H0(r11)
        L_0x011f:
            int r11 = v2.a.o.CollapsingToolbarLayout_titlePositionInterpolator
            boolean r13 = r12.hasValue(r11)
            if (r13 == 0) goto L_0x0132
            int r11 = r12.getResourceId(r11, r7)
            android.view.animation.Interpolator r11 = android.view.animation.AnimationUtils.loadInterpolator(r8, r11)
            r9.I0(r11)
        L_0x0132:
            int r11 = v2.a.o.CollapsingToolbarLayout_scrimAnimationDuration
            r13 = 600(0x258, float:8.41E-43)
            int r11 = r12.getInt(r11, r13)
            long r0 = (long) r11
            r10.f22625t = r0
            int r11 = v2.a.c.motionEasingStandardInterpolator
            android.animation.TimeInterpolator r13 = com.google.android.material.animation.b.f22513c
            android.animation.TimeInterpolator r13 = c3.a.g(r8, r11, r13)
            r10.f22626u = r13
            android.animation.TimeInterpolator r13 = com.google.android.material.animation.b.f22514d
            android.animation.TimeInterpolator r11 = c3.a.g(r8, r11, r13)
            r10.f22627v = r11
            int r11 = v2.a.o.CollapsingToolbarLayout_contentScrim
            android.graphics.drawable.Drawable r11 = r12.getDrawable(r11)
            r10.setContentScrim(r11)
            int r11 = v2.a.o.CollapsingToolbarLayout_statusBarScrim
            android.graphics.drawable.Drawable r11 = r12.getDrawable(r11)
            r10.setStatusBarScrim(r11)
            int r11 = v2.a.o.CollapsingToolbarLayout_titleCollapseMode
            int r11 = r12.getInt(r11, r7)
            r10.setTitleCollapseMode(r11)
            int r11 = v2.a.o.CollapsingToolbarLayout_toolbarId
            int r11 = r12.getResourceId(r11, r6)
            r10.f22607b = r11
            int r11 = v2.a.o.CollapsingToolbarLayout_forceApplySystemWindowInsetTop
            boolean r11 = r12.getBoolean(r11, r7)
            r10.C = r11
            int r11 = v2.a.o.CollapsingToolbarLayout_extraMultilineHeightEnabled
            boolean r11 = r12.getBoolean(r11, r7)
            r10.E = r11
            r12.recycle()
            r10.setWillNotDraw(r7)
            com.google.android.material.appbar.CollapsingToolbarLayout$a r11 = new com.google.android.material.appbar.CollapsingToolbarLayout$a
            r11.<init>()
            androidx.core.view.ViewCompat.a2(r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void A() {
        if (this.f22608c != null && this.f22618m && TextUtils.isEmpty(this.f22616k.P())) {
            setTitle(j(this.f22608c));
        }
    }

    private void a(int i10) {
        d();
        ValueAnimator valueAnimator = this.f22624s;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f22624s = valueAnimator2;
            valueAnimator2.setInterpolator(i10 > this.f22622q ? this.f22626u : this.f22627v);
            this.f22624s.addUpdateListener(new b());
        } else if (valueAnimator.isRunning()) {
            this.f22624s.cancel();
        }
        this.f22624s.setDuration(this.f22625t);
        this.f22624s.setIntValues(new int[]{this.f22622q, i10});
        this.f22624s.start();
    }

    private TextUtils.TruncateAt b(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START;
    }

    private void c(AppBarLayout appBarLayout) {
        if (o()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: android.view.View} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: android.view.ViewGroup} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d() {
        /*
            r6 = this;
            boolean r0 = r6.f22606a
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 0
            r6.f22608c = r0
            r6.f22609d = r0
            int r1 = r6.f22607b
            r2 = -1
            if (r1 == r2) goto L_0x001f
            android.view.View r1 = r6.findViewById(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r6.f22608c = r1
            if (r1 == 0) goto L_0x001f
            android.view.View r1 = r6.e(r1)
            r6.f22609d = r1
        L_0x001f:
            android.view.ViewGroup r1 = r6.f22608c
            r2 = 0
            if (r1 != 0) goto L_0x003e
            int r1 = r6.getChildCount()
            r3 = r2
        L_0x0029:
            if (r3 >= r1) goto L_0x003c
            android.view.View r4 = r6.getChildAt(r3)
            boolean r5 = q(r4)
            if (r5 == 0) goto L_0x0039
            r0 = r4
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x003c
        L_0x0039:
            int r3 = r3 + 1
            goto L_0x0029
        L_0x003c:
            r6.f22608c = r0
        L_0x003e:
            r6.x()
            r6.f22606a = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.d():void");
    }

    @NonNull
    private View e(@NonNull View view) {
        ViewParent parent = view.getParent();
        while (parent != this && parent != null) {
            if (parent instanceof View) {
                view = (View) parent;
            }
            parent = parent.getParent();
        }
        return view;
    }

    private static int h(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private static CharSequence j(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    @NonNull
    static h k(@NonNull View view) {
        int i10 = a.h.view_offset_helper;
        h hVar = (h) view.getTag(i10);
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(view);
        view.setTag(i10, hVar2);
        return hVar2;
    }

    private boolean o() {
        return this.f22631z == 1;
    }

    private static boolean q(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean r(View view) {
        View view2 = this.f22609d;
        if (view2 == null || view2 == this) {
            if (view == this.f22608c) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    private void t(boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        View view = this.f22609d;
        if (view == null) {
            view = this.f22608c;
        }
        int i14 = i(view);
        com.google.android.material.internal.d.a(this, this.f22610e, this.f22615j);
        ViewGroup viewGroup = this.f22608c;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            i12 = toolbar.getTitleMarginStart();
            i11 = toolbar.getTitleMarginEnd();
            i10 = toolbar.getTitleMarginTop();
            i13 = toolbar.getTitleMarginBottom();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            i12 = toolbar2.getTitleMarginStart();
            i11 = toolbar2.getTitleMarginEnd();
            i10 = toolbar2.getTitleMarginTop();
            i13 = toolbar2.getTitleMarginBottom();
        } else {
            i12 = 0;
            i13 = 0;
            i11 = 0;
            i10 = 0;
        }
        com.google.android.material.internal.b bVar = this.f22616k;
        Rect rect = this.f22615j;
        int i15 = rect.left + (z10 ? i11 : i12);
        int i16 = rect.top + i14 + i10;
        int i17 = rect.right;
        if (!z10) {
            i12 = i11;
        }
        bVar.g0(i15, i16, i17 - i12, (rect.bottom + i14) - i13);
    }

    private void u() {
        setContentDescription(getTitle());
    }

    private void v(@NonNull Drawable drawable, int i10, int i11) {
        w(drawable, this.f22608c, i10, i11);
    }

    private void w(@NonNull Drawable drawable, @Nullable View view, int i10, int i11) {
        if (o() && view != null && this.f22618m) {
            i11 = view.getBottom();
        }
        drawable.setBounds(0, 0, i10, i11);
    }

    private void x() {
        View view;
        if (!this.f22618m && (view = this.f22610e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f22610e);
            }
        }
        if (this.f22618m && this.f22608c != null) {
            if (this.f22610e == null) {
                this.f22610e = new View(getContext());
            }
            if (this.f22610e.getParent() == null) {
                this.f22608c.addView(this.f22610e, -1, -1);
            }
        }
    }

    private void z(int i10, int i11, int i12, int i13, boolean z10) {
        View view;
        if (this.f22618m && (view = this.f22610e) != null) {
            boolean z11 = false;
            boolean z12 = ViewCompat.O0(view) && this.f22610e.getVisibility() == 0;
            this.f22619n = z12;
            if (z12 || z10) {
                if (ViewCompat.Z(this) == 1) {
                    z11 = true;
                }
                t(z11);
                this.f22616k.q0(z11 ? this.f22613h : this.f22611f, this.f22615j.top + this.f22612g, (i12 - i10) - (z11 ? this.f22611f : this.f22613h), (i13 - i11) - this.f22614i);
                this.f22616k.d0(z10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    public void draw(@NonNull Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        d();
        if (this.f22608c == null && (drawable = this.f22620o) != null && this.f22622q > 0) {
            drawable.mutate().setAlpha(this.f22622q);
            this.f22620o.draw(canvas);
        }
        if (this.f22618m && this.f22619n) {
            if (this.f22608c == null || this.f22620o == null || this.f22622q <= 0 || !o() || this.f22616k.G() >= this.f22616k.H()) {
                this.f22616k.l(canvas);
            } else {
                int save = canvas.save();
                canvas.clipRect(this.f22620o.getBounds(), Region.Op.DIFFERENCE);
                this.f22616k.l(canvas);
                canvas.restoreToCount(save);
            }
        }
        if (this.f22621p != null && this.f22622q > 0) {
            WindowInsetsCompat windowInsetsCompat = this.A;
            int r10 = windowInsetsCompat != null ? windowInsetsCompat.r() : 0;
            if (r10 > 0) {
                this.f22621p.setBounds(0, -this.f22630y, getWidth(), r10 - this.f22630y);
                this.f22621p.mutate().setAlpha(this.f22622q);
                this.f22621p.draw(canvas);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        if (this.f22620o == null || this.f22622q <= 0 || !r(view)) {
            z10 = false;
        } else {
            w(this.f22620o, view, getWidth(), getHeight());
            this.f22620o.mutate().setAlpha(this.f22622q);
            this.f22620o.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j10) || z10;
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f22621p;
        boolean z10 = false;
        if (drawable != null && drawable.isStateful()) {
            z10 = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f22620o;
        if (drawable2 != null && drawable2.isStateful()) {
            z10 |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.b bVar = this.f22616k;
        if (bVar != null) {
            z10 |= bVar.K0(drawableState);
        }
        if (z10) {
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: f */
    public c generateDefaultLayoutParams() {
        return new c(-1, -1);
    }

    /* access modifiers changed from: protected */
    /* renamed from: g */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.f22616k.q();
    }

    public float getCollapsedTitleTextSize() {
        return this.f22616k.u();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f22616k.v();
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.f22620o;
    }

    public int getExpandedTitleGravity() {
        return this.f22616k.C();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f22614i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f22613h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f22611f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f22612g;
    }

    public float getExpandedTitleTextSize() {
        return this.f22616k.E();
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f22616k.F();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getHyphenationFrequency() {
        return this.f22616k.I();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getLineCount() {
        return this.f22616k.J();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingAdd() {
        return this.f22616k.K();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingMultiplier() {
        return this.f22616k.L();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getMaxLines() {
        return this.f22616k.M();
    }

    /* access modifiers changed from: package-private */
    public int getScrimAlpha() {
        return this.f22622q;
    }

    public long getScrimAnimationDuration() {
        return this.f22625t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10 = this.f22628w;
        if (i10 >= 0) {
            return i10 + this.B + this.D;
        }
        WindowInsetsCompat windowInsetsCompat = this.A;
        int r10 = windowInsetsCompat != null ? windowInsetsCompat.r() : 0;
        int e02 = ViewCompat.e0(this);
        return e02 > 0 ? Math.min((e02 * 2) + r10, getHeight()) : getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.f22621p;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f22618m) {
            return this.f22616k.P();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f22631z;
    }

    @Nullable
    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f22616k.O();
    }

    @NonNull
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f22616k.S();
    }

    /* access modifiers changed from: package-private */
    public final int i(@NonNull View view) {
        return ((getHeight() - k(view).c()) - view.getHeight()) - ((c) view.getLayoutParams()).bottomMargin;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean l() {
        return this.E;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean m() {
        return this.C;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean n() {
        return this.f22616k.W();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            c(appBarLayout);
            ViewCompat.O1(this, ViewCompat.U(appBarLayout));
            if (this.f22629x == null) {
                this.f22629x = new OffsetUpdateListener();
            }
            appBarLayout.e(this.f22629x);
            ViewCompat.v1(this);
        }
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f22616k.a0(configuration);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = this.f22629x;
        if (onOffsetChangedListener != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).z(onOffsetChangedListener);
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        WindowInsetsCompat windowInsetsCompat = this.A;
        if (windowInsetsCompat != null) {
            int r10 = windowInsetsCompat.r();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (!ViewCompat.U(childAt) && childAt.getTop() < r10) {
                    ViewCompat.f1(childAt, r10);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            k(getChildAt(i15)).h();
        }
        z(i10, i11, i12, i13, false);
        A();
        y();
        int childCount3 = getChildCount();
        for (int i16 = 0; i16 < childCount3; i16++) {
            k(getChildAt(i16)).a();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        d();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        WindowInsetsCompat windowInsetsCompat = this.A;
        int r10 = windowInsetsCompat != null ? windowInsetsCompat.r() : 0;
        if ((mode == 0 || this.C) && r10 > 0) {
            this.B = r10;
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + r10, 1073741824));
        }
        if (this.E && this.f22616k.M() > 1) {
            A();
            z(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int z10 = this.f22616k.z();
            if (z10 > 1) {
                this.D = Math.round(this.f22616k.B()) * (z10 - 1);
                super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.D, 1073741824));
            }
        }
        ViewGroup viewGroup = this.f22608c;
        if (viewGroup != null) {
            View view = this.f22609d;
            setMinimumHeight((view == null || view == this) ? h(viewGroup) : h(view));
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.f22620o;
        if (drawable != null) {
            v(drawable, i10, i11);
        }
    }

    public boolean p() {
        return this.f22618m;
    }

    /* access modifiers changed from: package-private */
    public WindowInsetsCompat s(@NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.U(this) ? windowInsetsCompat : null;
        if (!m.a(this.A, windowInsetsCompat2)) {
            this.A = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.c();
    }

    public void setCollapsedTitleGravity(int i10) {
        this.f22616k.l0(i10);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i10) {
        this.f22616k.i0(i10);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f22616k.k0(colorStateList);
    }

    public void setCollapsedTitleTextSize(float f10) {
        this.f22616k.m0(f10);
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.f22616k.n0(typeface);
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f22620o;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f22620o = drawable3;
            if (drawable3 != null) {
                v(drawable3, getWidth(), getHeight());
                this.f22620o.setCallback(this);
                this.f22620o.setAlpha(this.f22622q);
            }
            ViewCompat.n1(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i10) {
        setContentScrim(new ColorDrawable(i10));
    }

    public void setContentScrimResource(@DrawableRes int i10) {
        setContentScrim(ContextCompat.getDrawable(getContext(), i10));
    }

    public void setExpandedTitleColor(@ColorInt int i10) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedTitleGravity(int i10) {
        this.f22616k.w0(i10);
    }

    public void setExpandedTitleMargin(int i10, int i11, int i12, int i13) {
        this.f22611f = i10;
        this.f22612g = i11;
        this.f22613h = i12;
        this.f22614i = i13;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i10) {
        this.f22614i = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i10) {
        this.f22613h = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i10) {
        this.f22611f = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i10) {
        this.f22612g = i10;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i10) {
        this.f22616k.t0(i10);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f22616k.v0(colorStateList);
    }

    public void setExpandedTitleTextSize(float f10) {
        this.f22616k.x0(f10);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.f22616k.y0(typeface);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.E = z10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.C = z10;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setHyphenationFrequency(int i10) {
        this.f22616k.D0(i10);
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingAdd(float f10) {
        this.f22616k.F0(f10);
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingMultiplier(@FloatRange(from = 0.0d) float f10) {
        this.f22616k.G0(f10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setMaxLines(int i10) {
        this.f22616k.H0(i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.f22616k.J0(z10);
    }

    /* access modifiers changed from: package-private */
    public void setScrimAlpha(int i10) {
        ViewGroup viewGroup;
        if (i10 != this.f22622q) {
            if (!(this.f22620o == null || (viewGroup = this.f22608c) == null)) {
                ViewCompat.n1(viewGroup);
            }
            this.f22622q = i10;
            ViewCompat.n1(this);
        }
    }

    public void setScrimAnimationDuration(@IntRange(from = 0) long j10) {
        this.f22625t = j10;
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = 0) int i10) {
        if (this.f22628w != i10) {
            this.f22628w = i10;
            y();
        }
    }

    public void setScrimsShown(boolean z10) {
        setScrimsShown(z10, ViewCompat.U0(this) && !isInEditMode());
    }

    public void setScrimsShown(boolean z10, boolean z11) {
        if (this.f22623r != z10) {
            int i10 = 255;
            if (z11) {
                if (!z10) {
                    i10 = 0;
                }
                a(i10);
            } else {
                if (!z10) {
                    i10 = 0;
                }
                setScrimAlpha(i10);
            }
            this.f22623r = z10;
        }
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setStaticLayoutBuilderConfigurer(@Nullable d dVar) {
        this.f22616k.L0(dVar);
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f22621p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f22621p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f22621p.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.d.m(this.f22621p, ViewCompat.Z(this));
                this.f22621p.setVisible(getVisibility() == 0, false);
                this.f22621p.setCallback(this);
                this.f22621p.setAlpha(this.f22622q);
            }
            ViewCompat.n1(this);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i10) {
        setStatusBarScrim(new ColorDrawable(i10));
    }

    public void setStatusBarScrimResource(@DrawableRes int i10) {
        setStatusBarScrim(ContextCompat.getDrawable(getContext(), i10));
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f22616k.M0(charSequence);
        u();
    }

    public void setTitleCollapseMode(int i10) {
        this.f22631z = i10;
        boolean o10 = o();
        this.f22616k.B0(o10);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            c((AppBarLayout) parent);
        }
        if (o10 && this.f22620o == null) {
            setContentScrimColor(this.f22617l.g(getResources().getDimension(a.f.design_appbar_elevation)));
        }
    }

    public void setTitleEllipsize(@NonNull TextUtils.TruncateAt truncateAt) {
        this.f22616k.O0(truncateAt);
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.f22618m) {
            this.f22618m = z10;
            u();
            x();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(@Nullable TimeInterpolator timeInterpolator) {
        this.f22616k.I0(timeInterpolator);
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f22621p;
        if (!(drawable == null || drawable.isVisible() == z10)) {
            this.f22621p.setVisible(z10, false);
        }
        Drawable drawable2 = this.f22620o;
        if (drawable2 != null && drawable2.isVisible() != z10) {
            this.f22620o.setVisible(z10, false);
        }
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f22620o || drawable == this.f22621p;
    }

    /* access modifiers changed from: package-private */
    public final void y() {
        if (this.f22620o != null || this.f22621p != null) {
            setScrimsShown(getHeight() + this.f22630y < getScrimVisibleHeightTrigger());
        }
    }
}
