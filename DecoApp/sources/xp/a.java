package xp;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\u001a\u000e\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0002\"$\u0010\u0006\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0005¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/d;", "", "a", "b", "", "Ljava/util/Map;", "classNames", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<d<?>, String> f104482a = new ConcurrentHashMap();

    @NotNull
    public static final String a(@NotNull d<?> dVar) {
        f0.q(dVar, "$this$getFullName");
        String str = f104482a.get(dVar);
        return str != null ? str : b(dVar);
    }

    private static final String b(@NotNull d<?> dVar) {
        String name = fm.a.e(dVar).getName();
        Map<d<?>, String> map = f104482a;
        f0.h(name, "name");
        map.put(dVar, name);
        return name;
    }
}
