package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.animation.l;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v2.a;

public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* renamed from: ad  reason: collision with root package name */
    private static final int f22802ad = a.n.Widget_MaterialComponents_BottomAppBar;

    /* renamed from: ed  reason: collision with root package name */
    private static final int f22803ed = 300;

    /* renamed from: fd  reason: collision with root package name */
    private static final int f22804fd = a.c.motionDurationLong2;

    /* renamed from: gd  reason: collision with root package name */
    private static final int f22805gd = a.c.motionEasingEmphasizedInterpolator;

    /* renamed from: hd  reason: collision with root package name */
    private static final float f22806hd = 0.2f;

    /* renamed from: id  reason: collision with root package name */
    public static final int f22807id = 0;

    /* renamed from: jd  reason: collision with root package name */
    public static final int f22808jd = 1;

    /* renamed from: kd  reason: collision with root package name */
    public static final int f22809kd = 0;

    /* renamed from: ld  reason: collision with root package name */
    public static final int f22810ld = 1;

    /* renamed from: md  reason: collision with root package name */
    public static final int f22811md = 0;

    /* renamed from: nd  reason: collision with root package name */
    public static final int f22812nd = 1;

    /* renamed from: od  reason: collision with root package name */
    public static final int f22813od = 0;

    /* renamed from: pd  reason: collision with root package name */
    public static final int f22814pd = 1;

    /* renamed from: qd  reason: collision with root package name */
    private static final int f22815qd = -1;

    /* renamed from: rd  reason: collision with root package name */
    private static final int f22816rd = 0;
    private boolean E3;
    /* access modifiers changed from: private */
    public final boolean E4;
    private ArrayList<j> G5;
    /* access modifiers changed from: private */
    public boolean G6;
    /* access modifiers changed from: private */
    public final boolean M3;
    /* access modifiers changed from: private */
    public final boolean M4;
    /* access modifiers changed from: private */
    @MenuRes
    public int M5;
    @Px
    private int O2;
    /* access modifiers changed from: private */
    public boolean P7;
    /* access modifiers changed from: private */
    public int P9;
    private int S4;
    private Behavior S7;
    /* access modifiers changed from: private */
    public final MaterialShapeDrawable V1;
    private int V2;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b2  reason: collision with root package name */
    public Animator f22817b2;
    /* access modifiers changed from: private */

    /* renamed from: cc  reason: collision with root package name */
    public int f22818cc;
    @NonNull

    /* renamed from: dc  reason: collision with root package name */
    AnimatorListenerAdapter f22819dc;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: i2  reason: collision with root package name */
    public Animator f22820i2;
    @NonNull

    /* renamed from: pc  reason: collision with root package name */
    l<FloatingActionButton> f22821pc;
    /* access modifiers changed from: private */

    /* renamed from: sa  reason: collision with root package name */
    public int f22822sa;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public int f22823v2;

    /* renamed from: w2  reason: collision with root package name */
    private int f22824w2;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public final boolean f22825w3;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public int f22826x2;
    @Nullable

    /* renamed from: y1  reason: collision with root package name */
    private Integer f22827y1;
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public final int f22828y2;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: v  reason: collision with root package name */
        public final Rect f22829v = new Rect();
        /* access modifiers changed from: private */

        /* renamed from: w  reason: collision with root package name */
        public WeakReference<BottomAppBar> f22830w;
        /* access modifiers changed from: private */

        /* renamed from: x  reason: collision with root package name */
        public int f22831x;

        /* renamed from: y  reason: collision with root package name */
        private final View.OnLayoutChangeListener f22832y = new a();

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f22830w.get();
                if (bottomAppBar == null || (!(view instanceof FloatingActionButton) && !(view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.l(Behavior.this.f22829v);
                    int height2 = Behavior.this.f22829v.height();
                    bottomAppBar.i1(height2);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f22829v)));
                    height = height2;
                }
                CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
                if (Behavior.this.f22831x == 0) {
                    if (bottomAppBar.f22826x2 == 1) {
                        eVar.bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(a.f.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    eVar.leftMargin = bottomAppBar.getLeftInset();
                    eVar.rightMargin = bottomAppBar.getRightInset();
                    if (j0.q(view)) {
                        eVar.leftMargin += bottomAppBar.f22828y2;
                    } else {
                        eVar.rightMargin += bottomAppBar.f22828y2;
                    }
                }
                bottomAppBar.h1();
            }
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: Z */
        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, int i10) {
            this.f22830w = new WeakReference<>(bottomAppBar);
            View u02 = bottomAppBar.P0();
            if (u02 != null && !ViewCompat.U0(u02)) {
                BottomAppBar.l1(bottomAppBar, u02);
                this.f22831x = ((CoordinatorLayout.e) u02.getLayoutParams()).bottomMargin;
                if (u02 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) u02;
                    if (bottomAppBar.f22826x2 == 0 && bottomAppBar.f22825w3) {
                        ViewCompat.N1(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(a.b.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(a.b.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.F0(floatingActionButton);
                }
                u02.addOnLayoutChangeListener(this.f22832y);
                bottomAppBar.h1();
            }
            coordinatorLayout.K(bottomAppBar, i10);
            return super.p(coordinatorLayout, bottomAppBar, i10);
        }

        /* renamed from: a0 */
        public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i10, int i11) {
            return bottomAppBar.getHideOnScroll() && super.E(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAlignmentMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAnchorMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAnimationMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface MenuAlignmentMode {
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        int f22834c;

        /* renamed from: d  reason: collision with root package name */
        boolean f22835d;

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
            this.f22834c = parcel.readInt();
            this.f22835d = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22834c);
            parcel.writeInt(this.f22835d ? 1 : 0);
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationStart(Animator animator) {
            if (!BottomAppBar.this.G6) {
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.W0(bottomAppBar.f22823v2, BottomAppBar.this.P7);
            }
        }
    }

    class b implements l<FloatingActionButton> {
        b() {
        }

        /* renamed from: c */
        public void a(@NonNull FloatingActionButton floatingActionButton) {
            BottomAppBar.this.V1.p0((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.f22826x2 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        /* renamed from: d */
        public void b(@NonNull FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.f22826x2 == 1) {
                float translationX = floatingActionButton.getTranslationX();
                if (BottomAppBar.this.getTopEdgeTreatment().j() != translationX) {
                    BottomAppBar.this.getTopEdgeTreatment().q(translationX);
                    BottomAppBar.this.V1.invalidateSelf();
                }
                float f10 = 0.0f;
                float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
                if (BottomAppBar.this.getTopEdgeTreatment().e() != max) {
                    BottomAppBar.this.getTopEdgeTreatment().k(max);
                    BottomAppBar.this.V1.invalidateSelf();
                }
                MaterialShapeDrawable z02 = BottomAppBar.this.V1;
                if (floatingActionButton.getVisibility() == 0) {
                    f10 = floatingActionButton.getScaleY();
                }
                z02.p0(f10);
            }
        }
    }

    class c implements j0.e {
        c() {
        }

        @NonNull
        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull j0.f fVar) {
            boolean z10;
            if (BottomAppBar.this.M3) {
                int unused = BottomAppBar.this.P9 = windowInsetsCompat.o();
            }
            boolean z11 = true;
            boolean z12 = false;
            if (BottomAppBar.this.E4) {
                z10 = BottomAppBar.this.f22818cc != windowInsetsCompat.p();
                int unused2 = BottomAppBar.this.f22818cc = windowInsetsCompat.p();
            } else {
                z10 = false;
            }
            if (BottomAppBar.this.M4) {
                if (BottomAppBar.this.f22822sa == windowInsetsCompat.q()) {
                    z11 = false;
                }
                int unused3 = BottomAppBar.this.f22822sa = windowInsetsCompat.q();
                z12 = z11;
            }
            if (z10 || z12) {
                BottomAppBar.this.H0();
                BottomAppBar.this.h1();
                BottomAppBar.this.g1();
            }
            return windowInsetsCompat;
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.M0();
            Animator unused = BottomAppBar.this.f22817b2 = null;
        }

        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.N0();
        }
    }

    class e extends FloatingActionButton.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f22840a;

        class a extends FloatingActionButton.b {
            a() {
            }

            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.M0();
            }
        }

        e(int i10) {
            this.f22840a = i10;
        }

        public void a(@NonNull FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.R0(this.f22840a));
            floatingActionButton.z(new a());
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.M0();
            boolean unused = BottomAppBar.this.G6 = false;
            Animator unused2 = BottomAppBar.this.f22820i2 = null;
        }

        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.N0();
        }
    }

    class g extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public boolean f22844a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ActionMenuView f22845b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f22846c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f22847d;

        g(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f22845b = actionMenuView;
            this.f22846c = i10;
            this.f22847d = z10;
        }

        public void onAnimationCancel(Animator animator) {
            this.f22844a = true;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f22844a) {
                boolean z10 = BottomAppBar.this.M5 != 0;
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.f1(bottomAppBar.M5);
                BottomAppBar.this.k1(this.f22845b, this.f22846c, this.f22847d, z10);
            }
        }
    }

    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ActionMenuView f22849a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f22850b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f22851c;

        h(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f22849a = actionMenuView;
            this.f22850b = i10;
            this.f22851c = z10;
        }

        public void run() {
            ActionMenuView actionMenuView = this.f22849a;
            actionMenuView.setTranslationX((float) BottomAppBar.this.Q0(actionMenuView, this.f22850b, this.f22851c));
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f22819dc.onAnimationStart(animator);
            FloatingActionButton n02 = BottomAppBar.this.O0();
            if (n02 != null) {
                n02.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    interface j {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    public BottomAppBar(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.bottomAppBarStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BottomAppBar(@androidx.annotation.NonNull android.content.Context r13, @androidx.annotation.Nullable android.util.AttributeSet r14, int r15) {
        /*
            r12 = this;
            int r6 = f22802ad
            android.content.Context r13 = d3.a.c(r13, r14, r15, r6)
            r12.<init>(r13, r14, r15)
            com.google.android.material.shape.MaterialShapeDrawable r13 = new com.google.android.material.shape.MaterialShapeDrawable
            r13.<init>()
            r12.V1 = r13
            r7 = 0
            r12.S4 = r7
            r12.M5 = r7
            r12.G6 = r7
            r8 = 1
            r12.P7 = r8
            com.google.android.material.bottomappbar.BottomAppBar$a r0 = new com.google.android.material.bottomappbar.BottomAppBar$a
            r0.<init>()
            r12.f22819dc = r0
            com.google.android.material.bottomappbar.BottomAppBar$b r0 = new com.google.android.material.bottomappbar.BottomAppBar$b
            r0.<init>()
            r12.f22821pc = r0
            android.content.Context r9 = r12.getContext()
            int[] r2 = v2.a.o.BottomAppBar
            int[] r5 = new int[r7]
            r0 = r9
            r1 = r14
            r3 = r15
            r4 = r6
            android.content.res.TypedArray r0 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r1 = v2.a.o.BottomAppBar_backgroundTint
            android.content.res.ColorStateList r1 = com.google.android.material.resources.c.a(r9, r0, r1)
            int r2 = v2.a.o.BottomAppBar_navigationIconTint
            boolean r3 = r0.hasValue(r2)
            r4 = -1
            if (r3 == 0) goto L_0x004e
            int r2 = r0.getColor(r2, r4)
            r12.setNavigationIconTint(r2)
        L_0x004e:
            int r2 = v2.a.o.BottomAppBar_elevation
            int r2 = r0.getDimensionPixelSize(r2, r7)
            int r3 = v2.a.o.BottomAppBar_fabCradleMargin
            int r3 = r0.getDimensionPixelOffset(r3, r7)
            float r3 = (float) r3
            int r5 = v2.a.o.BottomAppBar_fabCradleRoundedCornerRadius
            int r5 = r0.getDimensionPixelOffset(r5, r7)
            float r5 = (float) r5
            int r10 = v2.a.o.BottomAppBar_fabCradleVerticalOffset
            int r10 = r0.getDimensionPixelOffset(r10, r7)
            float r10 = (float) r10
            int r11 = v2.a.o.BottomAppBar_fabAlignmentMode
            int r11 = r0.getInt(r11, r7)
            r12.f22823v2 = r11
            int r11 = v2.a.o.BottomAppBar_fabAnimationMode
            int r11 = r0.getInt(r11, r7)
            r12.f22824w2 = r11
            int r11 = v2.a.o.BottomAppBar_fabAnchorMode
            int r11 = r0.getInt(r11, r8)
            r12.f22826x2 = r11
            int r11 = v2.a.o.BottomAppBar_removeEmbeddedFabElevation
            boolean r11 = r0.getBoolean(r11, r8)
            r12.f22825w3 = r11
            int r11 = v2.a.o.BottomAppBar_menuAlignmentMode
            int r11 = r0.getInt(r11, r7)
            r12.V2 = r11
            int r11 = v2.a.o.BottomAppBar_hideOnScroll
            boolean r11 = r0.getBoolean(r11, r7)
            r12.E3 = r11
            int r11 = v2.a.o.BottomAppBar_paddingBottomSystemWindowInsets
            boolean r11 = r0.getBoolean(r11, r7)
            r12.M3 = r11
            int r11 = v2.a.o.BottomAppBar_paddingLeftSystemWindowInsets
            boolean r11 = r0.getBoolean(r11, r7)
            r12.E4 = r11
            int r11 = v2.a.o.BottomAppBar_paddingRightSystemWindowInsets
            boolean r11 = r0.getBoolean(r11, r7)
            r12.M4 = r11
            int r11 = v2.a.o.BottomAppBar_fabAlignmentModeEndMargin
            int r4 = r0.getDimensionPixelOffset(r11, r4)
            r12.O2 = r4
            int r4 = v2.a.o.BottomAppBar_addElevationShadow
            boolean r4 = r0.getBoolean(r4, r8)
            r0.recycle()
            android.content.res.Resources r0 = r12.getResources()
            int r11 = v2.a.f.mtrl_bottomappbar_fabOffsetEndMode
            int r0 = r0.getDimensionPixelOffset(r11)
            r12.f22828y2 = r0
            com.google.android.material.bottomappbar.b r0 = new com.google.android.material.bottomappbar.b
            r0.<init>(r3, r5, r10)
            com.google.android.material.shape.n$b r3 = com.google.android.material.shape.n.a()
            com.google.android.material.shape.n$b r0 = r3.G(r0)
            com.google.android.material.shape.n r0 = r0.m()
            r13.setShapeAppearanceModel(r0)
            if (r4 == 0) goto L_0x00e9
            r0 = 2
            r13.x0(r0)
            goto L_0x00f8
        L_0x00e9:
            r13.x0(r8)
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r0 < r3) goto L_0x00f8
            r12.setOutlineAmbientShadowColor(r7)
            r12.setOutlineSpotShadowColor(r7)
        L_0x00f8:
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r13.r0(r0)
            r13.Z(r9)
            float r0 = (float) r2
            r12.setElevation(r0)
            androidx.core.graphics.drawable.d.o(r13, r1)
            androidx.core.view.ViewCompat.I1(r12, r13)
            com.google.android.material.bottomappbar.BottomAppBar$c r13 = new com.google.android.material.bottomappbar.BottomAppBar$c
            r13.<init>()
            com.google.android.material.internal.j0.e(r12, r14, r15, r6, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: private */
    public void F0(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.f(this.f22819dc);
        floatingActionButton.g(new i());
        floatingActionButton.h(this.f22821pc);
    }

    /* access modifiers changed from: private */
    public void H0() {
        Animator animator = this.f22820i2;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f22817b2;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void K0(int i10, @NonNull List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(O0(), "translationX", new float[]{R0(i10)});
        ofFloat.setDuration((long) getFabAlignmentAnimationDuration());
        list.add(ofFloat);
    }

    private void L0(int i10, boolean z10, @NonNull List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = (float) getFabAlignmentAnimationDuration();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", new float[]{1.0f});
            ofFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - ((float) Q0(actionMenuView, i10, z10))) > 1.0f) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", new float[]{0.0f});
                ofFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                ofFloat2.addListener(new g(actionMenuView, i10, z10));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(new Animator[]{ofFloat2, ofFloat});
                list.add(animatorSet);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                list.add(ofFloat);
            }
        }
    }

    /* access modifiers changed from: private */
    public void M0() {
        ArrayList<j> arrayList;
        int i10 = this.S4 - 1;
        this.S4 = i10;
        if (i10 == 0 && (arrayList = this.G5) != null) {
            Iterator<j> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
        }
    }

    /* access modifiers changed from: private */
    public void N0() {
        ArrayList<j> arrayList;
        int i10 = this.S4;
        this.S4 = i10 + 1;
        if (i10 == 0 && (arrayList = this.G5) != null) {
            Iterator<j> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().b(this);
            }
        }
    }

    /* access modifiers changed from: private */
    @Nullable
    public FloatingActionButton O0() {
        View P0 = P0();
        if (P0 instanceof FloatingActionButton) {
            return (FloatingActionButton) P0;
        }
        return null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x001e  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View P0() {
        /*
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            android.view.ViewParent r0 = r4.getParent()
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            java.util.List r0 = r0.s(r4)
            java.util.Iterator r0 = r0.iterator()
        L_0x0018:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r0.next()
            android.view.View r2 = (android.view.View) r2
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r3 != 0) goto L_0x002c
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
            if (r3 == 0) goto L_0x0018
        L_0x002c:
            return r2
        L_0x002d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.P0():android.view.View");
    }

    /* access modifiers changed from: private */
    public float R0(int i10) {
        boolean q10 = j0.q(this);
        int i11 = 1;
        if (i10 != 1) {
            return 0.0f;
        }
        View P0 = P0();
        int measuredWidth = (getMeasuredWidth() / 2) - ((q10 ? this.f22818cc : this.f22822sa) + ((this.O2 == -1 || P0 == null) ? this.f22828y2 : (P0.getMeasuredWidth() / 2) + this.O2));
        if (q10) {
            i11 = -1;
        }
        return (float) (measuredWidth * i11);
    }

    private boolean S0() {
        FloatingActionButton O0 = O0();
        return O0 != null && O0.r();
    }

    /* access modifiers changed from: private */
    public void W0(int i10, boolean z10) {
        if (!ViewCompat.U0(this)) {
            this.G6 = false;
            f1(this.M5);
            return;
        }
        Animator animator = this.f22820i2;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!S0()) {
            i10 = 0;
            z10 = false;
        }
        L0(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f22820i2 = animatorSet;
        animatorSet.addListener(new f());
        this.f22820i2.start();
    }

    private void X0(int i10) {
        if (this.f22823v2 != i10 && ViewCompat.U0(this)) {
            Animator animator = this.f22817b2;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (this.f22824w2 == 1) {
                K0(i10, arrayList);
            } else {
                J0(i10, arrayList);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setInterpolator(c3.a.g(getContext(), f22805gd, com.google.android.material.animation.b.f22511a));
            this.f22817b2 = animatorSet;
            animatorSet.addListener(new d());
            this.f22817b2.start();
        }
    }

    @Nullable
    private Drawable Y0(@Nullable Drawable drawable) {
        if (drawable == null || this.f22827y1 == null) {
            return drawable;
        }
        Drawable r10 = androidx.core.graphics.drawable.d.r(drawable.mutate());
        androidx.core.graphics.drawable.d.n(r10, this.f22827y1.intValue());
        return r10;
    }

    /* access modifiers changed from: private */
    public void g1() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f22820i2 == null) {
            actionMenuView.setAlpha(1.0f);
            if (!S0()) {
                j1(actionMenuView, 0, false);
            } else {
                j1(actionMenuView, this.f22823v2, this.P7);
            }
        }
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public int getBottomInset() {
        return this.P9;
    }

    private int getFabAlignmentAnimationDuration() {
        return c3.a.f(getContext(), f22804fd, 300);
    }

    /* access modifiers changed from: private */
    public float getFabTranslationX() {
        return R0(this.f22823v2);
    }

    private float getFabTranslationY() {
        if (this.f22826x2 == 1) {
            return -getTopEdgeTreatment().e();
        }
        View P0 = P0();
        return (float) (P0 != null ? (-((getMeasuredHeight() + getBottomInset()) - P0.getMeasuredHeight())) / 2 : 0);
    }

    /* access modifiers changed from: private */
    public int getLeftInset() {
        return this.f22818cc;
    }

    /* access modifiers changed from: private */
    public int getRightInset() {
        return this.f22822sa;
    }

    /* access modifiers changed from: private */
    @NonNull
    public b getTopEdgeTreatment() {
        return (b) this.V1.getShapeAppearanceModel().p();
    }

    /* access modifiers changed from: private */
    public void h1() {
        getTopEdgeTreatment().q(getFabTranslationX());
        this.V1.p0((!this.P7 || !S0() || this.f22826x2 != 1) ? 0.0f : 1.0f);
        View P0 = P0();
        if (P0 != null) {
            P0.setTranslationY(getFabTranslationY());
            P0.setTranslationX(getFabTranslationX());
        }
    }

    private void j1(@NonNull ActionMenuView actionMenuView, int i10, boolean z10) {
        k1(actionMenuView, i10, z10, false);
    }

    /* access modifiers changed from: private */
    public void k1(@NonNull ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        h hVar = new h(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(hVar);
        } else {
            hVar.run();
        }
    }

    /* access modifiers changed from: private */
    public static void l1(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
        eVar.f8052d = 17;
        int i10 = bottomAppBar.f22826x2;
        if (i10 == 1) {
            eVar.f8052d = 17 | 48;
        }
        if (i10 == 0) {
            eVar.f8052d |= 80;
        }
    }

    /* access modifiers changed from: package-private */
    public void E0(@NonNull j jVar) {
        if (this.G5 == null) {
            this.G5 = new ArrayList<>();
        }
        this.G5.add(jVar);
    }

    public void G0(@NonNull HideBottomViewOnScrollBehavior.b bVar) {
        getBehavior().K(bVar);
    }

    public void I0() {
        getBehavior().M();
    }

    /* access modifiers changed from: protected */
    public void J0(int i10, List<Animator> list) {
        FloatingActionButton O0 = O0();
        if (O0 != null && !O0.q()) {
            N0();
            O0.o(new e(i10));
        }
    }

    /* access modifiers changed from: protected */
    public int Q0(@NonNull ActionMenuView actionMenuView, int i10, boolean z10) {
        int i11 = 0;
        if (this.V2 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean q10 = j0.q(this);
        int measuredWidth = q10 ? getMeasuredWidth() : 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f184a & d0.f9816d) == 8388611) {
                measuredWidth = q10 ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = q10 ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i13 = q10 ? this.f22822sa : -this.f22818cc;
        if (getNavigationIcon() == null) {
            i11 = getResources().getDimensionPixelOffset(a.f.m3_bottomappbar_horizontal_padding);
            if (!q10) {
                i11 = -i11;
            }
        }
        return measuredWidth - ((right + i13) + i11);
    }

    public boolean T0() {
        return getBehavior().N();
    }

    public boolean U0() {
        return getBehavior().O();
    }

    public void Z0() {
        a1(true);
    }

    public void a1(boolean z10) {
        getBehavior().S(this, z10);
    }

    public void b1() {
        c1(true);
    }

    public void c1(boolean z10) {
        getBehavior().U(this, z10);
    }

    /* access modifiers changed from: package-private */
    public void d1(@NonNull j jVar) {
        ArrayList<j> arrayList = this.G5;
        if (arrayList != null) {
            arrayList.remove(jVar);
        }
    }

    public void e1(@NonNull HideBottomViewOnScrollBehavior.b bVar) {
        getBehavior().P(bVar);
    }

    public void f1(@MenuRes int i10) {
        if (i10 != 0) {
            this.M5 = 0;
            getMenu().clear();
            x(i10);
        }
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.V1.R();
    }

    @NonNull
    public Behavior getBehavior() {
        if (this.S7 == null) {
            this.S7 = new Behavior();
        }
        return this.S7;
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().e();
    }

    public int getFabAlignmentMode() {
        return this.f22823v2;
    }

    @Px
    public int getFabAlignmentModeEndMargin() {
        return this.O2;
    }

    public int getFabAnchorMode() {
        return this.f22826x2;
    }

    public int getFabAnimationMode() {
        return this.f22824w2;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().g();
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().h();
    }

    public boolean getHideOnScroll() {
        return this.E3;
    }

    public int getMenuAlignmentMode() {
        return this.V2;
    }

    /* access modifiers changed from: package-private */
    public boolean i1(@Px int i10) {
        float f10 = (float) i10;
        if (f10 == getTopEdgeTreatment().i()) {
            return false;
        }
        getTopEdgeTreatment().p(f10);
        this.V1.invalidateSelf();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.j.f(this, this.V1);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            H0();
            h1();
            View P0 = P0();
            if (P0 != null && ViewCompat.U0(P0)) {
                P0.post(new a(P0));
            }
        }
        g1();
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        this.f22823v2 = savedState.f22834c;
        this.P7 = savedState.f22835d;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22834c = this.f22823v2;
        savedState.f22835d = this.P7;
        return savedState;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        androidx.core.graphics.drawable.d.o(this.V1, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().k(f10);
            this.V1.invalidateSelf();
            h1();
        }
    }

    public void setElevation(float f10) {
        this.V1.n0(f10);
        getBehavior().Q(this, this.V1.K() - this.V1.J());
    }

    public void setFabAlignmentMode(int i10) {
        setFabAlignmentModeAndReplaceMenu(i10, 0);
    }

    public void setFabAlignmentModeAndReplaceMenu(int i10, @MenuRes int i11) {
        this.M5 = i11;
        this.G6 = true;
        W0(i10, this.P7);
        X0(i10);
        this.f22823v2 = i10;
    }

    public void setFabAlignmentModeEndMargin(@Px int i10) {
        if (this.O2 != i10) {
            this.O2 = i10;
            h1();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f22826x2 = i10;
        h1();
        View P0 = P0();
        if (P0 != null) {
            l1(this, P0);
            P0.requestLayout();
            this.V1.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f22824w2 = i10;
    }

    /* access modifiers changed from: package-private */
    public void setFabCornerSize(@Dimension float f10) {
        if (f10 != getTopEdgeTreatment().f()) {
            getTopEdgeTreatment().l(f10);
            this.V1.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().n(f10);
            this.V1.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().o(f10);
            this.V1.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.E3 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.V2 != i10) {
            this.V2 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                j1(actionMenuView, this.f22823v2, S0());
            }
        }
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(Y0(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i10) {
        this.f22827y1 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setTitle(CharSequence charSequence) {
    }
}
