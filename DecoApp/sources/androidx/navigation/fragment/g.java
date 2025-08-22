package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.fragment.k;
import androidx.navigation.h0;
import androidx.navigation.n0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.j0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\b\b\u0017\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000301#B\u001f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010)\u001a\u00020'¢\u0006\u0004\b.\u0010/J$\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016J*\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0017J*\u0010\u001e\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0003H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0018H\u0016R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00062"}, d2 = {"Landroidx/navigation/fragment/g;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/g$b;", "Landroidx/navigation/NavBackStackEntry;", "entry", "Landroidx/navigation/h0;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "Lkotlin/d1;", "o", "Landroidx/fragment/app/f0;", "m", "popUpTo", "", "savedState", "j", "l", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "className", "Landroid/os/Bundle;", "args", "Landroidx/fragment/app/Fragment;", "n", "", "entries", "e", "backStackEntry", "g", "i", "h", "c", "Landroid/content/Context;", "d", "Landroidx/fragment/app/FragmentManager;", "", "I", "containerId", "", "f", "Ljava/util/Set;", "savedIds", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "a", "b", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
@Navigator.Name("fragment")
public class g extends Navigator<b> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final a f12632g = new a((u) null);
    @NotNull
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    private static final String f12633h = "FragmentNavigator";
    @NotNull
    @Deprecated

    /* renamed from: i  reason: collision with root package name */
    private static final String f12634i = "androidx-nav-fragment:navigator:savedIds";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f12635c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final FragmentManager f12636d;

    /* renamed from: e  reason: collision with root package name */
    private final int f12637e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Set<String> f12638f = new LinkedHashSet();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/g$a;", "", "", "KEY_SAVED_IDS", "Ljava/lang/String;", "TAG", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aB\u0011\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u0019\u0010\u001dJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u000b\u001a\u00020\bH\u0016J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Landroidx/navigation/fragment/g$b;", "Landroidx/navigation/NavDestination;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "S", "", "className", "g0", "toString", "", "other", "", "equals", "", "hashCode", "l", "Ljava/lang/String;", "_className", "f0", "()Ljava/lang/String;", "Landroidx/navigation/Navigator;", "fragmentNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "Landroidx/navigation/n0;", "navigatorProvider", "(Landroidx/navigation/n0;)V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
    @NavDestination.ClassType(Fragment.class)
    public static class b extends NavDestination {
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        private String f12639l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull Navigator<? extends b> navigator) {
            super((Navigator<? extends NavDestination>) navigator);
            f0.p(navigator, "fragmentNavigator");
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public b(@NotNull n0 n0Var) {
            this((Navigator<? extends b>) n0Var.e(g.class));
            f0.p(n0Var, "navigatorProvider");
        }

        @CallSuper
        public void S(@NotNull Context context, @NotNull AttributeSet attributeSet) {
            f0.p(context, "context");
            f0.p(attributeSet, "attrs");
            super.S(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, k.d.FragmentNavigator);
            f0.o(obtainAttributes, "context.resources.obtain…leable.FragmentNavigator)");
            String string = obtainAttributes.getString(k.d.FragmentNavigator_android_name);
            if (string != null) {
                g0(string);
            }
            d1 d1Var = d1.f92397a;
            obtainAttributes.recycle();
        }

        public boolean equals(@Nullable Object obj) {
            return obj != null && (obj instanceof b) && super.equals(obj) && f0.g(this.f12639l, ((b) obj).f12639l);
        }

        @NotNull
        public final String f0() {
            String str = this.f12639l;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set".toString());
            } else if (str != null) {
                return str;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }

        @NotNull
        public final b g0(@NotNull String str) {
            f0.p(str, "className");
            this.f12639l = str;
            return this;
        }

        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.f12639l;
            return hashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append(" class=");
            String str = this.f12639l;
            if (str == null) {
                str = "null";
            }
            sb2.append(str);
            String sb3 = sb2.toString();
            f0.o(sb3, "sb.toString()");
            return sb3;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u001d\b\u0000\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\f\u0010\rR0\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/navigation/fragment/g$c;", "Landroidx/navigation/Navigator$a;", "Ljava/util/LinkedHashMap;", "Landroid/view/View;", "", "Lkotlin/collections/LinkedHashMap;", "a", "Ljava/util/LinkedHashMap;", "_sharedElements", "", "()Ljava/util/Map;", "sharedElements", "<init>", "(Ljava/util/Map;)V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements Navigator.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final LinkedHashMap<View, String> f12640a;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0006\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002J\u0016\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\nR0\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/navigation/fragment/g$c$a;", "", "", "Landroid/view/View;", "", "sharedElements", "b", "sharedElement", "name", "a", "Landroidx/navigation/fragment/g$c;", "c", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "_sharedElements", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final LinkedHashMap<View, String> f12641a = new LinkedHashMap<>();

            @NotNull
            public final a a(@NotNull View view, @NotNull String str) {
                f0.p(view, "sharedElement");
                f0.p(str, "name");
                this.f12641a.put(view, str);
                return this;
            }

            @NotNull
            public final a b(@NotNull Map<View, String> map) {
                f0.p(map, "sharedElements");
                for (Map.Entry next : map.entrySet()) {
                    a((View) next.getKey(), (String) next.getValue());
                }
                return this;
            }

            @NotNull
            public final c c() {
                return new c(this.f12641a);
            }
        }

        public c(@NotNull Map<View, String> map) {
            f0.p(map, "sharedElements");
            LinkedHashMap<View, String> linkedHashMap = new LinkedHashMap<>();
            this.f12640a = linkedHashMap;
            linkedHashMap.putAll(map);
        }

        @NotNull
        public final Map<View, String> a() {
            return u0.D0(this.f12640a);
        }
    }

    public g(@NotNull Context context, @NotNull FragmentManager fragmentManager, int i10) {
        f0.p(context, "context");
        f0.p(fragmentManager, "fragmentManager");
        this.f12635c = context;
        this.f12636d = fragmentManager;
        this.f12637e = i10;
    }

    private final androidx.fragment.app.f0 m(NavBackStackEntry navBackStackEntry, h0 h0Var) {
        Bundle d10 = navBackStackEntry.d();
        String f02 = ((b) navBackStackEntry.f()).f0();
        int i10 = 0;
        if (f02.charAt(0) == '.') {
            f02 = this.f12635c.getPackageName() + f02;
        }
        Fragment a10 = this.f12636d.G0().a(this.f12635c.getClassLoader(), f02);
        f0.o(a10, "fragmentManager.fragment…t.classLoader, className)");
        a10.setArguments(d10);
        androidx.fragment.app.f0 u10 = this.f12636d.u();
        f0.o(u10, "fragmentManager.beginTransaction()");
        int a11 = h0Var != null ? h0Var.a() : -1;
        int b10 = h0Var != null ? h0Var.b() : -1;
        int c10 = h0Var != null ? h0Var.c() : -1;
        int d11 = h0Var != null ? h0Var.d() : -1;
        if (!(a11 == -1 && b10 == -1 && c10 == -1 && d11 == -1)) {
            if (a11 == -1) {
                a11 = 0;
            }
            if (b10 == -1) {
                b10 = 0;
            }
            if (c10 == -1) {
                c10 = 0;
            }
            if (d11 != -1) {
                i10 = d11;
            }
            u10.N(a11, b10, c10, i10);
        }
        u10.C(this.f12637e, a10);
        u10.P(a10);
        u10.Q(true);
        return u10;
    }

    private final void o(NavBackStackEntry navBackStackEntry, h0 h0Var, Navigator.a aVar) {
        boolean isEmpty = b().b().getValue().isEmpty();
        if (h0Var != null && !isEmpty && h0Var.k() && this.f12638f.remove(navBackStackEntry.g())) {
            this.f12636d.J1(navBackStackEntry.g());
        } else {
            androidx.fragment.app.f0 m10 = m(navBackStackEntry, h0Var);
            if (!isEmpty) {
                m10.o(navBackStackEntry.g());
            }
            if (aVar instanceof c) {
                for (Map.Entry next : ((c) aVar).a().entrySet()) {
                    m10.n((View) next.getKey(), (String) next.getValue());
                }
            }
            m10.q();
        }
        b().i(navBackStackEntry);
    }

    public void e(@NotNull List<NavBackStackEntry> list, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        f0.p(list, "entries");
        if (this.f12636d.d1()) {
            Log.i(f12633h, "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        for (NavBackStackEntry o10 : list) {
            o(o10, h0Var, aVar);
        }
    }

    public void g(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "backStackEntry");
        if (this.f12636d.d1()) {
            Log.i(f12633h, "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        androidx.fragment.app.f0 m10 = m(navBackStackEntry, (h0) null);
        if (b().b().getValue().size() > 1) {
            this.f12636d.u1(navBackStackEntry.g(), 1);
            m10.o(navBackStackEntry.g());
        }
        m10.q();
        b().f(navBackStackEntry);
    }

    public void h(@NotNull Bundle bundle) {
        f0.p(bundle, "savedState");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f12634i);
        if (stringArrayList != null) {
            this.f12638f.clear();
            boolean unused = z.o0(this.f12638f, stringArrayList);
        }
    }

    @Nullable
    public Bundle i() {
        if (this.f12638f.isEmpty()) {
            return null;
        }
        return androidx.core.os.c.b(j0.a(f12634i, new ArrayList(this.f12638f)));
    }

    public void j(@NotNull NavBackStackEntry navBackStackEntry, boolean z10) {
        f0.p(navBackStackEntry, "popUpTo");
        if (this.f12636d.d1()) {
            Log.i(f12633h, "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        if (z10) {
            List value = b().b().getValue();
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) CollectionsKt___CollectionsKt.w2(value);
            for (NavBackStackEntry navBackStackEntry3 : CollectionsKt___CollectionsKt.S4(value.subList(value.indexOf(navBackStackEntry), value.size()))) {
                if (f0.g(navBackStackEntry3, navBackStackEntry2)) {
                    Log.i(f12633h, "FragmentManager cannot save the state of the initial destination " + navBackStackEntry3);
                } else {
                    this.f12636d.R1(navBackStackEntry3.g());
                    this.f12638f.add(navBackStackEntry3.g());
                }
            }
        } else {
            this.f12636d.u1(navBackStackEntry.g(), 1);
        }
        b().g(navBackStackEntry, z10);
    }

    @NotNull
    /* renamed from: l */
    public b a() {
        return new b((Navigator<? extends b>) this);
    }

    @NotNull
    @Deprecated(message = "Set a custom {@link androidx.fragment.app.FragmentFactory} via\n      {@link FragmentManager#setFragmentFactory(FragmentFactory)} to control\n      instantiation of Fragments.")
    public Fragment n(@NotNull Context context, @NotNull FragmentManager fragmentManager, @NotNull String str, @Nullable Bundle bundle) {
        f0.p(context, "context");
        f0.p(fragmentManager, "fragmentManager");
        f0.p(str, "className");
        Fragment a10 = fragmentManager.G0().a(context.getClassLoader(), str);
        f0.o(a10, "fragmentManager.fragment…t.classLoader, className)");
        return a10;
    }
}
