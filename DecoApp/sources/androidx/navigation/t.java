package androidx.navigation;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.annotation.NavigationRes;
import androidx.core.app.a5;
import androidx.navigation.Navigator;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002$\u001bB\u000f\u0012\u0006\u0010&\u001a\u00020#¢\u0006\u0004\b4\u00105B\u0011\b\u0010\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b4\u00108J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\f\u001a\u00020\u00002\u0010\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\tJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0002J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012J\u001e\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u001c\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u001e\u0010\u001b\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u001c\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00182\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010\"\u001a\u00020!R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00069"}, d2 = {"Landroidx/navigation/t;", "", "", "destId", "Landroidx/navigation/NavDestination;", "j", "Lkotlin/d1;", "v", "i", "Ljava/lang/Class;", "Landroid/app/Activity;", "activityClass", "m", "Landroid/content/ComponentName;", "componentName", "l", "navGraphId", "t", "Landroidx/navigation/NavGraph;", "navGraph", "u", "Landroid/os/Bundle;", "args", "o", "", "destRoute", "q", "b", "route", "d", "k", "Landroidx/core/app/a5;", "h", "Landroid/app/PendingIntent;", "g", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "Landroid/content/Intent;", "intent", "c", "Landroidx/navigation/NavGraph;", "graph", "", "Landroidx/navigation/t$a;", "Ljava/util/List;", "destinations", "e", "Landroid/os/Bundle;", "globalArgs", "<init>", "(Landroid/content/Context;)V", "Landroidx/navigation/NavController;", "navController", "(Landroidx/navigation/NavController;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
public final class t {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f12734a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Intent f12735b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private NavGraph f12736c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<a> f12737d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Bundle f12738e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/navigation/t$a;", "", "", "a", "I", "b", "()I", "destinationId", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "arguments", "<init>", "(ILandroid/os/Bundle;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f12739a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Bundle f12740b;

        public a(int i10, @Nullable Bundle bundle) {
            this.f12739a = i10;
            this.f12740b = bundle;
        }

        @Nullable
        public final Bundle a() {
            return this.f12740b;
        }

        public final int b() {
            return this.f12739a;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0007\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0004*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/navigation/t$b;", "Landroidx/navigation/n0;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "T", "", "name", "f", "(Ljava/lang/String;)Landroidx/navigation/Navigator;", "d", "Landroidx/navigation/Navigator;", "mDestNavigator", "<init>", "()V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    private static final class b extends n0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Navigator<NavDestination> f12741d = new a();

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J0\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"androidx/navigation/t$b$a", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "a", "destination", "Landroid/os/Bundle;", "args", "Landroidx/navigation/h0;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "d", "", "k", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
        public static final class a extends Navigator<NavDestination> {
            a() {
            }

            @NotNull
            public NavDestination a() {
                return new NavDestination("permissive");
            }

            @Nullable
            public NavDestination d(@NotNull NavDestination navDestination, @Nullable Bundle bundle, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
                f0.p(navDestination, RtspHeaders.Values.DESTINATION);
                throw new IllegalStateException("navigate is not supported");
            }

            public boolean k() {
                throw new IllegalStateException("popBackStack is not supported");
            }
        }

        public b() {
            b(new c0(this));
        }

        @NotNull
        public <T extends Navigator<? extends NavDestination>> T f(@NotNull String str) {
            f0.p(str, "name");
            try {
                return super.f(str);
            } catch (IllegalStateException unused) {
                return this.f12741d;
            }
        }
    }

    public t(@NotNull Context context) {
        Intent intent;
        f0.p(context, "context");
        this.f12734a = context;
        if (context instanceof Activity) {
            intent = new Intent(context, context.getClass());
        } else {
            intent = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (intent == null) {
                intent = new Intent();
            }
        }
        intent.addFlags(268468224);
        this.f12735b = intent;
        this.f12737d = new ArrayList();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public t(@NotNull NavController navController) {
        this(navController.F());
        f0.p(navController, "navController");
        this.f12736c = navController.K();
    }

    public static /* synthetic */ t e(t tVar, int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        return tVar.b(i10, bundle);
    }

    public static /* synthetic */ t f(t tVar, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        return tVar.d(str, bundle);
    }

    private final void i() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        NavDestination navDestination = null;
        for (a next : this.f12737d) {
            int b10 = next.b();
            Bundle a10 = next.a();
            NavDestination j10 = j(b10);
            if (j10 != null) {
                for (int valueOf : j10.n(navDestination)) {
                    arrayList.add(Integer.valueOf(valueOf));
                    arrayList2.add(a10);
                }
                navDestination = j10;
            } else {
                throw new IllegalArgumentException("Navigation destination " + NavDestination.f12551j.b(this.f12734a, b10) + " cannot be found in the navigation graph " + this.f12736c);
            }
        }
        this.f12735b.putExtra(NavController.P, CollectionsKt___CollectionsKt.P5(arrayList));
        this.f12735b.putParcelableArrayListExtra(NavController.Q, arrayList2);
    }

    private final NavDestination j(@IdRes int i10) {
        i iVar = new i();
        NavGraph navGraph = this.f12736c;
        f0.m(navGraph);
        iVar.add(navGraph);
        while (!iVar.isEmpty()) {
            NavDestination navDestination = (NavDestination) iVar.removeFirst();
            if (navDestination.w() == i10) {
                return navDestination;
            }
            if (navDestination instanceof NavGraph) {
                Iterator<NavDestination> it2 = ((NavGraph) navDestination).iterator();
                while (it2.hasNext()) {
                    iVar.add(it2.next());
                }
            }
        }
        return null;
    }

    public static /* synthetic */ t r(t tVar, int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        return tVar.o(i10, bundle);
    }

    public static /* synthetic */ t s(t tVar, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        return tVar.q(str, bundle);
    }

    private final void v() {
        for (a b10 : this.f12737d) {
            int b11 = b10.b();
            if (j(b11) == null) {
                String b12 = NavDestination.f12551j.b(this.f12734a, b11);
                throw new IllegalArgumentException("Navigation destination " + b12 + " cannot be found in the navigation graph " + this.f12736c);
            }
        }
    }

    @NotNull
    @JvmOverloads
    public final t a(@IdRes int i10) {
        return e(this, i10, (Bundle) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final t b(@IdRes int i10, @Nullable Bundle bundle) {
        this.f12737d.add(new a(i10, bundle));
        if (this.f12736c != null) {
            v();
        }
        return this;
    }

    @NotNull
    @JvmOverloads
    public final t c(@NotNull String str) {
        f0.p(str, "route");
        return f(this, str, (Bundle) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final t d(@NotNull String str, @Nullable Bundle bundle) {
        f0.p(str, "route");
        this.f12737d.add(new a(NavDestination.f12551j.a(str).hashCode(), bundle));
        if (this.f12736c != null) {
            v();
        }
        return this;
    }

    @NotNull
    public final PendingIntent g() {
        int i10;
        Bundle bundle = this.f12738e;
        if (bundle != null) {
            i10 = 0;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                i10 = (i10 * 31) + (obj != null ? obj.hashCode() : 0);
            }
        } else {
            i10 = 0;
        }
        for (a next : this.f12737d) {
            int b10 = (i10 * 31) + next.b();
            Bundle a10 = next.a();
            if (a10 != null) {
                for (String str2 : a10.keySet()) {
                    Object obj2 = a10.get(str2);
                    b10 = (b10 * 31) + (obj2 != null ? obj2.hashCode() : 0);
                }
            }
        }
        PendingIntent t10 = h().t(i10, 201326592);
        f0.m(t10);
        return t10;
    }

    @NotNull
    public final a5 h() {
        if (this.f12736c == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link".toString());
        } else if (!this.f12737d.isEmpty()) {
            i();
            a5 c10 = a5.k(this.f12734a).c(new Intent(this.f12735b));
            f0.o(c10, "create(context)\n        …rentStack(Intent(intent))");
            int p10 = c10.p();
            for (int i10 = 0; i10 < p10; i10++) {
                Intent m10 = c10.m(i10);
                if (m10 != null) {
                    m10.putExtra(NavController.T, this.f12735b);
                }
            }
            return c10;
        } else {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link".toString());
        }
    }

    @NotNull
    public final t k(@Nullable Bundle bundle) {
        this.f12738e = bundle;
        this.f12735b.putExtra(NavController.R, bundle);
        return this;
    }

    @NotNull
    public final t l(@NotNull ComponentName componentName) {
        f0.p(componentName, "componentName");
        this.f12735b.setComponent(componentName);
        return this;
    }

    @NotNull
    public final t m(@NotNull Class<? extends Activity> cls) {
        f0.p(cls, "activityClass");
        return l(new ComponentName(this.f12734a, cls));
    }

    @NotNull
    @JvmOverloads
    public final t n(@IdRes int i10) {
        return r(this, i10, (Bundle) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final t o(@IdRes int i10, @Nullable Bundle bundle) {
        this.f12737d.clear();
        this.f12737d.add(new a(i10, bundle));
        if (this.f12736c != null) {
            v();
        }
        return this;
    }

    @NotNull
    @JvmOverloads
    public final t p(@NotNull String str) {
        f0.p(str, "destRoute");
        return s(this, str, (Bundle) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final t q(@NotNull String str, @Nullable Bundle bundle) {
        f0.p(str, "destRoute");
        this.f12737d.clear();
        this.f12737d.add(new a(NavDestination.f12551j.a(str).hashCode(), bundle));
        if (this.f12736c != null) {
            v();
        }
        return this;
    }

    @NotNull
    public final t t(@NavigationRes int i10) {
        return u(new g0(this.f12734a, new b()).b(i10));
    }

    @NotNull
    public final t u(@NotNull NavGraph navGraph) {
        f0.p(navGraph, "navGraph");
        this.f12736c = navGraph;
        v();
        return this;
    }
}
