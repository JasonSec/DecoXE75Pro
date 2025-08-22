package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class d3 extends GeneratedMessageLite<d3, b> implements e3 {
    /* access modifiers changed from: private */
    public static final d3 DEFAULT_INSTANCE;
    private static volatile o2<d3> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10593a;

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
                f10593a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10593a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10593a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10593a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10593a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10593a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10593a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.d3.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<d3, b> implements e3 {
        private b() {
            super(d3.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString P1() {
            return ((d3) this.f10481b).P1();
        }

        public b V1() {
            j1();
            ((d3) this.f10481b).H2();
            return this;
        }

        public b W1(String str) {
            j1();
            ((d3) this.f10481b).a3(str);
            return this;
        }

        public b Y1(ByteString byteString) {
            j1();
            ((d3) this.f10481b).b3(byteString);
            return this;
        }

        public String getValue() {
            return ((d3) this.f10481b).getValue();
        }
    }

    static {
        d3 d3Var = new d3();
        DEFAULT_INSTANCE = d3Var;
        GeneratedMessageLite.B2(d3.class, d3Var);
    }

    private d3() {
    }

    /* access modifiers changed from: private */
    public void H2() {
        this.value_ = I2().getValue();
    }

    public static d3 I2() {
        return DEFAULT_INSTANCE;
    }

    public static b J2() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b K2(d3 d3Var) {
        return (b) DEFAULT_INSTANCE.T0(d3Var);
    }

    public static d3 L2(String str) {
        return (d3) J2().W1(str).c();
    }

    public static d3 N2(InputStream inputStream) throws IOException {
        return (d3) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static d3 O2(InputStream inputStream, o0 o0Var) throws IOException {
        return (d3) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d3 P2(ByteString byteString) throws InvalidProtocolBufferException {
        return (d3) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static d3 Q2(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (d3) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static d3 R2(w wVar) throws IOException {
        return (d3) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static d3 S2(w wVar, o0 o0Var) throws IOException {
        return (d3) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static d3 T2(InputStream inputStream) throws IOException {
        return (d3) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static d3 U2(InputStream inputStream, o0 o0Var) throws IOException {
        return (d3) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d3 V2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (d3) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static d3 W2(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (d3) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static d3 X2(byte[] bArr) throws InvalidProtocolBufferException {
        return (d3) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static d3 Y2(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (d3) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<d3> Z2() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void a3(String str) {
        str.getClass();
        this.value_ = str;
    }

    /* access modifiers changed from: private */
    public void b3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.value_ = byteString.toStringUtf8();
    }

    public ByteString P1() {
        return ByteString.copyFromUtf8(this.value_);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10593a[methodToInvoke.ordinal()]) {
            case 1:
                return new d3();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<d3> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (d3.class) {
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

    public String getValue() {
        return this.value_;
    }
}
