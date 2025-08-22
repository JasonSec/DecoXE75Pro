package com.google.android.material.navigation;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.j1;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.s1;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.badge.BadgeDrawable;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class NavigationBarItemView extends FrameLayout implements n.a {
    private static final int E = -1;
    private static final int[] F = {16842912};
    private static final d G = new d((a) null);
    private static final d H = new e((a) null);
    private int A = 0;
    private boolean B = false;
    private int C = 0;
    @Nullable
    private BadgeDrawable D;

    /* renamed from: a  reason: collision with root package name */
    private boolean f24202a = false;

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f24203b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    Drawable f24204c;

    /* renamed from: d  reason: collision with root package name */
    private int f24205d;

    /* renamed from: e  reason: collision with root package name */
    private int f24206e;

    /* renamed from: f  reason: collision with root package name */
    private float f24207f;

    /* renamed from: g  reason: collision with root package name */
    private float f24208g;

    /* renamed from: h  reason: collision with root package name */
    private float f24209h;

    /* renamed from: i  reason: collision with root package name */
    private int f24210i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f24211j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final FrameLayout f24212k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private final View f24213l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f24214m;

    /* renamed from: n  reason: collision with root package name */
    private final ViewGroup f24215n;

    /* renamed from: o  reason: collision with root package name */
    private final TextView f24216o;

    /* renamed from: p  reason: collision with root package name */
    private final TextView f24217p;

    /* renamed from: q  reason: collision with root package name */
    private int f24218q = -1;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private i f24219r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private ColorStateList f24220s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private Drawable f24221t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private Drawable f24222u;

    /* renamed from: v  reason: collision with root package name */
    private ValueAnimator f24223v;

    /* renamed from: w  reason: collision with root package name */
    private d f24224w = G;

    /* renamed from: x  reason: collision with root package name */
    private float f24225x = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    private boolean f24226y = false;

    /* renamed from: z  reason: collision with root package name */
    private int f24227z = 0;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (NavigationBarItemView.this.f24214m.getVisibility() == 0) {
                NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                navigationBarItemView.x(navigationBarItemView.f24214m);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f24229a;

        b(int i10) {
            this.f24229a = i10;
        }

        public void run() {
            NavigationBarItemView.this.y(this.f24229a);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f24231a;

        c(float f10) {
            this.f24231a = f10;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            NavigationBarItemView.this.r(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f24231a);
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        private static final float f24233a = 0.4f;

        /* renamed from: b  reason: collision with root package name */
        private static final float f24234b = 1.0f;

        /* renamed from: c  reason: collision with root package name */
        private static final float f24235c = 0.2f;

        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        /* access modifiers changed from: protected */
        public float a(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
            int i10 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
            return com.google.android.material.animation.b.b(0.0f, 1.0f, i10 == 0 ? 0.8f : 0.0f, i10 == 0 ? 1.0f : 0.2f, f10);
        }

        /* access modifiers changed from: protected */
        public float b(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
            return com.google.android.material.animation.b.a(0.4f, 1.0f, f10);
        }

        /* access modifiers changed from: protected */
        public float c(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
            return 1.0f;
        }

        public void d(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, @NonNull View view) {
            view.setScaleX(b(f10, f11));
            view.setScaleY(c(f10, f11));
            view.setAlpha(a(f10, f11));
        }
    }

    private static class e extends d {
        private e() {
            super((a) null);
        }

        /* synthetic */ e(a aVar) {
            this();
        }

        /* access modifiers changed from: protected */
        public float c(float f10, float f11) {
            return b(f10, f11);
        }
    }

    public NavigationBarItemView(@NonNull Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getItemLayoutResId(), this, true);
        this.f24212k = (FrameLayout) findViewById(a.h.navigation_bar_item_icon_container);
        this.f24213l = findViewById(a.h.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(a.h.navigation_bar_item_icon_view);
        this.f24214m = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(a.h.navigation_bar_item_labels_group);
        this.f24215n = viewGroup;
        TextView textView = (TextView) findViewById(a.h.navigation_bar_item_small_label_view);
        this.f24216o = textView;
        TextView textView2 = (TextView) findViewById(a.h.navigation_bar_item_large_label_view);
        this.f24217p = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f24205d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f24206e = viewGroup.getPaddingBottom();
        ViewCompat.R1(textView, 2);
        ViewCompat.R1(textView2, 2);
        setFocusable(true);
        h(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    private static void A(@NonNull View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f24212k;
        return frameLayout != null ? frameLayout : this.f24214m;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < indexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        BadgeDrawable badgeDrawable = this.D;
        int minimumHeight = badgeDrawable != null ? badgeDrawable.getMinimumHeight() / 2 : 0;
        return Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + this.f24214m.getMeasuredWidth() + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        BadgeDrawable badgeDrawable = this.D;
        int minimumWidth = badgeDrawable == null ? 0 : badgeDrawable.getMinimumWidth() - this.D.q();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f24214m.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private void h(float f10, float f11) {
        this.f24207f = f10 - f11;
        this.f24208g = (f11 * 1.0f) / f10;
        this.f24209h = (f10 * 1.0f) / f11;
    }

    private static Drawable j(@NonNull ColorStateList colorStateList) {
        return new RippleDrawable(com.google.android.material.ripple.b.a(colorStateList), (Drawable) null, (Drawable) null);
    }

    @Nullable
    private FrameLayout k(View view) {
        ImageView imageView = this.f24214m;
        if (view != imageView || !com.google.android.material.badge.a.f22749a) {
            return null;
        }
        return (FrameLayout) imageView.getParent();
    }

    private boolean l() {
        return this.D != null;
    }

    private boolean m() {
        return this.B && this.f24210i == 2;
    }

    private void n(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (!this.f24226y || !this.f24202a || !ViewCompat.O0(this)) {
            r(f10, f10);
            return;
        }
        ValueAnimator valueAnimator = this.f24223v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f24223v = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f24225x, f10});
        this.f24223v = ofFloat;
        ofFloat.addUpdateListener(new c(f10));
        this.f24223v.setInterpolator(c3.a.g(getContext(), a.c.motionEasingEmphasizedInterpolator, com.google.android.material.animation.b.f22512b));
        this.f24223v.setDuration((long) c3.a.f(getContext(), a.c.motionDurationLong2, getResources().getInteger(a.i.material_motion_duration_long_1)));
        this.f24223v.start();
    }

    private void o() {
        i iVar = this.f24219r;
        if (iVar != null) {
            setChecked(iVar.isChecked());
        }
    }

    private void p() {
        Drawable drawable = this.f24204c;
        RippleDrawable rippleDrawable = null;
        boolean z10 = true;
        if (this.f24203b != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f24226y && getActiveIndicatorDrawable() != null && this.f24212k != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(this.f24203b), (Drawable) null, activeIndicatorDrawable);
                z10 = false;
            } else if (drawable == null) {
                drawable = j(this.f24203b);
            }
        }
        FrameLayout frameLayout = this.f24212k;
        if (frameLayout != null) {
            ViewCompat.I1(frameLayout, rippleDrawable);
        }
        ViewCompat.I1(this, drawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z10);
        }
    }

    /* access modifiers changed from: private */
    public void r(@FloatRange(from = 0.0d, to = 1.0d) float f10, float f11) {
        View view = this.f24213l;
        if (view != null) {
            this.f24224w.d(f10, f11, view);
        }
        this.f24225x = f10;
    }

    private static void s(TextView textView, @StyleRes int i10) {
        TextViewCompat.E(textView, i10);
        int h10 = com.google.android.material.resources.c.h(textView.getContext(), i10, 0);
        if (h10 != 0) {
            textView.setTextSize(0, (float) h10);
        }
    }

    private static void t(@NonNull View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    private static void u(@NonNull View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    private void v(@Nullable View view) {
        if (l() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.badge.a.d(this.D, view, k(view));
        }
    }

    private void w(@Nullable View view) {
        if (l()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.a.j(this.D, view);
            }
            this.D = null;
        }
    }

    /* access modifiers changed from: private */
    public void x(View view) {
        if (l()) {
            com.google.android.material.badge.a.m(this.D, view, k(view));
        }
    }

    /* access modifiers changed from: private */
    public void y(int i10) {
        if (this.f24213l != null) {
            int min = Math.min(this.f24227z, i10 - (this.C * 2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f24213l.getLayoutParams();
            layoutParams.height = m() ? min : this.A;
            layoutParams.width = min;
            this.f24213l.setLayoutParams(layoutParams);
        }
    }

    private void z() {
        this.f24224w = m() ? H : G;
    }

    public void d(@NonNull i iVar, int i10) {
        this.f24219r = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitle());
        setId(iVar.getItemId());
        if (!TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(iVar.getContentDescription());
        }
        j1.a(this, !TextUtils.isEmpty(iVar.getTooltipText()) ? iVar.getTooltipText() : iVar.getTitle());
        setVisibility(iVar.isVisible() ? 0 : 8);
        this.f24202a = true;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f24212k;
        if (frameLayout != null && this.f24226y) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return true;
    }

    @Nullable
    public Drawable getActiveIndicatorDrawable() {
        View view = this.f24213l;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    @Nullable
    public BadgeDrawable getBadge() {
        return this.D;
    }

    /* access modifiers changed from: protected */
    @DrawableRes
    public int getItemBackgroundResId() {
        return a.g.mtrl_navigation_bar_item_background;
    }

    @Nullable
    public i getItemData() {
        return this.f24219r;
    }

    /* access modifiers changed from: protected */
    @DimenRes
    public int getItemDefaultMarginResId() {
        return a.f.mtrl_navigation_bar_item_default_margin;
    }

    /* access modifiers changed from: protected */
    @LayoutRes
    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f24218q;
    }

    /* access modifiers changed from: protected */
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f24215n.getLayoutParams();
        return getSuggestedIconHeight() + layoutParams.topMargin + this.f24215n.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    /* access modifiers changed from: protected */
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f24215n.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f24215n.getMeasuredWidth() + layoutParams.rightMargin);
    }

    /* access modifiers changed from: package-private */
    public void i() {
        q();
        this.f24219r = null;
        this.f24225x = 0.0f;
        this.f24202a = false;
    }

    @NonNull
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        i iVar = this.f24219r;
        if (iVar != null && iVar.isCheckable() && this.f24219r.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, F);
        }
        return onCreateDrawableState;
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        BadgeDrawable badgeDrawable = this.D;
        if (badgeDrawable != null && badgeDrawable.isVisible()) {
            CharSequence title = this.f24219r.getTitle();
            if (!TextUtils.isEmpty(this.f24219r.getContentDescription())) {
                title = this.f24219r.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(title + ", " + this.D.o());
        }
        f0 c22 = f0.c2(accessibilityNodeInfo);
        c22.c1(f0.d.h(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            c22.a1(false);
            c22.N0(f0.a.f9726j);
        }
        c22.G1(getResources().getString(a.m.item_view_role_description));
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new b(i10));
    }

    /* access modifiers changed from: package-private */
    public void q() {
        w(this.f24214m);
    }

    public void setActiveIndicatorDrawable(@Nullable Drawable drawable) {
        View view = this.f24213l;
        if (view != null) {
            view.setBackgroundDrawable(drawable);
            p();
        }
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f24226y = z10;
        p();
        View view = this.f24213l;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.A = i10;
        y(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(@Px int i10) {
        this.C = i10;
        y(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.B = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f24227z = i10;
        y(getWidth());
    }

    /* access modifiers changed from: package-private */
    public void setBadge(@NonNull BadgeDrawable badgeDrawable) {
        if (this.D != badgeDrawable) {
            if (l() && this.f24214m != null) {
                Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
                w(this.f24214m);
            }
            this.D = badgeDrawable;
            ImageView imageView = this.f24214m;
            if (imageView != null) {
                v(imageView);
            }
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0067, code lost:
        if (r9 != false) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0084, code lost:
        u(getIconOrContainer(), r8.f24205d, 49);
        r1 = r8.f24217p;
        r2 = r8.f24209h;
        t(r1, r2, r2, 4);
        t(r8.f24216o, 1.0f, 1.0f, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00a0, code lost:
        if (r9 != false) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00a2, code lost:
        u(r0, r1, 49);
        A(r8.f24215n, r8.f24206e);
        r8.f24217p.setVisibility(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00b2, code lost:
        u(r0, r1, 17);
        A(r8.f24215n, 0);
        r8.f24217p.setVisibility(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00bf, code lost:
        r8.f24216o.setVisibility(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00cf, code lost:
        if (r9 != false) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00d9, code lost:
        if (r9 != false) goto L_0x0069;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setChecked(boolean r9) {
        /*
            r8 = this;
            android.widget.TextView r0 = r8.f24217p
            int r1 = r0.getWidth()
            r2 = 2
            int r1 = r1 / r2
            float r1 = (float) r1
            r0.setPivotX(r1)
            android.widget.TextView r0 = r8.f24217p
            int r1 = r0.getBaseline()
            float r1 = (float) r1
            r0.setPivotY(r1)
            android.widget.TextView r0 = r8.f24216o
            int r1 = r0.getWidth()
            int r1 = r1 / r2
            float r1 = (float) r1
            r0.setPivotX(r1)
            android.widget.TextView r0 = r8.f24216o
            int r1 = r0.getBaseline()
            float r1 = (float) r1
            r0.setPivotY(r1)
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r9 == 0) goto L_0x0031
            r1 = r0
            goto L_0x0032
        L_0x0031:
            r1 = 0
        L_0x0032:
            r8.n(r1)
            int r1 = r8.f24210i
            r3 = -1
            r4 = 17
            r5 = 49
            r6 = 4
            r7 = 0
            if (r1 == r3) goto L_0x00c5
            if (r1 == 0) goto L_0x009a
            r3 = 1
            if (r1 == r3) goto L_0x0060
            if (r1 == r2) goto L_0x0049
            goto L_0x00dc
        L_0x0049:
            android.view.View r0 = r8.getIconOrContainer()
            int r1 = r8.f24205d
            u(r0, r1, r4)
            android.widget.TextView r0 = r8.f24217p
            r1 = 8
            r0.setVisibility(r1)
            android.widget.TextView r0 = r8.f24216o
            r0.setVisibility(r1)
            goto L_0x00dc
        L_0x0060:
            android.view.ViewGroup r1 = r8.f24215n
            int r2 = r8.f24206e
            A(r1, r2)
            if (r9 == 0) goto L_0x0084
        L_0x0069:
            android.view.View r1 = r8.getIconOrContainer()
            int r2 = r8.f24205d
            float r2 = (float) r2
            float r3 = r8.f24207f
            float r2 = r2 + r3
            int r2 = (int) r2
            u(r1, r2, r5)
            android.widget.TextView r1 = r8.f24217p
            t(r1, r0, r0, r7)
            android.widget.TextView r0 = r8.f24216o
            float r1 = r8.f24208g
            t(r0, r1, r1, r6)
            goto L_0x00dc
        L_0x0084:
            android.view.View r1 = r8.getIconOrContainer()
            int r2 = r8.f24205d
            u(r1, r2, r5)
            android.widget.TextView r1 = r8.f24217p
            float r2 = r8.f24209h
            t(r1, r2, r2, r6)
            android.widget.TextView r1 = r8.f24216o
            t(r1, r0, r0, r7)
            goto L_0x00dc
        L_0x009a:
            android.view.View r0 = r8.getIconOrContainer()
            int r1 = r8.f24205d
            if (r9 == 0) goto L_0x00b2
        L_0x00a2:
            u(r0, r1, r5)
            android.view.ViewGroup r0 = r8.f24215n
            int r1 = r8.f24206e
            A(r0, r1)
            android.widget.TextView r0 = r8.f24217p
            r0.setVisibility(r7)
            goto L_0x00bf
        L_0x00b2:
            u(r0, r1, r4)
            android.view.ViewGroup r0 = r8.f24215n
            A(r0, r7)
            android.widget.TextView r0 = r8.f24217p
            r0.setVisibility(r6)
        L_0x00bf:
            android.widget.TextView r0 = r8.f24216o
            r0.setVisibility(r6)
            goto L_0x00dc
        L_0x00c5:
            boolean r1 = r8.f24211j
            if (r1 == 0) goto L_0x00d2
            android.view.View r0 = r8.getIconOrContainer()
            int r1 = r8.f24205d
            if (r9 == 0) goto L_0x00b2
            goto L_0x00a2
        L_0x00d2:
            android.view.ViewGroup r1 = r8.f24215n
            int r2 = r8.f24206e
            A(r1, r2)
            if (r9 == 0) goto L_0x0084
            goto L_0x0069
        L_0x00dc:
            r8.refreshDrawableState()
            r8.setSelected(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationBarItemView.setChecked(boolean):void");
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f24216o.setEnabled(z10);
        this.f24217p.setEnabled(z10);
        this.f24214m.setEnabled(z10);
        ViewCompat.g2(this, z10 ? s1.c(getContext(), 1002) : null);
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != this.f24221t) {
            this.f24221t = drawable;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = androidx.core.graphics.drawable.d.r(drawable).mutate();
                this.f24222u = drawable;
                ColorStateList colorStateList = this.f24220s;
                if (colorStateList != null) {
                    androidx.core.graphics.drawable.d.o(drawable, colorStateList);
                }
            }
            this.f24214m.setImageDrawable(drawable);
        }
    }

    public void setIconSize(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f24214m.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.f24214m.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        this.f24220s = colorStateList;
        if (this.f24219r != null && (drawable = this.f24222u) != null) {
            androidx.core.graphics.drawable.d.o(drawable, colorStateList);
            this.f24222u.invalidateSelf();
        }
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : ContextCompat.getDrawable(getContext(), i10));
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        if (!(drawable == null || drawable.getConstantState() == null)) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f24204c = drawable;
        p();
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f24206e != i10) {
            this.f24206e = i10;
            o();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f24205d != i10) {
            this.f24205d = i10;
            o();
        }
    }

    public void setItemPosition(int i10) {
        this.f24218q = i10;
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.f24203b = colorStateList;
        p();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f24210i != i10) {
            this.f24210i = i10;
            z();
            y(getWidth());
            o();
        }
    }

    public void setShifting(boolean z10) {
        if (this.f24211j != z10) {
            this.f24211j = z10;
            o();
        }
    }

    public void setShortcut(boolean z10, char c10) {
    }

    public void setTextAppearanceActive(@StyleRes int i10) {
        s(this.f24217p, i10);
        h(this.f24216o.getTextSize(), this.f24217p.getTextSize());
        TextView textView = this.f24217p;
        textView.setTypeface(textView.getTypeface(), 1);
    }

    public void setTextAppearanceInactive(@StyleRes int i10) {
        s(this.f24216o, i10);
        h(this.f24216o.getTextSize(), this.f24217p.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f24216o.setTextColor(colorStateList);
            this.f24217p.setTextColor(colorStateList);
        }
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f24216o.setText(charSequence);
        this.f24217p.setText(charSequence);
        i iVar = this.f24219r;
        if (iVar == null || TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        i iVar2 = this.f24219r;
        if (iVar2 != null && !TextUtils.isEmpty(iVar2.getTooltipText())) {
            charSequence = this.f24219r.getTooltipText();
        }
        j1.a(this, charSequence);
    }
}
