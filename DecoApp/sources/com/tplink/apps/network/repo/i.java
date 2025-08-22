package com.tplink.apps.network.repo;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002J\u0017\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\t\u001a\u00020\u0006R8\u0010\r\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\nj\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004`\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/repo/i;", "", "", "key", "Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "repository", "Lkotlin/d1;", "c", "b", "a", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "map", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, TmpNetworkBaseRepository<?>> f44688a = new HashMap<>();

    public final void a() {
        for (TmpNetworkBaseRepository<?> clearInternal$tmp_release : this.f44688a.values()) {
            clearInternal$tmp_release.clearInternal$tmp_release();
        }
        this.f44688a.clear();
    }

    @Nullable
    public final TmpNetworkBaseRepository<?> b(@NotNull String str) {
        f0.p(str, "key");
        return this.f44688a.get(str);
    }

    public final void c(@NotNull String str, @NotNull TmpNetworkBaseRepository<?> tmpNetworkBaseRepository) {
        f0.p(str, "key");
        f0.p(tmpNetworkBaseRepository, "repository");
        this.f44688a.put(str, tmpNetworkBaseRepository);
    }
}
