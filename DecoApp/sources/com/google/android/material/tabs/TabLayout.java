package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.j1;
import androidx.core.util.q;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.d0;
import androidx.core.view.i0;
import androidx.core.view.s1;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.j;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import v2.a;

@ViewPager.DecorView
public class TabLayout extends HorizontalScrollView {
    private static final q.a<g> E3 = new q.c(16);
    public static final int E4 = 0;
    public static final int G5 = 0;
    public static final int G6 = 0;
    private static final String M3 = "TabLayout";
    public static final int M4 = 1;
    public static final int M5 = 1;
    private static final int O2 = -1;
    public static final int P7 = 1;
    public static final int P9 = 0;
    public static final int S4 = 2;
    public static final int S7 = 2;
    private static final int V2 = 300;

    /* renamed from: ad  reason: collision with root package name */
    public static final int f25046ad = 1;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f25047b2 = a.n.Widget_Design_TabLayout;

    /* renamed from: cc  reason: collision with root package name */
    public static final int f25048cc = 2;

    /* renamed from: dc  reason: collision with root package name */
    public static final int f25049dc = 3;

    /* renamed from: ed  reason: collision with root package name */
    public static final int f25050ed = 2;
    @Dimension(unit = 0)

    /* renamed from: i2  reason: collision with root package name */
    private static final int f25051i2 = 72;

    /* renamed from: pc  reason: collision with root package name */
    public static final int f25052pc = 0;

    /* renamed from: sa  reason: collision with root package name */
    public static final int f25053sa = 1;
    @Dimension(unit = 0)

    /* renamed from: v2  reason: collision with root package name */
    static final int f25054v2 = 8;
    @Dimension(unit = 0)

    /* renamed from: w2  reason: collision with root package name */
    private static final int f25055w2 = 48;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f25056w3 = -1;
    @Dimension(unit = 0)

    /* renamed from: x2  reason: collision with root package name */
    private static final int f25057x2 = 56;
    @Dimension(unit = 0)

    /* renamed from: y2  reason: collision with root package name */
    static final int f25058y2 = 16;
    int A;
    int B;
    int C;
    int D;
    boolean E;
    boolean F;
    int G;
    int H;
    boolean I;
    /* access modifiers changed from: private */
    public c J;
    /* access modifiers changed from: private */
    public final TimeInterpolator K;
    @Nullable
    private c L;
    private final ArrayList<c> M;
    @Nullable
    private c P;
    private ValueAnimator Q;
    @Nullable
    ViewPager S;
    private final q.a<TabView> V1;
    @Nullable
    private androidx.viewpager.widget.a W;

    /* renamed from: a  reason: collision with root package name */
    int f25059a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<g> f25060b;

    /* renamed from: b1  reason: collision with root package name */
    private DataSetObserver f25061b1;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private g f25062c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final f f25063d;

    /* renamed from: e  reason: collision with root package name */
    int f25064e;

    /* renamed from: f  reason: collision with root package name */
    int f25065f;

    /* renamed from: g  reason: collision with root package name */
    int f25066g;

    /* renamed from: h  reason: collision with root package name */
    int f25067h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final int f25068i;

    /* renamed from: i1  reason: collision with root package name */
    private h f25069i1;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final int f25070j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f25071k;

    /* renamed from: l  reason: collision with root package name */
    ColorStateList f25072l;

    /* renamed from: m  reason: collision with root package name */
    ColorStateList f25073m;

    /* renamed from: n  reason: collision with root package name */
    ColorStateList f25074n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    Drawable f25075o;

    /* renamed from: p  reason: collision with root package name */
    private int f25076p;

    /* renamed from: q  reason: collision with root package name */
    PorterDuff.Mode f25077q;

    /* renamed from: r  reason: collision with root package name */
    float f25078r;

    /* renamed from: s  reason: collision with root package name */
    float f25079s;

    /* renamed from: t  reason: collision with root package name */
    float f25080t;

    /* renamed from: u  reason: collision with root package name */
    final int f25081u;

    /* renamed from: v  reason: collision with root package name */
    int f25082v;

    /* renamed from: v1  reason: collision with root package name */
    private b f25083v1;

    /* renamed from: w  reason: collision with root package name */
    private final int f25084w;

    /* renamed from: x  reason: collision with root package name */
    private final int f25085x;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f25086x1;

    /* renamed from: y  reason: collision with root package name */
    private final int f25087y;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public int f25088y1;

    /* renamed from: z  reason: collision with root package name */
    private int f25089z;

    public @interface LabelVisibility {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TabGravity {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TabIndicatorAnimationMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TabIndicatorGravity {
    }

    public final class TabView extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        private g f25090a;

        /* renamed from: b  reason: collision with root package name */
        private TextView f25091b;

        /* renamed from: c  reason: collision with root package name */
        private ImageView f25092c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private View f25093d;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public BadgeDrawable f25094e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private View f25095f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private TextView f25096g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private ImageView f25097h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        private Drawable f25098i;

        /* renamed from: j  reason: collision with root package name */
        private int f25099j = 2;

        class a implements View.OnLayoutChangeListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f25101a;

            a(View view) {
                this.f25101a = view;
            }

            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                if (this.f25101a.getVisibility() == 0) {
                    TabView.this.w(this.f25101a);
                }
            }
        }

        public TabView(@NonNull Context context) {
            super(context);
            y(context);
            ViewCompat.d2(this, TabLayout.this.f25064e, TabLayout.this.f25065f, TabLayout.this.f25066g, TabLayout.this.f25067h);
            setGravity(17);
            setOrientation(TabLayout.this.E ^ true ? 1 : 0);
            setClickable(true);
            ViewCompat.g2(this, s1.c(getContext(), 1002));
        }

