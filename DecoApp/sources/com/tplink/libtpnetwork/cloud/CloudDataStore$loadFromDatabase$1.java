package com.tplink.libtpnetwork.cloud;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import md.b;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "Lmd/b;", "entity", "kotlin.jvm.PlatformType", "a", "(Lmd/b;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
final class CloudDataStore$loadFromDatabase$1 extends Lambda implements l<b, R> {
    final /* synthetic */ Class<R> $resultTypeClass;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CloudDataStore$loadFromDatabase$1(Class<R> cls) {
        super(1);
        this.$resultTypeClass = cls;
    }

    /* renamed from: a */
    public final R invoke(@NotNull b bVar) {
        f0.p(bVar, "entity");
        return CloudDataStore.f55979h.n(bVar.b(), this.$resultTypeClass);
    }
}
