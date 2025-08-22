package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.y1;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

public class s1<K, V> {

    /* renamed from: d  reason: collision with root package name */
    private static final int f10782d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f10783e = 2;

    /* renamed from: a  reason: collision with root package name */
    private final b<K, V> f10784a;

    /* renamed from: b  reason: collision with root package name */
    private final K f10785b;

    /* renamed from: c  reason: collision with root package name */
    private final V f10786c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10787a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                androidx.datastore.preferences.protobuf.WireFormat$FieldType[] r0 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10787a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10787a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10787a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.GROUP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.s1.a.<clinit>():void");
        }
    }

    static class b<K, V> {

        /* renamed from: a  reason: collision with root package name */
        public final WireFormat.FieldType f10788a;

        /* renamed from: b  reason: collision with root package name */
        public final K f10789b;

        /* renamed from: c  reason: collision with root package name */
        public final WireFormat.FieldType f10790c;

        /* renamed from: d  reason: collision with root package name */
        public final V f10791d;

        public b(WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v10) {
            this.f10788a = fieldType;
            this.f10789b = k10;
            this.f10790c = fieldType2;
            this.f10791d = v10;
        }
    }

    private s1(WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v10) {
        this.f10784a = new b<>(fieldType, k10, fieldType2, v10);
        this.f10785b = k10;
        this.f10786c = v10;
    }

    private s1(b<K, V> bVar, K k10, V v10) {
        this.f10784a = bVar;
        this.f10785b = k10;
        this.f10786c = v10;
    }

    static <K, V> int b(b<K, V> bVar, K k10, V v10) {
        return x0.o(bVar.f10788a, 1, k10) + x0.o(bVar.f10790c, 2, v10);
    }

    public static <K, V> s1<K, V> f(WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v10) {
        return new s1<>(fieldType, k10, fieldType2, v10);
    }

    static <K, V> Map.Entry<K, V> h(w wVar, b<K, V> bVar, o0 o0Var) throws IOException {
        K k10 = bVar.f10789b;
        V v10 = bVar.f10791d;
        while (true) {
            int Y = wVar.Y();
            if (Y == 0) {
                break;
            } else if (Y == WireFormat.c(1, bVar.f10788a.getWireType())) {
                k10 = i(wVar, o0Var, bVar.f10788a, k10);
            } else if (Y == WireFormat.c(2, bVar.f10790c.getWireType())) {
                v10 = i(wVar, o0Var, bVar.f10790c, v10);
            } else if (!wVar.g0(Y)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(k10, v10);
    }

    static <T> T i(w wVar, o0 o0Var, WireFormat.FieldType fieldType, T t10) throws IOException {
        int i10 = a.f10787a[fieldType.ordinal()];
        if (i10 == 1) {
            y1.a O = ((y1) t10).O();
            wVar.I(O, o0Var);
            return O.x0();
        } else if (i10 == 2) {
            return Integer.valueOf(wVar.z());
        } else {
            if (i10 != 3) {
                return x0.N(wVar, fieldType, true);
            }
            throw new RuntimeException("Groups are not allowed in maps.");
        }
    }

    static <K, V> void l(CodedOutputStream codedOutputStream, b<K, V> bVar, K k10, V v10) throws IOException {
        x0.R(codedOutputStream, bVar.f10788a, 1, k10);
        x0.R(codedOutputStream, bVar.f10790c, 2, v10);
    }

    public int a(int i10, K k10, V v10) {
        return CodedOutputStream.X0(i10) + CodedOutputStream.D0(b(this.f10784a, k10, v10));
    }

    public K c() {
        return this.f10785b;
    }

    /* access modifiers changed from: package-private */
    public b<K, V> d() {
        return this.f10784a;
    }

    public V e() {
        return this.f10786c;
    }

    public Map.Entry<K, V> g(ByteString byteString, o0 o0Var) throws IOException {
        return h(byteString.newCodedInput(), this.f10784a, o0Var);
    }

    public void j(MapFieldLite<K, V> mapFieldLite, w wVar, o0 o0Var) throws IOException {
        int t10 = wVar.t(wVar.N());
        b<K, V> bVar = this.f10784a;
        K k10 = bVar.f10789b;
        V v10 = bVar.f10791d;
        while (true) {
            int Y = wVar.Y();
            if (Y == 0) {
                break;
            } else if (Y == WireFormat.c(1, this.f10784a.f10788a.getWireType())) {
                k10 = i(wVar, o0Var, this.f10784a.f10788a, k10);
            } else if (Y == WireFormat.c(2, this.f10784a.f10790c.getWireType())) {
                v10 = i(wVar, o0Var, this.f10784a.f10790c, v10);
            } else if (!wVar.g0(Y)) {
                break;
            }
        }
        wVar.a(0);
        wVar.s(t10);
        mapFieldLite.put(k10, v10);
    }

    public void k(CodedOutputStream codedOutputStream, int i10, K k10, V v10) throws IOException {
        codedOutputStream.g2(i10, 2);
        codedOutputStream.h2(b(this.f10784a, k10, v10));
        l(codedOutputStream, this.f10784a, k10, v10);
    }
}
