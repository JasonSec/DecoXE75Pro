package androidx.navigation;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.core.app.b;
import androidx.navigation.s0;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J\u001e\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007J\u001a\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¨\u0006\u001a"}, d2 = {"Landroidx/navigation/Navigation;", "", "Landroid/app/Activity;", "activity", "", "viewId", "Landroidx/navigation/NavController;", "j", "Landroid/view/View;", "view", "k", "resId", "Landroid/os/Bundle;", "args", "Landroid/view/View$OnClickListener;", "e", "Landroidx/navigation/y;", "directions", "f", "controller", "Lkotlin/d1;", "n", "l", "m", "<init>", "()V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
public final class Navigation {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final Navigation f12586a = new Navigation();

    /* renamed from: b  reason: collision with root package name */
    private static c f12587b;

    private Navigation() {
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final View.OnClickListener d(@IdRes int i10) {
        return g(i10, (Bundle) null, 2, (Object) null);
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final View.OnClickListener e(@IdRes int i10, @Nullable Bundle bundle) {
        return new m0(i10, bundle);
    }

    @JvmStatic
    @NotNull
    public static final View.OnClickListener f(@NotNull y yVar) {
        f0.p(yVar, "directions");
        return new l0(yVar);
    }

    public static /* synthetic */ View.OnClickListener g(int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        return e(i10, bundle);
    }

    /* access modifiers changed from: private */
    public static final void h(int i10, Bundle bundle, View view) {
        if (f12587b == null) {
            f12587b = new c();
        }
        if (!f12587b.b(d.b("androidx/navigation/Navigation", "createNavigateOnClickListener$lambda-0", new Object[]{view}))) {
            f0.o(view, "view");
            k(view).W(i10, bundle);
        }
    }

    /* access modifiers changed from: private */
    public static final void i(y yVar, View view) {
        if (f12587b == null) {
            f12587b = new c();
        }
        if (!f12587b.b(d.b("androidx/navigation/Navigation", "createNavigateOnClickListener$lambda-1", new Object[]{view}))) {
            f0.p(yVar, "$directions");
            f0.o(view, "view");
            k(view).g0(yVar);
        }
    }

    @JvmStatic
    @NotNull
    public static final NavController j(@NotNull Activity activity, @IdRes int i10) {
        f0.p(activity, "activity");
        View m10 = b.m(activity, i10);
        f0.o(m10, "requireViewById<View>(activity, viewId)");
        NavController l10 = f12586a.l(m10);
        if (l10 != null) {
            return l10;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + i10);
    }

    @JvmStatic
    @NotNull
    public static final NavController k(@NotNull View view) {
        f0.p(view, "view");
        NavController l10 = f12586a.l(view);
        if (l10 != null) {
            return l10;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final NavController l(View view) {
        return (NavController) SequencesKt___SequencesKt.F0(SequencesKt___SequencesKt.p1(SequencesKt__SequencesKt.n(view, Navigation$findViewNavController$1.f12588a), Navigation$findViewNavController$2.f12589a));
    }

    /* access modifiers changed from: private */
    public final NavController m(View view) {
        Object tag = view.getTag(s0.b.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            tag = ((WeakReference) tag).get();
        } else if (!(tag instanceof NavController)) {
            return null;
        }
        return (NavController) tag;
    }

    @JvmStatic
    public static final void n(@NotNull View view, @Nullable NavController navController) {
        f0.p(view, "view");
        view.setTag(s0.b.nav_controller_view_tag, navController);
    }
}
