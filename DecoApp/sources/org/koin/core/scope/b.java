package org.koin.core.scope;

import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.definition.BeanDefinition;
import rp.c;
import up.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R/\u0010\u0018\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013`\u00148\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lorg/koin/core/scope/b;", "", "Lorg/koin/core/scope/Scope;", "instance", "Lkotlin/d1;", "f", "(Lorg/koin/core/scope/Scope;)V", "Lup/a;", "a", "qualifier", "b", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/HashSet;", "Lorg/koin/core/definition/BeanDefinition;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "d", "()Ljava/util/HashSet;", "definitions", "Lup/a;", "e", "()Lup/a;", "<init>", "(Lup/a;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<BeanDefinition<?>> f103527a = new HashSet<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f103528b;

    public b(@NotNull a aVar) {
        f0.q(aVar, "qualifier");
        this.f103528b = aVar;
    }

    @NotNull
    public static /* synthetic */ b c(b bVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = bVar.f103528b;
        }
        return bVar.b(aVar);
    }

    @NotNull
    public final a a() {
        return this.f103528b;
    }

    @NotNull
    public final b b(@NotNull a aVar) {
        f0.q(aVar, "qualifier");
        return new b(aVar);
    }

    @NotNull
    public final HashSet<BeanDefinition<?>> d() {
        return this.f103527a;
    }

    @NotNull
    public final a e() {
        return this.f103528b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof b) && f0.g(this.f103528b, ((b) obj).f103528b);
        }
        return true;
    }

    public final void f(@NotNull Scope scope) {
        f0.q(scope, "instance");
        for (BeanDefinition d10 : this.f103527a) {
            rp.a d11 = d10.d();
            if (d11 != null) {
                d11.f(new c((Koin) null, scope, (gm.a) null, 5, (u) null));
            }
        }
    }

    public int hashCode() {
        a aVar = this.f103528b;
        if (aVar != null) {
            return aVar.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "ScopeDefinition(qualifier=" + this.f103528b + ")";
    }
}
