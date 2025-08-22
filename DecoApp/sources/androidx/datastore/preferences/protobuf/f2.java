package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class f2 extends GeneratedMessageLite<f2, b> implements g2 {
    /* access modifiers changed from: private */
    public static final f2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o2<f2> PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String name_ = "";
    private String root_ = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10599a;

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
                f10599a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10599a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10599a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10599a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10599a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10599a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10599a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.f2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<f2, b> implements g2 {
        private b() {
            super(f2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString J() {
            return ((f2) this.f10481b).J();
        }

        public b V1() {
            j1();
            ((f2) this.f10481b).K2();
            return this;
        }

        public b W1() {
            j1();
            ((f2) this.f10481b).L2();
            return this;
        }

        public b Y1(String str) {
            j1();
            ((f2) this.f10481b).d3(str);
            return this;
        }

        public b Z1(ByteString byteString) {
            j1();
            ((f2) this.f10481b).e3(byteString);
            return this;
        }

        public b a2(String str) {
            j1();
            ((f2) this.f10481b).f3(str);
            return this;
        }

        public ByteString b() {
            return ((f2) this.f10481b).b();
        }

        public b b2(ByteString byteString) {
            j1();
            ((f2) this.f10481b).g3(byteString);
            return this;
        }

        public String getName() {
            return ((f2) this.f10481b).getName();
        }

        public String getRoot() {
            return ((f2) this.f10481b).getRoot();
        }
    }

    static {
        f2 f2Var = new f2();
        DEFAULT_INSTANCE = f2Var;
        GeneratedMessageLite.B2(f2.class, f2Var);
    }

    private f2() {
    }

    /* access modifiers changed from: private */
    public void K2() {
        this.name_ = N2().getName();
    }

    /* access modifiers changed from: private */
    public void L2() {
        this.root_ = N2().getRoot();
    }

    public static f2 N2() {
        return DEFAULT_INSTANCE;
    }

    public static b O2() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b P2(f2 f2Var) {
        return (b) DEFAULT_INSTANCE.T0(f2Var);
    }

    public static f2 Q2(InputStream inputStream) throws IOException {
        return (f2) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static f2 R2(InputStream inputStream, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f2 S2(ByteString byteString) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static f2 T2(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static f2 U2(w wVar) throws IOException {
        return (f2) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static f2 V2(w wVar, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static f2 W2(InputStream inputStream) throws IOException {
        return (f2) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static f2 X2(InputStream inputStream, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f2 Y2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f2 Z2(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static f2 a3(byte[] bArr) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static f2 b3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<f2> c3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void d3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void e3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void f3(String str) {
        str.getClass();
        this.root_ = str;
    }

    /* access modifiers changed from: private */
    public void g3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.root_ = byteString.toStringUtf8();
    }

    public ByteString J() {
        return ByteString.copyFromUtf8(this.root_);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10599a[methodToInvoke.ordinal()]) {
            case 1:
                return new f2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "root_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<f2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (f2.class) {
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

    public ByteString b() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public String getName() {
        return this.name_;
    }

    public String getRoot() {
        return this.root_;
    }
}
