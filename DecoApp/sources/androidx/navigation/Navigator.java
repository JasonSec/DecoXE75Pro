package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.navigation.NavDestination;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\b+B\u0007¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017J\u000f\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\tJ*\u0010\u0011\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J7\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00028\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0015H\u0016R\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010 R$\u0010'\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a8\u0006@BX\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048DX\u0004¢\u0006\u0006\u001a\u0004\b#\u0010(¨\u0006,"}, d2 = {"Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "D", "", "Landroidx/navigation/p0;", "state", "Lkotlin/d1;", "f", "a", "()Landroidx/navigation/NavDestination;", "", "Landroidx/navigation/NavBackStackEntry;", "entries", "Landroidx/navigation/h0;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "e", "backStackEntry", "g", "destination", "Landroid/os/Bundle;", "args", "d", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/h0;Landroidx/navigation/Navigator$a;)Landroidx/navigation/NavDestination;", "popUpTo", "", "savedState", "j", "k", "i", "h", "Landroidx/navigation/p0;", "_state", "<set-?>", "b", "Z", "c", "()Z", "isAttached", "()Landroidx/navigation/p0;", "<init>", "()V", "Name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public abstract class Navigator<D extends NavDestination> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private p0 f12590a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12591b;

    @Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(AnnotationRetention.RUNTIME)
    @java.lang.annotation.Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/Navigator$Name;", "", "value", "", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @java.lang.annotation.Retention(RetentionPolicy.RUNTIME)
    public @interface Name {
        String value();
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/Navigator$a;", "", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public interface a {
    }

    @NotNull
    public abstract D a();

    /* access modifiers changed from: protected */
    @NotNull
    public final p0 b() {
        p0 p0Var = this.f12590a;
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public final boolean c() {
        return this.f12591b;
    }

    @Nullable
    public NavDestination d(@NotNull D d10, @Nullable Bundle bundle, @Nullable h0 h0Var, @Nullable a aVar) {
        f0.p(d10, RtspHeaders.Values.DESTINATION);
        return d10;
    }

    public void e(@NotNull List<NavBackStackEntry> list, @Nullable h0 h0Var, @Nullable a aVar) {
        f0.p(list, "entries");
        for (NavBackStackEntry i10 : SequencesKt___SequencesKt.v0(SequencesKt___SequencesKt.k1(CollectionsKt___CollectionsKt.v1(list), new Navigator$navigate$1(this, h0Var, aVar)))) {
            b().i(i10);
        }
    }

    @CallSuper
    public void f(@NotNull p0 p0Var) {
        f0.p(p0Var, "state");
        this.f12590a = p0Var;
        this.f12591b = true;
    }

    public void g(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "backStackEntry");
        NavDestination f10 = navBackStackEntry.f();
        if (!(f10 instanceof NavDestination)) {
            f10 = null;
        }
        if (f10 != null) {
            d(f10, (Bundle) null, i0.a(Navigator$onLaunchSingleTop$1.f12592a), (a) null);
            b().f(navBackStackEntry);
        }
    }

    public void h(@NotNull Bundle bundle) {
        f0.p(bundle, "savedState");
    }

    @Nullable
    public Bundle i() {
        return null;
    }

    public void j(@NotNull NavBackStackEntry navBackStackEntry, boolean z10) {
        f0.p(navBackStackEntry, "popUpTo");
        List value = b().b().getValue();
        if (value.contains(navBackStackEntry)) {
            ListIterator listIterator = value.listIterator(value.size());
            NavBackStackEntry navBackStackEntry2 = null;
            while (k()) {
                navBackStackEntry2 = (NavBackStackEntry) listIterator.previous();
                if (f0.g(navBackStackEntry2, navBackStackEntry)) {
                    break;
                }
            }
            if (navBackStackEntry2 != null) {
                b().g(navBackStackEntry2, z10);
                return;
            }
            return;
        }
        throw new IllegalStateException(("popBackStack was called with " + navBackStackEntry + " which does not exist in back stack " + value).toString());
    }

    public boolean k() {
        return true;
    }
}
