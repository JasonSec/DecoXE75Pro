package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.v1;
import androidx.core.view.WindowInsetsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import t.a;

public final class WindowInsetsAnimationCompat {

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f9563b = false;

    /* renamed from: c  reason: collision with root package name */
    private static final String f9564c = "WindowInsetsAnimCompat";

    /* renamed from: a  reason: collision with root package name */
    private d f9565a;

    public static abstract class Callback {

        /* renamed from: c  reason: collision with root package name */
        public static final int f9566c = 0;

        /* renamed from: d  reason: collision with root package name */
        public static final int f9567d = 1;

        /* renamed from: a  reason: collision with root package name */
        WindowInsets f9568a;

        /* renamed from: b  reason: collision with root package name */
        private final int f9569b;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface DispatchMode {
        }

        public Callback(int i10) {
            this.f9569b = i10;
        }

        public final int a() {
            return this.f9569b;
        }

        public void b(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public void c(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        @NonNull
        public abstract WindowInsetsCompat d(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list);

        @NonNull
        public a e(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat, @NonNull a aVar) {
            return aVar;
        }
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final v1 f9570a;

        /* renamed from: b  reason: collision with root package name */
        private final v1 f9571b;

        @RequiresApi(30)
        private a(@NonNull WindowInsetsAnimation.Bounds bounds) {
            this.f9570a = c.k(bounds);
            this.f9571b = c.j(bounds);
        }

        public a(@NonNull v1 v1Var, @NonNull v1 v1Var2) {
            this.f9570a = v1Var;
            this.f9571b = v1Var2;
        }

        @RequiresApi(30)
        @NonNull
        public static a e(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        @NonNull
        public v1 a() {
            return this.f9570a;
        }

        @NonNull
        public v1 b() {
            return this.f9571b;
        }

        @NonNull
        public a c(@NonNull v1 v1Var) {
            return new a(WindowInsetsCompat.z(this.f9570a, v1Var.f8996a, v1Var.f8997b, v1Var.f8998c, v1Var.f8999d), WindowInsetsCompat.z(this.f9571b, v1Var.f8996a, v1Var.f8997b, v1Var.f8998c, v1Var.f8999d));
        }

        @RequiresApi(30)
        @NonNull
        public WindowInsetsAnimation.Bounds d() {
            return c.i(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f9570a + " upper=" + this.f9571b + "}";
        }
    }

    @RequiresApi(21)
    private static class b extends d {

        @RequiresApi(21)
        private static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: c  reason: collision with root package name */
            private static final int f9572c = 160;

            /* renamed from: a  reason: collision with root package name */
            final Callback f9573a;

            /* renamed from: b  reason: collision with root package name */
            private WindowInsetsCompat f9574b;

            /* renamed from: androidx.core.view.WindowInsetsAnimationCompat$b$a$a  reason: collision with other inner class name */
            class C0075a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ WindowInsetsAnimationCompat f9575a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ WindowInsetsCompat f9576b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ WindowInsetsCompat f9577c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ int f9578d;

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ View f9579e;

                C0075a(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i10, View view) {
                    this.f9575a = windowInsetsAnimationCompat;
                    this.f9576b = windowInsetsCompat;
                    this.f9577c = windowInsetsCompat2;
                    this.f9578d = i10;
                    this.f9579e = view;
                }

                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f9575a.i(valueAnimator.getAnimatedFraction());
                    b.n(this.f9579e, b.r(this.f9576b, this.f9577c, this.f9575a.d(), this.f9578d), Collections.singletonList(this.f9575a));
                }
            }

            /* renamed from: androidx.core.view.WindowInsetsAnimationCompat$b$a$b  reason: collision with other inner class name */
            class C0076b extends AnimatorListenerAdapter {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ WindowInsetsAnimationCompat f9581a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ View f9582b;

                C0076b(WindowInsetsAnimationCompat windowInsetsAnimationCompat, View view) {
                    this.f9581a = windowInsetsAnimationCompat;
                    this.f9582b = view;
                }

                public void onAnimationEnd(Animator animator) {
                    this.f9581a.i(1.0f);
                    b.l(this.f9582b, this.f9581a);
                }
            }

            class c implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ View f9584a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ WindowInsetsAnimationCompat f9585b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ a f9586c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ ValueAnimator f9587d;

                c(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, a aVar, ValueAnimator valueAnimator) {
                    this.f9584a = view;
                    this.f9585b = windowInsetsAnimationCompat;
                    this.f9586c = aVar;
                    this.f9587d = valueAnimator;
                }

                public void run() {
                    b.o(this.f9584a, this.f9585b, this.f9586c);
                    this.f9587d.start();
                }
            }

            a(@NonNull View view, @NonNull Callback callback) {
                this.f9573a = callback;
                WindowInsetsCompat o02 = ViewCompat.o0(view);
                this.f9574b = o02 != null ? new WindowInsetsCompat.b(o02).a() : null;
            }

            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                View view2 = view;
                WindowInsets windowInsets2 = windowInsets;
                if (!view.isLaidOut()) {
                    this.f9574b = WindowInsetsCompat.L(windowInsets2, view2);
                } else {
                    WindowInsetsCompat L = WindowInsetsCompat.L(windowInsets2, view2);
                    if (this.f9574b == null) {
                        this.f9574b = ViewCompat.o0(view);
                    }
                    if (this.f9574b != null) {
                        Callback q10 = b.q(view);
                        if (q10 != null && Objects.equals(q10.f9568a, windowInsets2)) {
                            return b.p(view, windowInsets);
                        }
                        int i10 = b.i(L, this.f9574b);
                        if (i10 == 0) {
                            return b.p(view, windowInsets);
                        }
                        WindowInsetsCompat windowInsetsCompat = this.f9574b;
                        WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(i10, new DecelerateInterpolator(), 160);
                        windowInsetsAnimationCompat.i(0.0f);
                        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(windowInsetsAnimationCompat.b());
                        a j10 = b.j(L, windowInsetsCompat, i10);
                        b.m(view2, windowInsetsAnimationCompat, windowInsets2, false);
                        duration.addUpdateListener(new C0075a(windowInsetsAnimationCompat, L, windowInsetsCompat, i10, view));
                        duration.addListener(new C0076b(windowInsetsAnimationCompat, view2));
                        r1.a(view2, new c(view, windowInsetsAnimationCompat, j10, duration));
                    }
                    this.f9574b = L;
                }
                return b.p(view, windowInsets);
            }
        }

