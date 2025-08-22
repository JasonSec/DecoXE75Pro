package vp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.logger.Level;
import sp.b;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b>\u0010?J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\t\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J\u0014\u0010\n\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J \u0010\r\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J,\u0010\u0010\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000ej\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0014\u0010\u0011\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J0\u0010\u0014\u001a\u00020\u0004*\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0012j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\u00132\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J\u0014\u0010\u0015\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J\u0014\u0010\u0016\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J \u0010\u0017\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0014\u0010\u0018\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J \u0010\u0019\u001a\u00020\u00042\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J\u0014\u0010\u001a\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J\u0014\u0010\u001b\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J\u001a\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u001a\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0016\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0014\u0010$\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"J\u001d\u0010%\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0000¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070'J\u0012\u0010)\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007J$\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u000bJ\u0019\u0010.\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070'H\u0000¢\u0006\u0004\b.\u0010/J\u0006\u00101\u001a\u000200J\u0018\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u000bJ\u0006\u00103\u001a\u00020\u0004J\u001c\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007042\n\u0010,\u001a\u0006\u0012\u0002\b\u00030\u000bR,\u00107\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0012j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u00106R$\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u001f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007088\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00109R(\u0010;\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007088\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u00109R<\u0010<\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u001c\u0012\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000ej\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\u000f088\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u00109R,\u0010=\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0012j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u00106¨\u0006@"}, d2 = {"Lvp/a;", "", "Lorg/koin/core/module/a;", "module", "Lkotlin/d1;", "s", "A", "Lorg/koin/core/definition/BeanDefinition;", "definition", "n", "w", "Lkotlin/reflect/d;", "type", "v", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "x", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "a", "z", "q", "p", "r", "y", "o", "u", "kClass", "i", "h", "", "name", "g", "", "modules", "m", "C", "(Ljava/lang/Iterable;)V", "", "j", "t", "Lup/a;", "qualifier", "clazz", "e", "d", "()Ljava/util/Set;", "", "B", "k", "b", "", "l", "Ljava/util/HashSet;", "definitions", "", "Ljava/util/Map;", "definitionsNames", "definitionsPrimaryTypes", "definitionsSecondaryTypes", "definitionsToCreate", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<BeanDefinition<?>> f104401a = new HashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, BeanDefinition<?>> f104402b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<d<?>, BeanDefinition<?>> f104403c = new ConcurrentHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<d<?>, ArrayList<BeanDefinition<?>>> f104404d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<BeanDefinition<?>> f104405e = new HashSet<>();

    private final void A(org.koin.core.module.a aVar) {
        for (BeanDefinition t10 : aVar.e()) {
            t(t10);
        }
    }

    private final void a(@NotNull HashSet<BeanDefinition<?>> hashSet, BeanDefinition<?> beanDefinition) {
        if (!hashSet.add(beanDefinition) && !beanDefinition.h().e()) {
            throw new DefinitionOverrideException("Already existing definition or try to override an existing one: " + beanDefinition);
        }
    }

    private final ArrayList<BeanDefinition<?>> c(d<?> dVar) {
        this.f104404d.put(dVar, new ArrayList());
        ArrayList<BeanDefinition<?>> arrayList = this.f104404d.get(dVar);
        if (arrayList == null) {
            f0.L();
        }
        return arrayList;
    }

    @Nullable
    public static /* synthetic */ BeanDefinition f(a aVar, up.a aVar2, d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        return aVar.e(aVar2, dVar);
    }

    private final BeanDefinition<?> g(String str) {
        return this.f104402b.get(str);
    }

    private final BeanDefinition<?> h(d<?> dVar) {
        ArrayList arrayList = this.f104404d.get(dVar);
        if (arrayList != null && arrayList.size() == 1) {
            return (BeanDefinition) arrayList.get(0);
        }
        if (arrayList == null || arrayList.size() <= 1) {
            return null;
        }
        throw new NoBeanDefFoundException("Found multiple definitions for type '" + xp.a.a(dVar) + "': " + arrayList + ". Please use the 'bind<P,S>()' function to bind your instance from primary and secondary types.");
    }

    private final BeanDefinition<?> i(d<?> dVar) {
        return this.f104403c.get(dVar);
    }

    private final void n(BeanDefinition<?> beanDefinition) {
        rp.a<?> d10 = beanDefinition.d();
        if (d10 != null) {
            d10.a();
        }
        this.f104401a.remove(beanDefinition);
        if (beanDefinition.k() != null) {
            o(beanDefinition);
        } else {
            r(beanDefinition);
        }
        q(beanDefinition);
    }

    private final void o(BeanDefinition<?> beanDefinition) {
        up.a k10 = beanDefinition.k();
        if (k10 != null) {
            String obj = k10.toString();
            if (f0.g(this.f104402b.get(obj), beanDefinition)) {
                this.f104402b.remove(obj);
                KoinApplication.a aVar = KoinApplication.f103498c;
                if (aVar.b().e(Level.DEBUG)) {
                    b b10 = aVar.b();
                    b10.d("unbind qualifier:'" + obj + "' ~ " + beanDefinition);
                }
            }
        }
    }

    private final void p(BeanDefinition<?> beanDefinition, d<?> dVar) {
        ArrayList arrayList = this.f104404d.get(dVar);
        boolean remove = arrayList != null ? arrayList.remove(beanDefinition) : false;
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.DEBUG) && remove) {
            b b10 = aVar.b();
            b10.d("unbind secondary type:'" + xp.a.a(dVar) + "' ~ " + beanDefinition);
        }
    }

    private final void q(BeanDefinition<?> beanDefinition) {
        for (d p10 : beanDefinition.m()) {
            p(beanDefinition, p10);
        }
    }

    private final void r(BeanDefinition<?> beanDefinition) {
        d<?> i10 = beanDefinition.i();
        if (f0.g(this.f104403c.get(i10), beanDefinition)) {
            this.f104403c.remove(i10);
            KoinApplication.a aVar = KoinApplication.f103498c;
            if (aVar.b().e(Level.DEBUG)) {
                b b10 = aVar.b();
                b10.d("unbind type:'" + xp.a.a(i10) + "' ~ " + beanDefinition);
            }
        }
    }

    private final void s(org.koin.core.module.a aVar) {
        for (BeanDefinition n10 : aVar.e()) {
            n(n10);
        }
    }

    private final void u(BeanDefinition<?> beanDefinition) {
        up.a k10 = beanDefinition.k();
        if (k10 == null) {
            return;
        }
        if (this.f104402b.get(k10.toString()) == null || beanDefinition.h().e()) {
            this.f104402b.put(k10.toString(), beanDefinition);
            KoinApplication.a aVar = KoinApplication.f103498c;
            if (aVar.b().e(Level.INFO)) {
                b b10 = aVar.b();
                b10.d("bind qualifier:'" + beanDefinition.k() + "' ~ " + beanDefinition);
                return;
            }
            return;
        }
        throw new DefinitionOverrideException("Already existing definition or try to override an existing one with qualifier '" + k10 + "' with " + beanDefinition + " but has already registered " + this.f104402b.get(k10.toString()));
    }

    private final void v(BeanDefinition<?> beanDefinition, d<?> dVar) {
        ArrayList<BeanDefinition<?>> arrayList = this.f104404d.get(dVar);
        if (arrayList == null) {
            arrayList = c(dVar);
        }
        arrayList.add(beanDefinition);
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.INFO)) {
            b b10 = aVar.b();
            b10.d("bind secondary type:'" + xp.a.a(dVar) + "' ~ " + beanDefinition);
        }
    }

    private final void w(BeanDefinition<?> beanDefinition) {
        for (d v10 : beanDefinition.m()) {
            v(beanDefinition, v10);
        }
    }

    private final void x(BeanDefinition<?> beanDefinition) {
        this.f104405e.add(beanDefinition);
    }

    private final void y(d<?> dVar, BeanDefinition<?> beanDefinition) {
        if (this.f104403c.get(dVar) == null || beanDefinition.h().e()) {
            this.f104403c.put(dVar, beanDefinition);
            KoinApplication.a aVar = KoinApplication.f103498c;
            if (aVar.b().e(Level.INFO)) {
                b b10 = aVar.b();
                b10.d("bind type:'" + xp.a.a(dVar) + "' ~ " + beanDefinition);
                return;
            }
            return;
        }
        throw new DefinitionOverrideException("Already existing definition or try to override an existing one with type '" + dVar + "' and " + beanDefinition + " but has already registered " + this.f104403c.get(dVar));
    }

    private final void z(BeanDefinition<?> beanDefinition) {
        y(beanDefinition.i(), beanDefinition);
    }

    public final int B() {
        return this.f104401a.size();
    }

    public final void C(@NotNull Iterable<org.koin.core.module.a> iterable) {
        f0.q(iterable, "modules");
        for (org.koin.core.module.a s10 : iterable) {
            s(s10);
        }
    }

    public final void b() {
        for (BeanDefinition a10 : this.f104401a) {
            a10.a();
        }
        this.f104401a.clear();
        this.f104402b.clear();
        this.f104403c.clear();
        this.f104405e.clear();
    }

    @NotNull
    public final Set<BeanDefinition<?>> d() {
        return this.f104405e;
    }

    @Nullable
    public final BeanDefinition<?> e(@Nullable up.a aVar, @NotNull d<?> dVar) {
        f0.q(dVar, "clazz");
        if (aVar != null) {
            return g(aVar.toString());
        }
        BeanDefinition<?> i10 = i(dVar);
        return i10 != null ? i10 : h(dVar);
    }

    @NotNull
    public final Set<BeanDefinition<?>> j() {
        return this.f104401a;
    }

    @Nullable
    public final BeanDefinition<?> k(@NotNull d<?> dVar) {
        T t10;
        boolean z10;
        f0.q(dVar, "clazz");
        Iterator<T> it2 = this.f104401a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it2.next();
            BeanDefinition beanDefinition = (BeanDefinition) t10;
            if (f0.g(beanDefinition.i(), dVar) || beanDefinition.m().contains(dVar)) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return (BeanDefinition) t10;
    }

    @NotNull
    public final List<BeanDefinition<?>> l(@NotNull d<?> dVar) {
        f0.q(dVar, "clazz");
        Set<BeanDefinition<?>> j10 = j();
        ArrayList arrayList = new ArrayList();
        for (T next : j10) {
            BeanDefinition beanDefinition = (BeanDefinition) next;
            if (f0.g(beanDefinition.i(), dVar) || (beanDefinition.m().contains(dVar) && !beanDefinition.n())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void m(@NotNull Iterable<org.koin.core.module.a> iterable) {
        f0.q(iterable, "modules");
        for (org.koin.core.module.a A : iterable) {
            A(A);
        }
    }

    public final void t(@NotNull BeanDefinition<?> beanDefinition) {
        f0.q(beanDefinition, "definition");
        a(this.f104401a, beanDefinition);
        beanDefinition.b();
        if (beanDefinition.k() != null) {
            u(beanDefinition);
        } else {
            z(beanDefinition);
        }
        if (!beanDefinition.m().isEmpty()) {
            w(beanDefinition);
        }
        if (beanDefinition.h().f()) {
            x(beanDefinition);
        }
    }
}
