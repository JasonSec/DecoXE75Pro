package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.a;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.k0;
import androidx.core.view.accessibility.m0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import t.a;

@SuppressLint({"PrivateConstructorForUtilityClass"})
public class ViewCompat {
    public static final int A = 1;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 4;
    public static final int E = 8;
    public static final int F = 16;
    public static final int G = 32;
    private static final AtomicInteger H = new AtomicInteger(1);
    private static Field I = null;
    private static boolean J = false;
    private static Field K = null;
    private static boolean L = false;
    private static Method M = null;
    private static Method N = null;
    private static boolean O = false;
    private static WeakHashMap<View, String> P = null;
    private static WeakHashMap<View, p3> Q = null;
    private static Method R = null;
    private static Field S = null;
    private static boolean T = false;
    private static ThreadLocal<Rect> U = null;
    private static final int[] V = {a.e.accessibility_custom_action_0, a.e.accessibility_custom_action_1, a.e.accessibility_custom_action_2, a.e.accessibility_custom_action_3, a.e.accessibility_custom_action_4, a.e.accessibility_custom_action_5, a.e.accessibility_custom_action_6, a.e.accessibility_custom_action_7, a.e.accessibility_custom_action_8, a.e.accessibility_custom_action_9, a.e.accessibility_custom_action_10, a.e.accessibility_custom_action_11, a.e.accessibility_custom_action_12, a.e.accessibility_custom_action_13, a.e.accessibility_custom_action_14, a.e.accessibility_custom_action_15, a.e.accessibility_custom_action_16, a.e.accessibility_custom_action_17, a.e.accessibility_custom_action_18, a.e.accessibility_custom_action_19, a.e.accessibility_custom_action_20, a.e.accessibility_custom_action_21, a.e.accessibility_custom_action_22, a.e.accessibility_custom_action_23, a.e.accessibility_custom_action_24, a.e.accessibility_custom_action_25, a.e.accessibility_custom_action_26, a.e.accessibility_custom_action_27, a.e.accessibility_custom_action_28, a.e.accessibility_custom_action_29, a.e.accessibility_custom_action_30, a.e.accessibility_custom_action_31};
    private static final q1 W = new x1();
    private static final e X = new e();

    /* renamed from: a  reason: collision with root package name */
    private static final String f9511a = "ViewCompat";
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final int f9512b = 0;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public static final int f9513c = 1;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public static final int f9514d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f9515e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f9516f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f9517g = 2;

    /* renamed from: h  reason: collision with root package name */
    public static final int f9518h = 4;

    /* renamed from: i  reason: collision with root package name */
    public static final int f9519i = 0;

    /* renamed from: j  reason: collision with root package name */
    public static final int f9520j = 1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f9521k = 2;
    @Deprecated

    /* renamed from: l  reason: collision with root package name */
    public static final int f9522l = 0;
    @Deprecated

    /* renamed from: m  reason: collision with root package name */
    public static final int f9523m = 1;
    @Deprecated

    /* renamed from: n  reason: collision with root package name */
    public static final int f9524n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f9525o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f9526p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final int f9527q = 2;

    /* renamed from: r  reason: collision with root package name */
    public static final int f9528r = 3;
    @Deprecated

    /* renamed from: s  reason: collision with root package name */
    public static final int f9529s = 16777215;
    @Deprecated

    /* renamed from: t  reason: collision with root package name */
    public static final int f9530t = -16777216;
    @Deprecated

    /* renamed from: u  reason: collision with root package name */
    public static final int f9531u = 16;
    @Deprecated

    /* renamed from: v  reason: collision with root package name */
    public static final int f9532v = 16777216;

    /* renamed from: w  reason: collision with root package name */
    public static final int f9533w = 0;

    /* renamed from: x  reason: collision with root package name */
    public static final int f9534x = 1;

    /* renamed from: y  reason: collision with root package name */
    public static final int f9535y = 2;

