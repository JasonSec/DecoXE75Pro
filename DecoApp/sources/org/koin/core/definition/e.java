package org.koin.core.definition;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.error.MissingPropertyException;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002HÂ\u0003J&\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016¨\u0006\u0019"}, d2 = {"Lorg/koin/core/definition/e;", "", "", "", "a", "T", "key", "value", "Lkotlin/d1;", "f", "(Ljava/lang/String;Ljava/lang/Object;)V", "e", "(Ljava/lang/String;)Ljava/lang/Object;", "d", "data", "b", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/Map;", "<init>", "(Ljava/util/Map;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f103516a;

    public e() {
        this((Map) null, 1, (u) null);
    }

    public e(@NotNull Map<String, Object> map) {
        f0.q(map, "data");
        this.f103516a = map;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Map map, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ConcurrentHashMap() : map);
    }

    private final Map<String, Object> a() {
        return this.f103516a;
    }

    @NotNull
    public static /* synthetic */ e c(e eVar, Map<String, Object> map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = eVar.f103516a;
        }
        return eVar.b(map);
    }

    @NotNull
    public final e b(@NotNull Map<String, Object> map) {
        f0.q(map, "data");
        return new e(map);
    }

    public final <T> T d(@NotNull String str) {
        f0.q(str, "key");
        T t10 = this.f103516a.get(str);
        if (!(t10 instanceof Object)) {
            t10 = null;
        }
        if (t10 != null) {
            return t10;
        }
        throw new MissingPropertyException("missing property for '" + str + '\'');
    }

    @Nullable
    public final <T> T e(@NotNull String str) {
        f0.q(str, "key");
        T t10 = this.f103516a.get(str);
        if (!(t10 instanceof Object)) {
            return null;
        }
        return t10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof e) && f0.g(this.f103516a, ((e) obj).f103516a);
        }
        return true;
    }

    public final <T> void f(@NotNull String str, T t10) {
        f0.q(str, "key");
        Map<String, Object> map = this.f103516a;
        if (t10 != null) {
            map.put(str, t10);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Any");
    }

    public int hashCode() {
        Map<String, Object> map = this.f103516a;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "Properties(data=" + this.f103516a + ")";
    }
}
