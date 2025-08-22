package com.tplink.apps.network.cloud;

import com.tplink.cloud.core.repository.b;
import com.tplink.cloud.repository.e;
import com.tplink.cloud.repository.g;
import com.tplink.cloud.repository.h;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J1\u0010\n\u001a\u00028\u0000\"\n\b\u0000\u0010\u0007*\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/c;", "", "Lmb/d;", "accountContext", "Lcom/tplink/cloud/core/repository/b;", "c", "Lcom/tplink/cloud/repository/e;", "T", "Ljava/lang/Class;", "repositoryClass", "a", "(Lmb/d;Ljava/lang/Class;)Lcom/tplink/cloud/repository/e;", "Lkotlin/d1;", "b", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f43828a = new c();

    private c() {
    }

    @JvmStatic
    public static final <T extends e> T a(@NotNull d dVar, @NotNull Class<T> cls) {
        f0.p(dVar, "accountContext");
        f0.p(cls, "repositoryClass");
        return (e) c(dVar).a(cls);
    }

    @JvmStatic
    public static final void b(@NotNull d dVar) {
        f0.p(dVar, "accountContext");
        if (dVar instanceof com.tplink.cloud.core.repository.d) {
            ((com.tplink.cloud.core.repository.d) dVar).a().a();
        }
        h.c(dVar);
    }

    @JvmStatic
    @NotNull
    public static final b c(@NotNull d dVar) {
        f0.p(dVar, "accountContext");
        return new b((b.a) new com.tplink.apps.network.cloud.basic.repo.b(dVar, AppCloudNetworkService.g()), g.a(dVar));
    }
}
