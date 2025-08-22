package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.v1;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

public class WindowInsetsCompat {

    /* renamed from: b  reason: collision with root package name */
    private static final String f9599b = "WindowInsetsCompat";
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public static final WindowInsetsCompat f9600c = (Build.VERSION.SDK_INT >= 30 ? k.f9642q : l.f9643b);

    /* renamed from: a  reason: collision with root package name */
    private final l f9601a;

    public static final class Type {

        /* renamed from: a  reason: collision with root package name */
        static final int f9602a = 1;

        /* renamed from: b  reason: collision with root package name */
        static final int f9603b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f9604c = 2;

        /* renamed from: d  reason: collision with root package name */
        static final int f9605d = 4;

        /* renamed from: e  reason: collision with root package name */
        static final int f9606e = 8;

        /* renamed from: f  reason: collision with root package name */
        static final int f9607f = 16;

        /* renamed from: g  reason: collision with root package name */
        static final int f9608g = 32;

        /* renamed from: h  reason: collision with root package name */
        static final int f9609h = 64;

        /* renamed from: i  reason: collision with root package name */
        static final int f9610i = 128;

        /* renamed from: j  reason: collision with root package name */
        static final int f9611j = 256;

        /* renamed from: k  reason: collision with root package name */
        static final int f9612k = 9;

        /* renamed from: l  reason: collision with root package name */
        static final int f9613l = 256;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface InsetsType {
        }

        private Type() {
        }

        @SuppressLint({"WrongConstant"})
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        static int a() {
            return -1;
        }

        public static int b() {
            return 4;
        }

        public static int c() {
            return 128;
        }

        public static int d() {
            return 8;
        }

        static int e(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int f() {
            return 32;
        }

        public static int g() {
            return 2;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 7;
        }

        public static int j() {
            return 16;
        }

        public static int k() {
            return 64;
        }
    }

    @RequiresApi(21)
    @SuppressLint({"SoonBlockedPrivateApi"})
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Field f9614a;

        /* renamed from: b  reason: collision with root package name */
        private static Field f9615b;

        /* renamed from: c  reason: collision with root package name */
        private static Field f9616c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f9617d = true;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f9614a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f9615b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f9616c = declaredField3;
                declaredField3.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.w(WindowInsetsCompat.f9599b, "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        private a() {
        }

