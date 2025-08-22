package vp;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.error.NoScopeDefinitionFoundException;
import org.koin.core.error.ScopeAlreadyCreatedException;
import org.koin.core.error.ScopeNotCreatedException;
import org.koin.core.logger.Level;
import org.koin.core.module.a;
import org.koin.core.scope.Scope;
import org.koin.core.scope.b;
import org.koin.dsl.d;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012J\u001d\u0010\u0016\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0017J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u001cJ\"\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\n\u0010 \u001a\u00060\u001cj\u0002`\u001f2\u0006\u0010\u001d\u001a\u00020!J\u0012\u0010#\u001a\u00020\u000e2\n\u0010 \u001a\u00060\u001cj\u0002`\u001fJ\u0014\u0010$\u001a\u0004\u0018\u00010\u000e2\n\u0010 \u001a\u00060\u001cj\u0002`\u001fJ\u0012\u0010%\u001a\u00020\u00042\n\u0010 \u001a\u00060\u001cj\u0002`\u001fJ\u0006\u0010&\u001a\u00020\u0004R&\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0'8\u0000X\u0004¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010(¨\u0006/"}, d2 = {"Lvp/c;", "", "Lorg/koin/core/module/a;", "module", "Lkotlin/d1;", "r", "d", "Lorg/koin/dsl/d;", "scopeSet", "p", "Lorg/koin/core/scope/b;", "originalSet", "b", "n", "Lorg/koin/core/scope/Scope;", "instance", "m", "o", "", "j", "", "modules", "l", "(Ljava/lang/Iterable;)V", "q", "Lorg/koin/core/Koin;", "koin", "k", "", "scopeName", "g", "Lorg/koin/core/scope/ScopeID;", "id", "Lup/a;", "c", "h", "i", "e", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "f", "()Ljava/util/concurrent/ConcurrentHashMap;", "definitions", "instances", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, b> f104407a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, Scope> f104408b = new ConcurrentHashMap<>();

    private final void b(b bVar) {
        Collection<Scope> values = this.f104408b.values();
        f0.h(values, "instances.values");
        for (Scope scope : values) {
            if (f0.g(scope.L(), bVar)) {
                scope.e();
            }
        }
    }

    private final void d(a aVar) {
        for (d n10 : aVar.g()) {
            n(n10);
        }
    }

    private final void m(Scope scope) {
        if (this.f104408b.get(scope.B()) == null) {
            o(scope);
            return;
        }
        throw new ScopeAlreadyCreatedException("A scope with id '" + scope.B() + "' already exists. Reuse or close it.");
    }

    private final void n(d dVar) {
        b bVar = this.f104407a.get(dVar.i().toString());
        if (bVar == null) {
            this.f104407a.put(dVar.i().toString(), dVar.d());
        } else {
            bVar.d().addAll(dVar.h());
        }
    }

    private final void o(Scope scope) {
        this.f104408b.put(scope.B(), scope);
    }

    private final void p(d dVar) {
        b bVar = this.f104407a.get(dVar.i().toString());
        if (bVar != null) {
            KoinApplication.a aVar = KoinApplication.f103498c;
            if (aVar.b().e(Level.DEBUG)) {
                sp.b b10 = aVar.b();
                b10.d("unbind scoped definitions: " + dVar.h() + " from '" + dVar.i() + '\'');
            }
            f0.h(bVar, "scopeDefinition");
            b(bVar);
            bVar.d().removeAll(dVar.h());
        }
    }

    private final void r(a aVar) {
        for (d p10 : aVar.g()) {
            p(p10);
        }
    }

    public final void a() {
        Collection<Scope> values = this.f104408b.values();
        f0.h(values, "instances.values");
        for (Scope e10 : values) {
            e10.e();
        }
        this.f104407a.clear();
        this.f104408b.clear();
    }

    @NotNull
    public final Scope c(@NotNull Koin koin, @NotNull String str, @NotNull up.a aVar) {
        f0.q(koin, "koin");
        f0.q(str, "id");
        f0.q(aVar, "scopeName");
        b bVar = this.f104407a.get(aVar.toString());
        if (bVar != null) {
            Scope scope = new Scope(str, false, koin, 2, (u) null);
            scope.Y(bVar);
            scope.n();
            m(scope);
            return scope;
        }
        throw new NoScopeDefinitionFoundException("No scope definition found for scopeName '" + aVar + '\'');
    }

    public final void e(@NotNull String str) {
        f0.q(str, "id");
        this.f104408b.remove(str);
    }

    @NotNull
    public final ConcurrentHashMap<String, b> f() {
        return this.f104407a;
    }

    @Nullable
    public final b g(@NotNull String str) {
        f0.q(str, "scopeName");
        return this.f104407a.get(str);
    }

    @NotNull
    public final Scope h(@NotNull String str) {
        f0.q(str, "id");
        Scope scope = this.f104408b.get(str);
        if (scope != null) {
            return scope;
        }
        throw new ScopeNotCreatedException("ScopeInstance with id '" + str + "' not found. Create a scope instance with id '" + str + '\'');
    }

    @Nullable
    public final Scope i(@NotNull String str) {
        f0.q(str, "id");
        return this.f104408b.get(str);
    }

    @NotNull
    public final Collection<b> j() {
        Collection<b> values = this.f104407a.values();
        f0.h(values, "definitions.values");
        return values;
    }

    public final void k(@NotNull Koin koin) {
        f0.q(koin, "koin");
        o(koin.y());
    }

    public final void l(@NotNull Iterable<a> iterable) {
        f0.q(iterable, "modules");
        for (a d10 : iterable) {
            d(d10);
        }
    }

    public final void q(@NotNull Iterable<a> iterable) {
        f0.q(iterable, "modules");
        for (a r10 : iterable) {
            r(r10);
        }
    }
}
