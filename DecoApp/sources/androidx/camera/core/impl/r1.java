package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

@RequiresApi(21)
public final class r1 extends w1 implements q1 {
    @NonNull
    private static final Config.OptionPriority H = Config.OptionPriority.OPTIONAL;

    private r1(TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap) {
        super(treeMap);
    }

    @NonNull
    public static r1 k0() {
        return new r1(new TreeMap(w1.F));
    }

    @NonNull
    public static r1 l0(@NonNull Config config) {
        TreeMap treeMap = new TreeMap(w1.F);
        for (Config.a next : config.g()) {
            Set<Config.OptionPriority> h10 = config.h(next);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority next2 : h10) {
                arrayMap.put(next2, config.f(next, next2));
            }
            treeMap.put(next, arrayMap);
        }
        return new r1(treeMap);
    }

    @Nullable
    public <ValueT> ValueT C(@NonNull Config.a<ValueT> aVar) {
        return this.E.remove(aVar);
    }

    public <ValueT> void q(@NonNull Config.a<ValueT> aVar, @NonNull Config.OptionPriority optionPriority, @Nullable ValueT valuet) {
        Map map = this.E.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.E.put(aVar, arrayMap);
            arrayMap.put(optionPriority, valuet);
            return;
        }
        Config.OptionPriority optionPriority2 = (Config.OptionPriority) Collections.min(map.keySet());
        if (Objects.equals(map.get(optionPriority2), valuet) || !Config.E(optionPriority2, optionPriority)) {
            map.put(optionPriority, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + optionPriority2 + ")=" + map.get(optionPriority2) + ", conflicting (" + optionPriority + ")=" + valuet);
    }

    public <ValueT> void t(@NonNull Config.a<ValueT> aVar, @Nullable ValueT valuet) {
        q(aVar, H, valuet);
    }
}