    /* renamed from: z  reason: collision with root package name */
    public static final int f9536z = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FocusDirection {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FocusRealDirection {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FocusRelativeDirection {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface NestedScrollType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollAxis {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollIndicators {
    }

    class a extends f<Boolean> {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(28)
        /* renamed from: i */
        public Boolean d(@NonNull View view) {
            return Boolean.valueOf(q.d(view));
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(28)
        /* renamed from: j */
        public void e(@NonNull View view, Boolean bool) {
            q.i(view, bool.booleanValue());
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class b extends f<CharSequence> {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(28)
        /* renamed from: i */
        public CharSequence d(View view) {
            return q.b(view);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(28)
        /* renamed from: j */
        public void e(View view, CharSequence charSequence) {
            q.h(view, charSequence);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class c extends f<CharSequence> {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(30)
        /* renamed from: i */
        public CharSequence d(View view) {
            return s.a(view);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(30)
        /* renamed from: j */
        public void e(View view, CharSequence charSequence) {
            s.c(view, charSequence);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends f<Boolean> {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(28)
        /* renamed from: i */
        public Boolean d(View view) {
            return Boolean.valueOf(q.c(view));
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(28)
        /* renamed from: j */
        public void e(View view, Boolean bool) {
            q.g(view, bool.booleanValue());
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f9537a = new WeakHashMap<>();

        e() {
        }

        @RequiresApi(19)
        private void b(View view, boolean z10) {
            boolean z11 = view.isShown() && view.getWindowVisibility() == 0;
            if (z10 != z11) {
                ViewCompat.d1(view, z11 ? 16 : 32);
                this.f9537a.put(view, Boolean.valueOf(z11));
            }
        }

        @RequiresApi(19)
        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @RequiresApi(19)
        private void e(View view) {
            h.o(view.getViewTreeObserver(), this);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(19)
        public void a(View view) {
            this.f9537a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (k.b(view)) {
                c(view);
            }
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(19)
        public void d(View view) {
            this.f9537a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @RequiresApi(19)
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry next : this.f9537a.entrySet()) {
                    b((View) next.getKey(), ((Boolean) next.getValue()).booleanValue());
                }
            }
        }

        @RequiresApi(19)
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        public void onViewDetachedFromWindow(View view) {
        }
    }

    static abstract class f<T> {

        /* renamed from: a  reason: collision with root package name */
        private final int f9538a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<T> f9539b;

        /* renamed from: c  reason: collision with root package name */
        private final int f9540c;

        /* renamed from: d  reason: collision with root package name */
        private final int f9541d;

        f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        f(int i10, Class<T> cls, int i11, int i12) {
            this.f9538a = i10;
            this.f9539b = cls;
            this.f9541d = i11;
            this.f9540c = i12;
        }

        private boolean b() {
            return true;
        }

        private boolean c() {
            return Build.VERSION.SDK_INT >= this.f9540c;
        }

        /* access modifiers changed from: package-private */
        public boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* access modifiers changed from: package-private */
        public abstract T d(View view);

        /* access modifiers changed from: package-private */
        public abstract void e(View view, T t10);

        /* access modifiers changed from: package-private */
        public T f(View view) {
            if (c()) {
                return d(view);
            }
            if (!b()) {
                return null;
            }
            T tag = view.getTag(this.f9538a);
            if (this.f9539b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        public void g(View view, T t10) {
            if (c()) {
                e(view, t10);
            } else if (b() && h(f(view), t10)) {
                ViewCompat.C(view);
                view.setTag(this.f9538a, t10);
                ViewCompat.d1(view, this.f9541d);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean h(T t10, T t11) {
            return !t11.equals(t10);
        }
    }

    @RequiresApi(15)
    static class g {
        private g() {
        }

        @DoNotInline
        static boolean a(@NonNull View view) {
            return view.hasOnClickListeners();
        }
    }

    @RequiresApi(16)
    static class h {
        private h() {
        }

        @DoNotInline
        static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        @DoNotInline
        static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        @DoNotInline
        static int c(View view) {
            return view.getImportantForAccessibility();
        }

        @DoNotInline
        static int d(View view) {
            return view.getMinimumHeight();
        }

        @DoNotInline
        static int e(View view) {
            return view.getMinimumWidth();
        }

        @DoNotInline
        static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        @DoNotInline
        static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        @DoNotInline
        static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        @DoNotInline
        static boolean i(View view) {
            return view.hasTransientState();
        }

        @DoNotInline
        static boolean j(View view, int i10, Bundle bundle) {
            return view.performAccessibilityAction(i10, bundle);
        }

        @DoNotInline
        static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        @DoNotInline
        static void l(View view, int i10, int i11, int i12, int i13) {
            view.postInvalidateOnAnimation(i10, i11, i12, i13);
        }

        @DoNotInline
        static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        @DoNotInline
        static void n(View view, Runnable runnable, long j10) {
            view.postOnAnimationDelayed(runnable, j10);
        }

        @DoNotInline
        static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        @DoNotInline
        static void p(View view) {
            view.requestFitSystemWindows();
        }

        @DoNotInline
        static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        @DoNotInline
        static void r(View view, boolean z10) {
            view.setHasTransientState(z10);
        }

        @DoNotInline
        static void s(View view, int i10) {
            view.setImportantForAccessibility(i10);
        }
    }

    @RequiresApi(17)
    static class i {
        private i() {
        }

        @DoNotInline
        static int a() {
            return View.generateViewId();
        }

        @DoNotInline
        static Display b(@NonNull View view) {
            return view.getDisplay();
        }

        @DoNotInline
        static int c(View view) {
            return view.getLabelFor();
        }

        @DoNotInline
        static int d(View view) {
            return view.getLayoutDirection();
        }

        @DoNotInline
        static int e(View view) {
            return view.getPaddingEnd();
        }

        @DoNotInline
        static int f(View view) {
            return view.getPaddingStart();
        }

        @DoNotInline
        static boolean g(View view) {
            return view.isPaddingRelative();
        }

        @DoNotInline
        static void h(View view, int i10) {
            view.setLabelFor(i10);
        }

        @DoNotInline
        static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        @DoNotInline
        static void j(View view, int i10) {
            view.setLayoutDirection(i10);
        }

        @DoNotInline
        static void k(View view, int i10, int i11, int i12, int i13) {
            view.setPaddingRelative(i10, i11, i12, i13);
        }
    }

    @RequiresApi(18)
    static class j {
        private j() {
        }

        @DoNotInline
        static Rect a(@NonNull View view) {
            return view.getClipBounds();
        }

        @DoNotInline
        static boolean b(@NonNull View view) {
            return view.isInLayout();
        }

        @DoNotInline
        static void c(@NonNull View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    @RequiresApi(19)
    static class k {
        private k() {
        }

        @DoNotInline
        static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        @DoNotInline
        static boolean b(@NonNull View view) {
            return view.isAttachedToWindow();
        }

        @DoNotInline
        static boolean c(@NonNull View view) {
            return view.isLaidOut();
        }

        @DoNotInline
        static boolean d(@NonNull View view) {
            return view.isLayoutDirectionResolved();
        }

        @DoNotInline
        static void e(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i10);
        }

        @DoNotInline
        static void f(View view, int i10) {
            view.setAccessibilityLiveRegion(i10);
        }

        @DoNotInline
        static void g(AccessibilityEvent accessibilityEvent, int i10) {
            accessibilityEvent.setContentChangeTypes(i10);
        }
    }

    @RequiresApi(20)
    static class l {
        private l() {
        }

        @DoNotInline
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    @RequiresApi(21)
    private static class m {

        class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a  reason: collision with root package name */
            WindowInsetsCompat f9542a = null;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ View f9543b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ o1 f9544c;

            a(View view, o1 o1Var) {
                this.f9543b = view;
                this.f9544c = o1Var;
            }

            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsetsCompat L = WindowInsetsCompat.L(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    m.a(windowInsets, this.f9543b);
                    if (L.equals(this.f9542a)) {
                        return this.f9544c.a(view, L).J();
                    }
                }
                this.f9542a = L;
                WindowInsetsCompat a10 = this.f9544c.a(view, L);
                if (i10 >= 30) {
                    return a10.J();
                }
                ViewCompat.v1(view);
                return a10.J();
            }
        }

        private m() {
        }

        @DoNotInline
        static void a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(a.e.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        @DoNotInline
        static WindowInsetsCompat b(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
            WindowInsets J = windowInsetsCompat.J();
            if (J != null) {
                return WindowInsetsCompat.L(view.computeSystemWindowInsets(J, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        @DoNotInline
        static boolean c(@NonNull View view, float f10, float f11, boolean z10) {
            return view.dispatchNestedFling(f10, f11, z10);
        }

        @DoNotInline
        static boolean d(@NonNull View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        @DoNotInline
        static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        @DoNotInline
        static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        @DoNotInline
        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        @DoNotInline
        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        @DoNotInline
        static float i(View view) {
            return view.getElevation();
        }

        @DoNotInline
        @Nullable
        public static WindowInsetsCompat j(@NonNull View view) {
            return WindowInsetsCompat.a.a(view);
        }

        @DoNotInline
        static String k(View view) {
            return view.getTransitionName();
        }

        @DoNotInline
        static float l(View view) {
            return view.getTranslationZ();
        }

        @DoNotInline
        static float m(@NonNull View view) {
            return view.getZ();
        }

        @DoNotInline
        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        @DoNotInline
        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        @DoNotInline
        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        @DoNotInline
        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        @DoNotInline
        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        @DoNotInline
        static void s(View view, float f10) {
            view.setElevation(f10);
        }

        @DoNotInline
        static void t(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        @DoNotInline
        static void u(@NonNull View view, @Nullable o1 o1Var) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(a.e.tag_on_apply_window_listener, o1Var);
            }
            if (o1Var == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(a.e.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, o1Var));
            }
        }

        @DoNotInline
        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        @DoNotInline
        static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        @DoNotInline
        static void x(@NonNull View view, float f10) {
            view.setZ(f10);
        }

        @DoNotInline
        static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        @DoNotInline
        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    @RequiresApi(23)
    private static class n {
        private n() {
        }

        @Nullable
        public static WindowInsetsCompat a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat K = WindowInsetsCompat.K(rootWindowInsets);
            K.H(K);
            K.d(view.getRootView());
            return K;
        }

        @DoNotInline
        static int b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        @DoNotInline
        static void c(@NonNull View view, int i10) {
            view.setScrollIndicators(i10);
        }

        @DoNotInline
        static void d(@NonNull View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    @RequiresApi(24)
    static class o {
        private o() {
        }

        @DoNotInline
        static void a(@NonNull View view) {
            view.cancelDragAndDrop();
        }

        @DoNotInline
        static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        @DoNotInline
        static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        @DoNotInline
        static void d(@NonNull View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        @DoNotInline
        static boolean e(@NonNull View view, @Nullable ClipData clipData, @NonNull View.DragShadowBuilder dragShadowBuilder, @Nullable Object obj, int i10) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i10);
        }

        @DoNotInline
        static void f(@NonNull View view, @NonNull View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    @RequiresApi(26)
    static class p {
        private p() {
        }

        @DoNotInline
        static void a(@NonNull View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        @DoNotInline
        static int b(View view) {
            return view.getImportantForAutofill();
        }

        @DoNotInline
        static int c(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        @DoNotInline
        static boolean d(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        @DoNotInline
        static boolean e(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        @DoNotInline
        static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        @DoNotInline
        static boolean g(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        @DoNotInline
        static View h(@NonNull View view, View view2, int i10) {
            return view.keyboardNavigationClusterSearch(view2, i10);
        }

        @DoNotInline
        static boolean i(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        @DoNotInline
        static void j(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        @DoNotInline
        static void k(@NonNull View view, boolean z10) {
            view.setFocusedByDefault(z10);
        }

        @DoNotInline
        static void l(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        @DoNotInline
        static void m(@NonNull View view, boolean z10) {
            view.setKeyboardNavigationCluster(z10);
        }

        @DoNotInline
        static void n(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        @DoNotInline
        static void o(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    @RequiresApi(28)
    static class q {
        private q() {
        }

        @DoNotInline
        static void a(@NonNull View view, @NonNull v vVar) {
            int i10 = a.e.tag_unhandled_key_listeners;
            androidx.collection.l lVar = (androidx.collection.l) view.getTag(i10);
            if (lVar == null) {
                lVar = new androidx.collection.l();
                view.setTag(i10, lVar);
            }
            Objects.requireNonNull(vVar);
            v2 v2Var = new v2(vVar);
            lVar.put(vVar, v2Var);
            view.addOnUnhandledKeyEventListener(v2Var);
        }

        @DoNotInline
        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @DoNotInline
        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        @DoNotInline
        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        @DoNotInline
        static void e(@NonNull View view, @NonNull v vVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            androidx.collection.l lVar = (androidx.collection.l) view.getTag(a.e.tag_unhandled_key_listeners);
            if (lVar != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) lVar.get(vVar)) != null) {
                view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
            }
        }

        @DoNotInline
        static <T> T f(View view, int i10) {
            return view.requireViewById(i10);
        }

        @DoNotInline
        static void g(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        @DoNotInline
        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @DoNotInline
        static void i(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    @RequiresApi(29)
    private static class r {
        private r() {
        }

        @DoNotInline
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        @DoNotInline
        static List<Rect> b(View view) {
            return view.getSystemGestureExclusionRects();
        }

        @DoNotInline
        static void c(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        @DoNotInline
        static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    @RequiresApi(30)
    private static class s {
        private s() {
        }

        @DoNotInline
        static CharSequence a(View view) {
            return view.getStateDescription();
        }

        @Nullable
        public static u5 b(@NonNull View view) {
            WindowInsetsController a10 = view.getWindowInsetsController();
            if (a10 != null) {
                return u5.l(a10);
            }
            return null;
        }

        @DoNotInline
        static void c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    @RequiresApi(31)
    private static final class t {
        private t() {
        }

        @DoNotInline
        @Nullable
        public static String[] a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        @DoNotInline
        @Nullable
        public static ContentInfoCompat b(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
            ContentInfo l10 = contentInfoCompat.l();
            ContentInfo a10 = view.performReceiveContent(l10);
            if (a10 == null) {
                return null;
            }
            return a10 == l10 ? contentInfoCompat : ContentInfoCompat.m(a10);
        }

        @DoNotInline
        public static void c(@NonNull View view, @Nullable String[] strArr, @Nullable p1 p1Var) {
            if (p1Var == null) {
                view.setOnReceiveContentListener(strArr, (OnReceiveContentListener) null);
            } else {
                view.setOnReceiveContentListener(strArr, new u(p1Var));
            }
        }
    }

    @RequiresApi(31)
    private static final class u implements OnReceiveContentListener {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final p1 f9545a;

        u(@NonNull p1 p1Var) {
            this.f9545a = p1Var;
        }

        @Nullable
        public ContentInfo onReceiveContent(@NonNull View view, @NonNull ContentInfo contentInfo) {
            ContentInfoCompat m10 = ContentInfoCompat.m(contentInfo);
            ContentInfoCompat a10 = this.f9545a.a(view, m10);
            if (a10 == null) {
                return null;
            }
            return a10 == m10 ? contentInfo : a10.l();
        }
    }

    public interface v {
        boolean onUnhandledKeyEvent(@NonNull View view, @NonNull KeyEvent keyEvent);
    }

    static class w {

        /* renamed from: d  reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f9546d = new ArrayList<>();
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private WeakHashMap<View, Boolean> f9547a = null;

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<WeakReference<View>> f9548b = null;

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<KeyEvent> f9549c = null;

        w() {
        }

        static w a(View view) {
            int i10 = a.e.tag_unhandled_key_event_manager;
            w wVar = (w) view.getTag(i10);
            if (wVar != null) {
                return wVar;
            }
            w wVar2 = new w();
            view.setTag(i10, wVar2);
            return wVar2;
        }

        @Nullable
        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f9547a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c10 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c10 != null) {
                            return c10;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f9548b == null) {
                this.f9548b = new SparseArray<>();
            }
            return this.f9548b;
        }

        private boolean e(@NonNull View view, @NonNull KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(a.e.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((v) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f9547a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f9546d;
            if (!arrayList.isEmpty()) {
                synchronized (arrayList) {
                    if (this.f9547a == null) {
                        this.f9547a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f9546d;
                        View view = (View) arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f9547a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f9547a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }

        static void h(View view) {
            ArrayList<WeakReference<View>> arrayList = f9546d;
            synchronized (arrayList) {
                Iterator<WeakReference<View>> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (it2.next().get() == view) {
                        return;
                    }
                }
                f9546d.add(new WeakReference(view));
            }
        }

        static void i(View view) {
            synchronized (f9546d) {
                int i10 = 0;
                while (true) {
                    ArrayList<WeakReference<View>> arrayList = f9546d;
                    if (i10 >= arrayList.size()) {
                        return;
                    }
                    if (arrayList.get(i10).get() == view) {
                        arrayList.remove(i10);
                        return;
                    }
                    i10++;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c10 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c10 != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(c10));
                }
            }
            return c10 != null;
        }

        /* access modifiers changed from: package-private */
        public boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int indexOfKey;
            WeakReference<KeyEvent> weakReference2 = this.f9549c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f9549c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> d10 = d();
            if (keyEvent.getAction() != 1 || (indexOfKey = d10.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = d10.valueAt(indexOfKey);
                d10.removeAt(indexOfKey);
            }
            if (weakReference == null) {
                weakReference = d10.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && ViewCompat.O0(view)) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    @Deprecated
    protected ViewCompat() {
    }

    @UiThread
    static boolean A(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.a(view).f(keyEvent);
    }

    public static float A0(@NonNull View view) {
        return m.l(view);
    }

    private static f<Boolean> A1() {
        return new a(a.e.tag_screen_reader_focusable, Boolean.class, 28);
    }

    @Deprecated
    public static void A2(View view, float f10) {
        view.setY(f10);
    }

    public static void B(@NonNull View view) {
        C(view);
    }

    @Deprecated
    @Nullable
    public static u5 B0(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return s.b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return t3.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void B1(@NonNull View view, @Nullable a aVar) {
        if (aVar == null && (F(view) instanceof a.C0077a)) {
            aVar = new a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.z());
    }

    public static void B2(@NonNull View view, float f10) {
        m.x(view, f10);
    }

    static void C(@NonNull View view) {
        a E2 = E(view);
        if (E2 == null) {
            E2 = new a();
        }
        B1(view, E2);
    }

    @Deprecated
    public static int C0(@NonNull View view) {
        return h.g(view);
    }

    @UiThread
    public static void C1(@NonNull View view, boolean z10) {
        b().g(view, Boolean.valueOf(z10));
    }

    public static boolean C2(@NonNull View view, @Nullable ClipData clipData, @NonNull View.DragShadowBuilder dragShadowBuilder, @Nullable Object obj, int i10) {
        return o.e(view, clipData, dragShadowBuilder, obj, i10);
    }

    public static int D() {
        return i.a();
    }

    @Deprecated
    public static float D0(View view) {
        return view.getX();
    }

    public static void D1(@NonNull View view, int i10) {
        k.f(view, i10);
    }

    public static boolean D2(@NonNull View view, int i10) {
        return m.y(view, i10);
    }

    @Nullable
    public static a E(@NonNull View view) {
        View.AccessibilityDelegate F2 = F(view);
        if (F2 == null) {
            return null;
        }
        return F2 instanceof a.C0077a ? ((a.C0077a) F2).f9648a : new a(F2);
    }

    @Deprecated
    public static float E0(View view) {
        return view.getY();
    }

    @UiThread
    public static void E1(@NonNull View view, @Nullable CharSequence charSequence) {
        k1().g(view, charSequence);
        if (charSequence != null) {
            X.a(view);
        } else {
            X.d(view);
        }
    }

    public static boolean E2(@NonNull View view, int i10, int i11) {
        if (view instanceof g1) {
            return ((g1) view).startNestedScroll(i10, i11);
        }
        if (i11 == 0) {
            return D2(view, i10);
        }
        return false;
    }

    @Nullable
    private static View.AccessibilityDelegate F(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 29 ? r.a(view) : G(view);
    }

    public static float F0(@NonNull View view) {
        return m.m(view);
    }

    @Deprecated
    public static void F1(View view, boolean z10) {
        view.setActivated(z10);
    }

    private static f<CharSequence> F2() {
        return new c(a.e.tag_state_description, CharSequence.class, 64, 30);
    }

    @Nullable
    private static View.AccessibilityDelegate G(@NonNull View view) {
        if (T) {
            return null;
        }
        if (S == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                S = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                T = true;
                return null;
            }
        }
        try {
            Object obj = S.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            T = true;
            return null;
        }
    }

    public static boolean G0(@NonNull View view) {
        return F(view) != null;
    }

    @Deprecated
    public static void G1(View view, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        view.setAlpha(f10);
    }

    public static void G2(@NonNull View view) {
        m.z(view);
    }

    public static int H(@NonNull View view) {
        return k.a(view);
    }

    public static boolean H0(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 26 ? p.d(view) : view.hasFocusable();
    }

    public static void H1(@NonNull View view, @Nullable String... strArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.j(view, strArr);
        }
    }

    public static void H2(@NonNull View view, int i10) {
        if (view instanceof g1) {
            ((g1) view).stopNestedScroll(i10);
        } else if (i10 == 0) {
            G2(view);
        }
    }

    @Nullable
    public static k0 I(@NonNull View view) {
        AccessibilityNodeProvider a10 = h.a(view);
        if (a10 != null) {
            return new k0(a10);
        }
        return null;
    }

    public static boolean I0(@NonNull View view) {
        return m.n(view);
    }

    public static void I1(@NonNull View view, @Nullable Drawable drawable) {
        h.q(view, drawable);
    }

    private static void I2(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    @UiThread
    @Nullable
    public static CharSequence J(@NonNull View view) {
        return k1().f(view);
    }

    public static boolean J0(@NonNull View view, int i10) {
        if (view instanceof g1) {
            ((g1) view).hasNestedScrollingParent(i10);
            return false;
        } else if (i10 == 0) {
            return I0(view);
        } else {
            return false;
        }
    }

    public static void J1(@NonNull View view, @Nullable ColorStateList colorStateList) {
        m.q(view, colorStateList);
    }

    public static void J2(@NonNull View view, @NonNull View.DragShadowBuilder dragShadowBuilder) {
        o.f(view, dragShadowBuilder);
    }

    private static List<f0.a> K(View view) {
        int i10 = a.e.tag_accessibility_actions;
        ArrayList arrayList = (ArrayList) view.getTag(i10);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i10, arrayList2);
        return arrayList2;
    }

    public static boolean K0(@NonNull View view) {
        return g.a(view);
    }

    public static void K1(@NonNull View view, @Nullable PorterDuff.Mode mode) {
        m.r(view, mode);
    }

    @Deprecated
    public static float L(View view) {
        return view.getAlpha();
    }

    public static boolean L0(@NonNull View view) {
        return h.h(view);
    }

    @SuppressLint({"BanUncheckedReflection"})
    @Deprecated
    public static void L1(ViewGroup viewGroup, boolean z10) {
        if (R == null) {
            Class<ViewGroup> cls = ViewGroup.class;
            try {
                R = cls.getDeclaredMethod("setChildrenDrawingOrderEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException e10) {
                Log.e(f9511a, "Unable to find childrenDrawingOrderEnabled", e10);
            }
            R.setAccessible(true);
        }
        try {
            R.invoke(viewGroup, new Object[]{Boolean.valueOf(z10)});
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            Log.e(f9511a, "Unable to invoke childrenDrawingOrderEnabled", e11);
        }
    }

    private static int M(View view, @NonNull CharSequence charSequence) {
        List<f0.a> K2 = K(view);
        for (int i10 = 0; i10 < K2.size(); i10++) {
            if (TextUtils.equals(charSequence, K2.get(i10).c())) {
                return K2.get(i10).b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = V;
            if (i12 >= iArr.length || i11 != -1) {
                return i11;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < K2.size(); i14++) {
                z10 &= K2.get(i14).b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    public static boolean M0(@NonNull View view) {
        return h.i(view);
    }

    public static void M1(@NonNull View view, @Nullable Rect rect) {
        j.c(view, rect);
    }

    @Nullable
    public static ColorStateList N(@NonNull View view) {
        return m.g(view);
    }

    @UiThread
    public static boolean N0(@NonNull View view) {
        Boolean f10 = b().f(view);
        return f10 != null && f10.booleanValue();
    }

    public static void N1(@NonNull View view, float f10) {
        m.s(view, f10);
    }

    @Nullable
    public static PorterDuff.Mode O(@NonNull View view) {
        return m.h(view);
    }

    public static boolean O0(@NonNull View view) {
        return k.b(view);
    }

    @Deprecated
    public static void O1(View view, boolean z10) {
        view.setFitsSystemWindows(z10);
    }

    @Nullable
    public static Rect P(@NonNull View view) {
        return j.a(view);
    }

    public static boolean P0(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.e(view);
        }
        return false;
    }

    public static void P1(@NonNull View view, boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.k(view, z10);
        }
    }

    @Nullable
    public static Display Q(@NonNull View view) {
        return i.b(view);
    }

    public static boolean Q0(@NonNull View view) {
        return m.o(view);
    }

    public static void Q1(@NonNull View view, boolean z10) {
        h.r(view, z10);
    }

    public static float R(@NonNull View view) {
        return m.i(view);
    }

    public static boolean R0(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.f(view);
        }
        return true;
    }

    @UiThread
    public static void R1(@NonNull View view, int i10) {
        h.s(view, i10);
    }

    private static Rect S() {
        if (U == null) {
            U = new ThreadLocal<>();
        }
        Rect rect = U.get();
        if (rect == null) {
            rect = new Rect();
            U.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static boolean S0(@NonNull View view) {
        return j.b(view);
    }

    public static void S1(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.l(view, i10);
        }
    }

    private static q1 T(@NonNull View view) {
        return view instanceof q1 ? (q1) view : W;
    }

    public static boolean T0(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.g(view);
        }
        return false;
    }

    public static void T1(@NonNull View view, boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.m(view, z10);
        }
    }

    public static boolean U(@NonNull View view) {
        return h.b(view);
    }

    public static boolean U0(@NonNull View view) {
        return k.c(view);
    }

    public static void U1(@NonNull View view, @IdRes int i10) {
        i.h(view, i10);
    }

    public static int V(@NonNull View view) {
        return h.c(view);
    }

    public static boolean V0(@NonNull View view) {
        return k.d(view);
    }

    public static void V1(@NonNull View view, @Nullable Paint paint) {
        i.i(view, paint);
    }

    @SuppressLint({"InlinedApi"})
    public static int W(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.b(view);
        }
        return 0;
    }

    public static boolean W0(@NonNull View view) {
        return m.p(view);
    }

    @Deprecated
    public static void W1(View view, int i10, Paint paint) {
        view.setLayerType(i10, paint);
    }

    public static int X(@NonNull View view) {
        return i.c(view);
    }

    @Deprecated
    public static boolean X0(View view) {
        return view.isOpaque();
    }

    public static void X1(@NonNull View view, int i10) {
        i.j(view, i10);
    }

    @Deprecated
    public static int Y(View view) {
        return view.getLayerType();
    }

    public static boolean Y0(@NonNull View view) {
        return i.g(view);
    }

    public static void Y1(@NonNull View view, boolean z10) {
        m.t(view, z10);
    }

    public static int Z(@NonNull View view) {
        return i.d(view);
    }

    @UiThread
    public static boolean Z0(@NonNull View view) {
        Boolean f10 = A1().f(view);
        return f10 != null && f10.booleanValue();
    }

    public static void Z1(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.n(view, i10);
        }
    }

    @Deprecated
    @Nullable
    public static Matrix a0(View view) {
        return view.getMatrix();
    }

    @Deprecated
    public static void a1(View view) {
        view.jumpDrawablesToCurrentState();
    }

    public static void a2(@NonNull View view, @Nullable o1 o1Var) {
        m.u(view, o1Var);
    }

    private static f<Boolean> b() {
        return new d(a.e.tag_accessibility_heading, Boolean.class, 28);
    }

    @Deprecated
    public static int b0(View view) {
        return view.getMeasuredHeightAndState();
    }

    @Nullable
    public static View b1(@NonNull View view, @Nullable View view2, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.h(view, view2, i10);
        }
        return null;
    }

    public static void b2(@NonNull View view, @Nullable String[] strArr, @Nullable p1 p1Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            t.c(view, strArr, p1Var);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z10 = false;
        if (p1Var != null) {
            androidx.core.util.r.b(strArr != null, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            int length = strArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if (strArr[i10].startsWith("*")) {
                    z10 = true;
                    break;
                } else {
                    i10++;
                }
            }
            androidx.core.util.r.b(!z10, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(a.e.tag_on_receive_content_mime_types, strArr);
        view.setTag(a.e.tag_on_receive_content_listener, p1Var);
    }

    public static int c(@NonNull View view, @NonNull CharSequence charSequence, @NonNull m0 m0Var) {
        int M2 = M(view, charSequence);
        if (M2 != -1) {
            d(view, new f0.a(M2, charSequence, m0Var));
        }
        return M2;
    }

    @Deprecated
    public static int c0(View view) {
        return view.getMeasuredState();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ContentInfoCompat c1(ContentInfoCompat contentInfoCompat) {
        return contentInfoCompat;
    }

    @Deprecated
    public static void c2(View view, int i10) {
        view.setOverScrollMode(i10);
    }

    private static void d(@NonNull View view, @NonNull f0.a aVar) {
        C(view);
        s1(aVar.b(), view);
        K(view).add(aVar);
        d1(view, 0);
    }

    @Deprecated
    public static int d0(View view) {
        return view.getMeasuredWidthAndState();
    }

    @RequiresApi(19)
    static void d1(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = J(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            int i11 = 32;
            if (H(view) != 0 || z10) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z10) {
                    i11 = 2048;
                }
                obtain.setEventType(i11);
                k.g(obtain, i10);
                if (z10) {
                    obtain.getText().add(J(view));
                    x2(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i10 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                k.g(obtain2, i10);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(J(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    k.e(view.getParent(), view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e(f9511a, view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    public static void d2(@NonNull View view, @Px int i10, @Px int i11, @Px int i12, @Px int i13) {
        i.k(view, i10, i11, i12, i13);
    }

    public static void e(@NonNull View view, @NonNull Collection<View> collection, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.a(view, collection, i10);
        }
    }

    public static int e0(@NonNull View view) {
        return h.d(view);
    }

    public static void e1(@NonNull View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    @Deprecated
    public static void e2(View view, float f10) {
        view.setPivotX(f10);
    }

    public static void f(@NonNull View view, @NonNull v vVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            q.a(view, vVar);
            return;
        }
        int i10 = a.e.tag_unhandled_key_listeners;
        ArrayList arrayList = (ArrayList) view.getTag(i10);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(i10, arrayList);
        }
        arrayList.add(vVar);
        if (arrayList.size() == 1) {
            w.h(view);
        }
    }

    public static int f0(@NonNull View view) {
        return h.e(view);
    }

    public static void f1(@NonNull View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    @Deprecated
    public static void f2(View view, float f10) {
        view.setPivotY(f10);
    }

    @NonNull
    public static p3 g(@NonNull View view) {
        if (Q == null) {
            Q = new WeakHashMap<>();
        }
        p3 p3Var = Q.get(view);
        if (p3Var != null) {
            return p3Var;
        }
        p3 p3Var2 = new p3(view);
        Q.put(view, p3Var2);
        return p3Var2;
    }

    public static int g0(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.c(view);
        }
        return -1;
    }

    @NonNull
    public static WindowInsetsCompat g1(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsets J2 = windowInsetsCompat.J();
        if (J2 != null) {
            WindowInsets b10 = l.b(view, J2);
            if (!b10.equals(J2)) {
                return WindowInsetsCompat.L(b10, view);
            }
        }
        return windowInsetsCompat;
    }

    public static void g2(@NonNull View view, @Nullable s1 s1Var) {
        o.d(view, (PointerIcon) (s1Var != null ? s1Var.b() : null));
    }

    private static void h() {
        Class<View> cls = View.class;
        try {
            M = cls.getDeclaredMethod("dispatchStartTemporaryDetach", new Class[0]);
            N = cls.getDeclaredMethod("dispatchFinishTemporaryDetach", new Class[0]);
        } catch (NoSuchMethodException e10) {
            Log.e(f9511a, "Couldn't find method", e10);
        }
        O = true;
    }

    @Nullable
    public static String[] h0(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 31 ? t.a(view) : (String[]) view.getTag(a.e.tag_on_receive_content_mime_types);
    }

    @Deprecated
    public static void h1(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Deprecated
    public static void h2(View view, float f10) {
        view.setRotation(f10);
    }

    @Deprecated
    public static boolean i(View view, int i10) {
        return view.canScrollHorizontally(i10);
    }

    @Deprecated
    public static int i0(View view) {
        return view.getOverScrollMode();
    }

    public static void i1(@NonNull View view, @NonNull f0 f0Var) {
        view.onInitializeAccessibilityNodeInfo(f0Var.b2());
    }

    @Deprecated
    public static void i2(View view, float f10) {
        view.setRotationX(f10);
    }

    @Deprecated
    public static boolean j(View view, int i10) {
        return view.canScrollVertically(i10);
    }

    @Px
    public static int j0(@NonNull View view) {
        return i.e(view);
    }

    @Deprecated
    public static void j1(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Deprecated
    public static void j2(View view, float f10) {
        view.setRotationY(f10);
    }

    public static void k(@NonNull View view) {
        o.a(view);
    }

    @Px
    public static int k0(@NonNull View view) {
        return i.f(view);
    }

    private static f<CharSequence> k1() {
        return new b(a.e.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    @Deprecated
    public static void k2(View view, boolean z10) {
        view.setSaveFromParentEnabled(z10);
    }

    @Deprecated
    public static int l(int i10, int i11) {
        return View.combineMeasuredStates(i10, i11);
    }

    @Nullable
    public static ViewParent l0(@NonNull View view) {
        return h.f(view);
    }

    public static boolean l1(@NonNull View view, int i10, @Nullable Bundle bundle) {
        return h.j(view, i10, bundle);
    }

    @Deprecated
    public static void l2(View view, float f10) {
        view.setScaleX(f10);
    }

    private static void m(View view, int i10) {
        view.offsetLeftAndRight(i10);
        if (view.getVisibility() == 0) {
            I2(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                I2((View) parent);
            }
        }
    }

    @Deprecated
    public static float m0(View view) {
        return view.getPivotX();
    }

    @Nullable
    public static ContentInfoCompat m1(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable(f9511a, 3)) {
            Log.d(f9511a, "performReceiveContent: " + contentInfoCompat + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return t.b(view, contentInfoCompat);
        }
        p1 p1Var = (p1) view.getTag(a.e.tag_on_receive_content_listener);
        if (p1Var == null) {
            return T(view).a(contentInfoCompat);
        }
        ContentInfoCompat a10 = p1Var.a(view, contentInfoCompat);
        if (a10 == null) {
            return null;
        }
        return T(view).a(a10);
    }

    @Deprecated
    public static void m2(View view, float f10) {
        view.setScaleY(f10);
    }

    private static void n(View view, int i10) {
        view.offsetTopAndBottom(i10);
        if (view.getVisibility() == 0) {
            I2(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                I2((View) parent);
            }
        }
    }

    @Deprecated
    public static float n0(View view) {
        return view.getPivotY();
    }

    public static void n1(@NonNull View view) {
        h.k(view);
    }

    @UiThread
    public static void n2(@NonNull View view, boolean z10) {
        A1().g(view, Boolean.valueOf(z10));
    }

    @NonNull
    public static WindowInsetsCompat o(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
        return m.b(view, windowInsetsCompat, rect);
    }

    @Nullable
    public static WindowInsetsCompat o0(@NonNull View view) {
        return n.a(view);
    }

    public static void o1(@NonNull View view, int i10, int i11, int i12, int i13) {
        h.l(view, i10, i11, i12, i13);
    }

    public static void o2(@NonNull View view, int i10) {
        n.c(view, i10);
    }

    @NonNull
    public static WindowInsetsCompat p(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsets J2 = windowInsetsCompat.J();
        if (J2 != null) {
            WindowInsets a10 = l.a(view, J2);
            if (!a10.equals(J2)) {
                return WindowInsetsCompat.L(a10, view);
            }
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public static float p0(View view) {
        return view.getRotation();
    }

    public static void p1(@NonNull View view, @NonNull Runnable runnable) {
        h.m(view, runnable);
    }

    public static void p2(@NonNull View view, int i10, int i11) {
        n.d(view, i10, i11);
    }

    public static void q(@NonNull View view) {
        o.b(view);
    }

    @Deprecated
    public static float q0(View view) {
        return view.getRotationX();
    }

    @SuppressLint({"LambdaLast"})
    public static void q1(@NonNull View view, @NonNull Runnable runnable, long j10) {
        h.n(view, runnable, j10);
    }

    @UiThread
    public static void q2(@NonNull View view, @Nullable CharSequence charSequence) {
        F2().g(view, charSequence);
    }

    public static boolean r(@NonNull View view, float f10, float f11, boolean z10) {
        return m.c(view, f10, f11, z10);
    }

    @Deprecated
    public static float r0(View view) {
        return view.getRotationY();
    }

    public static void r1(@NonNull View view, int i10) {
        s1(i10, view);
        d1(view, 0);
    }

    public static void r2(@NonNull View view, @NonNull List<Rect> list) {
        if (Build.VERSION.SDK_INT >= 29) {
            r.d(view, list);
        }
    }

    public static boolean s(@NonNull View view, float f10, float f11) {
        return m.d(view, f10, f11);
    }

    @Deprecated
    public static float s0(View view) {
        return view.getScaleX();
    }

    private static void s1(int i10, View view) {
        List<f0.a> K2 = K(view);
        for (int i11 = 0; i11 < K2.size(); i11++) {
            if (K2.get(i11).b() == i10) {
                K2.remove(i11);
                return;
            }
        }
    }

    public static void s2(@NonNull View view, @Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.o(view, charSequence);
        }
    }

    public static boolean t(@NonNull View view, int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return m.e(view, i10, i11, iArr, iArr2);
    }

    @Deprecated
    public static float t0(View view) {
        return view.getScaleY();
    }

    public static void t1(@NonNull View view, @NonNull v vVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            q.e(view, vVar);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(a.e.tag_unhandled_key_listeners);
        if (arrayList != null) {
            arrayList.remove(vVar);
            if (arrayList.size() == 0) {
                w.i(view);
            }
        }
    }

    public static void t2(@NonNull View view, @Nullable String str) {
        m.v(view, str);
    }

    public static boolean u(@NonNull View view, int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        if (view instanceof g1) {
            return ((g1) view).dispatchNestedPreScroll(i10, i11, iArr, iArr2, i12);
        }
        if (i12 == 0) {
            return t(view, i10, i11, iArr, iArr2);
        }
        return false;
    }

    public static int u0(@NonNull View view) {
        return n.b(view);
    }

    public static void u1(@NonNull View view, @NonNull f0.a aVar, @Nullable CharSequence charSequence, @Nullable m0 m0Var) {
        if (m0Var == null && charSequence == null) {
            r1(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, m0Var));
        }
    }

    @Deprecated
    public static void u2(View view, float f10) {
        view.setTranslationX(f10);
    }

    public static void v(@NonNull View view, int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @NonNull int[] iArr2) {
        View view2 = view;
        if (view2 instanceof h1) {
            ((h1) view2).dispatchNestedScroll(i10, i11, i12, i13, iArr, i14, iArr2);
        } else {
            x(view, i10, i11, i12, i13, iArr, i14);
        }
    }

    @UiThread
    @Nullable
    public static CharSequence v0(@NonNull View view) {
        return F2().f(view);
    }

    public static void v1(@NonNull View view) {
        l.c(view);
    }

    @Deprecated
    public static void v2(View view, float f10) {
        view.setTranslationY(f10);
    }

    public static boolean w(@NonNull View view, int i10, int i11, int i12, int i13, @Nullable int[] iArr) {
        return m.f(view, i10, i11, i12, i13, iArr);
    }

    @NonNull
    public static List<Rect> w0(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 29 ? r.b(view) : Collections.emptyList();
    }

    @NonNull
    public static <T extends View> T w1(@NonNull View view, @IdRes int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) q.f(view, i10);
        }
        T findViewById = view.findViewById(i10);
        if (findViewById != null) {
            return findViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    public static void w2(@NonNull View view, float f10) {
        m.w(view, f10);
    }

    public static boolean x(@NonNull View view, int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14) {
        if (view instanceof g1) {
            return ((g1) view).dispatchNestedScroll(i10, i11, i12, i13, iArr, i14);
        }
        if (i14 == 0) {
            return w(view, i10, i11, i12, i13, iArr);
        }
        return false;
    }

    @Nullable
    public static String x0(@NonNull View view) {
        return m.k(view);
    }

    @Deprecated
    public static int x1(int i10, int i11, int i12) {
        return View.resolveSizeAndState(i10, i11, i12);
    }

    private static void x2(View view) {
        if (V(view) == 0) {
            R1(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (V((View) parent) == 4) {
                R1(view, 2);
                return;
            }
        }
    }

    public static void y(@NonNull View view) {
        o.c(view);
    }

    @Deprecated
    public static float y0(View view) {
        return view.getTranslationX();
    }

    public static boolean y1(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 26 ? p.i(view) : view.requestFocus();
    }

    public static void y2(@NonNull View view, @Nullable WindowInsetsAnimationCompat.Callback callback) {
        WindowInsetsAnimationCompat.h(view, callback);
    }

    @UiThread
    static boolean z(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.a(view).b(view, keyEvent);
    }

    @Deprecated
    public static float z0(View view) {
        return view.getTranslationY();
    }

    public static void z1(@NonNull View view, @SuppressLint({"ContextFirst"}) @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            r.c(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    @Deprecated
    public static void z2(View view, float f10) {
        view.setX(f10);
    }
}
