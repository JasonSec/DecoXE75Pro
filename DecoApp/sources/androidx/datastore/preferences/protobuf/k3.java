package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class k3 extends GeneratedMessageLite<k3, b> implements l3 {
    /* access modifiers changed from: private */
    public static final k3 DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile o2<k3> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10659a;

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
                f10659a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10659a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10659a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10659a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10659a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10659a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10659a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.k3.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<k3, b> implements l3 {
        private b() {
            super(k3.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b V1() {
            j1();
            ((k3) this.f10481b).I2();
            return this;
        }

        public b W1() {
            j1();
            ((k3) this.f10481b).J2();
            return this;
        }

        public b Y1(int i10) {
            j1();
            ((k3) this.f10481b).b3(i10);
            return this;
        }

        public b Z1(long j10) {
            j1();
            ((k3) this.f10481b).c3(j10);
            return this;
        }

        public int n() {
            return ((k3) this.f10481b).n();
        }

        public long s() {
            return ((k3) this.f10481b).s();
        }
    }

    static {
        k3 k3Var = new k3();
        DEFAULT_INSTANCE = k3Var;
        GeneratedMessageLite.B2(k3.class, k3Var);
    }

    private k3() {
    }

    /* access modifiers changed from: private */
    public void I2() {
        this.nanos_ = 0;
    }

    /* access modifiers changed from: private */
    public void J2() {
        this.seconds_ = 0;
    }

    public static k3 K2() {
        return DEFAULT_INSTANCE;
    }

    public static b L2() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b N2(k3 k3Var) {
        return (b) DEFAULT_INSTANCE.T0(k3Var);
    }

    public static k3 O2(InputStream inputStream) throws IOException {
        return (k3) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static k3 P2(InputStream inputStream, o0 o0Var) throws IOException {
        return (k3) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static k3 Q2(ByteString byteString) throws InvalidProtocolBufferException {
        return (k3) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static k3 R2(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (k3) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static k3 S2(w wVar) throws IOException {
        return (k3) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static k3 T2(w wVar, o0 o0Var) throws IOException {
        return (k3) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static k3 U2(InputStream inputStream) throws IOException {
        return (k3) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static k3 V2(InputStream inputStream, o0 o0Var) throws IOException {
        return (k3) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static k3 W2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (k3) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static k3 X2(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (k3) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static k3 Y2(byte[] bArr) throws InvalidProtocolBufferException {
        return (k3) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static k3 Z2(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (k3) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<k3> a3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void b3(int i10) {
        this.nanos_ = i10;
    }

    /* access modifiers changed from: private */
    public void c3(long j10) {
        this.seconds_ = j10;
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10659a[methodToInvoke.ordinal()]) {
            case 1:
                return new k3();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<k3> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (k3.class) {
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

    public int n() {
        return this.nanos_;
    }

    public long s() {
        return this.seconds_;
    }
}
