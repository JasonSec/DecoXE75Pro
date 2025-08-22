package org.koin.dsl;

import androidx.exifinterface.media.ExifInterface;
import gm.p;
import java.util.HashSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.c;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.scope.Scope;
import org.koin.core.scope.b;
import up.a;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b)\u0010*JX\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052)\b\b\u0010\f\u001a#\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\n¢\u0006\u0002\b\u000bH\bJX\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052)\b\b\u0010\f\u001a#\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\n¢\u0006\u0002\b\u000bH\bJX\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052)\b\b\u0010\f\u001a#\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\n¢\u0006\u0002\b\u000bH\bJ\u0018\u0010\u0014\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\"\u0010\u0017\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0012\u001a\u00020\u0011J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\u001d\u001a\u00020\u001cHÖ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R/\u0010%\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0 j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r`!8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lorg/koin/dsl/d;", "", "T", "Lup/a;", "qualifier", "", "override", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Ltp/a;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "definition", "Lorg/koin/core/definition/BeanDefinition;", "l", "j", "f", "Lorg/koin/core/definition/d;", "options", "Lkotlin/d1;", "n", "Lorg/koin/core/scope/b;", "d", "e", "", "toString", "a", "b", "", "hashCode", "other", "equals", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "h", "()Ljava/util/HashSet;", "definitions", "Lup/a;", "i", "()Lup/a;", "<init>", "(Lup/a;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<BeanDefinition<?>> f103529a = new HashSet<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f103530b;

    public d(@NotNull a aVar) {
        f0.q(aVar, "qualifier");
        this.f103530b = aVar;
    }

    @NotNull
    public static /* synthetic */ d c(d dVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = dVar.f103530b;
        }
        return dVar.b(aVar);
    }

    private final <T> BeanDefinition<T> f(a aVar, boolean z10, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        c cVar = c.f103513a;
        a i10 = i();
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, i10, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        e(beanDefinition, new org.koin.core.definition.d(false, z10));
        if (!h().contains(beanDefinition)) {
            h().add(beanDefinition);
            return beanDefinition;
        }
        throw new DefinitionOverrideException("Can't add definition " + beanDefinition + " for scope " + i() + " as it already exists");
    }

    static /* synthetic */ BeanDefinition g(d dVar, a aVar, boolean z10, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c cVar = c.f103513a;
        a i11 = dVar.i();
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar, i11, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        dVar.e(beanDefinition, new org.koin.core.definition.d(false, z10));
        if (!dVar.h().contains(beanDefinition)) {
            dVar.h().add(beanDefinition);
            return beanDefinition;
        }
        throw new DefinitionOverrideException("Can't add definition " + beanDefinition + " for scope " + dVar.i() + " as it already exists");
    }

    private final <T> BeanDefinition<T> j(a aVar, boolean z10, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        c cVar = c.f103513a;
        a i10 = i();
        Kind kind = Kind.Scoped;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, i10, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        e(beanDefinition, new org.koin.core.definition.d(false, z10));
        if (!h().contains(beanDefinition)) {
            h().add(beanDefinition);
            return beanDefinition;
        }
        throw new DefinitionOverrideException("Can't add definition " + beanDefinition + " for scope " + i() + " as it already exists");
    }

    static /* synthetic */ BeanDefinition k(d dVar, a aVar, boolean z10, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c cVar = c.f103513a;
        a i11 = dVar.i();
        Kind kind = Kind.Scoped;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar, i11, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        dVar.e(beanDefinition, new org.koin.core.definition.d(false, z10));
        if (!dVar.h().contains(beanDefinition)) {
            dVar.h().add(beanDefinition);
            return beanDefinition;
        }
        throw new DefinitionOverrideException("Can't add definition " + beanDefinition + " for scope " + dVar.i() + " as it already exists");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Can't use Single in a scope. Use Scoped instead")
    private final <T> BeanDefinition<T> l(a aVar, boolean z10, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        throw new IllegalStateException("Scoped definition is deprecated and has been replaced with Single scope definitions".toString());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Can't use Single in a scope. Use Scoped instead")
    static /* synthetic */ BeanDefinition m(d dVar, a aVar, boolean z10, p pVar, int i10, Object obj) {
        throw new IllegalStateException("Scoped definition is deprecated and has been replaced with Single scope definitions".toString());
    }

    private final void n(@NotNull BeanDefinition<?> beanDefinition, org.koin.core.definition.d dVar) {
        beanDefinition.h().g(dVar.f());
        beanDefinition.h().h(dVar.e());
    }

    @NotNull
    public final a a() {
        return this.f103530b;
    }

    @NotNull
    public final d b(@NotNull a aVar) {
        f0.q(aVar, "qualifier");
        return new d(aVar);
    }

    @NotNull
    public final b d() {
        b bVar = new b(this.f103530b);
        bVar.d().addAll(this.f103529a);
        return bVar;
    }

    public final <T> void e(@NotNull BeanDefinition<T> beanDefinition, @NotNull org.koin.core.definition.d dVar) {
        f0.q(beanDefinition, "definition");
        f0.q(dVar, "options");
        n(beanDefinition, dVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof d) && f0.g(this.f103530b, ((d) obj).f103530b);
        }
        return true;
    }

    @NotNull
    public final HashSet<BeanDefinition<?>> h() {
        return this.f103529a;
    }

    public int hashCode() {
        a aVar = this.f103530b;
        if (aVar != null) {
            return aVar.hashCode();
        }
        return 0;
    }

    @NotNull
    public final a i() {
        return this.f103530b;
    }

    @NotNull
    public String toString() {
        return "Scope['" + this.f103530b + "']";
    }
}
