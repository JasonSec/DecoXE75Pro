package org.koin.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;
import sp.b;
import sp.d;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b%\u0010\bJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u000f\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\nJ\u001a\u0010\u000f\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fJ\u0010\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\u0000J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013J\u0012\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007J\u0006\u0010\u0019\u001a\u00020\u0000J\u0006\u0010\u001a\u001a\u00020\u0005J!\u0010\u001c\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u001b\"\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\nR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lorg/koin/core/KoinApplication;", "", "", "Lorg/koin/core/module/a;", "modules", "Lkotlin/d1;", "l", "k", "()V", "o", "", "n", "", "", "values", "s", "fileName", "h", "g", "Lsp/b;", "logger", "m", "Lorg/koin/core/logger/Level;", "level", "q", "f", "d", "", "u", "([Lorg/koin/core/module/a;)Lorg/koin/core/KoinApplication;", "t", "Lorg/koin/core/Koin;", "a", "Lorg/koin/core/Koin;", "j", "()Lorg/koin/core/Koin;", "koin", "<init>", "c", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class KoinApplication {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static b f103497b = new sp.a();

    /* renamed from: c  reason: collision with root package name */
    public static final a f103498c = new a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Koin f103499a;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lorg/koin/core/KoinApplication$a;", "", "Lorg/koin/core/KoinApplication;", "a", "Lsp/b;", "logger", "Lsp/b;", "b", "()Lsp/b;", "c", "(Lsp/b;)V", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final KoinApplication a() {
            KoinApplication koinApplication = new KoinApplication((u) null);
            koinApplication.k();
            return koinApplication;
        }

        @NotNull
        public final b b() {
            return KoinApplication.f103497b;
        }

        public final void c(@NotNull b bVar) {
            f0.q(bVar, "<set-?>");
            KoinApplication.f103497b = bVar;
        }
    }

    private KoinApplication() {
        this.f103499a = new Koin();
    }

    public /* synthetic */ KoinApplication(u uVar) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final KoinApplication e() {
        return f103498c.a();
    }

    @NotNull
    public static /* synthetic */ KoinApplication i(KoinApplication koinApplication, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "/koin.properties";
        }
        return koinApplication.h(str);
    }

    /* access modifiers changed from: private */
    public final void l(Iterable<org.koin.core.module.a> iterable) {
        this.f103499a.y().A().m(iterable);
        this.f103499a.B().l(iterable);
    }

    @NotNull
    @JvmOverloads
    public static /* synthetic */ KoinApplication r(KoinApplication koinApplication, Level level, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            level = Level.INFO;
        }
        return koinApplication.q(level);
    }

    public final void d() {
        synchronized (this) {
            this.f103499a.e();
            if (f103497b.e(Level.INFO)) {
                f103497b.d("stopped");
            }
            d1 d1Var = d1.f92397a;
        }
    }

    @NotNull
    public final KoinApplication f() {
        if (f103497b.e(Level.DEBUG)) {
            double b10 = wp.a.b(new KoinApplication$createEagerInstances$duration$1(this));
            b bVar = f103497b;
            bVar.a("instances started in " + b10 + " ms");
        } else {
            this.f103499a.f();
        }
        return this;
    }

    @NotNull
    public final KoinApplication g() {
        this.f103499a.x().c();
        return this;
    }

    @NotNull
    public final KoinApplication h(@NotNull String str) {
        f0.q(str, "fileName");
        this.f103499a.x().d(str);
        return this;
    }

    @NotNull
    public final Koin j() {
        return this.f103499a;
    }

    public final void k() {
        this.f103499a.B().k(this.f103499a);
    }

    @NotNull
    public final KoinApplication m(@NotNull b bVar) {
        f0.q(bVar, "logger");
        f103497b = bVar;
        return this;
    }

    @NotNull
    public final KoinApplication n(@NotNull List<org.koin.core.module.a> list) {
        f0.q(list, "modules");
        if (f103497b.e(Level.INFO)) {
            double b10 = wp.a.b(new KoinApplication$modules$duration$1(this, list));
            int size = this.f103499a.y().A().j().size();
            Iterable<org.koin.core.scope.b> j10 = this.f103499a.B().j();
            ArrayList arrayList = new ArrayList(v.Z(j10, 10));
            for (org.koin.core.scope.b d10 : j10) {
                arrayList.add(Integer.valueOf(d10.d().size()));
            }
            int x52 = size + CollectionsKt___CollectionsKt.x5(arrayList);
            b bVar = f103497b;
            bVar.d("total " + x52 + " registered definitions");
            b bVar2 = f103497b;
            bVar2.d("load modules in " + b10 + " ms");
        } else {
            l(list);
        }
        return this;
    }

    @NotNull
    public final KoinApplication o(@NotNull org.koin.core.module.a aVar) {
        f0.q(aVar, "modules");
        return n(u.l(aVar));
    }

    @NotNull
    @JvmOverloads
    public final KoinApplication p() {
        return r(this, (Level) null, 1, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final KoinApplication q(@NotNull Level level) {
        f0.q(level, "level");
        return m(new d(level));
    }

    @NotNull
    public final KoinApplication s(@NotNull Map<String, ? extends Object> map) {
        f0.q(map, com.tplink.tpresourceupdate.b.f79973j);
        this.f103499a.x().f(map);
        return this;
    }

    @NotNull
    public final KoinApplication t(@NotNull List<org.koin.core.module.a> list) {
        f0.q(list, "modules");
        Iterable iterable = list;
        this.f103499a.y().A().C(iterable);
        this.f103499a.B().q(iterable);
        return this;
    }

    @NotNull
    public final KoinApplication u(@NotNull org.koin.core.module.a... aVarArr) {
        f0.q(aVarArr, "modules");
        return t(ArraysKt___ArraysKt.kz(aVarArr));
    }
}
