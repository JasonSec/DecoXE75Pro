package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.WindowInsetsAnimationController;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.v1;

public final class q4 {

    /* renamed from: a  reason: collision with root package name */
    private final b f9964a;

    @RequiresApi(30)
    private static class a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final WindowInsetsAnimationController f9965a;

        a(@NonNull WindowInsetsAnimationController windowInsetsAnimationController) {
            this.f9965a = windowInsetsAnimationController;
        }

        /* access modifiers changed from: package-private */
        public void a(boolean z10) {
            this.f9965a.finish(z10);
        }

        public float b() {
            return this.f9965a.getCurrentAlpha();
        }

        public float c() {
            return this.f9965a.getCurrentFraction();
        }

        @NonNull
        public v1 d() {
            return v1.g(this.f9965a.getCurrentInsets());
        }

        @NonNull
        public v1 e() {
            return v1.g(this.f9965a.getHiddenStateInsets());
        }

        @NonNull
        public v1 f() {
            return v1.g(this.f9965a.getShownStateInsets());
        }

        @SuppressLint({"WrongConstant"})
        public int g() {
            return this.f9965a.getTypes();
        }

        /* access modifiers changed from: package-private */
        public boolean h() {
            return this.f9965a.isCancelled();
        }

        /* access modifiers changed from: package-private */
        public boolean i() {
            return this.f9965a.isFinished();
        }

        public void j(@Nullable v1 v1Var, float f10, float f11) {
            this.f9965a.setInsetsAndAlpha(v1Var == null ? null : v1Var.h(), f10, f11);
        }
    }

    private static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        public void a(boolean z10) {
        }

        public float b() {
            return 0.0f;
        }

        @FloatRange(from = 0.0d, to = 1.0d)
        public float c() {
            return 0.0f;
        }

        @NonNull
        public v1 d() {
            return v1.f8995e;
        }

        @NonNull
        public v1 e() {
            return v1.f8995e;
        }

        @NonNull
        public v1 f() {
            return v1.f8995e;
        }

        public int g() {
            return 0;
        }

        /* access modifiers changed from: package-private */
        public boolean h() {
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean i() {
            return false;
        }

        public void j(@Nullable v1 v1Var, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        }
    }

    @RequiresApi(30)
    q4(@NonNull WindowInsetsAnimationController windowInsetsAnimationController) {
        this.f9964a = new a(windowInsetsAnimationController);
    }

    public void a(boolean z10) {
        this.f9964a.a(z10);
    }

    public float b() {
        return this.f9964a.b();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float c() {
        return this.f9964a.c();
    }

    @NonNull
    public v1 d() {
        return this.f9964a.d();
    }

    @NonNull
    public v1 e() {
        return this.f9964a.e();
    }

    @NonNull
    public v1 f() {
        return this.f9964a.f();
    }

    public int g() {
        return this.f9964a.g();
    }

    public boolean h() {
        return this.f9964a.h();
    }

    public boolean i() {
        return this.f9964a.i();
    }

    public boolean j() {
        return !i() && !h();
    }

    public void k(@Nullable v1 v1Var, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.f9964a.j(v1Var, f10, f11);
    }
}
