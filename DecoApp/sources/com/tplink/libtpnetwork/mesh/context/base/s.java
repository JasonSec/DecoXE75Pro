package com.tplink.libtpnetwork.mesh.context.base;

import com.tplink.apps.network.repo.f;
import com.tplink.libtpnetwork.mesh.context.c;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R0\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\bj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpnetwork/mesh/context/base/s;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "context", "Lcom/tplink/apps/network/repo/f;", "b", "Lkotlin/d1;", "a", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "map", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final s f56181a = new s();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap<c, f> f56182b = new HashMap<>();

    private s() {
    }

    @JvmStatic
    public static final void a(@Nullable c cVar) {
        if (cVar != null) {
            f remove = f56182b.remove(cVar);
        }
    }

    @JvmStatic
    @NotNull
    public static final f b(@NotNull c cVar) {
        f0.p(cVar, "context");
        HashMap<c, f> hashMap = f56182b;
        f fVar = hashMap.get(cVar);
        if (fVar != null) {
            return fVar;
        }
        MeshNetworkCacheStore meshNetworkCacheStore = new MeshNetworkCacheStore(cVar);
        hashMap.put(cVar, meshNetworkCacheStore);
        return meshNetworkCacheStore;
    }
}
