package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

public final class h1 {

    /* renamed from: a  reason: collision with root package name */
    static final Charset f10605a = Charset.forName("UTF-8");

    /* renamed from: b  reason: collision with root package name */
    static final Charset f10606b = Charset.forName("ISO-8859-1");

    /* renamed from: c  reason: collision with root package name */
    private static final int f10607c = 4096;

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f10608d;

    /* renamed from: e  reason: collision with root package name */
    public static final ByteBuffer f10609e;

    /* renamed from: f  reason: collision with root package name */
    public static final w f10610f;

    public interface a extends k<Boolean> {
        a a(int i10);

        boolean getBoolean(int i10);

        boolean h(int i10, boolean z10);

        void z(boolean z10);
    }

    public interface b extends k<Double> {
        void P(double d10);

        b a(int i10);

        double getDouble(int i10);

        double j(int i10, double d10);
    }

    public interface c {
        int getNumber();
    }

    public interface d<T extends c> {
        T a(int i10);
    }

    public interface e {
        boolean a(int i10);
    }

    public interface f extends k<Float> {
        f a(int i10);

        float g(int i10, float f10);

        float getFloat(int i10);

        void q(float f10);
    }

    public interface g extends k<Integer> {
        void I(int i10);

        g a(int i10);

        int e(int i10, int i11);

        int getInt(int i10);
    }

    public static class h<F, T> extends AbstractList<T> {

        /* renamed from: a  reason: collision with root package name */
        private final List<F> f10611a;

        /* renamed from: b  reason: collision with root package name */
        private final a<F, T> f10612b;

        public interface a<F, T> {
            T convert(F f10);
        }

        public h(List<F> list, a<F, T> aVar) {
            this.f10611a = list;
            this.f10612b = aVar;
        }

        public T get(int i10) {
            return this.f10612b.convert(this.f10611a.get(i10));
        }

        public int size() {
            return this.f10611a.size();
        }
    }

    public interface i extends k<Long> {
        void M(long j10);

        i a(int i10);

        long getLong(int i10);

        long l(int i10, long j10);
    }

    public static class j<K, V, RealValue> extends AbstractMap<K, V> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<K, RealValue> f10613a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final b<RealValue, V> f10614b;

        static class a implements b<Integer, T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f10615a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ c f10616b;

            a(d dVar, c cVar) {
                this.f10615a = dVar;
                this.f10616b = cVar;
            }

            /* renamed from: c */
            public Integer b(T t10) {
                return Integer.valueOf(t10.getNumber());
            }

