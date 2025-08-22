package androidx.databinding;

import java.util.Map;

public interface n<K, V> extends Map<K, V> {

    public static abstract class a<T extends n<K, V>, K, V> {
        public abstract void a(T t10, K k10);
    }

    void a(a<? extends n<K, V>, K, V> aVar);

    void b(a<? extends n<K, V>, K, V> aVar);
}