        b(int i10, @Nullable Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        @SuppressLint({"WrongConstant"})
        static int i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsetsCompat windowInsetsCompat2) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!windowInsetsCompat.f(i11).equals(windowInsetsCompat2.f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        @NonNull
        static a j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsetsCompat windowInsetsCompat2, int i10) {
            v1 f10 = windowInsetsCompat.f(i10);
            v1 f11 = windowInsetsCompat2.f(i10);
            return new a(v1.d(Math.min(f10.f8996a, f11.f8996a), Math.min(f10.f8997b, f11.f8997b), Math.min(f10.f8998c, f11.f8998c), Math.min(f10.f8999d, f11.f8999d)), v1.d(Math.max(f10.f8996a, f11.f8996a), Math.max(f10.f8997b, f11.f8997b), Math.max(f10.f8998c, f11.f8998c), Math.max(f10.f8999d, f11.f8999d)));
        }

        @NonNull
        private static View.OnApplyWindowInsetsListener k(@NonNull View view, @NonNull Callback callback) {
            return new a(view, callback);
        }

        static void l(@NonNull View view, @NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            Callback q10 = q(view);
            if (q10 != null) {
                q10.b(windowInsetsAnimationCompat);
                if (q10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    l(viewGroup.getChildAt(i10), windowInsetsAnimationCompat);
                }
            }
        }

        static void m(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsets windowInsets, boolean z10) {
            Callback q10 = q(view);
            if (q10 != null) {
                q10.f9568a = windowInsets;
                if (!z10) {
                    q10.c(windowInsetsAnimationCompat);
                    z10 = q10.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m(viewGroup.getChildAt(i10), windowInsetsAnimationCompat, windowInsets, z10);
                }
            }
        }

