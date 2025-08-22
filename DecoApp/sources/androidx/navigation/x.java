package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.navigation.NavDestination;
import gm.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B-\b\u0000\u0012\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0018\u0012\b\b\u0001\u0010 \u001a\u00020\u0011\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b6\u00107B#\b\u0017\u0012\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0018\u0012\b\b\u0001\u0010 \u001a\u00020\u0011¢\u0006\u0004\b6\u00108B#\b\u0016\u0012\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0018\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b6\u00109J'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0004J\u001f\u0010\u0010\u001a\u00020\b2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tJ)\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007J\u000f\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00188\u0004X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010 \u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010$\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R$\u0010+\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010.R\u001c\u00103\u001a\b\u0012\u0004\u0012\u000201008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u00102R\"\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002040,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010.¨\u0006:"}, d2 = {"Landroidx/navigation/x;", "Landroidx/navigation/NavDestination;", "D", "", "", "name", "Lkotlin/Function1;", "Landroidx/navigation/p;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "argumentBuilder", "b", "uriPattern", "e", "Landroidx/navigation/u;", "navDeepLink", "d", "", "actionId", "Landroidx/navigation/k;", "actionBuilder", "a", "c", "()Landroidx/navigation/NavDestination;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/Navigator;", "h", "()Landroidx/navigation/Navigator;", "navigator", "I", "f", "()I", "id", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "route", "", "Ljava/lang/CharSequence;", "g", "()Ljava/lang/CharSequence;", "j", "(Ljava/lang/CharSequence;)V", "label", "", "Landroidx/navigation/o;", "Ljava/util/Map;", "arguments", "", "Landroidx/navigation/NavDeepLink;", "Ljava/util/List;", "deepLinks", "Landroidx/navigation/j;", "actions", "<init>", "(Landroidx/navigation/Navigator;ILjava/lang/String;)V", "(Landroidx/navigation/Navigator;I)V", "(Landroidx/navigation/Navigator;Ljava/lang/String;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
@NavDestinationDsl
public class x<D extends NavDestination> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Navigator<? extends D> f12791a;

    /* renamed from: b  reason: collision with root package name */
    private final int f12792b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f12793c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f12794d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private Map<String, o> f12795e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private List<NavDeepLink> f12796f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private Map<Integer, j> f12797g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to build your NavDestination instead", replaceWith = @ReplaceWith(expression = "NavDestinationBuilder(navigator, route = id.toString())", imports = {}))
    public x(@NotNull Navigator<? extends D> navigator, @IdRes int i10) {
        this(navigator, i10, (String) null);
        f0.p(navigator, "navigator");
    }

    public x(@NotNull Navigator<? extends D> navigator, @IdRes int i10, @Nullable String str) {
        f0.p(navigator, "navigator");
        this.f12791a = navigator;
        this.f12792b = i10;
        this.f12793c = str;
        this.f12795e = new LinkedHashMap();
        this.f12796f = new ArrayList();
        this.f12797g = new LinkedHashMap();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public x(@NotNull Navigator<? extends D> navigator, @Nullable String str) {
        this(navigator, -1, str);
        f0.p(navigator, "navigator");
    }

    @Deprecated(message = "Building NavDestinations using IDs with the Kotlin DSL has been deprecated in favor of using routes. When using routes there is no need for actions.")
    public final void a(int i10, @NotNull l<? super k, d1> lVar) {
        f0.p(lVar, "actionBuilder");
        Map<Integer, j> map = this.f12797g;
        Integer valueOf = Integer.valueOf(i10);
        k kVar = new k();
        lVar.invoke(kVar);
        map.put(valueOf, kVar.a());
    }

    public final void b(@NotNull String str, @NotNull l<? super p, d1> lVar) {
        f0.p(str, "name");
        f0.p(lVar, "argumentBuilder");
        Map<String, o> map = this.f12795e;
        p pVar = new p();
        lVar.invoke(pVar);
        map.put(str, pVar.a());
    }

    @NotNull
    public D c() {
        D a10 = this.f12791a.a();
        String str = this.f12793c;
        if (str != null) {
            a10.d0(str);
        }
        int i10 = this.f12792b;
        if (i10 != -1) {
            a10.a0(i10);
        }
        a10.b0(this.f12794d);
        for (Map.Entry next : this.f12795e.entrySet()) {
            a10.c((String) next.getKey(), (o) next.getValue());
        }
        for (NavDeepLink d10 : this.f12796f) {
            a10.d(d10);
        }
        for (Map.Entry next2 : this.f12797g.entrySet()) {
            a10.X(((Number) next2.getKey()).intValue(), (j) next2.getValue());
        }
        return a10;
    }

    public final void d(@NotNull l<? super u, d1> lVar) {
        f0.p(lVar, "navDeepLink");
        List<NavDeepLink> list = this.f12796f;
        u uVar = new u();
        lVar.invoke(uVar);
        list.add(uVar.a());
    }

    public final void e(@NotNull String str) {
        f0.p(str, "uriPattern");
        this.f12796f.add(new NavDeepLink(str));
    }

    public final int f() {
        return this.f12792b;
    }

    @Nullable
    public final CharSequence g() {
        return this.f12794d;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Navigator<? extends D> h() {
        return this.f12791a;
    }

    @Nullable
    public final String i() {
        return this.f12793c;
    }

    public final void j(@Nullable CharSequence charSequence) {
        this.f12794d = charSequence;
    }
}
