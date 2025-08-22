package com.tplink.libtpnetwork.cloud;

import gm.l;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import md.b;
import org.jetbrains.annotations.NotNull;
import rd.a;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00028\u0000 \u0004*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"R", "Lmd/b;", "entity", "", "kotlin.jvm.PlatformType", "a", "(Lmd/b;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class CloudDataStore$loadListFromDatabase$3 extends Lambda implements l<b, List<? extends R>> {
    final /* synthetic */ Class<R> $resultTypeClass;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CloudDataStore$loadListFromDatabase$3(Class<R> cls) {
        super(1);
        this.$resultTypeClass = cls;
    }

    /* renamed from: a */
    public final List<R> invoke(@NotNull b bVar) {
        f0.p(bVar, "entity");
        return (List) CloudDataStore.f55979h.o(bVar.b(), new a(List.class, (Type[]) new Class[]{this.$resultTypeClass}, (Type) null));
    }
}
