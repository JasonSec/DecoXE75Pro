package org.koin.core.scope;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.error.MissingPropertyException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.logger.Level;
import rp.c;
import sp.b;
import vp.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B%\u0012\n\u0010B\u001a\u00060'j\u0002`(\u0012\b\b\u0002\u0010C\u001a\u00020>\u0012\u0006\u0010D\u001a\u00020%¢\u0006\u0004\bd\u0010eJ;\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\bJ=\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\bJ<\u0010\u000b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\b¢\u0006\u0004\b\u000b\u0010\fJ>\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\b¢\u0006\u0004\b\r\u0010\fJA\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002JB\u0010\u0018\u001a\u00020\u0017\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0014\u001a\u00028\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010\u0015H\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\bJ8\u0010\u001c\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u001b\u0018\u0001\"\u0006\b\u0001\u0010\n\u0018\u00012\u0016\b\n\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\b¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030 2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0017H\u0000¢\u0006\u0004\b#\u0010$J\u0006\u0010&\u001a\u00020%J\u0012\u0010*\u001a\u00020\u00002\n\u0010)\u001a\u00060'j\u0002`(J\u000e\u0010-\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eJA\u00101\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001b2\n\u0010/\u001a\u0006\u0012\u0002\b\u00030\u000e2\n\u00100\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b1\u00102J#\u00105\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u00103\u001a\u00020'2\u0006\u00104\u001a\u00028\u0000¢\u0006\u0004\b5\u00106J\u001d\u00107\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u00103\u001a\u00020'¢\u0006\u0004\b7\u00108J\u001b\u00109\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u00103\u001a\u00020'¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0017H\u0000¢\u0006\u0004\b:\u0010$J\u0006\u0010;\u001a\u00020\u0017J\b\u0010<\u001a\u00020'H\u0016J\r\u0010=\u001a\u00060'j\u0002`(HÆ\u0003J\t\u0010?\u001a\u00020>HÆ\u0003J\u0010\u0010@\u001a\u00020%HÀ\u0003¢\u0006\u0004\b@\u0010AJ+\u0010E\u001a\u00020\u00002\f\b\u0002\u0010B\u001a\u00060'j\u0002`(2\b\b\u0002\u0010C\u001a\u00020>2\b\b\u0002\u0010D\u001a\u00020%HÆ\u0001J\t\u0010G\u001a\u00020FHÖ\u0001J\u0013\u0010I\u001a\u00020>2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010O\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010V\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010Z\u001a\u0012\u0012\u0004\u0012\u00020+0Wj\b\u0012\u0004\u0012\u00020+`X8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010YR\u001b\u0010B\u001a\u00060'j\u0002`(8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010C\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b;\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010D\u001a\u00020%8\u0000X\u0004¢\u0006\f\n\u0004\b=\u0010b\u001a\u0004\bc\u0010A¨\u0006f"}, d2 = {"Lorg/koin/core/scope/Scope;", "", "T", "Lup/a;", "qualifier", "Lkotlin/Function0;", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Lkotlin/p;", "P", "v", "(Lup/a;Lgm/a;)Ljava/lang/Object;", "F", "Lkotlin/reflect/d;", "clazz", "X", "(Lup/a;Lkotlin/reflect/d;Lgm/a;)Ljava/lang/Object;", "Lorg/koin/core/definition/BeanDefinition;", "o", "instance", "", "secondaryTypes", "Lkotlin/d1;", "l", "(Ljava/lang/Object;Lup/a;Ljava/util/List;)V", "y", "S", "b", "(Lgm/a;)Ljava/lang/Object;", "t", "(Lkotlin/reflect/d;Lup/a;Lgm/a;)Ljava/lang/Object;", "Ljava/lang/Class;", "s", "(Ljava/lang/Class;Lup/a;Lgm/a;)Ljava/lang/Object;", "k", "()V", "Lorg/koin/core/Koin;", "C", "", "Lorg/koin/core/scope/ScopeID;", "scopeID", "K", "Lorg/koin/core/scope/a;", "callback", "W", "z", "primaryType", "secondaryType", "c", "(Lkotlin/reflect/d;Lkotlin/reflect/d;Lgm/a;)Ljava/lang/Object;", "key", "defaultValue", "I", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "J", "(Ljava/lang/String;)Ljava/lang/Object;", "H", "n", "e", "toString", "f", "", "g", "h", "()Lorg/koin/core/Koin;", "id", "isRoot", "_koin", "i", "", "hashCode", "other", "equals", "Lvp/a;", "a", "Lvp/a;", "A", "()Lvp/a;", "beanRegistry", "Lorg/koin/core/scope/b;", "Lorg/koin/core/scope/b;", "L", "()Lorg/koin/core/scope/b;", "Y", "(Lorg/koin/core/scope/b;)V", "scopeDefinition", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "callbacks", "d", "Ljava/lang/String;", "B", "()Ljava/lang/String;", "Z", "V", "()Z", "Lorg/koin/core/Koin;", "M", "<init>", "(Ljava/lang/String;ZLorg/koin/core/Koin;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class Scope {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f103521a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private b f103522b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<a> f103523c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f103524d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f103525e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Koin f103526f;

    public Scope(@NotNull String str, boolean z10, @NotNull Koin koin) {
        f0.q(str, "id");
        f0.q(koin, "_koin");
        this.f103524d = str;
        this.f103525e = z10;
        this.f103526f = koin;
        this.f103521a = new a();
        this.f103523c = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Scope(String str, boolean z10, Koin koin, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? false : z10, koin);
    }

    @JvmOverloads
    private final <T> T D() {
        return G(this, (up.a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> T E(up.a aVar) {
        return G(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> T F(up.a aVar, gm.a<tp.a> aVar2) {
        Class<Object> cls = Object.class;
        try {
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            return t(n0.d(cls), aVar, aVar2);
        } catch (Exception unused) {
            b b10 = KoinApplication.f103498c.b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't get instance for ");
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            sb2.append(xp.a.a(n0.d(cls)));
            b10.b(sb2.toString());
            return null;
        }
    }

    @JvmOverloads
    static /* synthetic */ Object G(Scope scope, up.a aVar, gm.a aVar2, int i10, Object obj) {
        Class<Object> cls = Object.class;
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        try {
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            return scope.t(n0.d(cls), aVar, aVar2);
        } catch (Exception unused) {
            b b10 = KoinApplication.f103498c.b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't get instance for ");
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            sb2.append(xp.a.a(n0.d(cls)));
            b10.b(sb2.toString());
            return null;
        }
    }

    @JvmOverloads
    private final <T> p<T> N() {
        return Q(this, (up.a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> O(up.a aVar) {
        return Q(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> P(up.a aVar, gm.a<tp.a> aVar2) {
        f0.w();
        return r.a(new Scope$inject$1(this, aVar, aVar2));
    }

    @JvmOverloads
    static /* synthetic */ p Q(Scope scope, up.a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        f0.w();
        return r.a(new Scope$inject$1(scope, aVar, aVar2));
    }

    @JvmOverloads
    private final <T> p<T> R() {
        return U(this, (up.a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> S(up.a aVar) {
        return U(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> p<T> T(up.a aVar, gm.a<tp.a> aVar2) {
        f0.w();
        return r.a(new Scope$injectOrNull$1(this, aVar, aVar2));
    }

    @JvmOverloads
    static /* synthetic */ p U(Scope scope, up.a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        f0.w();
        return r.a(new Scope$injectOrNull$1(scope, aVar, aVar2));
    }

    /* access modifiers changed from: private */
    public final <T> T X(up.a aVar, d<?> dVar, gm.a<tp.a> aVar2) {
        return o(aVar, dVar).o(new c(this.f103526f, this, aVar2));
    }

    private final <S, P> S b(gm.a<tp.a> aVar) {
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return c(n0.d(cls), d10, aVar);
    }

    static /* synthetic */ Object d(Scope scope, gm.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return scope.c(n0.d(cls), d10, aVar);
    }

    @NotNull
    public static /* synthetic */ Scope j(Scope scope, String str, boolean z10, Koin koin, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = scope.f103524d;
        }
        if ((i10 & 2) != 0) {
            z10 = scope.f103525e;
        }
        if ((i10 & 4) != 0) {
            koin = scope.f103526f;
        }
        return scope.i(str, z10, koin);
    }

    private final <T> void l(T t10, up.a aVar, List<? extends d<?>> list) {
        gm.p scope$declare$definition$2;
        Kind kind;
        BeanDefinition beanDefinition;
        Class<Object> cls = Object.class;
        up.a aVar2 = null;
        if (V()) {
            org.koin.core.definition.c cVar = org.koin.core.definition.c.f103513a;
            scope$declare$definition$2 = new Scope$declare$definition$1(t10);
            kind = Kind.Single;
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            beanDefinition = new BeanDefinition(aVar, (up.a) null, n0.d(cls));
        } else {
            org.koin.core.definition.c cVar2 = org.koin.core.definition.c.f103513a;
            b L = L();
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
        A().t(beanDefinition);
    }

    static /* synthetic */ void m(Scope scope, Object obj, up.a aVar, List list, int i10, Object obj2) {
        gm.p scope$declare$definition$2;
        Kind kind;
        BeanDefinition beanDefinition;
        up.a aVar2 = null;
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        Class<Object> cls = Object.class;
        if (scope.V()) {
            org.koin.core.definition.c cVar = org.koin.core.definition.c.f103513a;
            scope$declare$definition$2 = new Scope$declare$definition$1(obj);
            kind = Kind.Single;
            f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
            beanDefinition = new BeanDefinition(aVar, (up.a) null, n0.d(cls));
        } else {
            org.koin.core.definition.c cVar2 = org.koin.core.definition.c.f103513a;
            b L = scope.L();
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
        scope.A().t(beanDefinition);
    }

    private final BeanDefinition<?> o(up.a aVar, d<?> dVar) {
        BeanDefinition<?> e10 = this.f103521a.e(aVar, dVar);
        if (e10 != null) {
            return e10;
        }
        if (!this.f103525e) {
            return this.f103526f.y().o(aVar, dVar);
        }
        throw new NoBeanDefFoundException("No definition found for '" + xp.a.a(dVar) + "' has been found. Check your module definitions.");
    }

    @JvmOverloads
    private final <T> T p() {
        return x(this, (up.a) null, (gm.a) null, 3, (Object) null);
    }

    @JvmOverloads
    private final <T> T u(up.a aVar) {
        return x(this, aVar, (gm.a) null, 2, (Object) null);
    }

    @JvmOverloads
    private final <T> T v(up.a aVar, gm.a<tp.a> aVar2) {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return t(n0.d(Object.class), aVar, aVar2);
    }

    @JvmOverloads
    public static /* synthetic */ Object w(Scope scope, Class cls, up.a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        return scope.s(cls, aVar, aVar2);
    }

    @JvmOverloads
    static /* synthetic */ Object x(Scope scope, up.a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return scope.t(n0.d(Object.class), aVar, aVar2);
    }

    private final <T> List<T> y() {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return z(n0.d(Object.class));
    }

    @NotNull
    public final a A() {
        return this.f103521a;
    }

    @NotNull
    public final String B() {
        return this.f103524d;
    }

    @NotNull
    public final Koin C() {
        return this.f103526f;
    }

    public final <T> T H(@NotNull String str) {
        f0.q(str, "key");
        T v10 = this.f103526f.v(str);
        if (v10 != null) {
            return v10;
        }
        throw new MissingPropertyException("Property '" + str + "' not found");
    }

    public final <T> T I(@NotNull String str, T t10) {
        f0.q(str, "key");
        return this.f103526f.w(str, t10);
    }

    @Nullable
    public final <T> T J(@NotNull String str) {
        f0.q(str, "key");
        return this.f103526f.v(str);
    }

    @NotNull
    public final Scope K(@NotNull String str) {
        f0.q(str, "scopeID");
        return C().z(str);
    }

    @Nullable
    public final b L() {
        return this.f103522b;
    }

    @NotNull
    public final Koin M() {
        return this.f103526f;
    }

    public final boolean V() {
        return this.f103525e;
    }

    public final void W(@NotNull a aVar) {
        f0.q(aVar, "callback");
        this.f103523c.add(aVar);
    }

    public final void Y(@Nullable b bVar) {
        this.f103522b = bVar;
    }

    public final <S> S c(@NotNull d<?> dVar, @NotNull d<?> dVar2, @Nullable gm.a<tp.a> aVar) {
        boolean z10;
        f0.q(dVar, "primaryType");
        f0.q(dVar2, "secondaryType");
        for (BeanDefinition beanDefinition : this.f103521a.j()) {
            if (!f0.g(beanDefinition.i(), dVar) || !beanDefinition.m().contains(dVar2)) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                rp.a d10 = beanDefinition.d();
                if (d10 == null) {
                    f0.L();
                }
                return d10.c(new c(C(), this, aVar));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void e() {
        synchronized (this) {
            KoinApplication.a aVar = KoinApplication.f103498c;
            if (aVar.b().e(Level.DEBUG)) {
                b b10 = aVar.b();
                b10.d("closing scope:'" + this.f103524d + '\'');
            }
            for (a a10 : this.f103523c) {
                a10.a(this);
            }
            this.f103523c.clear();
            b bVar = this.f103522b;
            if (bVar != null) {
                bVar.f(this);
            }
            this.f103521a.b();
            this.f103526f.j(this.f103524d);
            d1 d1Var = d1.f92397a;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof Scope) {
                Scope scope = (Scope) obj;
                if (f0.g(this.f103524d, scope.f103524d)) {
                    if (!(this.f103525e == scope.f103525e) || !f0.g(this.f103526f, scope.f103526f)) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        return this.f103524d;
    }

    public final boolean g() {
        return this.f103525e;
    }

    @NotNull
    public final Koin h() {
        return this.f103526f;
    }

    public int hashCode() {
        String str = this.f103524d;
        int i10 = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z10 = this.f103525e;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode + (z10 ? 1 : 0)) * 31;
        Koin koin = this.f103526f;
        if (koin != null) {
            i10 = koin.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final Scope i(@NotNull String str, boolean z10, @NotNull Koin koin) {
        f0.q(str, "id");
        f0.q(koin, "_koin");
        return new Scope(str, z10, koin);
    }

    public final void k() {
        if (this.f103525e) {
            Set<BeanDefinition<?>> d10 = this.f103521a.d();
            if (!d10.isEmpty()) {
                for (BeanDefinition o10 : d10) {
                    o10.o(new c(this.f103526f, this, (gm.a) null, 4, (u) null));
                }
            }
        }
    }

    public final void n() {
        HashSet<BeanDefinition<?>> d10;
        b bVar = this.f103522b;
        if (bVar != null && (d10 = bVar.d()) != null) {
            for (BeanDefinition beanDefinition : d10) {
                this.f103521a.t(beanDefinition);
                beanDefinition.b();
            }
        }
    }

    @JvmOverloads
    public final <T> T q(@NotNull Class<?> cls) {
        return w(this, cls, (up.a) null, (gm.a) null, 6, (Object) null);
    }

    @JvmOverloads
    public final <T> T r(@NotNull Class<?> cls, @Nullable up.a aVar) {
        return w(this, cls, aVar, (gm.a) null, 4, (Object) null);
    }

    @JvmOverloads
    public final <T> T s(@NotNull Class<?> cls, @Nullable up.a aVar, @Nullable gm.a<tp.a> aVar2) {
        f0.q(cls, "clazz");
        synchronized (this) {
            d<?> i10 = fm.a.i(cls);
            KoinApplication.a aVar3 = KoinApplication.f103498c;
            if (aVar3.b().e(Level.DEBUG)) {
                b b10 = aVar3.b();
                b10.a("+- get '" + xp.a.a(i10) + '\'');
                Pair a10 = wp.a.a(new Scope$get$$inlined$synchronized$lambda$2(i10, this, cls, aVar, aVar2));
                T component1 = a10.component1();
                double doubleValue = ((Number) a10.component2()).doubleValue();
                b b11 = aVar3.b();
                b11.a("+- got '" + xp.a.a(i10) + "' in " + doubleValue + " ms");
                return component1;
            }
            T X = X(aVar, i10, aVar2);
            return X;
        }
    }

    public final <T> T t(@NotNull d<?> dVar, @Nullable up.a aVar, @Nullable gm.a<tp.a> aVar2) {
        f0.q(dVar, "clazz");
        synchronized (this) {
            KoinApplication.a aVar3 = KoinApplication.f103498c;
            if (aVar3.b().e(Level.DEBUG)) {
                b b10 = aVar3.b();
                b10.a("+- get '" + xp.a.a(dVar) + '\'');
                Pair a10 = wp.a.a(new Scope$get$$inlined$synchronized$lambda$1(this, dVar, aVar, aVar2));
                T component1 = a10.component1();
                double doubleValue = ((Number) a10.component2()).doubleValue();
                b b11 = aVar3.b();
                b11.a("+- got '" + xp.a.a(dVar) + "' in " + doubleValue + " ms");
                return component1;
            }
            T X = X(aVar, dVar, aVar2);
            return X;
        }
    }

    @NotNull
    public String toString() {
        b bVar = this.f103522b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(",set:'");
        sb2.append(bVar != null ? bVar.e() : null);
        sb2.append('\'');
        String sb3 = sb2.toString();
        return "Scope[id:'" + this.f103524d + '\'' + sb3 + ']';
    }

    @NotNull
    public final <T> List<T> z(@NotNull d<?> dVar) {
        f0.q(dVar, "clazz");
        Iterable<BeanDefinition> l10 = this.f103521a.l(dVar);
        ArrayList arrayList = new ArrayList(v.Z(l10, 10));
        for (BeanDefinition d10 : l10) {
            rp.a d11 = d10.d();
            if (d11 == null) {
                f0.L();
            }
            arrayList.add(d11.c(new c(this.f103526f, this, (gm.a) null, 4, (u) null)));
        }
        return arrayList;
    }
}
