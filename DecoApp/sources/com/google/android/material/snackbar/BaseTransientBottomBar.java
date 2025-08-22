package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.o1;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.j0;
import com.google.android.material.internal.k0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import v2.a;

public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = -2;
    public static final int D = -1;
    public static final int E = 0;
    static final int F = 250;
    static final int G = 180;
    private static final TimeInterpolator H = com.google.android.material.animation.b.f22512b;
    private static final int I = 150;
    private static final int J = 75;
    private static final TimeInterpolator K = com.google.android.material.animation.b.f22511a;
    private static final TimeInterpolator L = com.google.android.material.animation.b.f22514d;
    private static final float M = 0.8f;
    @NonNull
    static final Handler N = new Handler(Looper.getMainLooper(), new h());
    static final int O = 0;
    static final int P = 1;
    /* access modifiers changed from: private */
    public static final boolean Q = false;
    private static final int[] R = {a.c.snackbarStyle};
    /* access modifiers changed from: private */
    public static final String S = BaseTransientBottomBar.class.getSimpleName();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final int f24950a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f24951b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f24952c;

    /* renamed from: d  reason: collision with root package name */
    private final TimeInterpolator f24953d;

    /* renamed from: e  reason: collision with root package name */
    private final TimeInterpolator f24954e;

    /* renamed from: f  reason: collision with root package name */
    private final TimeInterpolator f24955f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final ViewGroup f24956g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final Context f24957h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    protected final SnackbarBaseLayout f24958i;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final a f24959j;

    /* renamed from: k  reason: collision with root package name */
    private int f24960k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f24961l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private q f24962m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f24963n;
    @RequiresApi(29)

    /* renamed from: o  reason: collision with root package name */
    private final Runnable f24964o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f24965p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f24966q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public int f24967r;

    /* renamed from: s  reason: collision with root package name */
    private int f24968s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public int f24969t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public int f24970u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f24971v;

    /* renamed from: w  reason: collision with root package name */
    private List<BaseCallback<B>> f24972w;

    /* renamed from: x  reason: collision with root package name */
    private Behavior f24973x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private final AccessibilityManager f24974y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    d.b f24975z;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface AnimationMode {
    }

    public static abstract class BaseCallback<B> {

        /* renamed from: a  reason: collision with root package name */
        public static final int f24976a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f24977b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f24978c = 2;

        /* renamed from: d  reason: collision with root package name */
        public static final int f24979d = 3;

        /* renamed from: e  reason: collision with root package name */
        public static final int f24980e = 4;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface DismissEvent {
        }

        public void a(B b10, int i10) {
        }

        public void b(B b10) {
        }
    }

    public static class Behavior extends SwipeDismissBehavior<View> {
        @NonNull

        /* renamed from: z  reason: collision with root package name */
        private final r f24981z = new r(this);

        /* access modifiers changed from: private */
        public void Z(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f24981z.c(baseTransientBottomBar);
        }

        public boolean K(View view) {
            return this.f24981z.a(view);
        }

        public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            this.f24981z.b(coordinatorLayout, view, motionEvent);
            return super.o(coordinatorLayout, view, motionEvent);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @IntRange(from = -2)
    @Retention(RetentionPolicy.SOURCE)
    public @interface Duration {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: l  reason: collision with root package name */
        private static final View.OnTouchListener f24982l = new a();
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private BaseTransientBottomBar<?> f24983a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        com.google.android.material.shape.n f24984b;

        /* renamed from: c  reason: collision with root package name */
        private int f24985c;

        /* renamed from: d  reason: collision with root package name */
        private final float f24986d;

        /* renamed from: e  reason: collision with root package name */
        private final float f24987e;

        /* renamed from: f  reason: collision with root package name */
        private final int f24988f;

        /* renamed from: g  reason: collision with root package name */
        private final int f24989g;

        /* renamed from: h  reason: collision with root package name */
        private ColorStateList f24990h;

        /* renamed from: i  reason: collision with root package name */
        private PorterDuff.Mode f24991i;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        public Rect f24992j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f24993k;

        class a implements View.OnTouchListener {
            a() {
            }

            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected SnackbarBaseLayout(@NonNull Context context) {
            this(context, (AttributeSet) null);
        }

        protected SnackbarBaseLayout(@NonNull Context context, AttributeSet attributeSet) {
            super(d3.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a.o.SnackbarLayout);
            int i10 = a.o.SnackbarLayout_elevation;
            if (obtainStyledAttributes.hasValue(i10)) {
                ViewCompat.N1(this, (float) obtainStyledAttributes.getDimensionPixelSize(i10, 0));
            }
            this.f24985c = obtainStyledAttributes.getInt(a.o.SnackbarLayout_animationMode, 0);
            if (obtainStyledAttributes.hasValue(a.o.SnackbarLayout_shapeAppearance) || obtainStyledAttributes.hasValue(a.o.SnackbarLayout_shapeAppearanceOverlay)) {
                this.f24984b = com.google.android.material.shape.n.e(context2, attributeSet, 0, 0).m();
            }
            this.f24986d = obtainStyledAttributes.getFloat(a.o.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(com.google.android.material.resources.c.a(context2, obtainStyledAttributes, a.o.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(j0.r(obtainStyledAttributes.getInt(a.o.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f24987e = obtainStyledAttributes.getFloat(a.o.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f24988f = obtainStyledAttributes.getDimensionPixelSize(a.o.SnackbarLayout_android_maxWidth, -1);
            this.f24989g = obtainStyledAttributes.getDimensionPixelSize(a.o.SnackbarLayout_maxActionInlineWidth, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f24982l);
            setFocusable(true);
            if (getBackground() == null) {
                ViewCompat.I1(this, d());
            }
        }

        @NonNull
        private Drawable d() {
            int q10 = com.google.android.material.color.n.q(this, a.c.colorSurface, a.c.colorOnSurface, getBackgroundOverlayColorAlpha());
            com.google.android.material.shape.n nVar = this.f24984b;
            Drawable j10 = nVar != null ? BaseTransientBottomBar.z(q10, nVar) : BaseTransientBottomBar.y(q10, getResources());
            ColorStateList colorStateList = this.f24990h;
            Drawable r10 = androidx.core.graphics.drawable.d.r(j10);
            if (colorStateList != null) {
                androidx.core.graphics.drawable.d.o(r10, this.f24990h);
            }
            return r10;
        }

        private void e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f24992j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        /* access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f24983a = baseTransientBottomBar;
        }

        /* access modifiers changed from: package-private */
        public void c(ViewGroup viewGroup) {
            this.f24993k = true;
            viewGroup.addView(this);
            this.f24993k = false;
        }

        /* access modifiers changed from: package-private */
        public float getActionTextColorAlpha() {
            return this.f24987e;
        }

        /* access modifiers changed from: package-private */
        public int getAnimationMode() {
            return this.f24985c;
        }

        /* access modifiers changed from: package-private */
        public float getBackgroundOverlayColorAlpha() {
            return this.f24986d;
        }

        /* access modifiers changed from: package-private */
        public int getMaxInlineActionWidth() {
            return this.f24989g;
        }

        /* access modifiers changed from: package-private */
        public int getMaxWidth() {
            return this.f24988f;
        }

        /* access modifiers changed from: protected */
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f24983a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.V();
            }
            ViewCompat.v1(this);
        }

        /* access modifiers changed from: protected */
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f24983a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.W();
            }
        }

        /* access modifiers changed from: protected */
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f24983a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.X();
            }
        }

        /* access modifiers changed from: protected */
        public void onMeasure(int i10, int i11) {
            int i12;
            super.onMeasure(i10, i11);
            if (this.f24988f > 0 && getMeasuredWidth() > (i12 = this.f24988f)) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void setAnimationMode(int i10) {
            this.f24985c = i10;
        }

        public void setBackground(@Nullable Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        public void setBackgroundDrawable(@Nullable Drawable drawable) {
            if (!(drawable == null || this.f24990h == null)) {
                drawable = androidx.core.graphics.drawable.d.r(drawable.mutate());
                androidx.core.graphics.drawable.d.o(drawable, this.f24990h);
                androidx.core.graphics.drawable.d.p(drawable, this.f24991i);
            }
            super.setBackgroundDrawable(drawable);
        }

        public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            this.f24990h = colorStateList;
            if (getBackground() != null) {
                Drawable r10 = androidx.core.graphics.drawable.d.r(getBackground().mutate());
                androidx.core.graphics.drawable.d.o(r10, colorStateList);
                androidx.core.graphics.drawable.d.p(r10, this.f24991i);
                if (r10 != getBackground()) {
                    super.setBackgroundDrawable(r10);
                }
            }
        }

        public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            this.f24991i = mode;
            if (getBackground() != null) {
                Drawable r10 = androidx.core.graphics.drawable.d.r(getBackground().mutate());
                androidx.core.graphics.drawable.d.p(r10, mode);
                if (r10 != getBackground()) {
                    super.setBackgroundDrawable(r10);
                }
            }
        }

        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (!this.f24993k && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                e((ViewGroup.MarginLayoutParams) layoutParams);
                BaseTransientBottomBar<?> baseTransientBottomBar = this.f24983a;
                if (baseTransientBottomBar != null) {
                    baseTransientBottomBar.t0();
                }
            }
        }

        public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f24982l);
            super.setOnClickListener(onClickListener);
        }
    }

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f24994a;

        a(int i10) {
            this.f24994a = i10;
        }

        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.Y(this.f24994a);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f24958i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f24958i.setScaleX(floatValue);
            BaseTransientBottomBar.this.f24958i.setScaleY(floatValue);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.Z();
        }

        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f24959j.a(BaseTransientBottomBar.this.f24952c - BaseTransientBottomBar.this.f24950a, BaseTransientBottomBar.this.f24950a);
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private int f24999a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f25000b;

        e(int i10) {
            this.f25000b = i10;
            this.f24999a = i10;
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.Q) {
                ViewCompat.f1(BaseTransientBottomBar.this.f24958i, intValue - this.f24999a);
            } else {
                BaseTransientBottomBar.this.f24958i.setTranslationY((float) intValue);
            }
            this.f24999a = intValue;
        }
    }

    class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f25002a;

        f(int i10) {
            this.f25002a = i10;
        }

        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.Y(this.f25002a);
        }

        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f24959j.b(0, BaseTransientBottomBar.this.f24951b);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private int f25004a = 0;

        g() {
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.Q) {
                ViewCompat.f1(BaseTransientBottomBar.this.f24958i, intValue - this.f25004a);
            } else {
                BaseTransientBottomBar.this.f24958i.setTranslationY((float) intValue);
            }
            this.f25004a = intValue;
        }
    }

    class h implements Handler.Callback {
        h() {
        }

        public boolean handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).n0();
                return true;
            } else if (i10 != 1) {
                return false;
            } else {
                ((BaseTransientBottomBar) message.obj).P(message.arg1);
                return true;
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f24958i != null && baseTransientBottomBar.f24957h != null) {
                int height = (k0.b(BaseTransientBottomBar.this.f24957h).height() - BaseTransientBottomBar.this.N()) + ((int) BaseTransientBottomBar.this.f24958i.getTranslationY());
                if (height >= BaseTransientBottomBar.this.f24969t) {
                    BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                    int unused = baseTransientBottomBar2.f24970u = baseTransientBottomBar2.f24969t;
                    return;
                }
                ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f24958i.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    Log.w(BaseTransientBottomBar.S, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                    return;
                }
                BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
                int unused2 = baseTransientBottomBar3.f24970u = baseTransientBottomBar3.f24969t;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f24969t - height;
                BaseTransientBottomBar.this.f24958i.requestLayout();
            }
        }
    }

    class j implements o1 {
        j() {
        }

        @NonNull
        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            int unused = BaseTransientBottomBar.this.f24965p = windowInsetsCompat.o();
            int unused2 = BaseTransientBottomBar.this.f24966q = windowInsetsCompat.p();
            int unused3 = BaseTransientBottomBar.this.f24967r = windowInsetsCompat.q();
            BaseTransientBottomBar.this.t0();
            return windowInsetsCompat;
        }
    }

    class k extends androidx.core.view.a {
        k() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.a(1048576);
            f0Var.g1(true);
        }

        public boolean F(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.F(view, i10, bundle);
            }
            BaseTransientBottomBar.this.A();
            return true;
        }
    }

    class l implements d.b {
        l() {
        }

        public void a() {
            Handler handler = BaseTransientBottomBar.N;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        public void b(int i10) {
            Handler handler = BaseTransientBottomBar.N;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }
    }

    class m implements Runnable {
        m() {
        }

        public void run() {
            BaseTransientBottomBar.this.Y(3);
        }
    }

    class n implements SwipeDismissBehavior.c {
        n() {
        }

        public void a(@NonNull View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.B(0);
        }

        public void b(int i10) {
            if (i10 == 0) {
                d.c().l(BaseTransientBottomBar.this.f24975z);
            } else if (i10 == 1 || i10 == 2) {
                d.c().k(BaseTransientBottomBar.this.f24975z);
            }
        }
    }

    class o implements Runnable {
        o() {
        }

        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f24958i;
            if (snackbarBaseLayout != null) {
                if (snackbarBaseLayout.getParent() != null) {
                    BaseTransientBottomBar.this.f24958i.setVisibility(0);
                }
                if (BaseTransientBottomBar.this.f24958i.getAnimationMode() == 1) {
                    BaseTransientBottomBar.this.p0();
                } else {
                    BaseTransientBottomBar.this.r0();
                }
            }
        }
    }

    class p extends AnimatorListenerAdapter {
        p() {
        }

        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.Z();
        }
    }

    static class q implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<BaseTransientBottomBar> f25014a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<View> f25015b;

        private q(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            this.f25014a = new WeakReference<>(baseTransientBottomBar);
            this.f25015b = new WeakReference<>(view);
        }

        static q a(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            q qVar = new q(baseTransientBottomBar, view);
            if (ViewCompat.O0(view)) {
                j0.a(view, qVar);
            }
            view.addOnAttachStateChangeListener(qVar);
            return qVar;
        }

        private boolean d() {
            if (this.f25014a.get() != null) {
                return false;
            }
            c();
            return true;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public View b() {
            return this.f25015b.get();
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (this.f25015b.get() != null) {
                this.f25015b.get().removeOnAttachStateChangeListener(this);
                j0.s(this.f25015b.get(), this);
            }
            this.f25015b.clear();
            this.f25014a.clear();
        }

        public void onGlobalLayout() {
            if (!d() && this.f25014a.get().f24963n) {
                this.f25014a.get().a0();
            }
        }

        public void onViewAttachedToWindow(View view) {
            if (!d()) {
                j0.a(view, this);
            }
        }

        public void onViewDetachedFromWindow(View view) {
            if (!d()) {
                j0.s(view, this);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class r {

        /* renamed from: a  reason: collision with root package name */
        private d.b f25016a;

        public r(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.V(0.1f);
            swipeDismissBehavior.S(0.6f);
            swipeDismissBehavior.W(0);
        }

        public boolean a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        public void b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    d.c().l(this.f25016a);
                }
            } else if (coordinatorLayout.D(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                d.c().k(this.f25016a);
            }
        }

        public void c(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f25016a = baseTransientBottomBar.f24975z;
        }
    }

    @Deprecated
    public interface s extends a {
    }

    protected BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull a aVar) {
        this.f24963n = false;
        this.f24964o = new i();
        this.f24975z = new l();
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        } else if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        } else if (aVar != null) {
            this.f24956g = viewGroup;
            this.f24959j = aVar;
            this.f24957h = context;
            b0.a(context);
            SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(K(), viewGroup, false);
            this.f24958i = snackbarBaseLayout;
            snackbarBaseLayout.setBaseTransientBottomBar(this);
            if (view instanceof SnackbarContentLayout) {
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
                snackbarContentLayout.c(snackbarBaseLayout.getActionTextColorAlpha());
                snackbarContentLayout.setMaxInlineActionWidth(snackbarBaseLayout.getMaxInlineActionWidth());
            }
            snackbarBaseLayout.addView(view);
            ViewCompat.D1(snackbarBaseLayout, 1);
            ViewCompat.R1(snackbarBaseLayout, 1);
            ViewCompat.O1(snackbarBaseLayout, true);
            ViewCompat.a2(snackbarBaseLayout, new j());
            ViewCompat.B1(snackbarBaseLayout, new k());
            this.f24974y = (AccessibilityManager) context.getSystemService("accessibility");
            int i10 = a.c.motionDurationLong2;
            this.f24952c = c3.a.f(context, i10, 250);
            this.f24950a = c3.a.f(context, i10, 150);
            this.f24951b = c3.a.f(context, a.c.motionDurationMedium1, 75);
            int i11 = a.c.motionEasingEmphasizedInterpolator;
            this.f24953d = c3.a.g(context, i11, K);
            this.f24955f = c3.a.g(context, i11, L);
            this.f24954e = c3.a.g(context, i11, H);
        } else {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
    }

    protected BaseTransientBottomBar(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull a aVar) {
        this(viewGroup.getContext(), viewGroup, view, aVar);
    }

    private ValueAnimator C(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f24953d);
        ofFloat.addUpdateListener(new b());
        return ofFloat;
    }

    private ValueAnimator J(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f24955f);
        ofFloat.addUpdateListener(new c());
        return ofFloat;
    }

    private int L() {
        int height = this.f24958i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f24958i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* access modifiers changed from: private */
    public int N() {
        int[] iArr = new int[2];
        this.f24958i.getLocationOnScreen(iArr);
        return iArr[1] + this.f24958i.getHeight();
    }

    private boolean U() {
        ViewGroup.LayoutParams layoutParams = this.f24958i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.e) && (((CoordinatorLayout.e) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    /* access modifiers changed from: private */
    public void a0() {
        this.f24968s = x();
        t0();
    }

    private void j0(CoordinatorLayout.e eVar) {
        SwipeDismissBehavior swipeDismissBehavior = this.f24973x;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = I();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).Z(this);
        }
        swipeDismissBehavior.T(new n());
        eVar.q(swipeDismissBehavior);
        if (D() == null) {
            eVar.f8055g = 80;
        }
    }

    private boolean l0() {
        return this.f24969t > 0 && !this.f24961l && U();
    }

    private void o0() {
        if (k0()) {
            v();
            return;
        }
        if (this.f24958i.getParent() != null) {
            this.f24958i.setVisibility(0);
        }
        Z();
    }

    /* access modifiers changed from: private */
    public void p0() {
        ValueAnimator C2 = C(0.0f, 1.0f);
        ValueAnimator J2 = J(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{C2, J2});
        animatorSet.setDuration((long) this.f24950a);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    private void q0(int i10) {
        ValueAnimator C2 = C(1.0f, 0.0f);
        C2.setDuration((long) this.f24951b);
        C2.addListener(new a(i10));
        C2.start();
    }

    /* access modifiers changed from: private */
    public void r0() {
        int L2 = L();
        if (Q) {
            ViewCompat.f1(this.f24958i, L2);
        } else {
            this.f24958i.setTranslationY((float) L2);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(new int[]{L2, 0});
        valueAnimator.setInterpolator(this.f24954e);
        valueAnimator.setDuration((long) this.f24952c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e(L2));
        valueAnimator.start();
    }

    private void s0(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(new int[]{0, L()});
        valueAnimator.setInterpolator(this.f24954e);
        valueAnimator.setDuration((long) this.f24952c);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* access modifiers changed from: private */
    public void t0() {
        String str;
        String str2;
        ViewGroup.LayoutParams layoutParams = this.f24958i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            str = S;
            str2 = "Unable to update margins because layout params are not MarginLayoutParams";
        } else if (this.f24958i.f24992j == null) {
            str = S;
            str2 = "Unable to update margins because original view margins are not set";
        } else if (this.f24958i.getParent() != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i10 = this.f24958i.f24992j.bottom + (D() != null ? this.f24968s : this.f24965p);
            int i11 = this.f24958i.f24992j.left + this.f24966q;
            int i12 = this.f24958i.f24992j.right + this.f24967r;
            int i13 = this.f24958i.f24992j.top;
            boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
            if (z10) {
                marginLayoutParams.bottomMargin = i10;
                marginLayoutParams.leftMargin = i11;
                marginLayoutParams.rightMargin = i12;
                marginLayoutParams.topMargin = i13;
                this.f24958i.requestLayout();
            }
            if ((z10 || this.f24970u != this.f24969t) && Build.VERSION.SDK_INT >= 29 && l0()) {
                this.f24958i.removeCallbacks(this.f24964o);
                this.f24958i.post(this.f24964o);
                return;
            }
            return;
        } else {
            return;
        }
        Log.w(str, str2);
    }

    private void w(int i10) {
        if (this.f24958i.getAnimationMode() == 1) {
            q0(i10);
        } else {
            s0(i10);
        }
    }

    private int x() {
        if (D() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        D().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f24956g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f24956g.getHeight()) - i10;
    }

    /* access modifiers changed from: private */
    @NonNull
    public static GradientDrawable y(@ColorInt int i10, @NonNull Resources resources) {
        float dimension = resources.getDimension(a.f.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* access modifiers changed from: private */
    @NonNull
    public static MaterialShapeDrawable z(@ColorInt int i10, @NonNull com.google.android.material.shape.n nVar) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(nVar);
        materialShapeDrawable.o0(ColorStateList.valueOf(i10));
        return materialShapeDrawable;
    }

    public void A() {
        B(3);
    }

    /* access modifiers changed from: protected */
    public void B(int i10) {
        d.c().b(this.f24975z, i10);
    }

    @Nullable
    public View D() {
        q qVar = this.f24962m;
        if (qVar == null) {
            return null;
        }
        return qVar.b();
    }

    public int E() {
        return this.f24958i.getAnimationMode();
    }

    public Behavior F() {
        return this.f24973x;
    }

    @NonNull
    public Context G() {
        return this.f24957h;
    }

    public int H() {
        return this.f24960k;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public SwipeDismissBehavior<? extends View> I() {
        return new Behavior();
    }

    /* access modifiers changed from: protected */
    @LayoutRes
    public int K() {
        return O() ? a.k.mtrl_layout_snackbar : a.k.design_layout_snackbar;
    }

    @NonNull
    public View M() {
        return this.f24958i;
    }

    /* access modifiers changed from: protected */
    public boolean O() {
        TypedArray obtainStyledAttributes = this.f24957h.obtainStyledAttributes(R);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* access modifiers changed from: package-private */
    public final void P(int i10) {
        if (!k0() || this.f24958i.getVisibility() != 0) {
            Y(i10);
        } else {
            w(i10);
        }
    }

    public boolean Q() {
        return this.f24963n;
    }

    public boolean R() {
        return this.f24961l;
    }

    public boolean S() {
        return d.c().e(this.f24975z);
    }

    public boolean T() {
        return d.c().f(this.f24975z);
    }

    /* access modifiers changed from: package-private */
    public void V() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = this.f24958i.getRootWindowInsets()) != null) {
            this.f24969t = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            t0();
        }
    }

    /* access modifiers changed from: package-private */
    public void W() {
        if (T()) {
            N.post(new m());
        }
    }

    /* access modifiers changed from: package-private */
    public void X() {
        if (this.f24971v) {
            o0();
            this.f24971v = false;
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(int i10) {
        d.c().i(this.f24975z);
        List<BaseCallback<B>> list = this.f24972w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f24972w.get(size).a(this, i10);
            }
        }
        ViewParent parent = this.f24958i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f24958i);
        }
    }

    /* access modifiers changed from: package-private */
    public void Z() {
        d.c().j(this.f24975z);
        List<BaseCallback<B>> list = this.f24972w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f24972w.get(size).b(this);
            }
        }
    }

    @NonNull
    public B b0(@Nullable BaseCallback<B> baseCallback) {
        List<BaseCallback<B>> list;
        if (baseCallback == null || (list = this.f24972w) == null) {
            return this;
        }
        list.remove(baseCallback);
        return this;
    }

    @NonNull
    public B c0(@IdRes int i10) {
        View findViewById = this.f24956g.findViewById(i10);
        if (findViewById != null) {
            return d0(findViewById);
        }
        throw new IllegalArgumentException("Unable to find anchor view with id: " + i10);
    }

    @NonNull
    public B d0(@Nullable View view) {
        q qVar = this.f24962m;
        if (qVar != null) {
            qVar.c();
        }
        this.f24962m = view == null ? null : q.a(this, view);
        return this;
    }

    public void e0(boolean z10) {
        this.f24963n = z10;
    }

    @NonNull
    public B f0(int i10) {
        this.f24958i.setAnimationMode(i10);
        return this;
    }

    @NonNull
    public B g0(Behavior behavior) {
        this.f24973x = behavior;
        return this;
    }

    @NonNull
    public B h0(int i10) {
        this.f24960k = i10;
        return this;
    }

    @NonNull
    public B i0(boolean z10) {
        this.f24961l = z10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public boolean k0() {
        AccessibilityManager accessibilityManager = this.f24974y;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public void m0() {
        d.c().n(H(), this.f24975z);
    }

    /* access modifiers changed from: package-private */
    public final void n0() {
        if (this.f24958i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f24958i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.e) {
                j0((CoordinatorLayout.e) layoutParams);
            }
            this.f24958i.c(this.f24956g);
            a0();
            this.f24958i.setVisibility(4);
        }
        if (ViewCompat.U0(this.f24958i)) {
            o0();
        } else {
            this.f24971v = true;
        }
    }

    @NonNull
    public B u(@Nullable BaseCallback<B> baseCallback) {
        if (baseCallback == null) {
            return this;
        }
        if (this.f24972w == null) {
            this.f24972w = new ArrayList();
        }
        this.f24972w.add(baseCallback);
        return this;
    }

    /* access modifiers changed from: package-private */
    public void v() {
        this.f24958i.post(new o());
    }
}
