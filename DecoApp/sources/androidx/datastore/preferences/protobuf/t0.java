package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.h1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class t0 extends GeneratedMessageLite<t0, b> implements u0 {
    /* access modifiers changed from: private */
    public static final t0 DEFAULT_INSTANCE;
    private static volatile o2<t0> PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 1;
    private h1.k<String> paths_ = GeneratedMessageLite.f1();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10793a;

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
                f10793a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10793a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10793a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10793a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10793a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10793a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10793a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.t0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<t0, b> implements u0 {
        private b() {
            super(t0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public String G(int i10) {
            return ((t0) this.f10481b).G(i10);
        }

        public b V1(Iterable<String> iterable) {
            j1();
            ((t0) this.f10481b).J2(iterable);
            return this;
        }

        public b W1(String str) {
            j1();
            ((t0) this.f10481b).K2(str);
            return this;
        }

        public b Y1(ByteString byteString) {
            j1();
            ((t0) this.f10481b).L2(byteString);
            return this;
        }

        public b Z1() {
            j1();
            ((t0) this.f10481b).N2();
            return this;
        }

        public b a2(int i10, String str) {
            j1();
            ((t0) this.f10481b).f3(i10, str);
            return this;
        }

        public List<String> v() {
            return Collections.unmodifiableList(((t0) this.f10481b).v());
        }

        public int w() {
            return ((t0) this.f10481b).w();
        }

        public ByteString y(int i10) {
            return ((t0) this.f10481b).y(i10);
        }
    }

    static {
        t0 t0Var = new t0();
        DEFAULT_INSTANCE = t0Var;
        GeneratedMessageLite.B2(t0.class, t0Var);
    }

    private t0() {
    }

    /* access modifiers changed from: private */
    public void J2(Iterable<String> iterable) {
        O2();
        a.b0(iterable, this.paths_);
    }

    /* access modifiers changed from: private */
    public void K2(String str) {
        str.getClass();
        O2();
        this.paths_.add(str);
    }

    /* access modifiers changed from: private */
    public void L2(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        O2();
        this.paths_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void N2() {
        this.paths_ = GeneratedMessageLite.f1();
    }

    private void O2() {
        if (!this.paths_.F()) {
            this.paths_ = GeneratedMessageLite.a2(this.paths_);
        }
    }

    public static t0 P2() {
        return DEFAULT_INSTANCE;
    }

    public static b Q2() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b R2(t0 t0Var) {
        return (b) DEFAULT_INSTANCE.T0(t0Var);
    }

    public static t0 S2(InputStream inputStream) throws IOException {
        return (t0) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static t0 T2(InputStream inputStream, o0 o0Var) throws IOException {
        return (t0) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static t0 U2(ByteString byteString) throws InvalidProtocolBufferException {
        return (t0) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static t0 V2(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (t0) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static t0 W2(w wVar) throws IOException {
        return (t0) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static t0 X2(w wVar, o0 o0Var) throws IOException {
        return (t0) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static t0 Y2(InputStream inputStream) throws IOException {
        return (t0) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static t0 Z2(InputStream inputStream, o0 o0Var) throws IOException {
        return (t0) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static t0 a3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (t0) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static t0 b3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (t0) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static t0 c3(byte[] bArr) throws InvalidProtocolBufferException {
        return (t0) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static t0 d3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (t0) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<t0> e3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void f3(int i10, String str) {
        str.getClass();
        O2();
        this.paths_.set(i10, str);
    }

    public String G(int i10) {
        return this.paths_.get(i10);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10793a[methodToInvoke.ordinal()]) {
            case 1:
                return new t0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"paths_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<t0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (t0.class) {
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

    public List<String> v() {
        return this.paths_;
    }

    public int w() {
        return this.paths_.size();
    }

    public ByteString y(int i10) {
        return ByteString.copyFromUtf8(this.paths_.get(i10));
    }
}
