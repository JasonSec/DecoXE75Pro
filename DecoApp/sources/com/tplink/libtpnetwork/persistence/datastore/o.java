package com.tplink.libtpnetwork.persistence.datastore;

import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000bJ\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\rJ\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002J(\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010J\u0016\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u001c\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/persistence/datastore/o;", "", "", "key", "a", "", "b", "defValue", "d", "", "e", "", "f", "", "g", "h", "", "defValues", "j", "", "c", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "prefs", "Ljava/util/Set;", "keySet", "<init>", "(Landroid/content/SharedPreferences;Ljava/util/Set;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f56974a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f56975b;

    public o(@NotNull SharedPreferences sharedPreferences, @Nullable Set<String> set) {
        f0.p(sharedPreferences, "prefs");
        this.f56974a = sharedPreferences;
        this.f56975b = set;
    }

    private final String a(String str) {
        Set<String> set = this.f56975b;
        if (set == null || set.contains(str)) {
            return str;
        }
        throw new IllegalStateException(("Can't access key outside migration: " + str).toString());
    }

    public static /* synthetic */ String i(o oVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return oVar.h(str, str2);
    }

    public static /* synthetic */ Set k(o oVar, String str, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = null;
        }
        return oVar.j(str, set);
    }

    public final boolean b(@NotNull String str) {
        f0.p(str, "key");
        return this.f56974a.contains(a(str));
    }

    @NotNull
    public final Map<String, Object> c() {
        Map<String, ?> all = this.f56974a.getAll();
        f0.o(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : all.entrySet()) {
            String str = (String) next.getKey();
            Set<String> set = this.f56975b;
            if (set != null ? set.contains(str) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(t0.j(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = CollectionsKt___CollectionsKt.V5((Iterable) value);
            }
            linkedHashMap2.put(key, value);
        }
        return linkedHashMap2;
    }

    public final boolean d(@NotNull String str, boolean z10) {
        f0.p(str, "key");
        return this.f56974a.getBoolean(a(str), z10);
    }

    public final float e(@NotNull String str, float f10) {
        f0.p(str, "key");
        return this.f56974a.getFloat(a(str), f10);
    }

    public final int f(@NotNull String str, int i10) {
        f0.p(str, "key");
        return this.f56974a.getInt(a(str), i10);
    }

    public final long g(@NotNull String str, long j10) {
        f0.p(str, "key");
        return this.f56974a.getLong(a(str), j10);
    }

    @Nullable
    public final String h(@NotNull String str, @Nullable String str2) {
        f0.p(str, "key");
        return this.f56974a.getString(a(str), str2);
    }

    @Nullable
    public final Set<String> j(@NotNull String str, @Nullable Set<String> set) {
        f0.p(str, "key");
        Set<String> stringSet = this.f56974a.getStringSet(a(str), set);
        if (stringSet != null) {
            return CollectionsKt___CollectionsKt.U5(stringSet);
        }
        return null;
    }
}
