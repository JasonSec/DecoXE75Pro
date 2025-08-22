package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

public final class f3 extends GeneratedMessageLite<f3, b> implements g3 {
    /* access modifiers changed from: private */
    public static final f3 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile o2<f3> PARSER;
    private MapFieldLite<String, Value> fields_ = MapFieldLite.emptyMapField();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10600a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke[] r0 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10600a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10600a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10600a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10600a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10600a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10600a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10600a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.f3.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<f3, b> implements g3 {
        private b() {
            super(f3.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public Value T1(String str) {
            str.getClass();
            Map<String, Value> o12 = ((f3) this.f10481b).o1();
            if (o12.containsKey(str)) {
                return o12.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Value U1(String str, Value value) {
            str.getClass();
            Map<String, Value> o12 = ((f3) this.f10481b).o1();
            return o12.containsKey(str) ? o12.get(str) : value;
        }

        public b V1() {
            j1();
            ((f3) this.f10481b).G2().clear();
            return this;
        }

        public b W1(Map<String, Value> map) {
            j1();
            ((f3) this.f10481b).G2().putAll(map);
            return this;
        }

        public b Y1(String str, Value value) {
            str.getClass();
            value.getClass();
            j1();
            ((f3) this.f10481b).G2().put(str, value);
            return this;
        }

        public b Z1(String str) {
            str.getClass();
            j1();
            ((f3) this.f10481b).G2().remove(str);
            return this;
        }

        public int o() {
            return ((f3) this.f10481b).o1().size();
        }

        public Map<String, Value> o1() {
            return Collections.unmodifiableMap(((f3) this.f10481b).o1());
        }

        public boolean r1(String str) {
            str.getClass();
            return ((f3) this.f10481b).o1().containsKey(str);
        }

        @Deprecated
        public Map<String, Value> t0() {
            return o1();
        }
    }

    private static final class c {

        /* renamed from: a  reason: collision with root package name */
        static final s1<String, Value> f10601a = s1.f(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.f3());

        private c() {
        }
    }

    static {
        f3 f3Var = new f3();
        DEFAULT_INSTANCE = f3Var;
        GeneratedMessageLite.B2(f3.class, f3Var);
    }

    private f3() {
    }

    public static f3 F2() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public Map<String, Value> G2() {
        return I2();
    }

    private MapFieldLite<String, Value> H2() {
        return this.fields_;
    }

    private MapFieldLite<String, Value> I2() {
        if (!this.fields_.isMutable()) {
            this.fields_ = this.fields_.mutableCopy();
        }
        return this.fields_;
    }

    public static b J2() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b K2(f3 f3Var) {
        return (b) DEFAULT_INSTANCE.T0(f3Var);
    }

    public static f3 L2(InputStream inputStream) throws IOException {
        return (f3) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static f3 N2(InputStream inputStream, o0 o0Var) throws IOException {
        return (f3) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f3 O2(ByteString byteString) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static f3 P2(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static f3 Q2(w wVar) throws IOException {
        return (f3) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static f3 R2(w wVar, o0 o0Var) throws IOException {
        return (f3) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static f3 S2(InputStream inputStream) throws IOException {
        return (f3) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static f3 T2(InputStream inputStream, o0 o0Var) throws IOException {
        return (f3) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f3 U2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f3 V2(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static f3 W2(byte[] bArr) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static f3 X2(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<f3> Y2() {
        return DEFAULT_INSTANCE.O1();
    }

    public Value T1(String str) {
        str.getClass();
        MapFieldLite<String, Value> H2 = H2();
        if (H2.containsKey(str)) {
            return H2.get(str);
        }
        throw new IllegalArgumentException();
    }

    public Value U1(String str, Value value) {
        str.getClass();
        MapFieldLite<String, Value> H2 = H2();
        return H2.containsKey(str) ? H2.get(str) : value;
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10600a[methodToInvoke.ordinal()]) {
            case 1:
                return new f3();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.f10601a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<f3> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (f3.class) {
                        o2Var = PARSER;
                        if (o2Var == null) {
                            o2Var = new GeneratedMessageLite.c<>(DEFAULT_INSTANCE);
                            PARSER = o2Var;
                        }
                    }
                }
                return o2Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public int o() {
        return H2().size();
    }

    public Map<String, Value> o1() {
        return Collections.unmodifiableMap(H2());
    }

    public boolean r1(String str) {
        str.getClass();
        return H2().containsKey(str);
    }

    @Deprecated
    public Map<String, Value> t0() {
        return o1();
    }
}
