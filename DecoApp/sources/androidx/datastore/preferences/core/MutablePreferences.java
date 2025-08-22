package androidx.datastore.preferences.core;

import androidx.datastore.preferences.core.a;
import com.tplink.tpm5.component.analysis.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0018\b\u0002\u0010*\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\u000e0&\u0012\b\b\u0002\u0010.\u001a\u00020\t¢\u0006\u0004\b/\u00100J\u000f\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0004J\u001d\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002J&\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0016J,\u0010\u0011\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\u00022\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0011\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0001H\u0002J\u0015\u0010\u0018\u001a\u00020\u00022\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002J\u0015\u0010\u0019\u001a\u00020\u00022\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J)\u0010\u001c\u001a\u00020\u00022\u001a\u0010\u001b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00160\u001a\"\u0006\u0012\u0002\b\u00030\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u001e\u0010\fJ\u0006\u0010\u001f\u001a\u00020\u0002J\u0013\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020$H\u0016R*\u0010*\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\u000e0&8\u0000X\u0004¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010,¨\u00061"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "Landroidx/datastore/preferences/core/a;", "Lkotlin/d1;", "f", "()V", "h", "T", "Landroidx/datastore/preferences/core/a$a;", "key", "", "b", "c", "(Landroidx/datastore/preferences/core/a$a;)Ljava/lang/Object;", "", "", "a", "value", "o", "(Landroidx/datastore/preferences/core/a$a;Ljava/lang/Object;)V", "p", "prefs", "l", "Landroidx/datastore/preferences/core/a$b;", "pair", "k", "j", "", "pairs", "m", "([Landroidx/datastore/preferences/core/a$b;)V", "n", "g", "other", "equals", "", "hashCode", "", "toString", "", "Ljava/util/Map;", "i", "()Ljava/util/Map;", "preferencesMap", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frozen", "startFrozen", "<init>", "(Ljava/util/Map;Z)V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class MutablePreferences extends a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<a.C0089a<?>, Object> f10423a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f10424b;

    public MutablePreferences() {
        this((Map) null, false, 3, (u) null);
    }

    public MutablePreferences(@NotNull Map<a.C0089a<?>, Object> map, boolean z10) {
        f0.p(map, "preferencesMap");
        this.f10423a = map;
        this.f10424b = new AtomicBoolean(z10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MutablePreferences(Map map, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    @NotNull
    public Map<a.C0089a<?>, Object> a() {
        Map<a.C0089a<?>, Object> unmodifiableMap = Collections.unmodifiableMap(this.f10423a);
        f0.o(unmodifiableMap, "unmodifiableMap(preferencesMap)");
        return unmodifiableMap;
    }

    public <T> boolean b(@NotNull a.C0089a<T> aVar) {
        f0.p(aVar, "key");
        return this.f10423a.containsKey(aVar);
    }

    @Nullable
    public <T> T c(@NotNull a.C0089a<T> aVar) {
        f0.p(aVar, "key");
        return this.f10423a.get(aVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof MutablePreferences) {
            return f0.g(this.f10423a, ((MutablePreferences) obj).f10423a);
        }
        return false;
    }

    public final void f() {
        if (!(!this.f10424b.get())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public final void g() {
        f();
        this.f10423a.clear();
    }

    public final void h() {
        this.f10424b.set(true);
    }

    public int hashCode() {
        return this.f10423a.hashCode();
    }

    @NotNull
    public final Map<a.C0089a<?>, Object> i() {
        return this.f10423a;
    }

    public final void j(@NotNull a.C0089a<?> aVar) {
        f0.p(aVar, "key");
        f();
        n(aVar);
    }

    public final void k(@NotNull a.b<?> bVar) {
        f0.p(bVar, a.c.I);
        f();
        m(bVar);
    }

    public final void l(@NotNull a aVar) {
        f0.p(aVar, "prefs");
        f();
        this.f10423a.putAll(aVar.a());
    }

    public final void m(@NotNull a.b<?>... bVarArr) {
        f0.p(bVarArr, "pairs");
        f();
        for (a.b<?> bVar : bVarArr) {
            p(bVar.a(), bVar.b());
        }
    }

    public final <T> T n(@NotNull a.C0089a<T> aVar) {
        f0.p(aVar, "key");
        f();
        return this.f10423a.remove(aVar);
    }

    public final <T> void o(@NotNull a.C0089a<T> aVar, T t10) {
        f0.p(aVar, "key");
        p(aVar, t10);
    }

    public final void p(@NotNull a.C0089a<?> aVar, @Nullable Object obj) {
        Map<a.C0089a<?>, Object> map;
        f0.p(aVar, "key");
        f();
        if (obj == null) {
            n(aVar);
            return;
        }
        if (obj instanceof Set) {
            map = this.f10423a;
            obj = Collections.unmodifiableSet(CollectionsKt___CollectionsKt.V5((Iterable) obj));
            f0.o(obj, "unmodifiableSet(value.toSet())");
        } else {
            map = this.f10423a;
        }
        map.put(aVar, obj);
    }

    @NotNull
    public String toString() {
        return CollectionsKt___CollectionsKt.h3(this.f10423a.entrySet(), ",\n", "{\n", "\n}", 0, (CharSequence) null, MutablePreferences$toString$1.f10425a, 24, (Object) null);
    }
}
