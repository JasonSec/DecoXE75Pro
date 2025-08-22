package androidx.core.view;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.collection.l;

public final class u5 {

    /* renamed from: b  reason: collision with root package name */
    public static final int f9997b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9998c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f9999d = 2;

    /* renamed from: a  reason: collision with root package name */
    private final e f10000a;

    @RequiresApi(20)
    private static class a extends e {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        protected final Window f10001a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final View f10002b;

        a(@NonNull Window window, @NonNull View view) {
            this.f10001a = window;
            this.f10002b = view;
        }

        private void m(int i10) {
            if (i10 == 1) {
                o(4);
            } else if (i10 == 2) {
                o(2);
            } else if (i10 == 8) {
                ((InputMethodManager) this.f10001a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f10001a.getDecorView().getWindowToken(), 0);
            }
        }

        private void q(int i10) {
            if (i10 == 1) {
                r(4);
                s(1024);
            } else if (i10 == 2) {
                r(2);
            } else if (i10 == 8) {
                View view = this.f10002b;
                if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                    view.requestFocus();
                } else {
                    view = this.f10001a.getCurrentFocus();
                }
                if (view == null) {
                    view = this.f10001a.findViewById(16908290);
                }
                if (view != null && view.hasWindowFocus()) {
                    view.post(new t5(view));
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void a(f fVar) {
        }

        /* access modifiers changed from: package-private */
        public void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, f4 f4Var) {
        }

        /* access modifiers changed from: package-private */
        public int c() {
            return 0;
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    m(i11);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull f fVar) {
        }

        /* access modifiers changed from: package-private */
        public void j(int i10) {
            if (i10 == 0) {
                r(6144);
            } else if (i10 == 1) {
                r(4096);
                o(2048);
            } else if (i10 == 2) {
                r(2048);
                o(4096);
            }
        }

        /* access modifiers changed from: package-private */
        public void k(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    q(i11);
                }
            }
        }

