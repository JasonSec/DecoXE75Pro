package rp;

import gm.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.BadScopeInstanceException;
import org.koin.core.error.ScopeNotCreatedException;
import org.koin.core.logger.Level;
import org.koin.core.scope.Scope;
import org.koin.core.scope.b;
import up.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u001d\u0010\u000e\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0007H\u0016R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lrp/d;", "T", "Lrp/a;", "Lorg/koin/core/definition/BeanDefinition;", "definition", "Lorg/koin/core/scope/Scope;", "scope", "Lkotlin/d1;", "g", "Lrp/c;", "context", "", "e", "f", "c", "(Lrp/c;)Ljava/lang/Object;", "a", "", "", "d", "Ljava/util/Map;", "values", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class d<T> extends a<T> {

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, T> f103898d = new ConcurrentHashMap();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(@NotNull BeanDefinition<T> beanDefinition) {
        super(beanDefinition);
        f0.q(beanDefinition, "beanDefinition");
    }

    private final void g(BeanDefinition<?> beanDefinition, Scope scope) {
        b L = scope.L();
        a e10 = L != null ? L.e() : null;
        a l10 = beanDefinition.l();
        if (!(!f0.g(l10, e10))) {
            return;
        }
        if (e10 == null) {
            throw new BadScopeInstanceException("Can't use definition " + beanDefinition + " defined for scope '" + l10 + "', with an open scope instance " + scope + ". Use a scope instance with scope '" + l10 + '\'');
        } else if (l10 != null) {
            throw new BadScopeInstanceException("Can't use definition " + beanDefinition + " defined for scope '" + l10 + "' with scope instance " + scope + ". Use a scope instance with scope '" + l10 + "'.");
        }
    }

    public void a() {
        l f10 = d().f();
        if (f10 != null) {
            d1 d1Var = (d1) f10.invoke(null);
        }
        this.f103898d.clear();
    }

    public <T> T c(@NotNull c cVar) {
        f0.q(cVar, "context");
        if (cVar.a() == null) {
            throw new IllegalStateException("ScopeDefinitionInstance has no registered Koin instance".toString());
        } else if (!f0.g(cVar.c(), cVar.a().y())) {
            Scope c10 = cVar.c();
            if (c10 != null) {
                g(d(), c10);
                String B = c10.B();
                T t10 = this.f103898d.get(B);
                if (t10 == null) {
                    t10 = b(cVar);
                    Map<String, T> map = this.f103898d;
                    if (t10 != null) {
                        map.put(B, t10);
                    } else {
                        throw new IllegalStateException(("Instance creation from " + d() + " should not be null").toString());
                    }
                }
                return t10;
            }
            throw new IllegalStateException("ScopeDefinitionInstance has no scope in context".toString());
        } else {
            throw new ScopeNotCreatedException("No scope instance created to resolve " + d());
        }
    }

    public boolean e(@NotNull c cVar) {
        f0.q(cVar, "context");
        return (cVar.c() == null || this.f103898d.get(cVar.c().B()) == null) ? false : true;
    }

    public void f(@NotNull c cVar) {
        f0.q(cVar, "context");
        Scope c10 = cVar.c();
        if (c10 != null) {
            KoinApplication.a aVar = KoinApplication.f103498c;
            if (aVar.b().e(Level.DEBUG)) {
                sp.b b10 = aVar.b();
                b10.a("releasing '" + c10 + "' ~ " + d() + ' ');
            }
            l g10 = d().g();
            if (g10 != null) {
                d1 d1Var = (d1) g10.invoke(this.f103898d.get(c10.B()));
            }
            this.f103898d.remove(c10.B());
            return;
        }
        throw new IllegalStateException("ScopeDefinitionInstance has no scope in context".toString());
    }
}
