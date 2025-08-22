package androidx.window.layout;

import android.app.Activity;
import androidx.annotation.RestrictTo;
import androidx.window.core.ExperimentalWindowApi;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\t"}, d2 = {"Landroidx/window/layout/WindowMetricsCalculator;", "", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/v;", "c", "d", "a", "Companion", "window_release"}, k = 1, mv = {1, 6, 0})
public interface WindowMetricsCalculator {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f15403a = Companion.f15404a;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\u0006H\u0007R\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/window/layout/WindowMetricsCalculator$Companion;", "", "Landroidx/window/layout/WindowMetricsCalculator;", "a", "Landroidx/window/layout/x;", "overridingDecorator", "Lkotlin/d1;", "b", "c", "Lkotlin/Function1;", "Lgm/l;", "decorator", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ Companion f15404a = new Companion();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static l<? super WindowMetricsCalculator, ? extends WindowMetricsCalculator> f15405b = WindowMetricsCalculator$Companion$decorator$1.f15406a;

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final WindowMetricsCalculator a() {
            return (WindowMetricsCalculator) f15405b.invoke(w.f15464b);
        }

        @JvmStatic
        @ExperimentalWindowApi
        @RestrictTo({RestrictTo.Scope.TESTS})
        public final void b(@NotNull x xVar) {
            f0.p(xVar, "overridingDecorator");
            f15405b = new WindowMetricsCalculator$Companion$overrideDecorator$1(xVar);
        }

        @JvmStatic
        @ExperimentalWindowApi
        @RestrictTo({RestrictTo.Scope.TESTS})
        public final void c() {
            f15405b = WindowMetricsCalculator$Companion$reset$1.f15407a;
        }
    }

    @JvmStatic
    @ExperimentalWindowApi
    @RestrictTo({RestrictTo.Scope.TESTS})
    static void a(@NotNull x xVar) {
        f15403a.b(xVar);
    }

    @JvmStatic
    @NotNull
    static WindowMetricsCalculator b() {
        return f15403a.a();
    }

    @JvmStatic
    @ExperimentalWindowApi
    @RestrictTo({RestrictTo.Scope.TESTS})
    static void reset() {
        f15403a.c();
    }

    @NotNull
    v c(@NotNull Activity activity);

    @NotNull
    v d(@NotNull Activity activity);
}
