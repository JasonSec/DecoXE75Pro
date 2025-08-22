package org.koin.core.module;

import androidx.exifinterface.media.ExifInterface;
import gm.l;
import gm.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.c;
import org.koin.core.scope.Scope;
import org.koin.dsl.d;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010+\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b.\u0010/Jb\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052)\b\b\u0010\r\u001a#\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\bj\b\u0012\u0004\u0012\u00028\u0000`\u000b¢\u0006\u0002\b\fH\bJ\u0018\u0010\u0013\u001a\u00020\u0012*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002JX\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052)\b\b\u0010\r\u001a#\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\bj\b\u0012\u0004\u0012\u00028\u0000`\u000b¢\u0006\u0002\b\fH\bJ\"\u0010\u0015\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016J'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00032\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0002\b\fJ\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001e2\u0006\u0010\u001d\u001a\u00020\u0000H\u0002R2\u0010%\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0 j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e`!8\u0000X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$R*\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00160 j\b\u0012\u0004\u0012\u00020\u0016`!8\u0000X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b&\u0010$R\u001a\u0010+\u001a\u00020\u00058\u0000X\u0004¢\u0006\f\n\u0004\b\u0014\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0007\u001a\u00020\u00058\u0000X\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*¨\u00060"}, d2 = {"Lorg/koin/core/module/a;", "", "T", "Lup/a;", "qualifier", "", "createdAtStart", "override", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Ltp/a;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "definition", "Lorg/koin/core/definition/BeanDefinition;", "k", "Lorg/koin/core/definition/d;", "options", "Lkotlin/d1;", "m", "c", "a", "Lorg/koin/dsl/d;", "scope", "b", "scopeName", "Lkotlin/Function1;", "scopeSet", "j", "module", "", "i", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "e", "()Ljava/util/ArrayList;", "definitions", "g", "scopes", "Z", "h", "()Z", "isCreatedAtStart", "d", "f", "<init>", "(ZZ)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<BeanDefinition<?>> f103517a = new ArrayList<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<d> f103518b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final boolean f103519c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f103520d;

    public a(boolean z10, boolean z11) {
        this.f103519c = z10;
        this.f103520d = z11;
    }

    private final <T> BeanDefinition<T> c(up.a aVar, boolean z10, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        c cVar = c.f103513a;
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, (up.a) null, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        a(beanDefinition, new org.koin.core.definition.d(false, z10, 1, (u) null));
        return beanDefinition;
    }

    static /* synthetic */ BeanDefinition d(a aVar, up.a aVar2, boolean z10, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c cVar = c.f103513a;
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar2, (up.a) null, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        aVar.a(beanDefinition, new org.koin.core.definition.d(false, z10, 1, (u) null));
        return beanDefinition;
    }

    private final <T> BeanDefinition<T> k(up.a aVar, boolean z10, boolean z11, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        c cVar = c.f103513a;
        Kind kind = Kind.Single;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, (up.a) null, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        a(beanDefinition, new org.koin.core.definition.d(z10, z11));
        return beanDefinition;
    }

    static /* synthetic */ BeanDefinition l(a aVar, up.a aVar2, boolean z10, boolean z11, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        c cVar = c.f103513a;
        Kind kind = Kind.Single;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar2, (up.a) null, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        aVar.a(beanDefinition, new org.koin.core.definition.d(z10, z11));
        return beanDefinition;
    }

    private final void m(@NotNull BeanDefinition<?> beanDefinition, org.koin.core.definition.d dVar) {
        boolean z10 = false;
        beanDefinition.h().g(dVar.f() || this.f103519c);
        org.koin.core.definition.d h10 = beanDefinition.h();
        if (dVar.e() || this.f103520d) {
            z10 = true;
        }
        h10.h(z10);
    }

    public final <T> void a(@NotNull BeanDefinition<T> beanDefinition, @NotNull org.koin.core.definition.d dVar) {
        f0.q(beanDefinition, "definition");
        f0.q(dVar, "options");
        m(beanDefinition, dVar);
        this.f103517a.add(beanDefinition);
    }

    public final void b(@NotNull d dVar) {
        f0.q(dVar, e.f17504e);
        this.f103518b.add(dVar);
    }

    @NotNull
    public final ArrayList<BeanDefinition<?>> e() {
        return this.f103517a;
    }

    public final boolean f() {
        return this.f103520d;
    }

    @NotNull
    public final ArrayList<d> g() {
        return this.f103518b;
    }

    public final boolean h() {
        return this.f103519c;
    }

    @NotNull
    public final List<a> i(@NotNull a aVar) {
        f0.q(aVar, "module");
        return CollectionsKt__CollectionsKt.M(this, aVar);
    }

    public final void j(@NotNull up.a aVar, @NotNull l<? super d, d1> lVar) {
        f0.q(aVar, "scopeName");
        f0.q(lVar, "scopeSet");
        d dVar = new d(aVar);
        lVar.invoke(dVar);
        b(dVar);
    }
}