        static void n(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list) {
            Callback q10 = q(view);
            if (q10 != null) {
                windowInsetsCompat = q10.d(windowInsetsCompat, list);
                if (q10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    n(viewGroup.getChildAt(i10), windowInsetsCompat, list);
                }
            }
        }

        static void o(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, a aVar) {
            Callback q10 = q(view);
            if (q10 != null) {
                q10.e(windowInsetsAnimationCompat, aVar);
                if (q10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    o(viewGroup.getChildAt(i10), windowInsetsAnimationCompat, aVar);
                }
            }
        }

        @NonNull
        static WindowInsets p(@NonNull View view, @NonNull WindowInsets windowInsets) {
            return view.getTag(a.e.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        @Nullable
        static Callback q(View view) {
            Object tag = view.getTag(a.e.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).f9573a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        static WindowInsetsCompat r(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, float f10, int i10) {
            v1 v1Var;
            WindowInsetsCompat.b bVar = new WindowInsetsCompat.b(windowInsetsCompat);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    v1Var = windowInsetsCompat.f(i11);
                } else {
                    v1 f11 = windowInsetsCompat.f(i11);
                    v1 f12 = windowInsetsCompat2.f(i11);
                    float f13 = 1.0f - f10;
                    v1Var = WindowInsetsCompat.z(f11, (int) (((double) (((float) (f11.f8996a - f12.f8996a)) * f13)) + 0.5d), (int) (((double) (((float) (f11.f8997b - f12.f8997b)) * f13)) + 0.5d), (int) (((double) (((float) (f11.f8998c - f12.f8998c)) * f13)) + 0.5d), (int) (((double) (((float) (f11.f8999d - f12.f8999d)) * f13)) + 0.5d));
                }
                bVar.c(i11, v1Var);
            }
            return bVar.a();
        }

        static void s(@NonNull View view, @Nullable Callback callback) {
            Object tag = view.getTag(a.e.tag_on_apply_window_listener);
            if (callback == null) {
                view.setTag(a.e.tag_window_insets_animation_callback, (Object) null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener k10 = k(view, callback);
            view.setTag(a.e.tag_window_insets_animation_callback, k10);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(k10);
            }
        }
    }

    @RequiresApi(30)
    private static class c extends d {
        @NonNull

        /* renamed from: f  reason: collision with root package name */
        private final WindowInsetsAnimation f9589f;

        @RequiresApi(30)
        private static class a extends WindowInsetsAnimation.Callback {

            /* renamed from: a  reason: collision with root package name */
            private final Callback f9590a;

            /* renamed from: b  reason: collision with root package name */
            private List<WindowInsetsAnimationCompat> f9591b;

            /* renamed from: c  reason: collision with root package name */
            private ArrayList<WindowInsetsAnimationCompat> f9592c;

            /* renamed from: d  reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, WindowInsetsAnimationCompat> f9593d = new HashMap<>();

            a(@NonNull Callback callback) {
                super(callback.a());
                this.f9590a = callback;
            }

            @NonNull
            private WindowInsetsAnimationCompat a(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = this.f9593d.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat != null) {
                    return windowInsetsAnimationCompat;
                }
                WindowInsetsAnimationCompat j10 = WindowInsetsAnimationCompat.j(windowInsetsAnimation);
                this.f9593d.put(windowInsetsAnimation, j10);
                return j10;
            }

            public void onEnd(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                this.f9590a.b(a(windowInsetsAnimation));
                this.f9593d.remove(windowInsetsAnimation);
            }

            public void onPrepare(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                this.f9590a.c(a(windowInsetsAnimation));
            }

            @NonNull
            public WindowInsets onProgress(@NonNull WindowInsets windowInsets, @NonNull List<WindowInsetsAnimation> list) {
                ArrayList<WindowInsetsAnimationCompat> arrayList = this.f9592c;
                if (arrayList == null) {
                    ArrayList<WindowInsetsAnimationCompat> arrayList2 = new ArrayList<>(list.size());
                    this.f9592c = arrayList2;
                    this.f9591b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimation = list.get(size);
                    WindowInsetsAnimationCompat a10 = a(windowInsetsAnimation);
                    a10.i(windowInsetsAnimation.getFraction());
                    this.f9592c.add(a10);
                }
                return this.f9590a.d(WindowInsetsCompat.K(windowInsets), this.f9591b).J();
            }

            @NonNull
            public WindowInsetsAnimation.Bounds onStart(@NonNull WindowInsetsAnimation windowInsetsAnimation, @NonNull WindowInsetsAnimation.Bounds bounds) {
                return this.f9590a.e(a(windowInsetsAnimation), a.e(bounds)).d();
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            this(new WindowInsetsAnimation(i10, interpolator, j10));
        }

        c(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
            super(0, (Interpolator) null, 0);
            this.f9589f = windowInsetsAnimation;
        }

        @NonNull
        public static WindowInsetsAnimation.Bounds i(@NonNull a aVar) {
            return new WindowInsetsAnimation.Bounds(aVar.a().h(), aVar.b().h());
        }

        @NonNull
        public static v1 j(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return v1.g(bounds.getUpperBound());
        }

        @NonNull
        public static v1 k(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return v1.g(bounds.getLowerBound());
        }

        public static void l(@NonNull View view, @Nullable Callback callback) {
            view.setWindowInsetsAnimationCallback(callback != null ? new a(callback) : null);
        }

        public long b() {
            return this.f9589f.getDurationMillis();
        }

        public float c() {
            return this.f9589f.getFraction();
        }

        public float d() {
            return this.f9589f.getInterpolatedFraction();
        }

        @Nullable
        public Interpolator e() {
            return this.f9589f.getInterpolator();
        }

        public int f() {
            return this.f9589f.getTypeMask();
        }

        public void h(float f10) {
            this.f9589f.setFraction(f10);
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        private final int f9594a;

        /* renamed from: b  reason: collision with root package name */
        private float f9595b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Interpolator f9596c;

        /* renamed from: d  reason: collision with root package name */
        private final long f9597d;

        /* renamed from: e  reason: collision with root package name */
        private float f9598e;

        d(int i10, @Nullable Interpolator interpolator, long j10) {
            this.f9594a = i10;
            this.f9596c = interpolator;
            this.f9597d = j10;
        }

        public float a() {
            return this.f9598e;
        }

        public long b() {
            return this.f9597d;
        }

        public float c() {
            return this.f9595b;
        }

        public float d() {
            Interpolator interpolator = this.f9596c;
            return interpolator != null ? interpolator.getInterpolation(this.f9595b) : this.f9595b;
        }

        @Nullable
        public Interpolator e() {
            return this.f9596c;
        }

        public int f() {
            return this.f9594a;
        }

        public void g(float f10) {
            this.f9598e = f10;
        }

        public void h(float f10) {
            this.f9595b = f10;
        }
    }

    public WindowInsetsAnimationCompat(int i10, @Nullable Interpolator interpolator, long j10) {
        this.f9565a = Build.VERSION.SDK_INT >= 30 ? new c(i10, interpolator, j10) : new b(i10, interpolator, j10);
    }

    @RequiresApi(30)
    private WindowInsetsAnimationCompat(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
        this(0, (Interpolator) null, 0);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f9565a = new c(windowInsetsAnimation);
        }
    }

    static void h(@NonNull View view, @Nullable Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.l(view, callback);
        } else {
            b.s(view, callback);
        }
    }

    @RequiresApi(30)
    static WindowInsetsAnimationCompat j(WindowInsetsAnimation windowInsetsAnimation) {
        return new WindowInsetsAnimationCompat(windowInsetsAnimation);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float a() {
        return this.f9565a.a();
    }

    public long b() {
        return this.f9565a.b();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float c() {
        return this.f9565a.c();
    }

    public float d() {
        return this.f9565a.d();
    }

    @Nullable
    public Interpolator e() {
        return this.f9565a.e();
    }

    public int f() {
        return this.f9565a.f();
    }

    public void g(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f9565a.g(f10);
    }

    public void i(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f9565a.h(f10);
    }
}
