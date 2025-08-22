package io.netty.handler.codec;

import io.netty.util.internal.ObjectUtil;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kl.a;

public final class HeadersUtils {

    private static final class DelegatingNameSet extends AbstractCollection<String> implements Set<String> {
        private final Headers<CharSequence, CharSequence, ?> headers;

        DelegatingNameSet(Headers<CharSequence, CharSequence, ?> headers2) {
            this.headers = (Headers) ObjectUtil.checkNotNull(headers2, "headers");
        }

        public boolean contains(Object obj) {
            return this.headers.contains(obj.toString());
        }

        public boolean isEmpty() {
            return this.headers.isEmpty();
        }

        public Iterator<String> iterator() {
            return new StringIterator(this.headers.names().iterator());
        }

        public int size() {
            return this.headers.names().size();
        }
    }

    private static final class StringEntry implements Map.Entry<String, String> {
        private final Map.Entry<CharSequence, CharSequence> entry;
        private String name;
        private String value;

        StringEntry(Map.Entry<CharSequence, CharSequence> entry2) {
            this.entry = entry2;
        }

        public String getKey() {
            if (this.name == null) {
                this.name = this.entry.getKey().toString();
            }
            return this.name;
        }

        public String getValue() {
            if (this.value == null && this.entry.getValue() != null) {
                this.value = this.entry.getValue().toString();
            }
            return this.value;
        }

        public String setValue(String str) {
            String value2 = getValue();
            this.entry.setValue(str);
            return value2;
        }

        public String toString() {
            return this.entry.toString();
        }
    }

    private static final class StringEntryIterator implements Iterator<Map.Entry<String, String>> {
        private final Iterator<Map.Entry<CharSequence, CharSequence>> iter;

        StringEntryIterator(Iterator<Map.Entry<CharSequence, CharSequence>> it2) {
            this.iter = it2;
        }

        public boolean hasNext() {
            return this.iter.hasNext();
        }

        public Map.Entry<String, String> next() {
            return new StringEntry(this.iter.next());
        }

        public void remove() {
            this.iter.remove();
        }
    }

    private static final class StringIterator<T> implements Iterator<String> {
        private final Iterator<T> iter;

        StringIterator(Iterator<T> it2) {
            this.iter = it2;
        }

        public boolean hasNext() {
            return this.iter.hasNext();
        }

        public String next() {
            T next = this.iter.next();
            if (next != null) {
                return next.toString();
            }
            return null;
        }

        public void remove() {
            this.iter.remove();
        }
    }

    private HeadersUtils() {
    }

    public static <K, V> List<String> getAllAsString(Headers<K, V, ?> headers, K k10) {
        final List<V> all = headers.getAll(k10);
        return new AbstractList<String>() {
            public String get(int i10) {
                Object obj = all.get(i10);
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }

            public int size() {
                return all.size();
            }
        };
    }

    public static <K, V> String getAsString(Headers<K, V, ?> headers, K k10) {
        V v10 = headers.get(k10);
        if (v10 != null) {
            return v10.toString();
        }
        return null;
    }

    public static Iterator<Map.Entry<String, String>> iteratorAsString(Iterable<Map.Entry<CharSequence, CharSequence>> iterable) {
        return new StringEntryIterator(iterable.iterator());
    }

    public static Set<String> namesAsString(Headers<CharSequence, CharSequence, ?> headers) {
        return new DelegatingNameSet(headers);
    }

    public static <K, V> String toString(Class<?> cls, Iterator<Map.Entry<K, V>> it2, int i10) {
        String simpleName = cls.getSimpleName();
        if (i10 == 0) {
            return simpleName + "[]";
        }
        StringBuilder sb2 = new StringBuilder(simpleName.length() + 2 + (i10 * 20));
        sb2.append(simpleName);
        sb2.append('[');
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            sb2.append(next.getKey());
            sb2.append(a.f87086c);
            sb2.append(next.getValue());
            sb2.append(", ");
        }
        sb2.setLength(sb2.length() - 2);
        sb2.append(']');
        return sb2.toString();
    }
}
