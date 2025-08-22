package com.tplink.libtpnetwork.mesh.context.base;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import md.c;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Q", "Lmd/c;", "networkModuleEntity", "kotlin.jvm.PlatformType", "a", "(Lmd/c;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
final class MeshNetworkCacheStore$loadSpecificModuleExtrasInfo$1 extends Lambda implements l<c, Q> {
    final /* synthetic */ Class<Q> $resultTypeClass;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshNetworkCacheStore$loadSpecificModuleExtrasInfo$1(Class<Q> cls) {
        super(1);
        this.$resultTypeClass = cls;
    }

    /* renamed from: a */
    public final Q invoke(@NotNull c cVar) {
        f0.p(cVar, "networkModuleEntity");
        return MeshNetworkCacheStore.f56148g.n(cVar.a(), this.$resultTypeClass);
    }
}
