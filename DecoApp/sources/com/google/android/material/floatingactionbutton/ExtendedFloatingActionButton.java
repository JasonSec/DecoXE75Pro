package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import v2.a;

public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {
    static final Property<View, Float> E3;
    static final Property<View, Float> O2;
    private static final int V1 = 0;
    static final Property<View, Float> V2;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f23798b2 = 1;

    /* renamed from: i1  reason: collision with root package name */
    private static final int f23799i1 = a.n.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f23800i2 = 2;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f23801v1 = 0;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f23802v2 = 3;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f23803w2 = 0;

    /* renamed from: w3  reason: collision with root package name */
    static final Property<View, Float> f23804w3;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f23805x1 = 1;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f23806x2 = 1;

    /* renamed from: y1  reason: collision with root package name */
    private static final int f23807y1 = 2;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f23808y2 = 2;
    /* access modifiers changed from: private */
    public int B;
    private final a C;
    @NonNull
    private final f D;
    @NonNull
    private final f E;
    private final f F;
    private final f G;
    private final int H;
    /* access modifiers changed from: private */
    public int I;
    /* access modifiers changed from: private */
    public int J;
    @NonNull
    private final CoordinatorLayout.c<ExtendedFloatingActionButton> K;
    /* access modifiers changed from: private */
    public boolean L;
    /* access modifiers changed from: private */
    public boolean M;
    private boolean P;
    @NonNull
    protected ColorStateList Q;
    /* access modifiers changed from: private */
    public int S;
    /* access modifiers changed from: private */
    public int W;

    /* renamed from: b1  reason: collision with root package name */
    private final int f23809b1;

    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {

        /* renamed from: k  reason: collision with root package name */
        private static final boolean f23810k = false;

        /* renamed from: l  reason: collision with root package name */
        private static final boolean f23811l = true;

        /* renamed from: f  reason: collision with root package name */
        private Rect f23812f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private l f23813g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private l f23814h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f23815i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f23816j;

        public ExtendedFloatingActionButtonBehavior() {
            this.f23815i = false;
            this.f23816j = true;
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.ExtendedFloatingActionButton_Behavior_Layout);
            this.f23815i = obtainStyledAttributes.getBoolean(a.o.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.f23816j = obtainStyledAttributes.getBoolean(a.o.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            obtainStyledAttributes.recycle();
        }

        private static boolean N(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.e) {
                return ((CoordinatorLayout.e) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private boolean U(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f23815i || this.f23816j) && ((CoordinatorLayout.e) extendedFloatingActionButton.getLayoutParams()).e() == view.getId();
        }

        private boolean W(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!U(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f23812f == null) {
                this.f23812f = new Rect();
            }
            Rect rect = this.f23812f;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                V(extendedFloatingActionButton);
                return true;
            }
            J(extendedFloatingActionButton);
            return true;
        }

        private boolean X(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!U(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((CoordinatorLayout.e) extendedFloatingActionButton.getLayoutParams()).topMargin) {
                V(extendedFloatingActionButton);
                return true;
            }
            J(extendedFloatingActionButton);
            return true;
        }

        /* access modifiers changed from: protected */
        public void J(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z10 = this.f23816j;
            extendedFloatingActionButton.N(z10 ? 3 : 0, z10 ? this.f23814h : this.f23813g);
        }

        /* renamed from: K */
        public boolean e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, @NonNull Rect rect) {
            return super.e(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        public boolean L() {
            return this.f23815i;
        }

        public boolean M() {
            return this.f23816j;
        }

        /* renamed from: O */
        public boolean l(CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                W(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            } else if (!N(view)) {
                return false;
            } else {
                X(view, extendedFloatingActionButton);
                return false;
            }
        }

        /* renamed from: P */
        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
            List<View> q10 = coordinatorLayout.q(extendedFloatingActionButton);
            int size = q10.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = q10.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (N(view) && X(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (W(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.K(extendedFloatingActionButton, i10);
            return true;
        }

        public void Q(boolean z10) {
            this.f23815i = z10;
        }

        public void R(boolean z10) {
            this.f23816j = z10;
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        public void S(@Nullable l lVar) {
            this.f23813g = lVar;
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        public void T(@Nullable l lVar) {
            this.f23814h = lVar;
        }

        /* access modifiers changed from: protected */
        public void V(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z10 = this.f23816j;
            extendedFloatingActionButton.N(z10 ? 2 : 1, z10 ? this.f23814h : this.f23813g);
        }

        public void k(@NonNull CoordinatorLayout.e eVar) {
            if (eVar.f8056h == 0) {
                eVar.f8056h = 80;
            }
        }
    }

    class a implements n {
        a() {
        }

        public ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(getWidth(), getHeight());
        }

        public int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        public int getWidth() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }
    }

    class b implements n {
        b() {
        }

        public ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        public int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.J;
        }

        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.I;
        }

        public int getWidth() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.I + ExtendedFloatingActionButton.this.J;
        }
    }

    class c implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f23819a;

        c(n nVar) {
            this.f23819a = nVar;
        }

        public ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.W == 0 ? -2 : ExtendedFloatingActionButton.this.W);
        }

        public int getHeight() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.W != -1) {
                return (ExtendedFloatingActionButton.this.W == 0 || ExtendedFloatingActionButton.this.W == -2) ? this.f23819a.getHeight() : ExtendedFloatingActionButton.this.W;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f23819a.getHeight();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.height == -2) {
                return this.f23819a.getHeight();
            }
            int i10 = 0;
            int paddingTop = view.getPaddingTop() + view.getPaddingBottom() + 0;
            if ((ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) != null) {
                i10 = 0 + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
            return (view.getHeight() - i10) - paddingTop;
        }

        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.J;
        }

        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.I;
        }

        public int getWidth() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f23819a.getWidth();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.width == -2) {
                return this.f23819a.getWidth();
            }
            int i10 = 0;
            int paddingLeft = view.getPaddingLeft() + view.getPaddingRight() + 0;
            if ((ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) != null) {
                i10 = 0 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }
            return (view.getWidth() - i10) - paddingLeft;
        }
    }

    class d implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f23821a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n f23822b;

        d(n nVar, n nVar2) {
            this.f23821a = nVar;
            this.f23822b = nVar2;
        }

        public ViewGroup.LayoutParams a() {
            int i10 = -2;
            int s10 = ExtendedFloatingActionButton.this.S == 0 ? -2 : ExtendedFloatingActionButton.this.S;
            if (ExtendedFloatingActionButton.this.W != 0) {
                i10 = ExtendedFloatingActionButton.this.W;
            }
            return new ViewGroup.LayoutParams(s10, i10);
        }

        public int getHeight() {
            return ExtendedFloatingActionButton.this.W == -1 ? this.f23821a.getHeight() : (ExtendedFloatingActionButton.this.W == 0 || ExtendedFloatingActionButton.this.W == -2) ? this.f23822b.getHeight() : ExtendedFloatingActionButton.this.W;
        }

        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.J;
        }

        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.I;
        }

        public int getWidth() {
            return ExtendedFloatingActionButton.this.S == -1 ? this.f23821a.getWidth() : (ExtendedFloatingActionButton.this.S == 0 || ExtendedFloatingActionButton.this.S == -2) ? this.f23822b.getWidth() : ExtendedFloatingActionButton.this.S;
        }
    }

    class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f23824a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f23825b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l f23826c;

        e(f fVar, l lVar) {
            this.f23825b = fVar;
            this.f23826c = lVar;
        }

        public void onAnimationCancel(Animator animator) {
            this.f23824a = true;
            this.f23825b.g();
        }

        public void onAnimationEnd(Animator animator) {
            this.f23825b.a();
            if (!this.f23824a) {
                this.f23825b.m(this.f23826c);
            }
        }

        public void onAnimationStart(Animator animator) {
            this.f23825b.onAnimationStart(animator);
            this.f23824a = false;
        }
    }

    class f extends Property<View, Float> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf((float) view.getLayoutParams().width);
        }

        /* renamed from: b */
        public void set(@NonNull View view, @NonNull Float f10) {
            view.getLayoutParams().width = f10.intValue();
            view.requestLayout();
        }
    }

    class g extends Property<View, Float> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf((float) view.getLayoutParams().height);
        }

        /* renamed from: b */
        public void set(@NonNull View view, @NonNull Float f10) {
            view.getLayoutParams().height = f10.intValue();
            view.requestLayout();
        }
    }

    class h extends Property<View, Float> {
        h(Class cls, String str) {
            super(cls, str);
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf((float) ViewCompat.k0(view));
        }

        /* renamed from: b */
        public void set(@NonNull View view, @NonNull Float f10) {
            ViewCompat.d2(view, f10.intValue(), view.getPaddingTop(), ViewCompat.j0(view), view.getPaddingBottom());
        }
    }

    class i extends Property<View, Float> {
        i(Class cls, String str) {
            super(cls, str);
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf((float) ViewCompat.j0(view));
        }

        /* renamed from: b */
        public void set(@NonNull View view, @NonNull Float f10) {
            ViewCompat.d2(view, ViewCompat.k0(view), view.getPaddingTop(), f10.intValue(), view.getPaddingBottom());
        }
    }

    class j extends b {

        /* renamed from: g  reason: collision with root package name */
        private final n f23828g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f23829h;

        j(a aVar, n nVar, boolean z10) {
            super(ExtendedFloatingActionButton.this, aVar);
            this.f23828g = nVar;
            this.f23829h = z10;
        }

        public void a() {
            super.a();
            boolean unused = ExtendedFloatingActionButton.this.M = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.f23828g.a().width;
                layoutParams.height = this.f23828g.a().height;
            }
        }

        public void c() {
            boolean unused = ExtendedFloatingActionButton.this.L = this.f23829h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams != null) {
                if (!this.f23829h) {
                    int unused2 = ExtendedFloatingActionButton.this.S = layoutParams.width;
                    int unused3 = ExtendedFloatingActionButton.this.W = layoutParams.height;
                }
                layoutParams.width = this.f23828g.a().width;
                layoutParams.height = this.f23828g.a().height;
                ViewCompat.d2(ExtendedFloatingActionButton.this, this.f23828g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f23828g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
                ExtendedFloatingActionButton.this.requestLayout();
            }
        }

        public boolean e() {
            return this.f23829h == ExtendedFloatingActionButton.this.L || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        public int h() {
            return this.f23829h ? a.b.mtrl_extended_fab_change_size_expand_motion_spec : a.b.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @NonNull
        public AnimatorSet k() {
            com.google.android.material.animation.i b10 = b();
            if (b10.j("width")) {
                PropertyValuesHolder[] g10 = b10.g("width");
                g10[0].setFloatValues(new float[]{(float) ExtendedFloatingActionButton.this.getWidth(), (float) this.f23828g.getWidth()});
                b10.l("width", g10);
            }
            if (b10.j("height")) {
                PropertyValuesHolder[] g11 = b10.g("height");
                g11[0].setFloatValues(new float[]{(float) ExtendedFloatingActionButton.this.getHeight(), (float) this.f23828g.getHeight()});
                b10.l("height", g11);
            }
            if (b10.j("paddingStart")) {
                PropertyValuesHolder[] g12 = b10.g("paddingStart");
                g12[0].setFloatValues(new float[]{(float) ViewCompat.k0(ExtendedFloatingActionButton.this), (float) this.f23828g.getPaddingStart()});
                b10.l("paddingStart", g12);
            }
            if (b10.j("paddingEnd")) {
                PropertyValuesHolder[] g13 = b10.g("paddingEnd");
                g13[0].setFloatValues(new float[]{(float) ViewCompat.j0(ExtendedFloatingActionButton.this), (float) this.f23828g.getPaddingEnd()});
                b10.l("paddingEnd", g13);
            }
            if (b10.j("labelOpacity")) {
                PropertyValuesHolder[] g14 = b10.g("labelOpacity");
                boolean z10 = this.f23829h;
                float f10 = 0.0f;
                float f11 = z10 ? 0.0f : 1.0f;
                if (z10) {
                    f10 = 1.0f;
                }
                g14[0].setFloatValues(new float[]{f11, f10});
                b10.l("labelOpacity", g14);
            }
            return super.o(b10);
        }

        public void m(@Nullable l lVar) {
            if (lVar != null) {
                if (this.f23829h) {
                    lVar.a(ExtendedFloatingActionButton.this);
                } else {
                    lVar.d(ExtendedFloatingActionButton.this);
                }
            }
        }

        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            boolean unused = ExtendedFloatingActionButton.this.L = this.f23829h;
            boolean unused2 = ExtendedFloatingActionButton.this.M = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    class k extends b {

        /* renamed from: g  reason: collision with root package name */
        private boolean f23831g;

        public k(a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        public void a() {
            super.a();
            int unused = ExtendedFloatingActionButton.this.B = 0;
            if (!this.f23831g) {
                ExtendedFloatingActionButton.this.setVisibility(8);
            }
        }

        public void c() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        public boolean e() {
            return ExtendedFloatingActionButton.this.L();
        }

        public void g() {
            super.g();
            this.f23831g = true;
        }

        public int h() {
            return a.b.mtrl_extended_fab_hide_motion_spec;
        }

        public void m(@Nullable l lVar) {
            if (lVar != null) {
                lVar.b(ExtendedFloatingActionButton.this);
            }
        }

        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f23831g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            int unused = ExtendedFloatingActionButton.this.B = 1;
        }
    }

    public static abstract class l {
        public void a(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void b(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void c(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void d(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }
    }

    class m extends b {
        public m(a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        public void a() {
            super.a();
            int unused = ExtendedFloatingActionButton.this.B = 0;
        }

        public void c() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        public boolean e() {
            return ExtendedFloatingActionButton.this.M();
        }

        public int h() {
            return a.b.mtrl_extended_fab_show_motion_spec;
        }

        public void m(@Nullable l lVar) {
            if (lVar != null) {
                lVar.c(ExtendedFloatingActionButton.this);
            }
        }

        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            int unused = ExtendedFloatingActionButton.this.B = 2;
        }
    }

    interface n {
        ViewGroup.LayoutParams a();

        int getHeight();

        int getPaddingEnd();

        int getPaddingStart();

        int getWidth();
    }

    static {
        Class<Float> cls = Float.class;
        O2 = new f(cls, "width");
        V2 = new g(cls, "height");
        f23804w3 = new h(cls, "paddingStart");
        E3 = new i(cls, "paddingEnd");
    }

    public ExtendedFloatingActionButton(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.extendedFloatingActionButtonStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ExtendedFloatingActionButton(@androidx.annotation.NonNull android.content.Context r17, @androidx.annotation.Nullable android.util.AttributeSet r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r7 = r18
            r8 = r19
            int r9 = f23799i1
            r1 = r17
            android.content.Context r1 = d3.a.c(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            r10 = 0
            r0.B = r10
            com.google.android.material.floatingactionbutton.a r1 = new com.google.android.material.floatingactionbutton.a
            r1.<init>()
            r0.C = r1
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$m r11 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$m
            r11.<init>(r1)
            r0.F = r11
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k r12 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k
            r12.<init>(r1)
            r0.G = r12
            r13 = 1
            r0.L = r13
            r0.M = r10
            r0.P = r10
            android.content.Context r14 = r16.getContext()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior r1 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior
            r1.<init>(r14, r7)
            r0.K = r1
            int[] r3 = v2.a.o.ExtendedFloatingActionButton
            int[] r6 = new int[r10]
            r1 = r14
            r2 = r18
            r4 = r19
            r5 = r9
            android.content.res.TypedArray r1 = com.google.android.material.internal.b0.k(r1, r2, r3, r4, r5, r6)
            int r2 = v2.a.o.ExtendedFloatingActionButton_showMotionSpec
            com.google.android.material.animation.i r2 = com.google.android.material.animation.i.c(r14, r1, r2)
            int r3 = v2.a.o.ExtendedFloatingActionButton_hideMotionSpec
            com.google.android.material.animation.i r3 = com.google.android.material.animation.i.c(r14, r1, r3)
            int r4 = v2.a.o.ExtendedFloatingActionButton_extendMotionSpec
            com.google.android.material.animation.i r4 = com.google.android.material.animation.i.c(r14, r1, r4)
            int r5 = v2.a.o.ExtendedFloatingActionButton_shrinkMotionSpec
            com.google.android.material.animation.i r5 = com.google.android.material.animation.i.c(r14, r1, r5)
            int r6 = v2.a.o.ExtendedFloatingActionButton_collapsedSize
            r15 = -1
            int r6 = r1.getDimensionPixelSize(r6, r15)
            r0.H = r6
            int r6 = v2.a.o.ExtendedFloatingActionButton_extendStrategy
            int r6 = r1.getInt(r6, r13)
            r0.f23809b1 = r6
            int r15 = androidx.core.view.ViewCompat.k0(r16)
            r0.I = r15
            int r15 = androidx.core.view.ViewCompat.j0(r16)
            r0.J = r15
            com.google.android.material.floatingactionbutton.a r15 = new com.google.android.material.floatingactionbutton.a
            r15.<init>()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j r10 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$n r6 = r0.H(r6)
            r10.<init>(r15, r6, r13)
            r0.E = r10
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j r6 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a r13 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a
            r13.<init>()
            r7 = 0
            r6.<init>(r15, r13, r7)
            r0.D = r6
            r11.j(r2)
            r12.j(r3)
            r10.j(r4)
            r6.j(r5)
            r1.recycle()
            com.google.android.material.shape.d r1 = com.google.android.material.shape.n.f24734m
            r2 = r18
            com.google.android.material.shape.n$b r1 = com.google.android.material.shape.n.g(r14, r2, r8, r9, r1)
            com.google.android.material.shape.n r1 = r1.m()
            r0.setShapeAppearanceModel(r1)
            r16.S()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private n H(int i10) {
        b bVar = new b();
        c cVar = new c(bVar);
        return i10 != 1 ? i10 != 2 ? new d(cVar, bVar) : cVar : bVar;
    }

    /* access modifiers changed from: private */
    public boolean L() {
        return getVisibility() == 0 ? this.B == 1 : this.B != 2;
    }

    /* access modifiers changed from: private */
    public boolean M() {
        return getVisibility() != 0 ? this.B == 2 : this.B != 1;
    }

    /* access modifiers changed from: private */
    public void N(int i10, @Nullable l lVar) {
        f fVar;
        int i11;
        if (i10 == 0) {
            fVar = this.F;
        } else if (i10 == 1) {
            fVar = this.G;
        } else if (i10 == 2) {
            fVar = this.D;
        } else if (i10 == 3) {
            fVar = this.E;
        } else {
            throw new IllegalStateException("Unknown strategy type: " + i10);
        }
        if (!fVar.e()) {
            if (!T()) {
                fVar.c();
                fVar.m(lVar);
                return;
            }
            if (i10 == 2) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null) {
                    this.S = layoutParams.width;
                    i11 = layoutParams.height;
                } else {
                    this.S = getWidth();
                    i11 = getHeight();
                }
                this.W = i11;
            }
            measure(0, 0);
            AnimatorSet k10 = fVar.k();
            k10.addListener(new e(fVar, lVar));
            for (Animator.AnimatorListener addListener : fVar.l()) {
                k10.addListener(addListener);
            }
            k10.start();
        }
    }

    private void S() {
        this.Q = getTextColors();
    }

    private boolean T() {
        return (ViewCompat.U0(this) || (!M() && this.P)) && !isInEditMode();
    }

    public void B(@NonNull Animator.AnimatorListener animatorListener) {
        this.E.i(animatorListener);
    }

    public void C(@NonNull Animator.AnimatorListener animatorListener) {
        this.G.i(animatorListener);
    }

    public void D(@NonNull Animator.AnimatorListener animatorListener) {
        this.F.i(animatorListener);
    }

    public void E(@NonNull Animator.AnimatorListener animatorListener) {
        this.D.i(animatorListener);
    }

    public void F() {
        N(3, (l) null);
    }

    public void G(@NonNull l lVar) {
        N(3, lVar);
    }

    public void I() {
        N(1, (l) null);
    }

    public void J(@NonNull l lVar) {
        N(1, lVar);
    }

    public final boolean K() {
        return this.L;
    }

    public void O(@NonNull Animator.AnimatorListener animatorListener) {
        this.E.f(animatorListener);
    }

    public void P(@NonNull Animator.AnimatorListener animatorListener) {
        this.G.f(animatorListener);
    }

    public void Q(@NonNull Animator.AnimatorListener animatorListener) {
        this.F.f(animatorListener);
    }

    public void R(@NonNull Animator.AnimatorListener animatorListener) {
        this.D.f(animatorListener);
    }

    public void U() {
        N(0, (l) null);
    }

    public void V(@NonNull l lVar) {
        N(0, lVar);
    }

    public void W() {
        N(2, (l) null);
    }

    public void X(@NonNull l lVar) {
        N(2, lVar);
    }

    /* access modifiers changed from: protected */
    public void Y(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @NonNull
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.K;
    }

    /* access modifiers changed from: package-private */
    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public int getCollapsedSize() {
        int i10 = this.H;
        return i10 < 0 ? (Math.min(ViewCompat.k0(this), ViewCompat.j0(this)) * 2) + getIconSize() : i10;
    }

    @Nullable
    public com.google.android.material.animation.i getExtendMotionSpec() {
        return this.E.d();
    }

    @Nullable
    public com.google.android.material.animation.i getHideMotionSpec() {
        return this.G.d();
    }

    @Nullable
    public com.google.android.material.animation.i getShowMotionSpec() {
        return this.F.d();
    }

    @Nullable
    public com.google.android.material.animation.i getShrinkMotionSpec() {
        return this.D.d();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.L && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.L = false;
            this.D.c();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.P = z10;
    }

    public void setExtendMotionSpec(@Nullable com.google.android.material.animation.i iVar) {
        this.E.j(iVar);
    }

    public void setExtendMotionSpecResource(@AnimatorRes int i10) {
        setExtendMotionSpec(com.google.android.material.animation.i.d(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.L != z10) {
            f fVar = z10 ? this.E : this.D;
            if (!fVar.e()) {
                fVar.c();
            }
        }
    }

    public void setHideMotionSpec(@Nullable com.google.android.material.animation.i iVar) {
        this.G.j(iVar);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i10) {
        setHideMotionSpec(com.google.android.material.animation.i.d(getContext(), i10));
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (this.L && !this.M) {
            this.I = ViewCompat.k0(this);
            this.J = ViewCompat.j0(this);
        }
    }

    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (this.L && !this.M) {
            this.I = i10;
            this.J = i12;
        }
    }

    public void setShowMotionSpec(@Nullable com.google.android.material.animation.i iVar) {
        this.F.j(iVar);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i10) {
        setShowMotionSpec(com.google.android.material.animation.i.d(getContext(), i10));
    }

    public void setShrinkMotionSpec(@Nullable com.google.android.material.animation.i iVar) {
        this.D.j(iVar);
    }

    public void setShrinkMotionSpecResource(@AnimatorRes int i10) {
        setShrinkMotionSpec(com.google.android.material.animation.i.d(getContext(), i10));
    }

    public void setTextColor(int i10) {
        super.setTextColor(i10);
        S();
    }

    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        S();
    }
}
