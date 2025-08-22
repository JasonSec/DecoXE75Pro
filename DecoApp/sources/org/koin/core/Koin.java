package org.koin.core;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.logger.Level;
import org.koin.core.scope.Scope;
import org.koin.core.scope.Scope$declare$definition$1;
import org.koin.core.scope.Scope$declare$definition$2;
import up.a;
import vp.b;
import vp.c;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bF\u0010#J;\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\bJ=\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\bJ<\u0010\f\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\b¢\u0006\u0004\b\f\u0010\rJ>\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\b¢\u0006\u0004\b\u000e\u0010\rJB\u0010\u0014\u001a\u00020\u0013\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0018\u00010\u0010H\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\bJ8\u0010\u0019\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0017\u0018\u0001\"\u0006\b\u0001\u0010\u0018\u0018\u00012\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\b¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u001c\u0010\u001dJC\u0010 \u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u00112\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u00112\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010(\u001a\u00020'2\n\u0010&\u001a\u00060$j\u0002`%2\u0006\u0010\u0004\u001a\u00020\u0003J\u001a\u0010)\u001a\u00020'2\n\u0010&\u001a\u00060$j\u0002`%2\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010*\u001a\u00020'2\n\u0010&\u001a\u00060$j\u0002`%J\u0014\u0010+\u001a\u0004\u0018\u00010'2\n\u0010&\u001a\u00060$j\u0002`%J\u0012\u0010,\u001a\u00020\u00132\n\u0010&\u001a\u00060$j\u0002`%J#\u0010/\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00028\u0000¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010-\u001a\u00020$¢\u0006\u0004\b1\u00102J'\u00104\u001a\u00020\u0013\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010-\u001a\u00020$2\u0006\u00103\u001a\u00028\u0000¢\u0006\u0004\b4\u00105J\u0006\u00106\u001a\u00020\u0013R\u0017\u0010;\u001a\u0002078\u0006¢\u0006\f\n\u0004\b\u0019\u00108\u001a\u0004\b9\u0010:R\u0017\u0010@\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b \u0010=\u001a\u0004\b>\u0010?R\u0017\u0010E\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lorg/koin/core/Koin;", "", "T", "Lup/a;", "qualifier", "Lkotlin/Function0;", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Lkotlin/p;", "E", "I", "n", "(Lup/a;Lgm/a;)Ljava/lang/Object;", "t", "instance", "", "Lkotlin/reflect/d;", "secondaryTypes", "Lkotlin/d1;", "h", "(Ljava/lang/Object;Lup/a;Ljava/util/List;)V", "p", "S", "P", "a", "(Lgm/a;)Ljava/lang/Object;", "clazz", "l", "(Lkotlin/reflect/d;Lup/a;Lgm/a;)Ljava/lang/Object;", "primaryType", "secondaryType", "b", "(Lkotlin/reflect/d;Lkotlin/reflect/d;Lgm/a;)Ljava/lang/Object;", "f", "()V", "", "Lorg/koin/core/scope/ScopeID;", "scopeId", "Lorg/koin/core/scope/Scope;", "g", "q", "z", "A", "j", "key", "defaultValue", "w", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "v", "(Ljava/lang/String;)Ljava/lang/Object;", "value", "K", "(Ljava/lang/String;Ljava/lang/Object;)V", "e", "Lvp/c;", "Lvp/c;", "B", "()Lvp/c;", "scopeRegistry", "Lvp/b;", "Lvp/b;", "x", "()Lvp/b;", "propertyRegistry", "c", "Lorg/koin/core/scope/Scope;", "y", "()Lorg/koin/core/scope/Scope;", "rootScope", "<init>", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class Koin {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f103494a = new c();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f103495b = new b();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Scope f103496c = new Scope("-Root-", true, this);

    @JvmOverloads
    private final <T> p<T> C() {
        return F(this, (a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> D(a aVar) {
        return F(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> E(a aVar, gm.a<tp.a> aVar2) {
        Scope y10 = y();
        f0.w();
        return r.a(new Koin$inject$$inlined$inject$1(y10, aVar, aVar2));
    }

    @JvmOverloads
    static /* synthetic */ p F(Koin koin, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Scope y10 = koin.y();
        f0.w();
        return r.a(new Koin$inject$$inlined$inject$2(y10, aVar, aVar2));
    }

    @JvmOverloads
    private final <T> p<T> G() {
        return J(this, (a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> H(a aVar) {
        return J(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> I(a aVar, gm.a<tp.a> aVar2) {
        Scope y10 = y();
        f0.w();
        return r.a(new Koin$injectOrNull$$inlined$injectOrNull$1(y10, aVar, aVar2));
    }

    @JvmOverloads
    static /* synthetic */ p J(Koin koin, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Scope y10 = koin.y();
        f0.w();
        return r.a(new Koin$injectOrNull$$inlined$injectOrNull$2(y10, aVar, aVar2));
    }

    private final <S, P> S a(gm.a<tp.a> aVar) {
        Scope y10 = y();
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return y10.c(n0.d(cls), d10, aVar);
    }

    static /* synthetic */ Object c(Koin koin, gm.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        Scope y10 = koin.y();
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return y10.c(n0.d(cls), d10, aVar);
    }

    public static /* synthetic */ Object d(Koin koin, d dVar, d dVar2, gm.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return koin.b(dVar, dVar2, aVar);
    }

    private final <T> void h(T t10, a aVar, List<? extends d<?>> list) {
        gm.p scope$declare$definition$2;
        Kind kind;
        BeanDefinition beanDefinition;
        Scope y10 = y();
        Class<Object> cls = Object.class;
        a aVar2 = null;
        if (y10.V()) {
            org.koin.core.definition.c cVar = org.koin.core.definition.c.f103513a;
            scope$declare$definition$2 = new Scope$declare$definition$1(t10);
            kind = Kind.Single;
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            beanDefinition = new BeanDefinition(aVar, (a) null, n0.d(cls));
        } else {
            org.koin.core.definition.c cVar2 = org.koin.core.definition.c.f103513a;
            org.koin.core.scope.b L = y10.L();
            if (L != null) {
                aVar2 = L.e();
            }
            scope$declare$definition$2 = new Scope$declare$definition$2(t10);
            kind = Kind.Scoped;
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            beanDefinition = new BeanDefinition(aVar, aVar2, n0.d(cls));
        }
        beanDefinition.p(scope$declare$definition$2);
        beanDefinition.r(kind);
        if (list != null) {
            beanDefinition.m().addAll(list);
        }
        y10.A().t(beanDefinition);
    }

    static /* synthetic */ void i(Koin koin, Object obj, a aVar, List list, int i10, Object obj2) {
        gm.p scope$declare$definition$2;
        Kind kind;
        BeanDefinition beanDefinition;
        a aVar2 = null;
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        Scope y10 = koin.y();
        Class<Object> cls = Object.class;
        if (y10.V()) {
            org.koin.core.definition.c cVar = org.koin.core.definition.c.f103513a;
            scope$declare$definition$2 = new Scope$declare$definition$1(obj);
            kind = Kind.Single;
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            beanDefinition = new BeanDefinition(aVar, (a) null, n0.d(cls));
        } else {
            org.koin.core.definition.c cVar2 = org.koin.core.definition.c.f103513a;
            org.koin.core.scope.b L = y10.L();
            if (L != null) {
                aVar2 = L.e();
            }
            scope$declare$definition$2 = new Scope$declare$definition$2(obj);
            kind = Kind.Scoped;
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            beanDefinition = new BeanDefinition(aVar, aVar2, n0.d(cls));
        }
        beanDefinition.p(scope$declare$definition$2);
        beanDefinition.r(kind);
        if (list != null) {
            beanDefinition.m().addAll(list);
        }
        y10.A().t(beanDefinition);
    }

    @JvmOverloads
    private final <T> T k() {
        return o(this, (a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> T m(a aVar) {
        return o(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> T n(a aVar, gm.a<tp.a> aVar2) {
        Scope y10 = y();
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return y10.t(n0.d(Object.class), aVar, aVar2);
    }

    @JvmOverloads
    static /* synthetic */ Object o(Koin koin, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Scope y10 = koin.y();
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return y10.t(n0.d(Object.class), aVar, aVar2);
    }

    private final <T> List<T> p() {
        Scope y10 = y();
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return y10.z(n0.d(Object.class));
    }

    @JvmOverloads
    private final <T> T r() {
        return u(this, (a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> T s(a aVar) {
        return u(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> T t(a aVar, gm.a<tp.a> aVar2) {
        Class<Object> cls = Object.class;
        Scope y10 = y();
        try {
            f0.y(4, "T?");
            return y10.t(n0.d(cls), aVar, aVar2);
        } catch (Exception unused) {
            sp.b b10 = KoinApplication.f103498c.b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't get instance for ");
            f0.y(4, "T?");
            sb2.append(xp.a.a(n0.d(cls)));
            b10.b(sb2.toString());
            return null;
        }
    }

    @JvmOverloads
    static /* synthetic */ Object u(Koin koin, a aVar, gm.a aVar2, int i10, Object obj) {
        Class<Object> cls = Object.class;
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Scope y10 = koin.y();
        try {
            f0.y(4, "T?");
            return y10.t(n0.d(cls), aVar, aVar2);
        } catch (Exception unused) {
            sp.b b10 = KoinApplication.f103498c.b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't get instance for ");
            f0.y(4, "T?");
            sb2.append(xp.a.a(n0.d(cls)));
            b10.b(sb2.toString());
            return null;
        }
    }

    @Nullable
    public final Scope A(@NotNull String str) {
        f0.q(str, "scopeId");
        return this.f103494a.i(str);
    }

    @NotNull
    public final c B() {
        return this.f103494a;
    }

    public final <T> void K(@NotNull String str, @NotNull T t10) {
        f0.q(str, "key");
        f0.q(t10, "value");
        this.f103495b.h(str, t10);
    }

    public final <S> S b(@NotNull d<?> dVar, @NotNull d<?> dVar2, @Nullable gm.a<tp.a> aVar) {
        f0.q(dVar, "primaryType");
        f0.q(dVar2, "secondaryType");
        return this.f103496c.c(dVar, dVar2, aVar);
    }

    public final void e() {
        this.f103494a.a();
        this.f103496c.e();
        this.f103495b.a();
    }

    public final void f() {
        this.f103496c.k();
    }

    @NotNull
    public final Scope g(@NotNull String str, @NotNull a aVar) {
        f0.q(str, "scopeId");
        f0.q(aVar, "qualifier");
        KoinApplication.a aVar2 = KoinApplication.f103498c;
        if (aVar2.b().e(Level.DEBUG)) {
            sp.b b10 = aVar2.b();
            b10.a("!- create scope - id:" + str + " q:" + aVar);
        }
        return this.f103494a.c(this, str, aVar);
    }

    public final void j(@NotNull String str) {
        f0.q(str, "scopeId");
        this.f103494a.e(str);
    }

    public final <T> T l(@NotNull d<?> dVar, @Nullable a aVar, @Nullable gm.a<tp.a> aVar2) {
        f0.q(dVar, "clazz");
        return this.f103496c.t(dVar, aVar, aVar2);
    }

    @NotNull
    public final Scope q(@NotNull String str, @NotNull a aVar) {
        f0.q(str, "scopeId");
        f0.q(aVar, "qualifier");
        Scope i10 = this.f103494a.i(str);
        return i10 != null ? i10 : g(str, aVar);
    }

    @Nullable
    public final <T> T v(@NotNull String str) {
        f0.q(str, "key");
        return this.f103495b.b(str);
    }

    public final <T> T w(@NotNull String str, T t10) {
        f0.q(str, "key");
        T b10 = this.f103495b.b(str);
        return b10 != null ? b10 : t10;
    }

    @NotNull
    public final b x() {
        return this.f103495b;
    }

    @NotNull
    public final Scope y() {
        return this.f103496c;
    }

    @NotNull
    public final Scope z(@NotNull String str) {
        f0.q(str, "scopeId");
        return this.f103494a.h(str);
    }
}
