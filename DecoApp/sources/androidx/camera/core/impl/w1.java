package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

@RequiresApi(21)
public class w1 implements Config {
    protected static final Comparator<Config.a<?>> F;
    private static final w1 G;
    protected final TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> E;

    static {
        v1 v1Var = new v1();
        F = v1Var;
        G = new w1(new TreeMap(v1Var));
    }

    w1(TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap) {
        this.E = treeMap;
    }

    @NonNull
    public static w1 h0() {
        return G;
    }

    @NonNull
    public static w1 i0(@NonNull Config config) {
        if (w1.class.equals(config.getClass())) {
            return (w1) config;
        }
        TreeMap treeMap = new TreeMap(F);
        for (Config.a next : config.g()) {
            Set<Config.OptionPriority> h10 = config.h(next);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority next2 : h10) {
                arrayMap.put(next2, config.f(next, next2));
            }
            treeMap.put(next, arrayMap);
        }
        return new w1(treeMap);
    }

    @Nullable
    public <ValueT> ValueT c(@NonNull Config.a<ValueT> aVar) {
        Map map = this.E.get(aVar);
        if (map != null) {
            return map.get((Config.OptionPriority) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    public boolean d(@NonNull Config.a<?> aVar) {
        return this.E.containsKey(aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x001a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(@androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull androidx.camera.core.impl.Config.b r5) {
        /*
            r3 = this;
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            androidx.camera.core.impl.Config$a r0 = androidx.camera.core.impl.Config.a.a(r4, r0)
            java.util.TreeMap<androidx.camera.core.impl.Config$a<?>, java.util.Map<androidx.camera.core.impl.Config$OptionPriority, java.lang.Object>> r1 = r3.E
            java.util.SortedMap r0 = r1.tailMap(r0)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x003d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            androidx.camera.core.impl.Config$a r2 = (androidx.camera.core.impl.Config.a) r2
            java.lang.String r2 = r2.c()
            boolean r2 = r2.startsWith(r4)
            if (r2 != 0) goto L_0x0031
            goto L_0x003d
        L_0x0031:
            java.lang.Object r1 = r1.getKey()
            androidx.camera.core.impl.Config$a r1 = (androidx.camera.core.impl.Config.a) r1
            boolean r1 = r5.a(r1)
            if (r1 != 0) goto L_0x0014
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.w1.e(java.lang.String, androidx.camera.core.impl.Config$b):void");
    }

    @Nullable
    public <ValueT> ValueT f(@NonNull Config.a<ValueT> aVar, @NonNull Config.OptionPriority optionPriority) {
        Map map = this.E.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        } else if (map.containsKey(optionPriority)) {
            return map.get(optionPriority);
        } else {
            throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + optionPriority);
        }
    }

    @NonNull
    public Set<Config.a<?>> g() {
        return Collections.unmodifiableSet(this.E.keySet());
    }

    @NonNull
    public Set<Config.OptionPriority> h(@NonNull Config.a<?> aVar) {
        Map map = this.E.get(aVar);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Nullable
    public <ValueT> ValueT i(@NonNull Config.a<ValueT> aVar, @Nullable ValueT valuet) {
        try {
            return c(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @NonNull
    public Config.OptionPriority j(@NonNull Config.a<?> aVar) {
        Map map = this.E.get(aVar);
        if (map != null) {
            return (Config.OptionPriority) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }
}
