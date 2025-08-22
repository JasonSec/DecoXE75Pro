package com.tplink.libtpnetwork.mesh.context.base;

import gm.l;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import md.c;
import org.jetbrains.annotations.NotNull;
import rd.a;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00028\u0000 \u0004*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Q", "Lmd/c;", "networkModuleEntity", "", "kotlin.jvm.PlatformType", "a", "(Lmd/c;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class MeshNetworkCacheStore$loadSpecificModuleExtrasInfoList$1 extends Lambda implements l<c, List<? extends Q>> {
    final /* synthetic */ Class<Q> $resultTypeClass;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshNetworkCacheStore$loadSpecificModuleExtrasInfoList$1(Class<Q> cls) {
        super(1);
        this.$resultTypeClass = cls;
    }

    /* renamed from: a */
    public final List<Q> invoke(@NotNull c cVar) {
        f0.p(cVar, "networkModuleEntity");
        Class<List> cls = List.class;
        List list = (List) MeshNetworkCacheStore.f56148g.o(cVar.a(), new a(cls, (Type[]) new Class[]{this.$resultTypeClass}, (Type) null));
        ArrayList arrayList = new ArrayList(list.size());
        for (Object next : list) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