        @Nullable
        public static WindowInsetsCompat a(@NonNull View view) {
            if (f9617d && view.isAttachedToWindow()) {
                try {
                    Object obj = f9614a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f9615b.get(obj);
                        Rect rect2 = (Rect) f9616c.get(obj);
                        if (!(rect == null || rect2 == null)) {
                            WindowInsetsCompat a10 = new b().f(v1.e(rect)).h(v1.e(rect2)).a();
                            a10.H(a10);
                            a10.d(view.getRootView());
                            return a10;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w(WindowInsetsCompat.f9599b, "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final f f9618a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            this.f9618a = i10 >= 30 ? new e() : i10 >= 29 ? new d() : new c();
        }

        public b(@NonNull WindowInsetsCompat windowInsetsCompat) {
            int i10 = Build.VERSION.SDK_INT;
            this.f9618a = i10 >= 30 ? new e(windowInsetsCompat) : i10 >= 29 ? new d(windowInsetsCompat) : new c(windowInsetsCompat);
        }

        @NonNull
        public WindowInsetsCompat a() {
            return this.f9618a.b();
        }

        @NonNull
        public b b(@Nullable w wVar) {
            this.f9618a.c(wVar);
            return this;
        }

        @NonNull
        public b c(int i10, @NonNull v1 v1Var) {
            this.f9618a.d(i10, v1Var);
            return this;
        }

        @NonNull
        public b d(int i10, @NonNull v1 v1Var) {
            this.f9618a.e(i10, v1Var);
            return this;
        }

        @NonNull
        @Deprecated
        public b e(@NonNull v1 v1Var) {
            this.f9618a.f(v1Var);
            return this;
        }

        @NonNull
        @Deprecated
        public b f(@NonNull v1 v1Var) {
            this.f9618a.g(v1Var);
            return this;
        }

        @NonNull
        @Deprecated
        public b g(@NonNull v1 v1Var) {
            this.f9618a.h(v1Var);
            return this;
        }

        @NonNull
        @Deprecated
        public b h(@NonNull v1 v1Var) {
            this.f9618a.i(v1Var);
            return this;
        }

        @NonNull
        @Deprecated
        public b i(@NonNull v1 v1Var) {
            this.f9618a.j(v1Var);
            return this;
        }

        @NonNull
        public b j(int i10, boolean z10) {
            this.f9618a.k(i10, z10);
            return this;
        }
    }

    @RequiresApi(api = 20)
    private static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private static Field f9619e = null;

        /* renamed from: f  reason: collision with root package name */
        private static boolean f9620f = false;

        /* renamed from: g  reason: collision with root package name */
        private static Constructor<WindowInsets> f9621g = null;

        /* renamed from: h  reason: collision with root package name */
        private static boolean f9622h = false;

        /* renamed from: c  reason: collision with root package name */
        private WindowInsets f9623c;

        /* renamed from: d  reason: collision with root package name */
        private v1 f9624d;

        c() {
            this.f9623c = l();
        }

        c(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.f9623c = windowInsetsCompat.J();
        }

        @Nullable
        private static WindowInsets l() {
            Class<WindowInsets> cls = WindowInsets.class;
            if (!f9620f) {
                try {
                    f9619e = cls.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i(WindowInsetsCompat.f9599b, "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f9620f = true;
            }
            Field field = f9619e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get((Object) null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i(WindowInsetsCompat.f9599b, "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f9622h) {
                try {
                    f9621g = cls.getConstructor(new Class[]{Rect.class});
                } catch (ReflectiveOperationException e12) {
                    Log.i(WindowInsetsCompat.f9599b, "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f9622h = true;
            }
            Constructor<WindowInsets> constructor = f9621g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Object[]{new Rect()});
                } catch (ReflectiveOperationException e13) {
                    Log.i(WindowInsetsCompat.f9599b, "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat b() {
            a();
            WindowInsetsCompat K = WindowInsetsCompat.K(this.f9623c);
            K.F(this.f9627b);
            K.I(this.f9624d);
            return K;
        }

        /* access modifiers changed from: package-private */
        public void g(@Nullable v1 v1Var) {
            this.f9624d = v1Var;
        }

        /* access modifiers changed from: package-private */
        public void i(@NonNull v1 v1Var) {
            WindowInsets windowInsets = this.f9623c;
            if (windowInsets != null) {
                this.f9623c = windowInsets.replaceSystemWindowInsets(v1Var.f8996a, v1Var.f8997b, v1Var.f8998c, v1Var.f8999d);
            }
        }
    }

    @RequiresApi(api = 29)
    private static class d extends f {

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets.Builder f9625c;

        d() {
            this.f9625c = new WindowInsets.Builder();
        }

        d(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            WindowInsets.Builder builder;
            WindowInsets J = windowInsetsCompat.J();
            if (J == null) {
                builder = new WindowInsets.Builder();
            }
            this.f9625c = builder;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat b() {
            a();
            WindowInsetsCompat K = WindowInsetsCompat.K(this.f9625c.build());
            K.F(this.f9627b);
            return K;
        }

        /* access modifiers changed from: package-private */
        public void c(@Nullable w wVar) {
            WindowInsets.Builder unused = this.f9625c.setDisplayCutout(wVar != null ? wVar.h() : null);
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull v1 v1Var) {
            WindowInsets.Builder unused = this.f9625c.setMandatorySystemGestureInsets(v1Var.h());
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull v1 v1Var) {
            WindowInsets.Builder unused = this.f9625c.setStableInsets(v1Var.h());
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull v1 v1Var) {
            WindowInsets.Builder unused = this.f9625c.setSystemGestureInsets(v1Var.h());
        }

        /* access modifiers changed from: package-private */
        public void i(@NonNull v1 v1Var) {
            WindowInsets.Builder unused = this.f9625c.setSystemWindowInsets(v1Var.h());
        }

        /* access modifiers changed from: package-private */
        public void j(@NonNull v1 v1Var) {
            WindowInsets.Builder unused = this.f9625c.setTappableElementInsets(v1Var.h());
        }
    }

    @RequiresApi(30)
    private static class e extends d {
        e() {
        }

        e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }

        /* access modifiers changed from: package-private */
        public void d(int i10, @NonNull v1 v1Var) {
            WindowInsets.Builder unused = this.f9625c.setInsets(m.a(i10), v1Var.h());
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, @NonNull v1 v1Var) {
            WindowInsets.Builder unused = this.f9625c.setInsetsIgnoringVisibility(m.a(i10), v1Var.h());
        }

        /* access modifiers changed from: package-private */
        public void k(int i10, boolean z10) {
            WindowInsets.Builder unused = this.f9625c.setVisible(m.a(i10), z10);
        }
    }

    private static class f {

        /* renamed from: a  reason: collision with root package name */
        private final WindowInsetsCompat f9626a;

        /* renamed from: b  reason: collision with root package name */
        v1[] f9627b;

        f() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        f(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f9626a = windowInsetsCompat;
        }

        /* access modifiers changed from: protected */
        public final void a() {
            v1[] v1VarArr = this.f9627b;
            if (v1VarArr != null) {
                v1 v1Var = v1VarArr[Type.e(1)];
                v1 v1Var2 = this.f9627b[Type.e(2)];
                if (v1Var2 == null) {
                    v1Var2 = this.f9626a.f(2);
                }
                if (v1Var == null) {
                    v1Var = this.f9626a.f(1);
                }
                i(v1.b(v1Var, v1Var2));
                v1 v1Var3 = this.f9627b[Type.e(16)];
                if (v1Var3 != null) {
                    h(v1Var3);
                }
                v1 v1Var4 = this.f9627b[Type.e(32)];
                if (v1Var4 != null) {
                    f(v1Var4);
                }
                v1 v1Var5 = this.f9627b[Type.e(64)];
                if (v1Var5 != null) {
                    j(v1Var5);
                }
            }
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat b() {
            a();
            return this.f9626a;
        }

        /* access modifiers changed from: package-private */
        public void c(@Nullable w wVar) {
        }

        /* access modifiers changed from: package-private */
        public void d(int i10, @NonNull v1 v1Var) {
            if (this.f9627b == null) {
                this.f9627b = new v1[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f9627b[Type.e(i11)] = v1Var;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, @NonNull v1 v1Var) {
            if (i10 == 8) {
                throw new IllegalArgumentException("Ignoring visibility inset not available for IME");
            }
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull v1 v1Var) {
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull v1 v1Var) {
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull v1 v1Var) {
        }

        /* access modifiers changed from: package-private */
        public void i(@NonNull v1 v1Var) {
        }

        /* access modifiers changed from: package-private */
        public void j(@NonNull v1 v1Var) {
        }

        /* access modifiers changed from: package-private */
        public void k(int i10, boolean z10) {
        }
    }

    @RequiresApi(20)
    private static class g extends l {

        /* renamed from: h  reason: collision with root package name */
        private static boolean f9628h = false;

        /* renamed from: i  reason: collision with root package name */
        private static Method f9629i;

        /* renamed from: j  reason: collision with root package name */
        private static Class<?> f9630j;

        /* renamed from: k  reason: collision with root package name */
        private static Field f9631k;

        /* renamed from: l  reason: collision with root package name */
        private static Field f9632l;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets f9633c;

        /* renamed from: d  reason: collision with root package name */
        private v1[] f9634d;

        /* renamed from: e  reason: collision with root package name */
        private v1 f9635e;

        /* renamed from: f  reason: collision with root package name */
        private WindowInsetsCompat f9636f;

        /* renamed from: g  reason: collision with root package name */
        v1 f9637g;

        g(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f9635e = null;
            this.f9633c = windowInsets;
        }

        g(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull g gVar) {
            this(windowInsetsCompat, new WindowInsets(gVar.f9633c));
        }

        @SuppressLint({"PrivateApi"})
        private static void A() {
            try {
                f9629i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f9630j = cls;
                f9631k = cls.getDeclaredField("mVisibleInsets");
                f9632l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f9631k.setAccessible(true);
                f9632l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e(WindowInsetsCompat.f9599b, "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f9628h = true;
        }

        @SuppressLint({"WrongConstant"})
        @NonNull
        private v1 v(int i10, boolean z10) {
            v1 v1Var = v1.f8995e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    v1Var = v1.b(v1Var, w(i11, z10));
                }
            }
            return v1Var;
        }

        private v1 x() {
            WindowInsetsCompat windowInsetsCompat = this.f9636f;
            return windowInsetsCompat != null ? windowInsetsCompat.m() : v1.f8995e;
        }

        @Nullable
        private v1 y(@NonNull View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f9628h) {
                    A();
                }
                Method method = f9629i;
                if (!(method == null || f9630j == null || f9631k == null)) {
                    try {
                        Object invoke = method.invoke(view, new Object[0]);
                        if (invoke == null) {
                            Log.w(WindowInsetsCompat.f9599b, "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                            return null;
                        }
                        Rect rect = (Rect) f9631k.get(f9632l.get(invoke));
                        if (rect != null) {
                            return v1.e(rect);
                        }
                        return null;
                    } catch (ReflectiveOperationException e10) {
                        Log.e(WindowInsetsCompat.f9599b, "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                    }
                }
                return null;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull View view) {
            v1 y10 = y(view);
            if (y10 == null) {
                y10 = v1.f8995e;
            }
            s(y10);
        }

        /* access modifiers changed from: package-private */
        public void e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.H(this.f9636f);
            windowInsetsCompat.G(this.f9637g);
        }

        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f9637g, ((g) obj).f9637g);
        }

        @NonNull
        public v1 g(int i10) {
            return v(i10, false);
        }

        @NonNull
        public v1 h(int i10) {
            return v(i10, true);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public final v1 l() {
            if (this.f9635e == null) {
                this.f9635e = v1.d(this.f9633c.getSystemWindowInsetLeft(), this.f9633c.getSystemWindowInsetTop(), this.f9633c.getSystemWindowInsetRight(), this.f9633c.getSystemWindowInsetBottom());
            }
            return this.f9635e;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat n(int i10, int i11, int i12, int i13) {
            b bVar = new b(WindowInsetsCompat.K(this.f9633c));
            bVar.h(WindowInsetsCompat.z(l(), i10, i11, i12, i13));
            bVar.f(WindowInsetsCompat.z(j(), i10, i11, i12, i13));
            return bVar.a();
        }

        /* access modifiers changed from: package-private */
        public boolean p() {
            return this.f9633c.isRound();
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"WrongConstant"})
        public boolean q(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0 && !z(i11)) {
                    return false;
                }
            }
            return true;
        }

        public void r(v1[] v1VarArr) {
            this.f9634d = v1VarArr;
        }

        /* access modifiers changed from: package-private */
        public void s(@NonNull v1 v1Var) {
            this.f9637g = v1Var;
        }

        /* access modifiers changed from: package-private */
        public void t(@Nullable WindowInsetsCompat windowInsetsCompat) {
            this.f9636f = windowInsetsCompat;
        }

        /* access modifiers changed from: protected */
        @NonNull
        public v1 w(int i10, boolean z10) {
            int i11;
            if (i10 == 1) {
                return z10 ? v1.d(0, Math.max(x().f8997b, l().f8997b), 0, 0) : v1.d(0, l().f8997b, 0, 0);
            }
            v1 v1Var = null;
            if (i10 != 2) {
                if (i10 == 8) {
                    v1[] v1VarArr = this.f9634d;
                    if (v1VarArr != null) {
                        v1Var = v1VarArr[Type.e(8)];
                    }
                    if (v1Var != null) {
                        return v1Var;
                    }
                    v1 l10 = l();
                    v1 x10 = x();
                    int i12 = l10.f8999d;
                    if (i12 > x10.f8999d) {
                        return v1.d(0, 0, 0, i12);
                    }
                    v1 v1Var2 = this.f9637g;
                    return (v1Var2 == null || v1Var2.equals(v1.f8995e) || (i11 = this.f9637g.f8999d) <= x10.f8999d) ? v1.f8995e : v1.d(0, 0, 0, i11);
                } else if (i10 == 16) {
                    return k();
                } else {
                    if (i10 == 32) {
                        return i();
                    }
                    if (i10 == 64) {
                        return m();
                    }
                    if (i10 != 128) {
                        return v1.f8995e;
                    }
                    WindowInsetsCompat windowInsetsCompat = this.f9636f;
                    w e10 = windowInsetsCompat != null ? windowInsetsCompat.e() : f();
                    return e10 != null ? v1.d(e10.d(), e10.f(), e10.e(), e10.c()) : v1.f8995e;
                }
            } else if (z10) {
                v1 x11 = x();
                v1 j10 = j();
                return v1.d(Math.max(x11.f8996a, j10.f8996a), 0, Math.max(x11.f8998c, j10.f8998c), Math.max(x11.f8999d, j10.f8999d));
            } else {
                v1 l11 = l();
                WindowInsetsCompat windowInsetsCompat2 = this.f9636f;
                if (windowInsetsCompat2 != null) {
                    v1Var = windowInsetsCompat2.m();
                }
                int i13 = l11.f8999d;
                if (v1Var != null) {
                    i13 = Math.min(i13, v1Var.f8999d);
                }
                return v1.d(l11.f8996a, 0, l11.f8998c, i13);
            }
        }

        /* access modifiers changed from: protected */
        public boolean z(int i10) {
            if (!(i10 == 1 || i10 == 2)) {
                if (i10 == 4) {
                    return false;
                }
                if (!(i10 == 8 || i10 == 128)) {
                    return true;
                }
            }
            return !w(i10, false).equals(v1.f8995e);
        }
    }

    @RequiresApi(21)
    private static class h extends g {

        /* renamed from: m  reason: collision with root package name */
        private v1 f9638m = null;

        h(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        h(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull h hVar) {
            super(windowInsetsCompat, (g) hVar);
            this.f9638m = hVar.f9638m;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat b() {
            return WindowInsetsCompat.K(this.f9633c.consumeStableInsets());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat c() {
            return WindowInsetsCompat.K(this.f9633c.consumeSystemWindowInsets());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public final v1 j() {
            if (this.f9638m == null) {
                this.f9638m = v1.d(this.f9633c.getStableInsetLeft(), this.f9633c.getStableInsetTop(), this.f9633c.getStableInsetRight(), this.f9633c.getStableInsetBottom());
            }
            return this.f9638m;
        }

        /* access modifiers changed from: package-private */
        public boolean o() {
            return this.f9633c.isConsumed();
        }

        public void u(@Nullable v1 v1Var) {
            this.f9638m = v1Var;
        }
    }

    @RequiresApi(28)
    private static class i extends h {
        i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull i iVar) {
            super(windowInsetsCompat, (h) iVar);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat a() {
            return WindowInsetsCompat.K(this.f9633c.consumeDisplayCutout());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f9633c, iVar.f9633c) && Objects.equals(this.f9637g, iVar.f9637g);
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public w f() {
            return w.i(this.f9633c.getDisplayCutout());
        }

        public int hashCode() {
            return this.f9633c.hashCode();
        }
    }

    @RequiresApi(29)
    private static class j extends i {

        /* renamed from: n  reason: collision with root package name */
        private v1 f9639n = null;

        /* renamed from: o  reason: collision with root package name */
        private v1 f9640o = null;

        /* renamed from: p  reason: collision with root package name */
        private v1 f9641p = null;

        j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull j jVar) {
            super(windowInsetsCompat, (i) jVar);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 i() {
            if (this.f9640o == null) {
                this.f9640o = v1.g(this.f9633c.getMandatorySystemGestureInsets());
            }
            return this.f9640o;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 k() {
            if (this.f9639n == null) {
                this.f9639n = v1.g(this.f9633c.getSystemGestureInsets());
            }
            return this.f9639n;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 m() {
            if (this.f9641p == null) {
                this.f9641p = v1.g(this.f9633c.getTappableElementInsets());
            }
            return this.f9641p;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat n(int i10, int i11, int i12, int i13) {
            return WindowInsetsCompat.K(this.f9633c.inset(i10, i11, i12, i13));
        }

        public void u(@Nullable v1 v1Var) {
        }
    }

    @RequiresApi(30)
    private static class k extends j {
        @NonNull

        /* renamed from: q  reason: collision with root package name */
        static final WindowInsetsCompat f9642q = WindowInsetsCompat.K(WindowInsets.CONSUMED);

        k(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        k(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull k kVar) {
            super(windowInsetsCompat, (j) kVar);
        }

        /* access modifiers changed from: package-private */
        public final void d(@NonNull View view) {
        }

        @NonNull
        public v1 g(int i10) {
            return v1.g(this.f9633c.getInsets(m.a(i10)));
        }

        @NonNull
        public v1 h(int i10) {
            return v1.g(this.f9633c.getInsetsIgnoringVisibility(m.a(i10)));
        }

        public boolean q(int i10) {
            return this.f9633c.isVisible(m.a(i10));
        }
    }

    private static class l {
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        static final WindowInsetsCompat f9643b = new b().a().a().b().c();

        /* renamed from: a  reason: collision with root package name */
        final WindowInsetsCompat f9644a;

        l(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f9644a = windowInsetsCompat;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat a() {
            return this.f9644a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat b() {
            return this.f9644a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat c() {
            return this.f9644a;
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull View view) {
        }

        /* access modifiers changed from: package-private */
        public void e(@NonNull WindowInsetsCompat windowInsetsCompat) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return p() == lVar.p() && o() == lVar.o() && androidx.core.util.m.a(l(), lVar.l()) && androidx.core.util.m.a(j(), lVar.j()) && androidx.core.util.m.a(f(), lVar.f());
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public w f() {
            return null;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 g(int i10) {
            return v1.f8995e;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 h(int i10) {
            if ((i10 & 8) == 0) {
                return v1.f8995e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return androidx.core.util.m.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 i() {
            return l();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 j() {
            return v1.f8995e;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 k() {
            return l();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 l() {
            return v1.f8995e;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public v1 m() {
            return l();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public WindowInsetsCompat n(int i10, int i11, int i12, int i13) {
            return f9643b;
        }

        /* access modifiers changed from: package-private */
        public boolean o() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean p() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean q(int i10) {
            return true;
        }

        public void r(v1[] v1VarArr) {
        }

        /* access modifiers changed from: package-private */
        public void s(@NonNull v1 v1Var) {
        }

        /* access modifiers changed from: package-private */
        public void t(@Nullable WindowInsetsCompat windowInsetsCompat) {
        }

        public void u(v1 v1Var) {
        }
    }

    @RequiresApi(30)
    private static final class m {
        private m() {
        }

        static int a(int i10) {
            int i11;
            int i12 = 0;
            for (int i13 = 1; i13 <= 256; i13 <<= 1) {
                if ((i10 & i13) != 0) {
                    if (i13 == 1) {
                        i11 = WindowInsets.Type.statusBars();
                    } else if (i13 == 2) {
                        i11 = WindowInsets.Type.navigationBars();
                    } else if (i13 == 4) {
                        i11 = WindowInsets.Type.captionBar();
                    } else if (i13 == 8) {
                        i11 = WindowInsets.Type.ime();
                    } else if (i13 == 16) {
                        i11 = WindowInsets.Type.systemGestures();
                    } else if (i13 == 32) {
                        i11 = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i13 == 64) {
                        i11 = WindowInsets.Type.tappableElement();
                    } else if (i13 == 128) {
                        i11 = WindowInsets.Type.displayCutout();
                    }
                    i12 |= i11;
                }
            }
            return i12;
        }
    }

    @RequiresApi(20)
    private WindowInsetsCompat(@NonNull WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        this.f9601a = i10 >= 30 ? new k(this, windowInsets) : i10 >= 29 ? new j(this, windowInsets) : i10 >= 28 ? new i(this, windowInsets) : new h(this, windowInsets);
    }

    public WindowInsetsCompat(@Nullable WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            l lVar = windowInsetsCompat.f9601a;
            int i10 = Build.VERSION.SDK_INT;
            this.f9601a = (i10 < 30 || !(lVar instanceof k)) ? (i10 < 29 || !(lVar instanceof j)) ? (i10 < 28 || !(lVar instanceof i)) ? lVar instanceof h ? new h(this, (h) lVar) : lVar instanceof g ? new g(this, (g) lVar) : new l(this) : new i(this, (i) lVar) : new j(this, (j) lVar) : new k(this, (k) lVar);
            lVar.e(this);
            return;
        }
        this.f9601a = new l(this);
    }

    @RequiresApi(20)
    @NonNull
    public static WindowInsetsCompat K(@NonNull WindowInsets windowInsets) {
        return L(windowInsets, (View) null);
    }

    @RequiresApi(20)
    @NonNull
    public static WindowInsetsCompat L(@NonNull WindowInsets windowInsets, @Nullable View view) {
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat((WindowInsets) r.l(windowInsets));
        if (view != null && ViewCompat.O0(view)) {
            windowInsetsCompat.H(ViewCompat.o0(view));
            windowInsetsCompat.d(view.getRootView());
        }
        return windowInsetsCompat;
    }

    static v1 z(@NonNull v1 v1Var, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, v1Var.f8996a - i10);
        int max2 = Math.max(0, v1Var.f8997b - i11);
        int max3 = Math.max(0, v1Var.f8998c - i12);
        int max4 = Math.max(0, v1Var.f8999d - i13);
        return (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) ? v1Var : v1.d(max, max2, max3, max4);
    }

    public boolean A() {
        return this.f9601a.o();
    }

    public boolean B() {
        return this.f9601a.p();
    }

    public boolean C(int i10) {
        return this.f9601a.q(i10);
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat D(int i10, int i11, int i12, int i13) {
        return new b(this).h(v1.d(i10, i11, i12, i13)).a();
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat E(@NonNull Rect rect) {
        return new b(this).h(v1.e(rect)).a();
    }

    /* access modifiers changed from: package-private */
    public void F(v1[] v1VarArr) {
        this.f9601a.r(v1VarArr);
    }

    /* access modifiers changed from: package-private */
    public void G(@NonNull v1 v1Var) {
        this.f9601a.s(v1Var);
    }

    /* access modifiers changed from: package-private */
    public void H(@Nullable WindowInsetsCompat windowInsetsCompat) {
        this.f9601a.t(windowInsetsCompat);
    }

    /* access modifiers changed from: package-private */
    public void I(@Nullable v1 v1Var) {
        this.f9601a.u(v1Var);
    }

    @RequiresApi(20)
    @Nullable
    public WindowInsets J() {
        l lVar = this.f9601a;
        if (lVar instanceof g) {
            return ((g) lVar).f9633c;
        }
        return null;
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat a() {
        return this.f9601a.a();
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat b() {
        return this.f9601a.b();
    }

    @NonNull
    @Deprecated
    public WindowInsetsCompat c() {
        return this.f9601a.c();
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull View view) {
        this.f9601a.d(view);
    }

    @Nullable
    public w e() {
        return this.f9601a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return androidx.core.util.m.a(this.f9601a, ((WindowInsetsCompat) obj).f9601a);
    }

    @NonNull
    public v1 f(int i10) {
        return this.f9601a.g(i10);
    }

    @NonNull
    public v1 g(int i10) {
        return this.f9601a.h(i10);
    }

    @NonNull
    @Deprecated
    public v1 h() {
        return this.f9601a.i();
    }

    public int hashCode() {
        l lVar = this.f9601a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f9601a.j().f8999d;
    }

    @Deprecated
    public int j() {
        return this.f9601a.j().f8996a;
    }

    @Deprecated
    public int k() {
        return this.f9601a.j().f8998c;
    }

    @Deprecated
    public int l() {
        return this.f9601a.j().f8997b;
    }

    @NonNull
    @Deprecated
    public v1 m() {
        return this.f9601a.j();
    }

    @NonNull
    @Deprecated
    public v1 n() {
        return this.f9601a.k();
    }

    @Deprecated
    public int o() {
        return this.f9601a.l().f8999d;
    }

    @Deprecated
    public int p() {
        return this.f9601a.l().f8996a;
    }

    @Deprecated
    public int q() {
        return this.f9601a.l().f8998c;
    }

    @Deprecated
    public int r() {
        return this.f9601a.l().f8997b;
    }

    @NonNull
    @Deprecated
    public v1 s() {
        return this.f9601a.l();
    }

    @NonNull
    @Deprecated
    public v1 t() {
        return this.f9601a.m();
    }

    public boolean u() {
        v1 f10 = f(Type.a());
        v1 v1Var = v1.f8995e;
        return !f10.equals(v1Var) || !g(Type.a() ^ Type.d()).equals(v1Var) || e() != null;
    }

    @Deprecated
    public boolean v() {
        return !this.f9601a.j().equals(v1.f8995e);
    }

    @Deprecated
    public boolean w() {
        return !this.f9601a.l().equals(v1.f8995e);
    }

    @NonNull
    public WindowInsetsCompat x(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12, @IntRange(from = 0) int i13) {
        return this.f9601a.n(i10, i11, i12, i13);
    }

    @NonNull
    public WindowInsetsCompat y(@NonNull v1 v1Var) {
        return x(v1Var.f8996a, v1Var.f8997b, v1Var.f8998c, v1Var.f8999d);
    }
}
