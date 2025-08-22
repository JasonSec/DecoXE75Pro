package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.IdRes;
import androidx.annotation.RestrictTo;
import androidx.collection.m;
import androidx.collection.n;
import androidx.navigation.NavDestination;
import d1.a;
import hm.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 K2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001LB\u0017\u0012\u000e\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000G¢\u0006\u0004\bI\u0010JJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0001J\u0016\u0010\u0011\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ!\u0010\u0013\u001a\u00020\u00072\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012\"\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u0016\u001a\u00020\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0007J\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0007J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u001fH\u0002J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0000J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0001J\u0006\u0010$\u001a\u00020\u0007J\b\u0010%\u001a\u00020\u0015H\u0007J\u000e\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0015J\u000e\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0018J\b\u0010*\u001a\u00020\u0018H\u0016J\u0013\u0010,\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010+H\u0002J\b\u0010-\u001a\u00020\u0015H\u0016R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010.8G¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R.\u0010=\u001a\u0004\u0018\u00010\u00182\b\u0010(\u001a\u0004\u0018\u00010\u00188\u0006@BX\u000e¢\u0006\u0012\n\u0004\b8\u00106\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010B\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00158G@BX\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020\u00188WX\u0004¢\u0006\u0006\u001a\u0004\bC\u0010:R\u0011\u0010F\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\bE\u0010:¨\u0006M"}, d2 = {"Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "S", "Landroidx/navigation/w;", "navDeepLinkRequest", "Landroidx/navigation/NavDestination$a;", "Q", "node", "g0", "", "nodes", "h0", "", "i0", "([Landroidx/navigation/NavDestination;)V", "", "resId", "j0", "", "route", "l0", "", "searchParents", "k0", "m0", "", "iterator", "other", "f0", "t0", "clear", "q0", "startDestId", "u0", "startDestRoute", "v0", "toString", "", "equals", "hashCode", "Landroidx/collection/m;", "l", "Landroidx/collection/m;", "o0", "()Landroidx/collection/m;", "m", "I", "n", "Ljava/lang/String;", "startDestIdName", "o", "s0", "()Ljava/lang/String;", "x0", "(Ljava/lang/String;)V", "startDestinationRoute", "r0", "()I", "w0", "(I)V", "startDestinationId", "t", "displayName", "p0", "startDestDisplayName", "Landroidx/navigation/Navigator;", "navGraphNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "p", "Companion", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public class NavGraph extends NavDestination implements Iterable<NavDestination>, hm.a {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final Companion f12568p = new Companion((u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final m<NavDestination> f12569l = new m<>();

    /* renamed from: m  reason: collision with root package name */
    private int f12570m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private String f12571n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private String f12572o;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/navigation/NavGraph$Companion;", "", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", "a", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final NavDestination a(@NotNull NavGraph navGraph) {
            f0.p(navGraph, "<this>");
            return (NavDestination) SequencesKt___SequencesKt.f1(SequencesKt__SequencesKt.n(navGraph.j0(navGraph.r0()), NavGraph$Companion$findStartDestination$1.f12573a));
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0016\u0010\r\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/navigation/NavGraph$a", "", "Landroidx/navigation/NavDestination;", "", "hasNext", "a", "Lkotlin/d1;", "remove", "", "I", "index", "b", "Z", "wentToNext", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements Iterator<NavDestination>, d {

        /* renamed from: a  reason: collision with root package name */
        private int f12574a = -1;

        /* renamed from: b  reason: collision with root package name */
        private boolean f12575b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ NavGraph f12576c;

        a(NavGraph navGraph) {
            this.f12576c = navGraph;
        }

        @NotNull
        /* renamed from: a */
        public NavDestination next() {
            if (hasNext()) {
                this.f12575b = true;
                m<NavDestination> o02 = this.f12576c.o0();
                int i10 = this.f12574a + 1;
                this.f12574a = i10;
                NavDestination A = o02.A(i10);
                f0.o(A, "nodes.valueAt(++index)");
                return A;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            return this.f12574a + 1 < this.f12576c.o0().z();
        }

        public void remove() {
            if (this.f12575b) {
                m<NavDestination> o02 = this.f12576c.o0();
                o02.A(this.f12574a).c0((NavGraph) null);
                o02.u(this.f12574a);
                this.f12574a--;
                this.f12575b = false;
                return;
            }
            throw new IllegalStateException("You must call next() before you can remove an element".toString());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavGraph(@NotNull Navigator<? extends NavGraph> navigator) {
        super((Navigator<? extends NavDestination>) navigator);
        f0.p(navigator, "navGraphNavigator");
    }

    @JvmStatic
    @NotNull
    public static final NavDestination n0(@NotNull NavGraph navGraph) {
        return f12568p.a(navGraph);
    }

    private final void w0(int i10) {
        if (i10 != w()) {
            if (this.f12572o != null) {
                x0((String) null);
            }
            this.f12570m = i10;
            this.f12571n = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i10 + " cannot use the same id as the graph " + this).toString());
    }

    private final void x0(String str) {
        int i10;
        if (str == null) {
            i10 = 0;
        } else if (!(!f0.g(str, J()))) {
            throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
        } else if (!u.U1(str)) {
            i10 = NavDestination.f12551j.a(str).hashCode();
        } else {
            throw new IllegalArgumentException("Cannot have an empty start destination route".toString());
        }
        this.f12570m = i10;
        this.f12572o = str;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public NavDestination.a Q(@NotNull w wVar) {
        f0.p(wVar, "navDeepLinkRequest");
        NavDestination.a Q = super.Q(wVar);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            NavDestination.a Q2 = ((NavDestination) it2.next()).Q(wVar);
            if (Q2 != null) {
                arrayList.add(Q2);
            }
        }
        return (NavDestination.a) CollectionsKt___CollectionsKt.K3(CollectionsKt__CollectionsKt.O(Q, (NavDestination.a) CollectionsKt___CollectionsKt.K3(arrayList)));
    }

    public void S(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        f0.p(context, "context");
        f0.p(attributeSet, "attrs");
        super.S(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, a.b.NavGraphNavigator);
        f0.o(obtainAttributes, "context.resources.obtain…vGraphNavigator\n        )");
        w0(obtainAttributes.getResourceId(a.b.NavGraphNavigator_startDestination, 0));
        this.f12571n = NavDestination.f12551j.b(context, this.f12570m);
        d1 d1Var = d1.f92397a;
        obtainAttributes.recycle();
    }

    public final void clear() {
        Iterator<NavDestination> it2 = iterator();
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof NavGraph)) {
            return false;
        }
        List d32 = SequencesKt___SequencesKt.d3(SequencesKt__SequencesKt.e(n.k(this.f12569l)));
        NavGraph navGraph = (NavGraph) obj;
        Iterator<T> k10 = n.k(navGraph.f12569l);
        while (k10.hasNext()) {
            d32.remove((NavDestination) k10.next());
        }
        return super.equals(obj) && this.f12569l.z() == navGraph.f12569l.z() && r0() == navGraph.r0() && d32.isEmpty();
    }

    public final void f0(@NotNull NavGraph navGraph) {
        f0.p(navGraph, "other");
        Iterator<NavDestination> it2 = navGraph.iterator();
        while (it2.hasNext()) {
            it2.remove();
            g0(it2.next());
        }
    }

    public final void g0(@NotNull NavDestination navDestination) {
        f0.p(navDestination, "node");
        int w10 = navDestination.w();
        String J = navDestination.J();
        boolean z10 = false;
        if (!((w10 == 0 && J == null) ? false : true)) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
        } else if (J() == null || (!f0.g(J, J()))) {
            if (w10 != w()) {
                NavDestination i10 = this.f12569l.i(w10);
                if (i10 != navDestination) {
                    if (navDestination.H() == null) {
                        z10 = true;
                    }
                    if (z10) {
                        if (i10 != null) {
                            i10.c0((NavGraph) null);
                        }
                        navDestination.c0(this);
                        this.f12569l.p(navDestination.w(), navDestination);
                        return;
                    }
                    throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
                }
                return;
            }
            throw new IllegalArgumentException(("Destination " + navDestination + " cannot have the same id as graph " + this).toString());
        } else {
            throw new IllegalArgumentException(("Destination " + navDestination + " cannot have the same route as graph " + this).toString());
        }
    }

    public final void h0(@NotNull Collection<? extends NavDestination> collection) {
        f0.p(collection, "nodes");
        for (NavDestination navDestination : collection) {
            if (navDestination != null) {
                g0(navDestination);
            }
        }
    }

    public int hashCode() {
        int r02 = r0();
        m<NavDestination> mVar = this.f12569l;
        int z10 = mVar.z();
        for (int i10 = 0; i10 < z10; i10++) {
            r02 = (((r02 * 31) + mVar.o(i10)) * 31) + mVar.A(i10).hashCode();
        }
        return r02;
    }

    public final void i0(@NotNull NavDestination... navDestinationArr) {
        f0.p(navDestinationArr, "nodes");
        for (NavDestination g02 : navDestinationArr) {
            g0(g02);
        }
    }

    @NotNull
    public final Iterator<NavDestination> iterator() {
        return new a(this);
    }

    @Nullable
    public final NavDestination j0(@IdRes int i10) {
        return k0(i10, true);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final NavDestination k0(@IdRes int i10, boolean z10) {
        NavDestination i11 = this.f12569l.i(i10);
        if (i11 != null) {
            return i11;
        }
        if (!z10 || H() == null) {
            return null;
        }
        NavGraph H = H();
        f0.m(H);
        return H.j0(i10);
    }

    @Nullable
    public final NavDestination l0(@Nullable String str) {
        if (!(str == null || u.U1(str))) {
            return m0(str, true);
        }
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final NavDestination m0(@NotNull String str, boolean z10) {
        f0.p(str, "route");
        NavDestination i10 = this.f12569l.i(NavDestination.f12551j.a(str).hashCode());
        if (i10 != null) {
            return i10;
        }
        if (!z10 || H() == null) {
            return null;
        }
        NavGraph H = H();
        f0.m(H);
        return H.l0(str);
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final m<NavDestination> o0() {
        return this.f12569l;
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final String p0() {
        if (this.f12571n == null) {
            String str = this.f12572o;
            if (str == null) {
                str = String.valueOf(this.f12570m);
            }
            this.f12571n = str;
        }
        String str2 = this.f12571n;
        f0.m(str2);
        return str2;
    }

    @Deprecated(message = "Use getStartDestinationId instead.", replaceWith = @ReplaceWith(expression = "startDestinationId", imports = {}))
    @IdRes
    public final int q0() {
        return r0();
    }

    @IdRes
    public final int r0() {
        return this.f12570m;
    }

    @Nullable
    public final String s0() {
        return this.f12572o;
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public String t() {
        return w() != 0 ? super.t() : "the root navigation";
    }

    public final void t0(@NotNull NavDestination navDestination) {
        f0.p(navDestination, "node");
        int k10 = this.f12569l.k(navDestination.w());
        if (k10 >= 0) {
            this.f12569l.A(k10).c0((NavGraph) null);
            this.f12569l.u(k10);
        }
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        NavDestination l02 = l0(this.f12572o);
        if (l02 == null) {
            l02 = j0(r0());
        }
        sb2.append(" startDestination=");
        if (l02 == null) {
            str = this.f12572o;
            if (str == null && (str = this.f12571n) == null) {
                str = "0x" + Integer.toHexString(this.f12570m);
            }
        } else {
            sb2.append("{");
            sb2.append(l02.toString());
            str = "}";
        }
        sb2.append(str);
        String sb3 = sb2.toString();
        f0.o(sb3, "sb.toString()");
        return sb3;
    }

    public final void u0(int i10) {
        w0(i10);
    }

    public final void v0(@NotNull String str) {
        f0.p(str, "startDestRoute");
        x0(str);
    }
}
