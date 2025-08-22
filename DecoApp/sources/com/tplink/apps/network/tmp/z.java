package com.tplink.apps.network.tmp;

import com.tplink.tmp.transport.a;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/network/tmp/z;", "", "Lcom/tplink/apps/network/tmp/v;", "context", "Lcom/tplink/apps/network/tmp/AppClient;", "b", "c", "Lkotlin/d1;", "a", "", "Ljava/util/Map;", "APP_CLIENT_POOL", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class z {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final z f45002a = new z();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<v, AppClient> f45003b = new HashMap();

    private z() {
    }

    @JvmStatic
    public static final void a(@Nullable v vVar) {
        if (vVar != null) {
            f45003b.remove(vVar);
        }
    }

    private final AppClient b(v vVar) {
        AppClient appClient = new AppClient(vVar.getClientId(), vVar.b(), vVar.e(), (a) null, vVar.f(), vVar.d());
        f45003b.put(vVar, appClient);
        return appClient;
    }

    @JvmStatic
    @NotNull
    public static final AppClient c(@NotNull v vVar) {
        f0.p(vVar, "context");
        AppClient appClient = f45003b.get(vVar);
        return appClient == null ? f45002a.b(vVar) : appClient;
    }
}
