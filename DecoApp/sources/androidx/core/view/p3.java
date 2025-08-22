package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;

public final class p3 {

    /* renamed from: e  reason: collision with root package name */
    static final int f9954e = 2113929216;

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<View> f9955a;

    /* renamed from: b  reason: collision with root package name */
    Runnable f9956b = null;

    /* renamed from: c  reason: collision with root package name */
    Runnable f9957c = null;

    /* renamed from: d  reason: collision with root package name */
    int f9958d = -1;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q3 f9959a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f9960b;

        a(q3 q3Var, View view) {
            this.f9959a = q3Var;
            this.f9960b = view;
        }

        public void onAnimationCancel(Animator animator) {
            this.f9959a.a(this.f9960b);
        }

        public void onAnimationEnd(Animator animator) {
            this.f9959a.b(this.f9960b);
        }

        public void onAnimationStart(Animator animator) {
            this.f9959a.c(this.f9960b);
        }
    }

    @RequiresApi(16)
    static class b {
        private b() {
        }

        @DoNotInline
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withEndAction(runnable);
        }

        @DoNotInline
        static ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator) {
            return viewPropertyAnimator.withLayer();
        }

        @DoNotInline
        static ViewPropertyAnimator c(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withStartAction(runnable);
        }
    }

    @RequiresApi(18)
    static class c {
        private c() {
        }

        @DoNotInline
        static Interpolator a(ViewPropertyAnimator viewPropertyAnimator) {
            return (Interpolator) viewPropertyAnimator.getInterpolator();
        }
    }

    @RequiresApi(19)
    static class d {
        private d() {
        }

        @DoNotInline
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    @RequiresApi(21)
    static class e {
        private e() {
        }

        @DoNotInline
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.translationZ(f10);
        }

        @DoNotInline
        static ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.translationZBy(f10);
        }

        @DoNotInline
        static ViewPropertyAnimator c(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.z(f10);
        }

        @DoNotInline
        static ViewPropertyAnimator d(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.zBy(f10);
        }
    }

    static class f implements q3 {

        /* renamed from: a  reason: collision with root package name */
        p3 f9962a;

        /* renamed from: b  reason: collision with root package name */
        boolean f9963b;

        f(p3 p3Var) {
            this.f9962a = p3Var;
        }

        public void a(@NonNull View view) {
            Object tag = view.getTag(p3.f9954e);
            q3 q3Var = tag instanceof q3 ? (q3) tag : null;
            if (q3Var != null) {
                q3Var.a(view);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: androidx.core.view.q3} */
        /* JADX WARNING: Multi-variable type inference failed */
        @android.annotation.SuppressLint({"WrongConstant"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(@androidx.annotation.NonNull android.view.View r4) {
            /*
                r3 = this;
                androidx.core.view.p3 r0 = r3.f9962a
                int r0 = r0.f9958d
                r1 = 0
                r2 = -1
                if (r0 <= r2) goto L_0x000f
                r4.setLayerType(r0, r1)
                androidx.core.view.p3 r0 = r3.f9962a
                r0.f9958d = r2
            L_0x000f:
                androidx.core.view.p3 r0 = r3.f9962a
                java.lang.Runnable r2 = r0.f9957c
                if (r2 == 0) goto L_0x001a
                r0.f9957c = r1
                r2.run()
            L_0x001a:
                r0 = 2113929216(0x7e000000, float:4.2535296E37)
                java.lang.Object r0 = r4.getTag(r0)
                boolean r2 = r0 instanceof androidx.core.view.q3
                if (r2 == 0) goto L_0x0027
                r1 = r0
                androidx.core.view.q3 r1 = (androidx.core.view.q3) r1
            L_0x0027:
                if (r1 == 0) goto L_0x002c
                r1.b(r4)
            L_0x002c:
                r4 = 1
                r3.f9963b = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.p3.f.b(android.view.View):void");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: androidx.core.view.q3} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(@androidx.annotation.NonNull android.view.View r4) {
            /*
                r3 = this;
                r0 = 0
                r3.f9963b = r0
                androidx.core.view.p3 r0 = r3.f9962a
                int r0 = r0.f9958d
                r1 = -1
                r2 = 0
                if (r0 <= r1) goto L_0x000f
                r0 = 2
                r4.setLayerType(r0, r2)
            L_0x000f:
                androidx.core.view.p3 r0 = r3.f9962a
                java.lang.Runnable r1 = r0.f9956b
                if (r1 == 0) goto L_0x001a
                r0.f9956b = r2
                r1.run()
            L_0x001a:
                r0 = 2113929216(0x7e000000, float:4.2535296E37)
                java.lang.Object r0 = r4.getTag(r0)
                boolean r1 = r0 instanceof androidx.core.view.q3
                if (r1 == 0) goto L_0x0027
                r2 = r0
                androidx.core.view.q3 r2 = (androidx.core.view.q3) r2
            L_0x0027:
                if (r2 == 0) goto L_0x002c
                r2.c(r4)
            L_0x002c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.p3.f.c(android.view.View):void");
        }
    }

    p3(View view) {
        this.f9955a = new WeakReference<>(view);
    }

    private void v(View view, q3 q3Var) {
        if (q3Var != null) {
            view.animate().setListener(new a(q3Var, view));
        } else {
            view.animate().setListener((Animator.AnimatorListener) null);
        }
    }

    @NonNull
    public p3 A(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().translationXBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 B(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }

    @NonNull
    public p3 C(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().translationYBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 D(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            e.a(view.animate(), f10);
        }
        return this;
    }

    @NonNull
    public p3 E(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            e.b(view.animate(), f10);
        }
        return this;
    }

    @NonNull
    public p3 F(@NonNull Runnable runnable) {
        View view = this.f9955a.get();
        if (view != null) {
            b.a(view.animate(), runnable);
        }
        return this;
    }

    @SuppressLint({"WrongConstant"})
    @NonNull
    public p3 G() {
        View view = this.f9955a.get();
        if (view != null) {
            b.b(view.animate());
        }
        return this;
    }

    @NonNull
    public p3 H(@NonNull Runnable runnable) {
        View view = this.f9955a.get();
        if (view != null) {
            b.c(view.animate(), runnable);
        }
        return this;
    }

    @NonNull
    public p3 I(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().x(f10);
        }
        return this;
    }

    @NonNull
    public p3 J(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().xBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 K(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().y(f10);
        }
        return this;
    }

    @NonNull
    public p3 L(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().yBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 M(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            e.c(view.animate(), f10);
        }
        return this;
    }

    @NonNull
    public p3 N(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            e.d(view.animate(), f10);
        }
        return this;
    }

    @NonNull
    public p3 b(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    @NonNull
    public p3 c(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().alphaBy(f10);
        }
        return this;
    }

    public void d() {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long e() {
        View view = this.f9955a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0;
    }

    @Nullable
    public Interpolator f() {
        View view = this.f9955a.get();
        if (view != null) {
            return c.a(view.animate());
        }
        return null;
    }

    public long g() {
        View view = this.f9955a.get();
        if (view != null) {
            return view.animate().getStartDelay();
        }
        return 0;
    }

    @NonNull
    public p3 i(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().rotation(f10);
        }
        return this;
    }

    @NonNull
    public p3 j(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().rotationBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 k(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().rotationX(f10);
        }
        return this;
    }

    @NonNull
    public p3 l(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().rotationXBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 m(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().rotationY(f10);
        }
        return this;
    }

    @NonNull
    public p3 n(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().rotationYBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 o(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().scaleX(f10);
        }
        return this;
    }

    @NonNull
    public p3 p(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().scaleXBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 q(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().scaleY(f10);
        }
        return this;
    }

    @NonNull
    public p3 r(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().scaleYBy(f10);
        }
        return this;
    }

    @NonNull
    public p3 s(long j10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    @NonNull
    public p3 t(@Nullable Interpolator interpolator) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    @NonNull
    public p3 u(@Nullable q3 q3Var) {
        View view = this.f9955a.get();
        if (view != null) {
            v(view, q3Var);
        }
        return this;
    }

    @NonNull
    public p3 w(long j10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    @NonNull
    public p3 x(@Nullable s3 s3Var) {
        View view = this.f9955a.get();
        if (view != null) {
            d.a(view.animate(), s3Var != null ? new o3(s3Var, view) : null);
        }
        return this;
    }

    public void y() {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @NonNull
    public p3 z(float f10) {
        View view = this.f9955a.get();
        if (view != null) {
            view.animate().translationX(f10);
        }
        return this;
    }
}