            /* renamed from: d */
            public T a(Integer num) {
                T a10 = this.f10615a.a(num.intValue());
                return a10 == null ? this.f10616b : a10;
            }
        }

        public interface b<A, B> {
            B a(A a10);

            A b(B b10);
        }

        private class c implements Map.Entry<K, V> {

            /* renamed from: a  reason: collision with root package name */
            private final Map.Entry<K, RealValue> f10617a;

            public c(Map.Entry<K, RealValue> entry) {
                this.f10617a = entry;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue());
            }

            public K getKey() {
                return this.f10617a.getKey();
            }

            public V getValue() {
                return j.this.f10614b.a(this.f10617a.getValue());
            }

            public int hashCode() {
                return this.f10617a.hashCode();
            }

            public V setValue(V v10) {
                RealValue value = this.f10617a.setValue(j.this.f10614b.b(v10));
                if (value == null) {
                    return null;
                }
                return j.this.f10614b.a(value);
            }
        }

        private class d implements Iterator<Map.Entry<K, V>> {

            /* renamed from: a  reason: collision with root package name */
            private final Iterator<Map.Entry<K, RealValue>> f10619a;

            public d(Iterator<Map.Entry<K, RealValue>> it2) {
                this.f10619a = it2;
            }

            /* renamed from: a */
            public Map.Entry<K, V> next() {
                return new c(this.f10619a.next());
            }

            public boolean hasNext() {
                return this.f10619a.hasNext();
            }

            public void remove() {
                this.f10619a.remove();
            }
        }

        private class e extends AbstractSet<Map.Entry<K, V>> {

            /* renamed from: a  reason: collision with root package name */
            private final Set<Map.Entry<K, RealValue>> f10621a;

            public e(Set<Map.Entry<K, RealValue>> set) {
                this.f10621a = set;
            }

            public Iterator<Map.Entry<K, V>> iterator() {
                return new d(this.f10621a.iterator());
            }

            public int size() {
                return this.f10621a.size();
            }
        }

        public j(Map<K, RealValue> map, b<RealValue, V> bVar) {
            this.f10613a = map;
            this.f10614b = bVar;
        }

        public static <T extends c> b<Integer, T> d(d<T> dVar, T t10) {
            return new a(dVar, t10);
        }

        public Set<Map.Entry<K, V>> entrySet() {
            return new e(this.f10613a.entrySet());
        }

        public V get(Object obj) {
            RealValue realvalue = this.f10613a.get(obj);
            if (realvalue == null) {
                return null;
            }
            return this.f10614b.a(realvalue);
        }

        public V put(K k10, V v10) {
            RealValue put = this.f10613a.put(k10, this.f10614b.b(v10));
            if (put == null) {
                return null;
            }
            return this.f10614b.a(put);
        }
    }

    public interface k<E> extends List<E>, RandomAccess {
        boolean F();

        k<E> a(int i10);

        void r();
    }

    static {
        byte[] bArr = new byte[0];
        f10608d = bArr;
        f10609e = ByteBuffer.wrap(bArr);
        f10610f = w.p(bArr);
    }

    private h1() {
    }

    public static byte[] a(String str) {
        return str.getBytes(f10606b);
    }

    public static ByteBuffer b(String str) {
        return ByteBuffer.wrap(a(str));
    }

    public static ByteString c(String str) {
        return ByteString.copyFrom(str.getBytes(f10606b));
    }

    static <T> T d(T t10) {
        t10.getClass();
        return t10;
    }

    static <T> T e(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static ByteBuffer f(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.clear();
        ByteBuffer allocate = ByteBuffer.allocate(duplicate.capacity());
        allocate.put(duplicate);
        allocate.clear();
        return allocate;
    }

    public static boolean g(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        return byteBuffer.duplicate().clear().equals(byteBuffer2.duplicate().clear());
    }

    public static boolean i(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!h(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static <T extends y1> T j(Class<T> cls) {
        try {
            Method method = cls.getMethod("getDefaultInstance", new Class[0]);
            return (y1) method.invoke(method, new Object[0]);
        } catch (Exception e10) {
            throw new RuntimeException("Failed to get default instance for " + cls, e10);
        }
    }

    public static int k(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int l(List<byte[]> list) {
        int i10 = 1;
        for (byte[] m10 : list) {
            i10 = (i10 * 31) + m(m10);
        }
        return i10;
    }

    public static int m(byte[] bArr) {
        return n(bArr, 0, bArr.length);
    }

    static int n(byte[] bArr, int i10, int i11) {
        int w10 = w(i11, bArr, i10, i11);
        if (w10 == 0) {
            return 1;
        }
        return w10;
    }

    public static int o(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int w10 = w(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (w10 == 0) {
                return 1;
            }
            return w10;
        }
        int i10 = 4096;
        if (byteBuffer.capacity() <= 4096) {
            i10 = byteBuffer.capacity();
        }
        byte[] bArr = new byte[i10];
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.clear();
        int capacity = byteBuffer.capacity();
        while (duplicate.remaining() > 0) {
            int remaining = duplicate.remaining() <= i10 ? duplicate.remaining() : i10;
            duplicate.get(bArr, 0, remaining);
            capacity = w(capacity, bArr, 0, remaining);
        }
        if (capacity == 0) {
            return 1;
        }
        return capacity;
    }

    public static int p(List<ByteBuffer> list) {
        int i10 = 1;
        for (ByteBuffer o10 : list) {
            i10 = (i10 * 31) + o(o10);
        }
        return i10;
    }

    public static int q(c cVar) {
        return cVar.getNumber();
    }

    public static int r(List<? extends c> list) {
        int i10 = 1;
        for (c q10 : list) {
            i10 = (i10 * 31) + q(q10);
        }
        return i10;
    }

    public static int s(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean t(ByteString byteString) {
        return byteString.isValidUtf8();
    }

    public static boolean u(byte[] bArr) {
        return Utf8.t(bArr);
    }

    static Object v(Object obj, Object obj2) {
        return ((y1) obj).O().j2((y1) obj2).x0();
    }

    static int w(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static String x(String str) {
        return new String(str.getBytes(f10606b), f10605a);
    }

    public static byte[] y(String str) {
        return str.getBytes(f10605a);
    }

    public static String z(byte[] bArr) {
        return new String(bArr, f10605a);
    }
}
