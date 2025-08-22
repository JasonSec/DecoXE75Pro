package com.tplink.apps.network.repo;

import com.tplink.apps.network.repo.g;
import com.tplink.apps.network.tmp.v;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J?\u0010\u000b\u001a\u00028\u0001\"\b\b\u0000\u0010\u0006*\u00020\u0002\"\u000e\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0003\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/network/repo/h;", "", "Lcom/tplink/apps/network/tmp/v;", "meshNetworkContext", "Lcom/tplink/apps/network/repo/g;", "c", "P", "Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "T", "Ljava/lang/Class;", "repositoryClass", "a", "(Lcom/tplink/apps/network/tmp/v;Ljava/lang/Class;)Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "Lkotlin/d1;", "b", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h f44687a = new h();

    private h() {
    }

    @JvmStatic
    @NotNull
    public static final <P extends v, T extends TmpNetworkBaseRepository<P>> T a(@NotNull P p10, @NotNull Class<T> cls) {
        f0.p(p10, "meshNetworkContext");
        f0.p(cls, "repositoryClass");
        return c(p10).a(p10, cls);
    }

    @JvmStatic
    public static final void b(@Nullable v vVar) {
        if (vVar instanceof j) {
            ((j) vVar).a().a();
        }
        a.f44675b.a(vVar);
    }

    @JvmStatic
    @NotNull
    public static final g c(@NotNull v vVar) {
        f0.p(vVar, "meshNetworkContext");
        return new g(new g.c(), k.f44689a.a(vVar));
    }
}