        /* access modifiers changed from: protected */
        public void o(int i10) {
            View decorView = this.f10001a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* access modifiers changed from: protected */
        public void p(int i10) {
            this.f10001a.addFlags(i10);
        }

        /* access modifiers changed from: protected */
        public void r(int i10) {
            View decorView = this.f10001a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        /* access modifiers changed from: protected */
        public void s(int i10) {
            this.f10001a.clearFlags(i10);
        }
    }

    @RequiresApi(23)
    private static class b extends a {
        b(@NonNull Window window, @Nullable View view) {
            super(window, view);
        }

        public boolean f() {
            return (this.f10001a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        public void i(boolean z10) {
            if (z10) {
                s(67108864);
                p(Integer.MIN_VALUE);
                o(8192);
                return;
            }
            r(8192);
        }
    }

    @RequiresApi(26)
    private static class c extends b {
        c(@NonNull Window window, @Nullable View view) {
            super(window, view);
        }

        public boolean e() {
            return (this.f10001a.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        public void h(boolean z10) {
            if (z10) {
                s(134217728);
                p(Integer.MIN_VALUE);
                o(16);
                return;
            }
            r(16);
        }
    }

    @RequiresApi(30)
    private static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final u5 f10003a;

        /* renamed from: b  reason: collision with root package name */
        final WindowInsetsController f10004b;

        /* renamed from: c  reason: collision with root package name */
        private final l<f, WindowInsetsController.OnControllableInsetsChangedListener> f10005c;

        /* renamed from: d  reason: collision with root package name */
        protected Window f10006d;

        class a implements WindowInsetsAnimationControlListener {

            /* renamed from: a  reason: collision with root package name */
            private q4 f10007a = null;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ f4 f10008b;

            a(f4 f4Var) {
                this.f10008b = f4Var;
            }

            public void onCancelled(@Nullable WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f10008b.a(windowInsetsAnimationController == null ? null : this.f10007a);
            }

            public void onFinished(@NonNull WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f10008b.c(this.f10007a);
            }

            public void onReady(@NonNull WindowInsetsAnimationController windowInsetsAnimationController, int i10) {
                q4 q4Var = new q4(windowInsetsAnimationController);
                this.f10007a = q4Var;
                this.f10008b.b(q4Var, i10);
            }
        }

        d(@NonNull Window window, @NonNull u5 u5Var) {
            this(window.getInsetsController(), u5Var);
            this.f10006d = window;
        }

        d(@NonNull WindowInsetsController windowInsetsController, @NonNull u5 u5Var) {
            this.f10005c = new l<>();
            this.f10004b = windowInsetsController;
            this.f10003a = u5Var;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void m(f fVar, WindowInsetsController windowInsetsController, int i10) {
            if (this.f10004b == windowInsetsController) {
                fVar.a(this.f10003a, i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void a(@NonNull f fVar) {
            if (!this.f10005c.containsKey(fVar)) {
                f6 f6Var = new f6(this, fVar);
                this.f10005c.put(fVar, f6Var);
                this.f10004b.addOnControllableInsetsChangedListener(f6Var);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(int i10, long j10, @Nullable Interpolator interpolator, @Nullable CancellationSignal cancellationSignal, @NonNull f4 f4Var) {
            this.f10004b.controlWindowInsetsAnimation(i10, j10, interpolator, cancellationSignal, new a(f4Var));
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"WrongConstant"})
        public int c() {
            return this.f10004b.getSystemBarsBehavior();
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
            this.f10004b.hide(i10);
        }

        public boolean e() {
            return (this.f10004b.getSystemBarsAppearance() & 16) != 0;
        }

        public boolean f() {
            return (this.f10004b.getSystemBarsAppearance() & 8) != 0;
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull f fVar) {
            WindowInsetsController.OnControllableInsetsChangedListener remove = this.f10005c.remove(fVar);
            if (remove != null) {
                this.f10004b.removeOnControllableInsetsChangedListener(remove);
            }
        }

        public void h(boolean z10) {
            if (z10) {
                if (this.f10006d != null) {
                    n(16);
                }
                this.f10004b.setSystemBarsAppearance(16, 16);
                return;
            }
            if (this.f10006d != null) {
                o(16);
            }
            this.f10004b.setSystemBarsAppearance(0, 16);
        }

        public void i(boolean z10) {
            if (z10) {
                if (this.f10006d != null) {
                    n(8192);
                }
                this.f10004b.setSystemBarsAppearance(8, 8);
                return;
            }
            if (this.f10006d != null) {
                o(8192);
            }
            this.f10004b.setSystemBarsAppearance(0, 8);
        }

        /* access modifiers changed from: package-private */
        public void j(int i10) {
            this.f10004b.setSystemBarsBehavior(i10);
        }

        /* access modifiers changed from: package-private */
        public void k(int i10) {
            Window window = this.f10006d;
            if (!(window == null || (i10 & 8) == 0 || Build.VERSION.SDK_INT >= 32)) {
                ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
            }
            this.f10004b.show(i10);
        }

        /* access modifiers changed from: protected */
        public void n(int i10) {
            View decorView = this.f10006d.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* access modifiers changed from: protected */
        public void o(int i10) {
            View decorView = this.f10006d.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }
    }

    private static class e {
        e() {
        }

        /* access modifiers changed from: package-private */
        public void a(f fVar) {
        }

        /* access modifiers changed from: package-private */
        public void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, f4 f4Var) {
        }

        /* access modifiers changed from: package-private */
        public int c() {
            return 0;
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
        }

        public boolean e() {
            return false;
        }

        public boolean f() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull f fVar) {
        }

        public void h(boolean z10) {
        }

        public void i(boolean z10) {
        }

        /* access modifiers changed from: package-private */
        public void j(int i10) {
        }

        /* access modifiers changed from: package-private */
        public void k(int i10) {
        }
    }

    public interface f {
        void a(@NonNull u5 u5Var, int i10);
    }

    public u5(@NonNull Window window, @NonNull View view) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f10000a = new d(window, this);
        } else {
            this.f10000a = i10 >= 26 ? new c(window, view) : new b(window, view);
        }
    }

    @RequiresApi(30)
    @Deprecated
    private u5(@NonNull WindowInsetsController windowInsetsController) {
        this.f10000a = new d(windowInsetsController, this);
    }

    @RequiresApi(30)
    @NonNull
    @Deprecated
    public static u5 l(@NonNull WindowInsetsController windowInsetsController) {
        return new u5(windowInsetsController);
    }

    public void a(@NonNull f fVar) {
        this.f10000a.a(fVar);
    }

    public void b(int i10, long j10, @Nullable Interpolator interpolator, @Nullable CancellationSignal cancellationSignal, @NonNull f4 f4Var) {
        this.f10000a.b(i10, j10, interpolator, cancellationSignal, f4Var);
    }

    @SuppressLint({"WrongConstant"})
    public int c() {
        return this.f10000a.c();
    }

    public void d(int i10) {
        this.f10000a.d(i10);
    }

    public boolean e() {
        return this.f10000a.e();
    }

    public boolean f() {
        return this.f10000a.f();
    }

    public void g(@NonNull f fVar) {
        this.f10000a.g(fVar);
    }

    public void h(boolean z10) {
        this.f10000a.h(z10);
    }

    public void i(boolean z10) {
        this.f10000a.i(z10);
    }

    public void j(int i10) {
        this.f10000a.j(i10);
    }

    public void k(int i10) {
        this.f10000a.k(i10);
    }
}