        private void B(@Nullable TextView textView, @Nullable ImageView imageView, boolean z10) {
            g gVar = this.f25090a;
            CharSequence charSequence = null;
            Drawable mutate = (gVar == null || gVar.h() == null) ? null : androidx.core.graphics.drawable.d.r(this.f25090a.h()).mutate();
            if (mutate != null) {
                androidx.core.graphics.drawable.d.o(mutate, TabLayout.this.f25073m);
                PorterDuff.Mode mode = TabLayout.this.f25077q;
                if (mode != null) {
                    androidx.core.graphics.drawable.d.p(mutate, mode);
                }
            }
            g gVar2 = this.f25090a;
            CharSequence n10 = gVar2 != null ? gVar2.n() : null;
            if (imageView != null) {
                if (mutate != null) {
                    imageView.setImageDrawable(mutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable((Drawable) null);
                }
            }
            boolean z11 = true;
            boolean z12 = !TextUtils.isEmpty(n10);
            if (textView != null) {
                if (!z12 || this.f25090a.f25120g != 1) {
                    z11 = false;
                }
                textView.setText(z12 ? n10 : null);
                textView.setVisibility(z11 ? 0 : 8);
                if (z12) {
                    setVisibility(0);
                }
            } else {
                z11 = false;
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int g10 = (!z11 || imageView.getVisibility() != 0) ? 0 : (int) j0.g(getContext(), 8);
                if (TabLayout.this.E) {
                    if (g10 != i0.b(marginLayoutParams)) {
                        i0.g(marginLayoutParams, g10);
                        marginLayoutParams.bottomMargin = 0;
                    }
                } else if (g10 != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = g10;
                    i0.g(marginLayoutParams, 0);
                }
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
            g gVar3 = this.f25090a;
            if (gVar3 != null) {
                charSequence = gVar3.f25117d;
            }
            if (!z12) {
                n10 = charSequence;
            }
            j1.a(this, n10);
        }

        /* access modifiers changed from: private */
        @Nullable
        public BadgeDrawable getBadge() {
            return this.f25094e;
        }

        /* access modifiers changed from: private */
        @NonNull
        public BadgeDrawable getOrCreateBadge() {
            if (this.f25094e == null) {
                this.f25094e = BadgeDrawable.d(getContext());
            }
            v();
            BadgeDrawable badgeDrawable = this.f25094e;
            if (badgeDrawable != null) {
                return badgeDrawable;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private void i(@Nullable View view) {
            if (view != null) {
                view.addOnLayoutChangeListener(new a(view));
            }
        }

        private float j(@NonNull Layout layout, int i10, float f10) {
            return layout.getLineWidth(i10) * (f10 / layout.getPaint().getTextSize());
        }

        private void k(boolean z10) {
            setClipChildren(z10);
            setClipToPadding(z10);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z10);
                viewGroup.setClipToPadding(z10);
            }
        }

        @NonNull
        private FrameLayout l() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* access modifiers changed from: private */
        public void m(@NonNull Canvas canvas) {
            Drawable drawable = this.f25098i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f25098i.draw(canvas);
            }
        }

        @Nullable
        private FrameLayout n(@NonNull View view) {
            if ((view == this.f25092c || view == this.f25091b) && com.google.android.material.badge.a.f22749a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* access modifiers changed from: private */
        public boolean o() {
            return this.f25094e != null;
        }

        private void p() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.a.f22749a) {
                viewGroup = l();
                addView(viewGroup, 0);
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(a.k.design_layout_tab_icon, viewGroup, false);
            this.f25092c = imageView;
            viewGroup.addView(imageView, 0);
        }

        private void q() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.a.f22749a) {
                viewGroup = l();
                addView(viewGroup);
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(a.k.design_layout_tab_text, viewGroup, false);
            this.f25091b = textView;
            viewGroup.addView(textView);
        }

        /* access modifiers changed from: private */
        public void r() {
            if (this.f25093d != null) {
                u();
            }
            this.f25094e = null;
        }

        private void t(@Nullable View view) {
            if (o() && view != null) {
                k(false);
                com.google.android.material.badge.a.d(this.f25094e, view, n(view));
                this.f25093d = view;
            }
        }

        private void u() {
            if (o()) {
                k(true);
                View view = this.f25093d;
                if (view != null) {
                    com.google.android.material.badge.a.j(this.f25094e, view);
                    this.f25093d = null;
                }
            }
        }

        private void v() {
            g gVar;
            View view;
            View view2;
            g gVar2;
            if (o()) {
                if (this.f25095f == null) {
                    if (this.f25092c != null && (gVar2 = this.f25090a) != null && gVar2.h() != null) {
                        View view3 = this.f25093d;
                        view = this.f25092c;
                        if (view3 != view) {
                            u();
                            view2 = this.f25092c;
                        }
                        w(view);
                        return;
                    } else if (!(this.f25091b == null || (gVar = this.f25090a) == null || gVar.l() != 1)) {
                        View view4 = this.f25093d;
                        view = this.f25091b;
                        if (view4 != view) {
                            u();
                            view2 = this.f25091b;
                        }
                        w(view);
                        return;
                    }
                    t(view2);
                    return;
                }
                u();
            }
        }

        /* access modifiers changed from: private */
        public void w(@NonNull View view) {
            if (o() && view == this.f25093d) {
                com.google.android.material.badge.a.m(this.f25094e, view, n(view));
            }
        }

        /* JADX WARNING: type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        /* access modifiers changed from: private */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void y(android.content.Context r6) {
            /*
                r5 = this;
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                int r0 = r0.f25081u
                r1 = 0
                if (r0 == 0) goto L_0x001f
                android.graphics.drawable.Drawable r6 = e.a.b(r6, r0)
                r5.f25098i = r6
                if (r6 == 0) goto L_0x0021
                boolean r6 = r6.isStateful()
                if (r6 == 0) goto L_0x0021
                android.graphics.drawable.Drawable r6 = r5.f25098i
                int[] r0 = r5.getDrawableState()
                r6.setState(r0)
                goto L_0x0021
            L_0x001f:
                r5.f25098i = r1
            L_0x0021:
                android.graphics.drawable.GradientDrawable r6 = new android.graphics.drawable.GradientDrawable
                r6.<init>()
                r0 = 0
                r6.setColor(r0)
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.content.res.ColorStateList r0 = r0.f25074n
                if (r0 == 0) goto L_0x0058
                android.graphics.drawable.GradientDrawable r0 = new android.graphics.drawable.GradientDrawable
                r0.<init>()
                r2 = 925353388(0x3727c5ac, float:1.0E-5)
                r0.setCornerRadius(r2)
                r2 = -1
                r0.setColor(r2)
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                android.content.res.ColorStateList r2 = r2.f25074n
                android.content.res.ColorStateList r2 = com.google.android.material.ripple.b.a(r2)
                android.graphics.drawable.RippleDrawable r3 = new android.graphics.drawable.RippleDrawable
                com.google.android.material.tabs.TabLayout r4 = com.google.android.material.tabs.TabLayout.this
                boolean r4 = r4.I
                if (r4 == 0) goto L_0x0050
                r6 = r1
            L_0x0050:
                if (r4 == 0) goto L_0x0053
                goto L_0x0054
            L_0x0053:
                r1 = r0
            L_0x0054:
                r3.<init>(r2, r6, r1)
                r6 = r3
            L_0x0058:
                androidx.core.view.ViewCompat.I1(r5, r6)
                com.google.android.material.tabs.TabLayout r6 = com.google.android.material.tabs.TabLayout.this
                r6.invalidate()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.TabView.y(android.content.Context):void");
        }

        /* access modifiers changed from: package-private */
        public final void A() {
            int i10;
            TextView textView;
            ViewParent parent;
            g gVar = this.f25090a;
            ImageView imageView = null;
            View g10 = gVar != null ? gVar.g() : null;
            if (g10 != null) {
                ViewParent parent2 = g10.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(g10);
                    }
                    View view = this.f25095f;
                    if (!(view == null || (parent = view.getParent()) == null)) {
                        ((ViewGroup) parent).removeView(this.f25095f);
                    }
                    addView(g10);
                }
                this.f25095f = g10;
                TextView textView2 = this.f25091b;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ImageView imageView2 = this.f25092c;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f25092c.setImageDrawable((Drawable) null);
                }
                TextView textView3 = (TextView) g10.findViewById(16908308);
                this.f25096g = textView3;
                if (textView3 != null) {
                    this.f25099j = TextViewCompat.k(textView3);
                }
                imageView = (ImageView) g10.findViewById(16908294);
            } else {
                View view2 = this.f25095f;
                if (view2 != null) {
                    removeView(view2);
                    this.f25095f = null;
                }
                this.f25096g = null;
            }
            this.f25097h = imageView;
            if (this.f25095f == null) {
                if (this.f25092c == null) {
                    p();
                }
                if (this.f25091b == null) {
                    q();
                    this.f25099j = TextViewCompat.k(this.f25091b);
                }
                TextViewCompat.E(this.f25091b, TabLayout.this.f25068i);
                if (!isSelected() || TabLayout.this.f25071k == -1) {
                    textView = this.f25091b;
                    i10 = TabLayout.this.f25070j;
                } else {
                    textView = this.f25091b;
                    i10 = TabLayout.this.f25071k;
                }
                TextViewCompat.E(textView, i10);
                ColorStateList colorStateList = TabLayout.this.f25072l;
                if (colorStateList != null) {
                    this.f25091b.setTextColor(colorStateList);
                }
                B(this.f25091b, this.f25092c, true);
                v();
                i(this.f25092c);
                i(this.f25091b);
            } else {
                TextView textView4 = this.f25096g;
                if (!(textView4 == null && this.f25097h == null)) {
                    B(textView4, this.f25097h, false);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f25117d)) {
                setContentDescription(gVar.f25117d);
            }
        }

        /* access modifiers changed from: protected */
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f25098i;
            boolean z10 = false;
            if (drawable != null && drawable.isStateful()) {
                z10 = false | this.f25098i.setState(drawableState);
            }
            if (z10) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* access modifiers changed from: package-private */
        public int getContentHeight() {
            View[] viewArr = {this.f25091b, this.f25092c, this.f25095f};
            int i10 = 0;
            int i11 = 0;
            boolean z10 = false;
            for (int i12 = 0; i12 < 3; i12++) {
                View view = viewArr[i12];
                if (view != null && view.getVisibility() == 0) {
                    i11 = z10 ? Math.min(i11, view.getTop()) : view.getTop();
                    i10 = z10 ? Math.max(i10, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return i10 - i11;
        }

        /* access modifiers changed from: package-private */
        public int getContentWidth() {
            View[] viewArr = {this.f25091b, this.f25092c, this.f25095f};
            int i10 = 0;
            int i11 = 0;
            boolean z10 = false;
            for (int i12 = 0; i12 < 3; i12++) {
                View view = viewArr[i12];
                if (view != null && view.getVisibility() == 0) {
                    i11 = z10 ? Math.min(i11, view.getLeft()) : view.getLeft();
                    i10 = z10 ? Math.max(i10, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return i10 - i11;
        }

        @Nullable
        public g getTab() {
            return this.f25090a;
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            BadgeDrawable badgeDrawable = this.f25094e;
            if (badgeDrawable != null && badgeDrawable.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(contentDescription + ", " + this.f25094e.o());
            }
            f0 c22 = f0.c2(accessibilityNodeInfo);
            c22.c1(f0.d.h(0, 1, this.f25090a.k(), 1, false, isSelected()));
            if (isSelected()) {
                c22.a1(false);
                c22.N0(f0.a.f9726j);
            }
            c22.G1(getResources().getString(a.m.item_view_role_description));
        }

        public void onMeasure(int i10, int i11) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f25082v, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f25091b != null) {
                float f10 = TabLayout.this.f25078r;
                int i12 = this.f25099j;
                ImageView imageView = this.f25092c;
                boolean z10 = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f25091b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = TabLayout.this.f25080t;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f25091b.getTextSize();
                int lineCount = this.f25091b.getLineCount();
                int k10 = TextViewCompat.k(this.f25091b);
                int i13 = (f10 > textSize ? 1 : (f10 == textSize ? 0 : -1));
                if (i13 != 0 || (k10 >= 0 && i12 != k10)) {
                    if (TabLayout.this.D == 1 && i13 > 0 && lineCount == 1 && ((layout = this.f25091b.getLayout()) == null || j(layout, 0, f10) > ((float) ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())))) {
                        z10 = false;
                    }
                    if (z10) {
                        this.f25091b.setTextSize(0, f10);
                        this.f25091b.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f25090a == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f25090a.r();
            return true;
        }

        /* access modifiers changed from: package-private */
        public void s() {
            setTab((g) null);
            setSelected(false);
        }

        public void setSelected(boolean z10) {
            if (isSelected() != z10) {
            }
            super.setSelected(z10);
            TextView textView = this.f25091b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f25092c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f25095f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        /* access modifiers changed from: package-private */
        public void setTab(@Nullable g gVar) {
            if (gVar != this.f25090a) {
                this.f25090a = gVar;
                x();
            }
        }

        /* access modifiers changed from: package-private */
        public final void x() {
            A();
            g gVar = this.f25090a;
            setSelected(gVar != null && gVar.o());
        }

        /* access modifiers changed from: package-private */
        public final void z() {
            setOrientation(TabLayout.this.E ^ true ? 1 : 0);
            TextView textView = this.f25096g;
            if (textView == null && this.f25097h == null) {
                B(this.f25091b, this.f25092c, true);
            } else {
                B(textView, this.f25097h, false);
            }
        }
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    private class b implements ViewPager.h {

        /* renamed from: a  reason: collision with root package name */
        private boolean f25104a;

        b() {
        }

        /* access modifiers changed from: package-private */
        public void a(boolean z10) {
            this.f25104a = z10;
        }

        public void d(@NonNull ViewPager viewPager, @Nullable androidx.viewpager.widget.a aVar, @Nullable androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.S == viewPager) {
                tabLayout.T(aVar2, this.f25104a);
            }
        }
    }

    @Deprecated
    public interface c<T extends g> {
        void C(T t10);

        void N(T t10);

        void q(T t10);
    }

    public interface d extends c<g> {
    }

    private class e extends DataSetObserver {
        e() {
        }

        public void onChanged() {
            TabLayout.this.J();
        }

        public void onInvalidated() {
            TabLayout.this.J();
        }
    }

    class f extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        ValueAnimator f25107a;

        /* renamed from: b  reason: collision with root package name */
        private int f25108b = -1;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f25110a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ View f25111b;

            a(View view, View view2) {
                this.f25110a = view;
                this.f25111b = view2;
            }

            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                f.this.j(this.f25110a, this.f25111b, valueAnimator.getAnimatedFraction());
            }
        }

        f(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        private void e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f25059a == -1) {
                tabLayout.f25059a = tabLayout.getSelectedTabPosition();
            }
            f(TabLayout.this.f25059a);
        }

        private void f(int i10) {
            if (TabLayout.this.f25088y1 == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i10);
                c e10 = TabLayout.this.J;
                TabLayout tabLayout = TabLayout.this;
                e10.c(tabLayout, childAt, tabLayout.f25075o);
                TabLayout.this.f25059a = i10;
            }
        }

        /* access modifiers changed from: private */
        public void g() {
            f(TabLayout.this.getSelectedTabPosition());
        }

        /* access modifiers changed from: private */
        public void j(View view, View view2, float f10) {
            if (view != null && view.getWidth() > 0) {
                c e10 = TabLayout.this.J;
                TabLayout tabLayout = TabLayout.this;
                e10.d(tabLayout, view, view2, f10, tabLayout.f25075o);
            } else {
                Drawable drawable = TabLayout.this.f25075o;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f25075o.getBounds().bottom);
            }
            ViewCompat.n1(this);
        }

        private void k(boolean z10, int i10, int i11) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f25059a != i10) {
                View childAt = getChildAt(tabLayout.getSelectedTabPosition());
                View childAt2 = getChildAt(i10);
                if (childAt2 == null) {
                    g();
                    return;
                }
                TabLayout.this.f25059a = i10;
                a aVar = new a(childAt, childAt2);
                if (z10) {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    this.f25107a = valueAnimator;
                    valueAnimator.setInterpolator(TabLayout.this.K);
                    valueAnimator.setDuration((long) i11);
                    valueAnimator.setFloatValues(new float[]{0.0f, 1.0f});
                    valueAnimator.addUpdateListener(aVar);
                    valueAnimator.start();
                    return;
                }
                this.f25107a.removeAllUpdateListeners();
                this.f25107a.addUpdateListener(aVar);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(int i10, int i11) {
            ValueAnimator valueAnimator = this.f25107a;
            if (!(valueAnimator == null || !valueAnimator.isRunning() || TabLayout.this.f25059a == i10)) {
                this.f25107a.cancel();
            }
            k(true, i10, i11);
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x004f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void draw(@androidx.annotation.NonNull android.graphics.Canvas r6) {
            /*
                r5 = this;
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f25075o
                android.graphics.Rect r0 = r0.getBounds()
                int r0 = r0.height()
                if (r0 >= 0) goto L_0x0016
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f25075o
                int r0 = r0.getIntrinsicHeight()
            L_0x0016:
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                int r1 = r1.C
                if (r1 == 0) goto L_0x0037
                r2 = 1
                r3 = 2
                if (r1 == r2) goto L_0x0028
                r2 = 0
                if (r1 == r3) goto L_0x0041
                r0 = 3
                if (r1 == r0) goto L_0x003d
                r0 = r2
                goto L_0x0041
            L_0x0028:
                int r1 = r5.getHeight()
                int r1 = r1 - r0
                int r2 = r1 / 2
                int r1 = r5.getHeight()
                int r1 = r1 + r0
                int r0 = r1 / 2
                goto L_0x0041
            L_0x0037:
                int r1 = r5.getHeight()
                int r2 = r1 - r0
            L_0x003d:
                int r0 = r5.getHeight()
            L_0x0041:
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r1 = r1.f25075o
                android.graphics.Rect r1 = r1.getBounds()
                int r1 = r1.width()
                if (r1 <= 0) goto L_0x0069
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r1 = r1.f25075o
                android.graphics.Rect r1 = r1.getBounds()
                com.google.android.material.tabs.TabLayout r3 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r3 = r3.f25075o
                int r4 = r1.left
                int r1 = r1.right
                r3.setBounds(r4, r2, r1, r0)
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f25075o
                r0.draw(r6)
            L_0x0069:
                super.draw(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.f.draw(android.graphics.Canvas):void");
        }

        /* access modifiers changed from: package-private */
        public void h(int i10, float f10) {
            TabLayout.this.f25059a = Math.round(((float) i10) + f10);
            ValueAnimator valueAnimator = this.f25107a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f25107a.cancel();
            }
            j(getChildAt(i10), getChildAt(i10 + 1), f10);
        }

        /* access modifiers changed from: package-private */
        public void i(int i10) {
            Rect bounds = TabLayout.this.f25075o.getBounds();
            TabLayout.this.f25075o.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        /* access modifiers changed from: protected */
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f25107a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                e();
            } else {
                k(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        /* access modifiers changed from: protected */
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) == 1073741824) {
                TabLayout tabLayout = TabLayout.this;
                boolean z10 = true;
                if (tabLayout.A == 1 || tabLayout.D == 2) {
                    int childCount = getChildCount();
                    int i12 = 0;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        View childAt = getChildAt(i13);
                        if (childAt.getVisibility() == 0) {
                            i12 = Math.max(i12, childAt.getMeasuredWidth());
                        }
                    }
                    if (i12 > 0) {
                        if (i12 * childCount <= getMeasuredWidth() - (((int) j0.g(getContext(), 16)) * 2)) {
                            boolean z11 = false;
                            for (int i14 = 0; i14 < childCount; i14++) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i14).getLayoutParams();
                                if (layoutParams.width != i12 || layoutParams.weight != 0.0f) {
                                    layoutParams.width = i12;
                                    layoutParams.weight = 0.0f;
                                    z11 = true;
                                }
                            }
                            z10 = z11;
                        } else {
                            TabLayout tabLayout2 = TabLayout.this;
                            tabLayout2.A = 0;
                            tabLayout2.Y(false);
                        }
                        if (z10) {
                            super.onMeasure(i10, i11);
                        }
                    }
                }
            }
        }

        public void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
        }
    }

    public static class g {

        /* renamed from: k  reason: collision with root package name */
        public static final int f25113k = -1;
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Object f25114a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Drawable f25115b;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public CharSequence f25116c;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public CharSequence f25117d;

        /* renamed from: e  reason: collision with root package name */
        private int f25118e = -1;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private View f25119f;
        /* access modifiers changed from: private */
        @LabelVisibility

        /* renamed from: g  reason: collision with root package name */
        public int f25120g = 1;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        public TabLayout f25121h;
        @NonNull

        /* renamed from: i  reason: collision with root package name */
        public TabView f25122i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public int f25123j = -1;

        @NonNull
        @CanIgnoreReturnValue
        public g A(@LabelVisibility int i10) {
            this.f25120g = i10;
            TabLayout tabLayout = this.f25121h;
            if (tabLayout.A == 1 || tabLayout.D == 2) {
                tabLayout.Y(true);
            }
            E();
            if (com.google.android.material.badge.a.f22749a && this.f25122i.o() && this.f25122i.f25094e.isVisible()) {
                this.f25122i.invalidate();
            }
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g B(@Nullable Object obj) {
            this.f25114a = obj;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g C(@StringRes int i10) {
            TabLayout tabLayout = this.f25121h;
            if (tabLayout != null) {
                return D(tabLayout.getResources().getText(i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        @CanIgnoreReturnValue
        public g D(@Nullable CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f25117d) && !TextUtils.isEmpty(charSequence)) {
                this.f25122i.setContentDescription(charSequence);
            }
            this.f25116c = charSequence;
            E();
            return this;
        }

        /* access modifiers changed from: package-private */
        public void E() {
            TabView tabView = this.f25122i;
            if (tabView != null) {
                tabView.x();
            }
        }

        @Nullable
        public BadgeDrawable e() {
            return this.f25122i.getBadge();
        }

        @Nullable
        public CharSequence f() {
            TabView tabView = this.f25122i;
            if (tabView == null) {
                return null;
            }
            return tabView.getContentDescription();
        }

        @Nullable
        public View g() {
            return this.f25119f;
        }

        @Nullable
        public Drawable h() {
            return this.f25115b;
        }

        public int i() {
            return this.f25123j;
        }

        @NonNull
        public BadgeDrawable j() {
            return this.f25122i.getOrCreateBadge();
        }

        public int k() {
            return this.f25118e;
        }

        @LabelVisibility
        public int l() {
            return this.f25120g;
        }

        @Nullable
        public Object m() {
            return this.f25114a;
        }

        @Nullable
        public CharSequence n() {
            return this.f25116c;
        }

        public boolean o() {
            TabLayout tabLayout = this.f25121h;
            if (tabLayout != null) {
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                return selectedTabPosition != -1 && selectedTabPosition == this.f25118e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public void p() {
            this.f25122i.r();
        }

        /* access modifiers changed from: package-private */
        public void q() {
            this.f25121h = null;
            this.f25122i = null;
            this.f25114a = null;
            this.f25115b = null;
            this.f25123j = -1;
            this.f25116c = null;
            this.f25117d = null;
            this.f25118e = -1;
            this.f25119f = null;
        }

        public void r() {
            TabLayout tabLayout = this.f25121h;
            if (tabLayout != null) {
                tabLayout.R(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        @CanIgnoreReturnValue
        public g s(@StringRes int i10) {
            TabLayout tabLayout = this.f25121h;
            if (tabLayout != null) {
                return t(tabLayout.getResources().getText(i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        @CanIgnoreReturnValue
        public g t(@Nullable CharSequence charSequence) {
            this.f25117d = charSequence;
            E();
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g u(@LayoutRes int i10) {
            return v(LayoutInflater.from(this.f25122i.getContext()).inflate(i10, this.f25122i, false));
        }

        @NonNull
        @CanIgnoreReturnValue
        public g v(@Nullable View view) {
            this.f25119f = view;
            E();
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g w(@DrawableRes int i10) {
            TabLayout tabLayout = this.f25121h;
            if (tabLayout != null) {
                return x(e.a.b(tabLayout.getContext(), i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        @CanIgnoreReturnValue
        public g x(@Nullable Drawable drawable) {
            this.f25115b = drawable;
            TabLayout tabLayout = this.f25121h;
            if (tabLayout.A == 1 || tabLayout.D == 2) {
                tabLayout.Y(true);
            }
            E();
            if (com.google.android.material.badge.a.f22749a && this.f25122i.o() && this.f25122i.f25094e.isVisible()) {
                this.f25122i.invalidate();
            }
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g y(int i10) {
            this.f25123j = i10;
            TabView tabView = this.f25122i;
            if (tabView != null) {
                tabView.setId(i10);
            }
            return this;
        }

        /* access modifiers changed from: package-private */
        public void z(int i10) {
            this.f25118e = i10;
        }
    }

    public static class h implements ViewPager.i {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<TabLayout> f25124a;

        /* renamed from: b  reason: collision with root package name */
        private int f25125b;

        /* renamed from: c  reason: collision with root package name */
        private int f25126c;

        public h(TabLayout tabLayout) {
            this.f25124a = new WeakReference<>(tabLayout);
        }

        public void a(int i10) {
            TabLayout tabLayout = this.f25124a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i10 && i10 < tabLayout.getTabCount()) {
                int i11 = this.f25126c;
                tabLayout.S(tabLayout.D(i10), i11 == 0 || (i11 == 2 && this.f25125b == 0));
            }
        }

        public void b(int i10, float f10, int i11) {
            TabLayout tabLayout = this.f25124a.get();
            if (tabLayout != null) {
                int i12 = this.f25126c;
                tabLayout.U(i10, f10, i12 != 2 || this.f25125b == 1, (i12 == 2 && this.f25125b == 0) ? false : true, false);
            }
        }

        public void c(int i10) {
            this.f25125b = this.f25126c;
            this.f25126c = i10;
            TabLayout tabLayout = this.f25124a.get();
            if (tabLayout != null) {
                tabLayout.Z(this.f25126c);
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.f25126c = 0;
            this.f25125b = 0;
        }
    }

    public static class i implements d {

        /* renamed from: a  reason: collision with root package name */
        private final ViewPager f25127a;

        public i(ViewPager viewPager) {
            this.f25127a = viewPager;
        }

        public void C(g gVar) {
        }

        public void N(g gVar) {
        }

        public void q(@NonNull g gVar) {
            this.f25127a.setCurrentItem(gVar.k());
        }
    }

    public TabLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.tabStyle);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TabLayout(@androidx.annotation.NonNull android.content.Context r12, @androidx.annotation.Nullable android.util.AttributeSet r13, int r14) {
        /*
            r11 = this;
            int r4 = f25047b2
            android.content.Context r12 = d3.a.c(r12, r13, r14, r4)
            r11.<init>(r12, r13, r14)
            r12 = -1
            r11.f25059a = r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r11.f25060b = r0
            r11.f25071k = r12
            r6 = 0
            r11.f25076p = r6
            r0 = 2147483647(0x7fffffff, float:NaN)
            r11.f25082v = r0
            r11.G = r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r11.M = r0
            androidx.core.util.q$b r0 = new androidx.core.util.q$b
            r1 = 12
            r0.<init>(r1)
            r11.V1 = r0
            android.content.Context r7 = r11.getContext()
            r11.setHorizontalScrollBarEnabled(r6)
            com.google.android.material.tabs.TabLayout$f r8 = new com.google.android.material.tabs.TabLayout$f
            r8.<init>(r7)
            r11.f25063d = r8
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -2
            r0.<init>(r1, r12)
            super.addView(r8, r6, r0)
            int[] r2 = v2.a.o.TabLayout
            r9 = 1
            int[] r5 = new int[r9]
            int r10 = v2.a.o.TabLayout_tabTextAppearance
            r5[r6] = r10
            r0 = r7
            r1 = r13
            r3 = r14
            android.content.res.TypedArray r13 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            android.graphics.drawable.Drawable r14 = r11.getBackground()
            boolean r14 = r14 instanceof android.graphics.drawable.ColorDrawable
            if (r14 == 0) goto L_0x0081
            android.graphics.drawable.Drawable r14 = r11.getBackground()
            android.graphics.drawable.ColorDrawable r14 = (android.graphics.drawable.ColorDrawable) r14
            com.google.android.material.shape.MaterialShapeDrawable r0 = new com.google.android.material.shape.MaterialShapeDrawable
            r0.<init>()
            int r14 = r14.getColor()
            android.content.res.ColorStateList r14 = android.content.res.ColorStateList.valueOf(r14)
            r0.o0(r14)
            r0.Z(r7)
            float r14 = androidx.core.view.ViewCompat.R(r11)
            r0.n0(r14)
            androidx.core.view.ViewCompat.I1(r11, r0)
        L_0x0081:
            int r14 = v2.a.o.TabLayout_tabIndicator
            android.graphics.drawable.Drawable r14 = com.google.android.material.resources.c.e(r7, r13, r14)
            r11.setSelectedTabIndicator((android.graphics.drawable.Drawable) r14)
            int r14 = v2.a.o.TabLayout_tabIndicatorColor
            int r14 = r13.getColor(r14, r6)
            r11.setSelectedTabIndicatorColor(r14)
            int r14 = v2.a.o.TabLayout_tabIndicatorHeight
            int r14 = r13.getDimensionPixelSize(r14, r12)
            r8.i(r14)
            int r14 = v2.a.o.TabLayout_tabIndicatorGravity
            int r14 = r13.getInt(r14, r6)
            r11.setSelectedTabIndicatorGravity(r14)
            int r14 = v2.a.o.TabLayout_tabIndicatorAnimationMode
            int r14 = r13.getInt(r14, r6)
            r11.setTabIndicatorAnimationMode(r14)
            int r14 = v2.a.o.TabLayout_tabIndicatorFullWidth
            boolean r14 = r13.getBoolean(r14, r9)
            r11.setTabIndicatorFullWidth(r14)
            int r14 = v2.a.o.TabLayout_tabPadding
            int r14 = r13.getDimensionPixelSize(r14, r6)
            r11.f25067h = r14
            r11.f25066g = r14
            r11.f25065f = r14
            r11.f25064e = r14
            int r0 = v2.a.o.TabLayout_tabPaddingStart
            int r14 = r13.getDimensionPixelSize(r0, r14)
            r11.f25064e = r14
            int r14 = v2.a.o.TabLayout_tabPaddingTop
            int r0 = r11.f25065f
            int r14 = r13.getDimensionPixelSize(r14, r0)
            r11.f25065f = r14
            int r14 = v2.a.o.TabLayout_tabPaddingEnd
            int r0 = r11.f25066g
            int r14 = r13.getDimensionPixelSize(r14, r0)
            r11.f25066g = r14
            int r14 = v2.a.o.TabLayout_tabPaddingBottom
            int r0 = r11.f25067h
            int r14 = r13.getDimensionPixelSize(r14, r0)
            r11.f25067h = r14
            boolean r14 = com.google.android.material.internal.b0.h(r7)
            if (r14 == 0) goto L_0x00f4
            int r14 = v2.a.c.textAppearanceTitleSmall
            goto L_0x00f6
        L_0x00f4:
            int r14 = v2.a.c.textAppearanceButton
        L_0x00f6:
            r11.f25068i = r14
            int r14 = v2.a.n.TextAppearance_Design_Tab
            int r14 = r13.getResourceId(r10, r14)
            r11.f25070j = r14
            int[] r0 = d.a.m.TextAppearance
            android.content.res.TypedArray r1 = r7.obtainStyledAttributes(r14, r0)
            int r2 = d.a.m.TextAppearance_android_textSize     // Catch:{ all -> 0x0217 }
            int r3 = r1.getDimensionPixelSize(r2, r6)     // Catch:{ all -> 0x0217 }
            float r3 = (float) r3     // Catch:{ all -> 0x0217 }
            r11.f25078r = r3     // Catch:{ all -> 0x0217 }
            int r3 = d.a.m.TextAppearance_android_textColor     // Catch:{ all -> 0x0217 }
            android.content.res.ColorStateList r4 = com.google.android.material.resources.c.a(r7, r1, r3)     // Catch:{ all -> 0x0217 }
            r11.f25072l = r4     // Catch:{ all -> 0x0217 }
            r1.recycle()
            int r1 = v2.a.o.TabLayout_tabSelectedTextAppearance
            boolean r4 = r13.hasValue(r1)
            if (r4 == 0) goto L_0x0128
            int r14 = r13.getResourceId(r1, r14)
            r11.f25071k = r14
        L_0x0128:
            int r14 = r11.f25071k
            if (r14 == r12) goto L_0x0164
            android.content.res.TypedArray r14 = r7.obtainStyledAttributes(r14, r0)
            float r0 = r11.f25078r     // Catch:{ all -> 0x015f }
            int r0 = (int) r0     // Catch:{ all -> 0x015f }
            int r0 = r14.getDimensionPixelSize(r2, r0)     // Catch:{ all -> 0x015f }
            float r0 = (float) r0     // Catch:{ all -> 0x015f }
            r11.f25079s = r0     // Catch:{ all -> 0x015f }
            android.content.res.ColorStateList r0 = com.google.android.material.resources.c.a(r7, r14, r3)     // Catch:{ all -> 0x015f }
            if (r0 == 0) goto L_0x015b
            android.content.res.ColorStateList r1 = r11.f25072l     // Catch:{ all -> 0x015f }
            int r1 = r1.getDefaultColor()     // Catch:{ all -> 0x015f }
            int[] r2 = new int[r9]     // Catch:{ all -> 0x015f }
            r3 = 16842913(0x10100a1, float:2.369401E-38)
            r2[r6] = r3     // Catch:{ all -> 0x015f }
            int r3 = r0.getDefaultColor()     // Catch:{ all -> 0x015f }
            int r0 = r0.getColorForState(r2, r3)     // Catch:{ all -> 0x015f }
            android.content.res.ColorStateList r0 = v(r1, r0)     // Catch:{ all -> 0x015f }
            r11.f25072l = r0     // Catch:{ all -> 0x015f }
        L_0x015b:
            r14.recycle()
            goto L_0x0164
        L_0x015f:
            r12 = move-exception
            r14.recycle()
            throw r12
        L_0x0164:
            int r14 = v2.a.o.TabLayout_tabTextColor
            boolean r0 = r13.hasValue(r14)
            if (r0 == 0) goto L_0x0172
            android.content.res.ColorStateList r14 = com.google.android.material.resources.c.a(r7, r13, r14)
            r11.f25072l = r14
        L_0x0172:
            int r14 = v2.a.o.TabLayout_tabSelectedTextColor
            boolean r0 = r13.hasValue(r14)
            if (r0 == 0) goto L_0x018a
            int r14 = r13.getColor(r14, r6)
            android.content.res.ColorStateList r0 = r11.f25072l
            int r0 = r0.getDefaultColor()
            android.content.res.ColorStateList r14 = v(r0, r14)
            r11.f25072l = r14
        L_0x018a:
            int r14 = v2.a.o.TabLayout_tabIconTint
            android.content.res.ColorStateList r14 = com.google.android.material.resources.c.a(r7, r13, r14)
            r11.f25073m = r14
            int r14 = v2.a.o.TabLayout_tabIconTintMode
            int r14 = r13.getInt(r14, r12)
            r0 = 0
            android.graphics.PorterDuff$Mode r14 = com.google.android.material.internal.j0.r(r14, r0)
            r11.f25077q = r14
            int r14 = v2.a.o.TabLayout_tabRippleColor
            android.content.res.ColorStateList r14 = com.google.android.material.resources.c.a(r7, r13, r14)
            r11.f25074n = r14
            int r14 = v2.a.o.TabLayout_tabIndicatorAnimationDuration
            r0 = 300(0x12c, float:4.2E-43)
            int r14 = r13.getInt(r14, r0)
            r11.B = r14
            int r14 = v2.a.c.motionEasingEmphasizedInterpolator
            android.animation.TimeInterpolator r0 = com.google.android.material.animation.b.f22512b
            android.animation.TimeInterpolator r14 = c3.a.g(r7, r14, r0)
            r11.K = r14
            int r14 = v2.a.o.TabLayout_tabMinWidth
            int r14 = r13.getDimensionPixelSize(r14, r12)
            r11.f25084w = r14
            int r14 = v2.a.o.TabLayout_tabMaxWidth
            int r12 = r13.getDimensionPixelSize(r14, r12)
            r11.f25085x = r12
            int r12 = v2.a.o.TabLayout_tabBackground
            int r12 = r13.getResourceId(r12, r6)
            r11.f25081u = r12
            int r12 = v2.a.o.TabLayout_tabContentStart
            int r12 = r13.getDimensionPixelSize(r12, r6)
            r11.f25089z = r12
            int r12 = v2.a.o.TabLayout_tabMode
            int r12 = r13.getInt(r12, r9)
            r11.D = r12
            int r12 = v2.a.o.TabLayout_tabGravity
            int r12 = r13.getInt(r12, r6)
            r11.A = r12
            int r12 = v2.a.o.TabLayout_tabInlineLabel
            boolean r12 = r13.getBoolean(r12, r6)
            r11.E = r12
            int r12 = v2.a.o.TabLayout_tabUnboundedRipple
            boolean r12 = r13.getBoolean(r12, r6)
            r11.I = r12
            r13.recycle()
            android.content.res.Resources r12 = r11.getResources()
            int r13 = v2.a.f.design_tab_text_size_2line
            int r13 = r12.getDimensionPixelSize(r13)
            float r13 = (float) r13
            r11.f25080t = r13
            int r13 = v2.a.f.design_tab_scrollable_min_width
            int r12 = r12.getDimensionPixelSize(r13)
            r11.f25087y = r12
            r11.r()
            return
        L_0x0217:
            r12 = move-exception
            r1.recycle()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void A(@NonNull g gVar) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            this.M.get(size).q(gVar);
        }
    }

    private void B(@NonNull g gVar) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            this.M.get(size).C(gVar);
        }
    }

    private void C() {
        if (this.Q == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.Q = valueAnimator;
            valueAnimator.setInterpolator(this.K);
            this.Q.setDuration((long) this.B);
            this.Q.addUpdateListener(new a());
        }
    }

    private boolean G() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    private void Q(int i10) {
        TabView tabView = (TabView) this.f25063d.getChildAt(i10);
        this.f25063d.removeViewAt(i10);
        if (tabView != null) {
            tabView.s();
            this.V1.a(tabView);
        }
        requestLayout();
    }

    private void V(@Nullable ViewPager viewPager, boolean z10, boolean z11) {
        ViewPager viewPager2 = this.S;
        if (viewPager2 != null) {
            h hVar = this.f25069i1;
            if (hVar != null) {
                viewPager2.O(hVar);
            }
            b bVar = this.f25083v1;
            if (bVar != null) {
                this.S.N(bVar);
            }
        }
        c cVar = this.P;
        if (cVar != null) {
            M(cVar);
            this.P = null;
        }
        if (viewPager != null) {
            this.S = viewPager;
            if (this.f25069i1 == null) {
                this.f25069i1 = new h(this);
            }
            this.f25069i1.d();
            viewPager.c(this.f25069i1);
            i iVar = new i(viewPager);
            this.P = iVar;
            g(iVar);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                T(adapter, z10);
            }
            if (this.f25083v1 == null) {
                this.f25083v1 = new b();
            }
            this.f25083v1.a(z10);
            viewPager.b(this.f25083v1);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.S = null;
            T((androidx.viewpager.widget.a) null, false);
        }
        this.f25086x1 = z11;
    }

    private void W() {
        int size = this.f25060b.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f25060b.get(i10).E();
        }
    }

    private void X(@NonNull LinearLayout.LayoutParams layoutParams) {
        float f10;
        if (this.D == 1 && this.A == 0) {
            layoutParams.width = 0;
            f10 = 1.0f;
        } else {
            layoutParams.width = -2;
            f10 = 0.0f;
        }
        layoutParams.weight = f10;
    }

    @Dimension(unit = 0)
    private int getDefaultHeight() {
        int size = this.f25060b.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                g gVar = this.f25060b.get(i10);
                if (gVar != null && gVar.h() != null && !TextUtils.isEmpty(gVar.n())) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        return (!z10 || this.E) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i10 = this.f25084w;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.D;
        if (i11 == 0 || i11 == 2) {
            return this.f25087y;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f25063d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void m(@NonNull TabItem tabItem) {
        g I2 = I();
        CharSequence charSequence = tabItem.f25043a;
        if (charSequence != null) {
            I2.D(charSequence);
        }
        Drawable drawable = tabItem.f25044b;
        if (drawable != null) {
            I2.x(drawable);
        }
        int i10 = tabItem.f25045c;
        if (i10 != 0) {
            I2.u(i10);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            I2.t(tabItem.getContentDescription());
        }
        i(I2);
    }

    private void n(@NonNull g gVar) {
        TabView tabView = gVar.f25122i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f25063d.addView(tabView, gVar.k(), w());
    }

    private void o(View view) {
        if (view instanceof TabItem) {
            m((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void p(int i10) {
        if (i10 != -1) {
            if (getWindowToken() == null || !ViewCompat.U0(this) || this.f25063d.d()) {
                setScrollPosition(i10, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int s10 = s(i10, 0.0f);
            if (scrollX != s10) {
                C();
                this.Q.setIntValues(new int[]{scrollX, s10});
                this.Q.start();
            }
            this.f25063d.c(i10, this.B);
        }
    }

    private void q(int i10) {
        f fVar;
        int i11;
        if (i10 != 0) {
            i11 = 1;
            if (i10 == 1) {
                fVar = this.f25063d;
                fVar.setGravity(i11);
            } else if (i10 != 2) {
                return;
            }
        } else {
            Log.w(M3, "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        }
        fVar = this.f25063d;
        i11 = d0.f9814b;
        fVar.setGravity(i11);
    }

    private void r() {
        int i10 = this.D;
        ViewCompat.d2(this.f25063d, (i10 == 0 || i10 == 2) ? Math.max(0, this.f25089z - this.f25064e) : 0, 0, 0, 0);
        int i11 = this.D;
        if (i11 == 0) {
            q(this.A);
        } else if (i11 == 1 || i11 == 2) {
            if (this.A == 2) {
                Log.w(M3, "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f25063d.setGravity(1);
        }
        Y(true);
    }

    private int s(int i10, float f10) {
        View childAt;
        int i11 = this.D;
        int i12 = 0;
        if ((i11 != 0 && i11 != 2) || (childAt = this.f25063d.getChildAt(i10)) == null) {
            return 0;
        }
        int i13 = i10 + 1;
        View childAt2 = i13 < this.f25063d.getChildCount() ? this.f25063d.getChildAt(i13) : null;
        int width = childAt.getWidth();
        if (childAt2 != null) {
            i12 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i14 = (int) (((float) (width + i12)) * 0.5f * f10);
        return ViewCompat.Z(this) == 0 ? left + i14 : left - i14;
    }

    private void setSelectedTabView(int i10) {
        int childCount = this.f25063d.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = this.f25063d.getChildAt(i11);
                boolean z10 = true;
                if ((i11 != i10 || childAt.isSelected()) && (i11 == i10 || !childAt.isSelected())) {
                    childAt.setSelected(i11 == i10);
                    if (i11 != i10) {
                        z10 = false;
                    }
                    childAt.setActivated(z10);
                } else {
                    childAt.setSelected(i11 == i10);
                    if (i11 != i10) {
                        z10 = false;
                    }
                    childAt.setActivated(z10);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).A();
                    }
                }
                i11++;
            }
        }
    }

    private void u(@NonNull g gVar, int i10) {
        gVar.z(i10);
        this.f25060b.add(i10, gVar);
        int size = this.f25060b.size();
        int i11 = -1;
        for (int i12 = i10 + 1; i12 < size; i12++) {
            if (this.f25060b.get(i12).k() == this.f25059a) {
                i11 = i12;
            }
            this.f25060b.get(i12).z(i12);
        }
        this.f25059a = i11;
    }

    @NonNull
    private static ColorStateList v(int i10, int i11) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10});
    }

    @NonNull
    private LinearLayout.LayoutParams w() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        X(layoutParams);
        return layoutParams;
    }

    @NonNull
    private TabView y(@NonNull g gVar) {
        q.a<TabView> aVar = this.V1;
        TabView acquire = aVar != null ? aVar.acquire() : null;
        if (acquire == null) {
            acquire = new TabView(getContext());
        }
        acquire.setTab(gVar);
        acquire.setFocusable(true);
        acquire.setMinimumWidth(getTabMinWidth());
        acquire.setContentDescription(TextUtils.isEmpty(gVar.f25117d) ? gVar.f25116c : gVar.f25117d);
        return acquire;
    }

    private void z(@NonNull g gVar) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            this.M.get(size).N(gVar);
        }
    }

    @Nullable
    public g D(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return this.f25060b.get(i10);
    }

    public boolean E() {
        return this.I;
    }

    public boolean F() {
        return this.E;
    }

    public boolean H() {
        return this.F;
    }

    @NonNull
    public g I() {
        g x10 = x();
        x10.f25121h = this;
        x10.f25122i = y(x10);
        if (x10.f25123j != -1) {
            x10.f25122i.setId(x10.f25123j);
        }
        return x10;
    }

    /* access modifiers changed from: package-private */
    public void J() {
        int currentItem;
        L();
        androidx.viewpager.widget.a aVar = this.W;
        if (aVar != null) {
            int e10 = aVar.e();
            for (int i10 = 0; i10 < e10; i10++) {
                l(I().D(this.W.g(i10)), false);
            }
            ViewPager viewPager = this.S;
            if (viewPager != null && e10 > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                R(D(currentItem));
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean K(g gVar) {
        return E3.a(gVar);
    }

    public void L() {
        for (int childCount = this.f25063d.getChildCount() - 1; childCount >= 0; childCount--) {
            Q(childCount);
        }
        Iterator<g> it2 = this.f25060b.iterator();
        while (it2.hasNext()) {
            g next = it2.next();
            it2.remove();
            next.q();
            K(next);
        }
        this.f25062c = null;
    }

    @Deprecated
    public void M(@Nullable c cVar) {
        this.M.remove(cVar);
    }

    public void N(@NonNull d dVar) {
        M(dVar);
    }

    public void O(@NonNull g gVar) {
        if (gVar.f25121h == this) {
            P(gVar.k());
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    public void P(int i10) {
        g gVar = this.f25062c;
        int k10 = gVar != null ? gVar.k() : 0;
        Q(i10);
        g remove = this.f25060b.remove(i10);
        if (remove != null) {
            remove.q();
            K(remove);
        }
        int size = this.f25060b.size();
        int i11 = -1;
        for (int i12 = i10; i12 < size; i12++) {
            if (this.f25060b.get(i12).k() == this.f25059a) {
                i11 = i12;
            }
            this.f25060b.get(i12).z(i12);
        }
        this.f25059a = i11;
        if (k10 == i10) {
            R(this.f25060b.isEmpty() ? null : this.f25060b.get(Math.max(0, i10 - 1)));
        }
    }

    public void R(@Nullable g gVar) {
        S(gVar, true);
    }

    public void S(@Nullable g gVar, boolean z10) {
        g gVar2 = this.f25062c;
        if (gVar2 != gVar) {
            int k10 = gVar != null ? gVar.k() : -1;
            if (z10) {
                if ((gVar2 == null || gVar2.k() == -1) && k10 != -1) {
                    setScrollPosition(k10, 0.0f, true);
                } else {
                    p(k10);
                }
                if (k10 != -1) {
                    setSelectedTabView(k10);
                }
            }
            this.f25062c = gVar;
            if (!(gVar2 == null || gVar2.f25121h == null)) {
                B(gVar2);
            }
            if (gVar != null) {
                A(gVar);
            }
        } else if (gVar2 != null) {
            z(gVar);
            p(gVar.k());
        }
    }

    /* access modifiers changed from: package-private */
    public void T(@Nullable androidx.viewpager.widget.a aVar, boolean z10) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.a aVar2 = this.W;
        if (!(aVar2 == null || (dataSetObserver = this.f25061b1) == null)) {
            aVar2.u(dataSetObserver);
        }
        this.W = aVar;
        if (z10 && aVar != null) {
            if (this.f25061b1 == null) {
                this.f25061b1 = new e();
            }
            aVar.m(this.f25061b1);
        }
        J();
    }

    /* access modifiers changed from: package-private */
    public void U(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        int round = Math.round(((float) i10) + f10);
        if (round >= 0 && round < this.f25063d.getChildCount()) {
            if (z11) {
                this.f25063d.h(i10, f10);
            }
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.Q.cancel();
            }
            int s10 = s(i10, f10);
            int scrollX = getScrollX();
            boolean z13 = (i10 < getSelectedTabPosition() && s10 >= scrollX) || (i10 > getSelectedTabPosition() && s10 <= scrollX) || i10 == getSelectedTabPosition();
            if (ViewCompat.Z(this) == 1) {
                z13 = (i10 < getSelectedTabPosition() && s10 <= scrollX) || (i10 > getSelectedTabPosition() && s10 >= scrollX) || i10 == getSelectedTabPosition();
            }
            if (z13 || this.f25088y1 == 1 || z12) {
                if (i10 < 0) {
                    s10 = 0;
                }
                scrollTo(s10, 0);
            }
            if (z10) {
                setSelectedTabView(round);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(boolean z10) {
        for (int i10 = 0; i10 < this.f25063d.getChildCount(); i10++) {
            View childAt = this.f25063d.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            X((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z10) {
                childAt.requestLayout();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void Z(int i10) {
        this.f25088y1 = i10;
    }

    public void addView(View view) {
        o(view);
    }

    public void addView(View view, int i10) {
        o(view);
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        o(view);
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        o(view);
    }

    @Deprecated
    public void g(@Nullable c cVar) {
        if (!this.M.contains(cVar)) {
            this.M.add(cVar);
        }
    }

    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        g gVar = this.f25062c;
        if (gVar != null) {
            return gVar.k();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f25060b.size();
    }

    public int getTabGravity() {
        return this.A;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f25073m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.H;
    }

    public int getTabIndicatorGravity() {
        return this.C;
    }

    /* access modifiers changed from: package-private */
    public int getTabMaxWidth() {
        return this.f25082v;
    }

    public int getTabMode() {
        return this.D;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f25074n;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f25075o;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f25072l;
    }

    public void h(@NonNull d dVar) {
        g(dVar);
    }

    public void i(@NonNull g gVar) {
        l(gVar, this.f25060b.isEmpty());
    }

    public void j(@NonNull g gVar, int i10) {
        k(gVar, i10, this.f25060b.isEmpty());
    }

    public void k(@NonNull g gVar, int i10, boolean z10) {
        if (gVar.f25121h == this) {
            u(gVar, i10);
            n(gVar);
            if (z10) {
                gVar.r();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public void l(@NonNull g gVar, boolean z10) {
        k(gVar, this.f25060b.size(), z10);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
        if (this.S == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                V((ViewPager) parent, true, true);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f25086x1) {
            setupWithViewPager((ViewPager) null);
            this.f25086x1 = false;
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NonNull Canvas canvas) {
        for (int i10 = 0; i10 < this.f25063d.getChildCount(); i10++) {
            View childAt = this.f25063d.getChildAt(i10);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m(canvas);
            }
        }
        super.onDraw(canvas);
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f0.c2(accessibilityNodeInfo).b1(f0.c.f(1, getTabCount(), false, 1));
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return G() && super.onInterceptTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0073, code lost:
        if (r0 != 2) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007e, code lost:
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0080, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008a, code lost:
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L_0x0080;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.j0.g(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L_0x002e
            if (r1 == 0) goto L_0x001f
            goto L_0x0041
        L_0x001f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L_0x0041
        L_0x002e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L_0x0041
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L_0x0041
            android.view.View r1 = r6.getChildAt(r4)
            r1.setMinimumHeight(r0)
        L_0x0041:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L_0x005f
            int r1 = r6.f25085x
            if (r1 <= 0) goto L_0x0050
            goto L_0x005d
        L_0x0050:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.j0.g(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L_0x005d:
            r6.f25082v = r1
        L_0x005f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto L_0x00ad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.D
            if (r0 == 0) goto L_0x0082
            if (r0 == r5) goto L_0x0076
            r1 = 2
            if (r0 == r1) goto L_0x0082
            goto L_0x008d
        L_0x0076:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L_0x008d
        L_0x0080:
            r4 = r5
            goto L_0x008d
        L_0x0082:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto L_0x008d
            goto L_0x0080
        L_0x008d:
            if (r4 == 0) goto L_0x00ad
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || G()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        j.d(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.E != z10) {
            this.E = z10;
            for (int i10 = 0; i10 < this.f25063d.getChildCount(); i10++) {
                View childAt = this.f25063d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).z();
                }
            }
            r();
        }
    }

    public void setInlineLabelResource(@BoolRes int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable c cVar) {
        c cVar2 = this.L;
        if (cVar2 != null) {
            M(cVar2);
        }
        this.L = cVar;
        if (cVar != null) {
            g(cVar);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    /* access modifiers changed from: package-private */
    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        C();
        this.Q.addListener(animatorListener);
    }

    public void setScrollPosition(int i10, float f10, boolean z10) {
        setScrollPosition(i10, f10, z10, true);
    }

    public void setScrollPosition(int i10, float f10, boolean z10, boolean z11) {
        U(i10, f10, z10, z11, true);
    }

    public void setSelectedTabIndicator(@DrawableRes int i10) {
        setSelectedTabIndicator(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = androidx.core.graphics.drawable.d.r(drawable).mutate();
        this.f25075o = mutate;
        y2.a.j(mutate, this.f25076p);
        int i10 = this.G;
        if (i10 == -1) {
            i10 = this.f25075o.getIntrinsicHeight();
        }
        this.f25063d.i(i10);
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i10) {
        this.f25076p = i10;
        y2.a.j(this.f25075o, i10);
        Y(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.C != i10) {
            this.C = i10;
            ViewCompat.n1(this.f25063d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.G = i10;
        this.f25063d.i(i10);
    }

    public void setTabGravity(int i10) {
        if (this.A != i10) {
            this.A = i10;
            r();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f25073m != colorStateList) {
            this.f25073m = colorStateList;
            W();
        }
    }

    public void setTabIconTintResource(@ColorRes int i10) {
        setTabIconTint(e.a.a(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        c cVar;
        this.H = i10;
        if (i10 == 0) {
            cVar = new c();
        } else if (i10 == 1) {
            cVar = new a();
        } else if (i10 == 2) {
            cVar = new b();
        } else {
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
        this.J = cVar;
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.F = z10;
        this.f25063d.g();
        ViewCompat.n1(this.f25063d);
    }

    public void setTabMode(int i10) {
        if (i10 != this.D) {
            this.D = i10;
            r();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f25074n != colorStateList) {
            this.f25074n = colorStateList;
            for (int i10 = 0; i10 < this.f25063d.getChildCount(); i10++) {
                View childAt = this.f25063d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).y(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i10) {
        setTabRippleColor(e.a.a(getContext(), i10));
    }

    public void setTabTextColors(int i10, int i11) {
        setTabTextColors(v(i10, i11));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f25072l != colorStateList) {
            this.f25072l = colorStateList;
            W();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable androidx.viewpager.widget.a aVar) {
        T(aVar, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.I != z10) {
            this.I = z10;
            for (int i10 = 0; i10 < this.f25063d.getChildCount(); i10++) {
                View childAt = this.f25063d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).y(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager, boolean z10) {
        V(viewPager, z10, false);
    }

    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public void t() {
        this.M.clear();
    }

    /* access modifiers changed from: protected */
    public g x() {
        g acquire = E3.acquire();
        return acquire == null ? new g() : acquire;
    }
}
