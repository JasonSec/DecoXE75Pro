package com.tplink.libtpnetwork.persistence.datastore;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.a;
import androidx.datastore.preferences.core.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\" \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/persistence/datastore/o;", "sharedPrefs", "Landroidx/datastore/preferences/core/a;", "currentData", "b", "", "", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "MIGRATE_ALL_KEYS", "libtpnetwork_distRelease"}, k = 2, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f56915a = new LinkedHashSet();

    @NotNull
    public static final Set<String> a() {
        return f56915a;
    }

    @NotNull
    public static final a b(@NotNull o oVar, @NotNull a aVar) {
        a.C0089a g10;
        f0.p(oVar, "sharedPrefs");
        f0.p(aVar, "currentData");
        Set<a.C0089a<?>> keySet = aVar.a().keySet();
        ArrayList arrayList = new ArrayList(v.Z(keySet, 10));
        for (a.C0089a a10 : keySet) {
            arrayList.add(a10.a());
        }
        Map<String, Object> c10 = oVar.c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : c10.entrySet()) {
            if (!CollectionsKt___CollectionsKt.R1(arrayList, (String) next.getKey())) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        MutablePreferences d10 = aVar.d();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str != null) {
                if (value instanceof Boolean) {
                    g10 = c.a(str);
                } else if (value instanceof Float) {
                    g10 = c.c(str);
                } else if (value instanceof Integer) {
                    g10 = c.d(str);
                } else if (value instanceof Long) {
                    g10 = c.e(str);
                } else if (value instanceof String) {
                    g10 = c.f(str);
                } else if (value instanceof Set) {
                    g10 = c.g(str);
                    f0.n(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    value = (Set) value;
                }
                d10.o(g10, value);
            }
        }
        return d10.e();
    }
}
