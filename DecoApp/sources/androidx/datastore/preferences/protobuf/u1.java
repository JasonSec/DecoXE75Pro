package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.s1;
import java.util.Map;

class u1 implements t1 {
    u1() {
    }

    private static <K, V> int i(int i10, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        s1 s1Var = (s1) obj2;
        int i11 = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            i11 += s1Var.a(i10, entry.getKey(), entry.getValue());
        }
        return i11;
    }

    private static <K, V> MapFieldLite<K, V> j(Object obj, Object obj2) {
        MapFieldLite<K, V> mapFieldLite = (MapFieldLite) obj;
        MapFieldLite mapFieldLite2 = (MapFieldLite) obj2;
        if (!mapFieldLite2.isEmpty()) {
            if (!mapFieldLite.isMutable()) {
                mapFieldLite = mapFieldLite.mutableCopy();
            }
            mapFieldLite.mergeFrom(mapFieldLite2);
        }
        return mapFieldLite;
    }

    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    public s1.b<?, ?> b(Object obj) {
        return ((s1) obj).d();
    }

    public Map<?, ?> c(Object obj) {
        return (MapFieldLite) obj;
    }

    public Object d(Object obj) {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    public Map<?, ?> e(Object obj) {
        return (MapFieldLite) obj;
    }

    public Object f(Object obj) {
        ((MapFieldLite) obj).makeImmutable();
        return obj;
    }

    public int g(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    public boolean h(Object obj) {
        return !((MapFieldLite) obj).isMutable();
    }
}
