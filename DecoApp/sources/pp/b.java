package pp;

import android.content.ComponentCallbacks;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.android.scope.ScopeObserver;
import org.koin.core.Koin;
import org.koin.core.scope.Scope;
import up.a;
import up.d;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0002\u001a\f\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002\u001a\u001c\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002\u001a\u001c\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e\"\u0015\u0010\u0014\u001a\u00020\u0007*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/x;", "Lorg/koin/core/Koin;", "e", "Lup/d;", "h", "", "g", "Lorg/koin/core/scope/Scope;", "f", "scopeId", "Lup/a;", "qualifier", "c", "scope", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/d1;", "a", "getCurrentScope", "(Landroid/arch/lifecycle/LifecycleOwner;)Lorg/koin/core/scope/Scope;", "currentScope", "koin-android-scope_release"}, k = 2, mv = {1, 4, 0})
public final class b {
    public static final void a(@NotNull x xVar, @NotNull Scope scope, @NotNull Lifecycle.Event event) {
        f0.q(xVar, "$this$bindScope");
        f0.q(scope, e.f17504e);
        f0.q(event, NotificationCompat.f8192u0);
        xVar.getLifecycle().a(new ScopeObserver(event, xVar, scope));
    }

    public static /* synthetic */ void b(x xVar, Scope scope, Lifecycle.Event event, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            event = Lifecycle.Event.ON_DESTROY;
        }
        a(xVar, scope, event);
    }

    private static final Scope c(@NotNull x xVar, String str, a aVar) {
        Scope g10 = e(xVar).g(str, aVar);
        b(xVar, g10, (Lifecycle.Event) null, 2, (Object) null);
        return g10;
    }

    @NotNull
    public static final Scope d(@NotNull x xVar) {
        f0.q(xVar, "$this$currentScope");
        return f(xVar);
    }

    private static final Koin e(@NotNull x xVar) {
        if (xVar != null) {
            return ComponentCallbackExtKt.e((ComponentCallbacks) xVar);
        }
        throw new TypeCastException("null cannot be cast to non-null type android.content.ComponentCallbacks");
    }

    private static final Scope f(@NotNull x xVar) {
        String g10 = g(xVar);
        Scope A = e(xVar).A(g10);
        return A != null ? A : c(xVar, g10, h(xVar));
    }

    private static final String g(@NotNull x xVar) {
        return xp.a.a(n0.d(xVar.getClass())) + "@" + System.identityHashCode(xVar);
    }

    private static final d h(@NotNull x xVar) {
        return new d(n0.d(xVar.getClass()));
    }
}
