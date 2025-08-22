package kotlin.collections;

import com.tplink.tpm5.component.analysis.a;
import gm.l;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B>\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0015\u0012!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00010\u001b¢\u0006\u0004\b/\u00100J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00028\u00012\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00158\u0016X\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R/\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00010\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\b8VX\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000$8VX\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010(8VX\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R&\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010,0$8VX\u0004¢\u0006\u0006\u001a\u0004\b-\u0010&¨\u00061"}, d2 = {"Lkotlin/collections/q0;", "K", "V", "Lkotlin/collections/p0;", "", "other", "", "equals", "", "hashCode", "", "toString", "isEmpty", "key", "containsKey", "(Ljava/lang/Object;)Z", "value", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "i", "", "a", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "map", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "b", "Lgm/l;", "default", "e", "()I", "size", "", "d", "()Ljava/util/Set;", "keys", "", "f", "()Ljava/util/Collection;", "values", "", "c", "entries", "<init>", "(Ljava/util/Map;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class q0<K, V> implements p0<K, V> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<K, V> f92332a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l<K, V> f92333b;

    public q0(@NotNull Map<K, ? extends V> map, @NotNull l<? super K, ? extends V> lVar) {
        f0.p(map, a.c.f59462w);
        f0.p(lVar, "default");
        this.f92332a = map;
        this.f92333b = lVar;
    }

    @NotNull
    public Set<Map.Entry<K, V>> c() {
        return getMap().entrySet();
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean containsKey(Object obj) {
        return getMap().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return getMap().containsValue(obj);
    }

    @NotNull
    public Set<K> d() {
        return getMap().keySet();
    }

    public int e() {
        return getMap().size();
    }

    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return c();
    }

    public boolean equals(@Nullable Object obj) {
        return getMap().equals(obj);
    }

    @NotNull
    public Collection<V> f() {
        return getMap().values();
    }

    @Nullable
    public V get(Object obj) {
        return getMap().get(obj);
    }

    @NotNull
    public Map<K, V> getMap() {
        return this.f92332a;
    }

    public int hashCode() {
        return getMap().hashCode();
    }

    public V i(K k10) {
        Map map = getMap();
        V v10 = map.get(k10);
        return (v10 != null || map.containsKey(k10)) ? v10 : this.f92333b.invoke(k10);
    }

    public boolean isEmpty() {
        return getMap().isEmpty();
    }

    public final /* bridge */ Set<K> keySet() {
        return d();
    }

    public V put(K k10, V v10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ int size() {
        return e();
    }

    @NotNull
    public String toString() {
        return getMap().toString();
    }

    public final /* bridge */ Collection<V> values() {
        return f();
    }
}
