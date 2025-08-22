package androidx.navigation.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.navigation.ActivityNavigator;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.h0;
import androidx.navigation.ui.d;
import androidx.navigation.ui.r;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b2\u00103J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007J\"\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\"\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007J\"\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\"\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007J*\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J*\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007J\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010 \u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u0016\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010#2\u0006\u0010\"\u001a\u00020!H\u0007J\u0018\u0010'\u001a\u00020\u00122\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010(\u001a\u00020\u00122\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u001d\u0010,\u001a\u00020\u0006*\u00020)2\b\b\u0001\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020\u0006*\u00020)2\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0.H\u0001¢\u0006\u0004\b0\u00101¨\u00064"}, d2 = {"Landroidx/navigation/ui/p;", "", "Landroid/view/MenuItem;", "item", "Landroidx/navigation/NavController;", "navController", "", "l", "saveState", "m", "Landroidx/customview/widget/c;", "openableLayout", "j", "Landroidx/navigation/ui/d;", "configuration", "k", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lkotlin/d1;", "o", "p", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "s", "t", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "collapsingToolbarLayout", "v", "w", "Lcom/google/android/material/navigation/NavigationView;", "navigationView", "z", "A", "Landroid/view/View;", "view", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "g", "Lcom/google/android/material/navigation/NavigationBarView;", "navigationBarView", "x", "y", "Landroidx/navigation/NavDestination;", "", "destId", "h", "(Landroidx/navigation/NavDestination;I)Z", "", "destinationIds", "i", "(Landroidx/navigation/NavDestination;Ljava/util/Set;)Z", "<init>", "()V", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
public final class p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p f12773a = new p();

    /* renamed from: b  reason: collision with root package name */
    private static sb.c f12774b;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"androidx/navigation/ui/p$a", "Landroidx/navigation/NavController$b;", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Lkotlin/d1;", "a", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements NavController.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference<NavigationBarView> f12775a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NavController f12776b;

        a(WeakReference<NavigationBarView> weakReference, NavController navController) {
            this.f12775a = weakReference;
            this.f12776b = navController;
        }

        public void a(@NotNull NavController navController, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
            f0.p(navController, "controller");
            f0.p(navDestination, RtspHeaders.Values.DESTINATION);
            NavigationBarView navigationBarView = this.f12775a.get();
            if (navigationBarView == null) {
                this.f12776b.G0(this);
                return;
            }
            Menu menu = navigationBarView.getMenu();
            f0.o(menu, "view.menu");
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = menu.getItem(i10);
                f0.h(item, "getItem(index)");
                if (p.h(navDestination, item.getItemId())) {
                    item.setChecked(true);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"androidx/navigation/ui/p$b", "Landroidx/navigation/NavController$b;", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Lkotlin/d1;", "a", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements NavController.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference<NavigationView> f12777a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NavController f12778b;

        b(WeakReference<NavigationView> weakReference, NavController navController) {
            this.f12777a = weakReference;
            this.f12778b = navController;
        }

        public void a(@NotNull NavController navController, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
            f0.p(navController, "controller");
            f0.p(navDestination, RtspHeaders.Values.DESTINATION);
            NavigationView navigationView = this.f12777a.get();
            if (navigationView == null) {
                this.f12778b.G0(this);
                return;
            }
            Menu menu = navigationView.getMenu();
            f0.o(menu, "view.menu");
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = menu.getItem(i10);
                f0.h(item, "getItem(index)");
                item.setChecked(p.h(navDestination, item.getItemId()));
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"androidx/navigation/ui/p$c", "Landroidx/navigation/NavController$b;", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Lkotlin/d1;", "a", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements NavController.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference<NavigationView> f12779a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NavController f12780b;

        c(WeakReference<NavigationView> weakReference, NavController navController) {
            this.f12779a = weakReference;
            this.f12780b = navController;
        }

        public void a(@NotNull NavController navController, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
            f0.p(navController, "controller");
            f0.p(navDestination, RtspHeaders.Values.DESTINATION);
            NavigationView navigationView = this.f12779a.get();
            if (navigationView == null) {
                this.f12780b.G0(this);
                return;
            }
            Menu menu = navigationView.getMenu();
            f0.o(menu, "view.menu");
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = menu.getItem(i10);
                f0.h(item, "getItem(index)");
                item.setChecked(p.h(navDestination, item.getItemId()));
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"androidx/navigation/ui/p$d", "Landroidx/navigation/NavController$b;", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Lkotlin/d1;", "a", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements NavController.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference<NavigationBarView> f12781a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NavController f12782b;

        d(WeakReference<NavigationBarView> weakReference, NavController navController) {
            this.f12781a = weakReference;
            this.f12782b = navController;
        }

        public void a(@NotNull NavController navController, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
            f0.p(navController, "controller");
            f0.p(navDestination, RtspHeaders.Values.DESTINATION);
            NavigationBarView navigationBarView = this.f12781a.get();
            if (navigationBarView == null) {
                this.f12782b.G0(this);
                return;
            }
            Menu menu = navigationBarView.getMenu();
            f0.o(menu, "view.menu");
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = menu.getItem(i10);
                f0.h(item, "getItem(index)");
                if (p.h(navDestination, item.getItemId())) {
                    item.setChecked(true);
                }
            }
        }
    }

    private p() {
    }

    @JvmStatic
    @NavigationUiSaveStateControl
    public static final void A(@NotNull NavigationView navigationView, @NotNull NavController navController, boolean z10) {
        f0.p(navigationView, "navigationView");
        f0.p(navController, "navController");
        if (!z10) {
            navigationView.setNavigationItemSelectedListener(new j(navController, z10, navigationView));
            navController.q(new c(new WeakReference(navigationView), navController));
            return;
        }
        throw new IllegalStateException("Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default".toString());
    }

    public static /* synthetic */ void B(Toolbar toolbar, NavController navController, d dVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            dVar = new d.a(navController.K()).a();
        }
        t(toolbar, navController, dVar);
    }

    public static /* synthetic */ void C(CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, NavController navController, d dVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            dVar = new d.a(navController.K()).a();
        }
        w(collapsingToolbarLayout, toolbar, navController, dVar);
    }

    /* access modifiers changed from: private */
    public static final void D(NavController navController, d dVar, View view) {
        if (f12774b == null) {
            f12774b = new sb.c();
        }
        if (!f12774b.b(sb.d.b("androidx/navigation/ui/NavigationUI", "setupWithNavController$lambda-1", new Object[]{view}))) {
            f0.p(navController, "$navController");
            f0.p(dVar, "$configuration");
            k(navController, dVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void E(NavController navController, d dVar, View view) {
        if (f12774b == null) {
            f12774b = new sb.c();
        }
        if (!f12774b.b(sb.d.b("androidx/navigation/ui/NavigationUI", "setupWithNavController$lambda-2", new Object[]{view}))) {
            f0.p(navController, "$navController");
            f0.p(dVar, "$configuration");
            k(navController, dVar);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean F(NavController navController, NavigationView navigationView, MenuItem menuItem) {
        f0.p(navController, "$navController");
        f0.p(navigationView, "$navigationView");
        f0.p(menuItem, "item");
        boolean l10 = l(menuItem, navController);
        if (l10) {
            ViewParent parent = navigationView.getParent();
            if (parent instanceof androidx.customview.widget.c) {
                ((androidx.customview.widget.c) parent).close();
            } else {
                BottomSheetBehavior<?> g10 = g(navigationView);
                if (g10 != null) {
                    g10.b(5);
                }
            }
        }
        return l10;
    }

    /* access modifiers changed from: private */
    public static final boolean G(NavController navController, boolean z10, NavigationView navigationView, MenuItem menuItem) {
        f0.p(navController, "$navController");
        f0.p(navigationView, "$navigationView");
        f0.p(menuItem, "item");
        boolean m10 = m(menuItem, navController, z10);
        if (m10) {
            ViewParent parent = navigationView.getParent();
            if (parent instanceof androidx.customview.widget.c) {
                ((androidx.customview.widget.c) parent).close();
            } else {
                BottomSheetBehavior<?> g10 = g(navigationView);
                if (g10 != null) {
                    g10.b(5);
                }
            }
        }
        return m10;
    }

    /* access modifiers changed from: private */
    public static final boolean H(NavController navController, MenuItem menuItem) {
        f0.p(navController, "$navController");
        f0.p(menuItem, "item");
        return l(menuItem, navController);
    }

    /* access modifiers changed from: private */
    public static final boolean I(NavController navController, boolean z10, MenuItem menuItem) {
        f0.p(navController, "$navController");
        f0.p(menuItem, "item");
        return m(menuItem, navController, z10);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @JvmStatic
    public static final BottomSheetBehavior<?> g(@NotNull View view) {
        f0.p(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.e)) {
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                return g((View) parent);
            }
            return null;
        }
        CoordinatorLayout.c f10 = ((CoordinatorLayout.e) layoutParams).f();
        if (!(f10 instanceof BottomSheetBehavior)) {
            return null;
        }
        return (BottomSheetBehavior) f10;
    }

    @JvmStatic
    public static final boolean h(@NotNull NavDestination navDestination, @IdRes int i10) {
        boolean z10;
        f0.p(navDestination, "<this>");
        Iterator<NavDestination> it2 = NavDestination.f12551j.c(navDestination).iterator();
        do {
            z10 = false;
            if (!it2.hasNext()) {
                return false;
            }
            if (it2.next().w() == i10) {
                z10 = true;
                continue;
            }
        } while (!z10);
        return true;
    }

    @JvmStatic
    public static final boolean i(@NotNull NavDestination navDestination, @NotNull Set<Integer> set) {
        f0.p(navDestination, "<this>");
        f0.p(set, "destinationIds");
        for (NavDestination w10 : NavDestination.f12551j.c(navDestination)) {
            if (set.contains(Integer.valueOf(w10.w()))) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean j(@NotNull NavController navController, @Nullable androidx.customview.widget.c cVar) {
        f0.p(navController, "navController");
        return k(navController, new d.a(navController.K()).d(cVar).a());
    }

    @JvmStatic
    public static final boolean k(@NotNull NavController navController, @NotNull d dVar) {
        f0.p(navController, "navController");
        f0.p(dVar, "configuration");
        androidx.customview.widget.c c10 = dVar.c();
        NavDestination I = navController.I();
        Set<Integer> d10 = dVar.d();
        if (c10 != null && I != null && i(I, d10)) {
            c10.open();
            return true;
        } else if (navController.q0()) {
            return true;
        } else {
            d.b b10 = dVar.b();
            if (b10 != null) {
                return b10.b();
            }
            return false;
        }
    }

    @JvmStatic
    public static final boolean l(@NotNull MenuItem menuItem, @NotNull NavController navController) {
        int i10;
        h0.a aVar;
        f0.p(menuItem, "item");
        f0.p(navController, "navController");
        boolean z10 = true;
        h0.a m10 = new h0.a().d(true).m(true);
        NavDestination I = navController.I();
        f0.m(I);
        NavGraph H = I.H();
        f0.m(H);
        if (H.j0(menuItem.getItemId()) instanceof ActivityNavigator.b) {
            aVar = m10.b(r.a.nav_default_enter_anim).c(r.a.nav_default_exit_anim).e(r.a.nav_default_pop_enter_anim);
            i10 = r.a.nav_default_pop_exit_anim;
        } else {
            aVar = m10.b(r.b.nav_default_enter_anim).c(r.b.nav_default_exit_anim).e(r.b.nav_default_pop_enter_anim);
            i10 = r.b.nav_default_pop_exit_anim;
        }
        aVar.f(i10);
        if ((menuItem.getOrder() & 196608) == 0) {
            m10.h(NavGraph.f12568p.a(navController.K()).w(), false, true);
        }
        try {
            navController.X(menuItem.getItemId(), (Bundle) null, m10.a());
            NavDestination I2 = navController.I();
            if (I2 == null || !h(I2, menuItem.getItemId())) {
                z10 = false;
            }
            return z10;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @JvmStatic
    @NavigationUiSaveStateControl
    public static final boolean m(@NotNull MenuItem menuItem, @NotNull NavController navController, boolean z10) {
        int i10;
        h0.a aVar;
        f0.p(menuItem, "item");
        f0.p(navController, "navController");
        boolean z11 = true;
        if (!z10) {
            h0.a d10 = new h0.a().d(true);
            NavDestination I = navController.I();
            f0.m(I);
            NavGraph H = I.H();
            f0.m(H);
            if (H.j0(menuItem.getItemId()) instanceof ActivityNavigator.b) {
                aVar = d10.b(r.a.nav_default_enter_anim).c(r.a.nav_default_exit_anim).e(r.a.nav_default_pop_enter_anim);
                i10 = r.a.nav_default_pop_exit_anim;
            } else {
                aVar = d10.b(r.b.nav_default_enter_anim).c(r.b.nav_default_exit_anim).e(r.b.nav_default_pop_enter_anim);
                i10 = r.b.nav_default_pop_exit_anim;
            }
            aVar.f(i10);
            if ((menuItem.getOrder() & 196608) == 0) {
                h0.a.k(d10, NavGraph.f12568p.a(navController.K()).w(), false, false, 4, (Object) null);
            }
            try {
                navController.X(menuItem.getItemId(), (Bundle) null, d10.a());
                NavDestination I2 = navController.I();
                if (I2 == null || !h(I2, menuItem.getItemId())) {
                    z11 = false;
                }
                return z11;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        } else {
            throw new IllegalStateException("Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default".toString());
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void n(@NotNull AppCompatActivity appCompatActivity, @NotNull NavController navController) {
        f0.p(appCompatActivity, "activity");
        f0.p(navController, "navController");
        q(appCompatActivity, navController, (d) null, 4, (Object) null);
    }

    @JvmStatic
    public static final void o(@NotNull AppCompatActivity appCompatActivity, @NotNull NavController navController, @Nullable androidx.customview.widget.c cVar) {
        f0.p(appCompatActivity, "activity");
        f0.p(navController, "navController");
        p(appCompatActivity, navController, new d.a(navController.K()).d(cVar).a());
    }

    @JvmStatic
    @JvmOverloads
    public static final void p(@NotNull AppCompatActivity appCompatActivity, @NotNull NavController navController, @NotNull d dVar) {
        f0.p(appCompatActivity, "activity");
        f0.p(navController, "navController");
        f0.p(dVar, "configuration");
        navController.q(new b(appCompatActivity, dVar));
    }

    public static /* synthetic */ void q(AppCompatActivity appCompatActivity, NavController navController, d dVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            dVar = new d.a(navController.K()).a();
        }
        p(appCompatActivity, navController, dVar);
    }

    @JvmStatic
    @JvmOverloads
    public static final void r(@NotNull Toolbar toolbar, @NotNull NavController navController) {
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        B(toolbar, navController, (d) null, 4, (Object) null);
    }

    @JvmStatic
    public static final void s(@NotNull Toolbar toolbar, @NotNull NavController navController, @Nullable androidx.customview.widget.c cVar) {
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        t(toolbar, navController, new d.a(navController.K()).d(cVar).a());
    }

    @JvmStatic
    @JvmOverloads
    public static final void t(@NotNull Toolbar toolbar, @NotNull NavController navController, @NotNull d dVar) {
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        f0.p(dVar, "configuration");
        navController.q(new t(toolbar, dVar));
        toolbar.setNavigationOnClickListener(new n(navController, dVar));
    }

    @JvmStatic
    @JvmOverloads
    public static final void u(@NotNull CollapsingToolbarLayout collapsingToolbarLayout, @NotNull Toolbar toolbar, @NotNull NavController navController) {
        f0.p(collapsingToolbarLayout, "collapsingToolbarLayout");
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        C(collapsingToolbarLayout, toolbar, navController, (d) null, 8, (Object) null);
    }

    @JvmStatic
    public static final void v(@NotNull CollapsingToolbarLayout collapsingToolbarLayout, @NotNull Toolbar toolbar, @NotNull NavController navController, @Nullable androidx.customview.widget.c cVar) {
        f0.p(collapsingToolbarLayout, "collapsingToolbarLayout");
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        w(collapsingToolbarLayout, toolbar, navController, new d.a(navController.K()).d(cVar).a());
    }

    @JvmStatic
    @JvmOverloads
    public static final void w(@NotNull CollapsingToolbarLayout collapsingToolbarLayout, @NotNull Toolbar toolbar, @NotNull NavController navController, @NotNull d dVar) {
        f0.p(collapsingToolbarLayout, "collapsingToolbarLayout");
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        f0.p(dVar, "configuration");
        navController.q(new g(collapsingToolbarLayout, toolbar, dVar));
        toolbar.setNavigationOnClickListener(new k(navController, dVar));
    }

    @JvmStatic
    public static final void x(@NotNull NavigationBarView navigationBarView, @NotNull NavController navController) {
        f0.p(navigationBarView, "navigationBarView");
        f0.p(navController, "navController");
        navigationBarView.setOnItemSelectedListener(new l(navController));
        navController.q(new d(new WeakReference(navigationBarView), navController));
    }

    @JvmStatic
    @NavigationUiSaveStateControl
    public static final void y(@NotNull NavigationBarView navigationBarView, @NotNull NavController navController, boolean z10) {
        f0.p(navigationBarView, "navigationBarView");
        f0.p(navController, "navController");
        if (!z10) {
            navigationBarView.setOnItemSelectedListener(new o(navController, z10));
            navController.q(new a(new WeakReference(navigationBarView), navController));
            return;
        }
        throw new IllegalStateException("Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default".toString());
    }

    @JvmStatic
    public static final void z(@NotNull NavigationView navigationView, @NotNull NavController navController) {
        f0.p(navigationView, "navigationView");
        f0.p(navController, "navController");
        navigationView.setNavigationItemSelectedListener(new m(navController, navigationView));
        navController.q(new b(new WeakReference(navigationView), navController));
    }
}
