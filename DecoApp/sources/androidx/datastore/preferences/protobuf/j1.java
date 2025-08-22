package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

public class j1 extends k1 {

    /* renamed from: f  reason: collision with root package name */
    private final y1 f10646f;

    static class b<K> implements Map.Entry<K, Object> {

        /* renamed from: a  reason: collision with root package name */
        private Map.Entry<K, j1> f10647a;

        private b(Map.Entry<K, j1> entry) {
            this.f10647a = entry;
        }

        public j1 a() {
            return this.f10647a.getValue();
        }

        public K getKey() {
            return this.f10647a.getKey();
        }

        public Object getValue() {
            j1 value = this.f10647a.getValue();
            if (value == null) {
                return null;
            }
            return value.p();
        }

        public Object setValue(Object obj) {
            if (obj instanceof y1) {
                return this.f10647a.getValue().m((y1) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: a  reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f10648a;

        public c(Iterator<Map.Entry<K, Object>> it2) {
            this.f10648a = it2;
        }

        /* renamed from: a */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f10648a.next();
            return next.getValue() instanceof j1 ? new b(next) : next;
        }

        public boolean hasNext() {
            return this.f10648a.hasNext();
        }

        public void remove() {
            this.f10648a.remove();
        }
    }

    public j1(y1 y1Var, o0 o0Var, ByteString byteString) {
        super(o0Var, byteString);
        this.f10646f = y1Var;
    }

    public boolean c() {
        return super.c() || this.f10655c == this.f10646f;
    }

    public boolean equals(Object obj) {
        return p().equals(obj);
    }

    public int hashCode() {
        return p().hashCode();
    }

    public y1 p() {
        return g(this.f10646f);
    }

    public String toString() {
        return p().toString();
    }
}
