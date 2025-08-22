package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class k0 extends GeneratedMessageLite<k0, b> implements l0 {
    /* access modifiers changed from: private */
    public static final k0 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 2;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile o2<k0> PARSER;
    private String name_ = "";
    private int number_;
    private h1.k<m2> options_ = GeneratedMessageLite.f1();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10651a;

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
                f10651a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10651a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10651a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10651a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10651a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10651a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10651a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.k0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<k0, b> implements l0 {
        private b() {
            super(k0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b V1(Iterable<? extends m2> iterable) {
            j1();
            ((k0) this.f10481b).T2(iterable);
            return this;
        }

        public b W1(int i10, m2.b bVar) {
            j1();
            ((k0) this.f10481b).U2(i10, bVar);
            return this;
        }

        public b Y1(int i10, m2 m2Var) {
            j1();
            ((k0) this.f10481b).V2(i10, m2Var);
            return this;
        }

        public b Z1(m2.b bVar) {
            j1();
            ((k0) this.f10481b).W2(bVar);
            return this;
        }

        public b a2(m2 m2Var) {
            j1();
            ((k0) this.f10481b).X2(m2Var);
            return this;
        }

        public ByteString b() {
            return ((k0) this.f10481b).b();
        }

        public b b2() {
            j1();
            ((k0) this.f10481b).Y2();
            return this;
        }

        public b c2() {
            j1();
            ((k0) this.f10481b).Z2();
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((k0) this.f10481b).d());
        }

        public b d2() {
            j1();
            ((k0) this.f10481b).a3();
            return this;
        }

        public int e() {
            return ((k0) this.f10481b).e();
        }

        public b e2(int i10) {
            j1();
            ((k0) this.f10481b).u3(i10);
            return this;
        }

        public m2 f(int i10) {
            return ((k0) this.f10481b).f(i10);
        }

        public b f2(String str) {
            j1();
            ((k0) this.f10481b).v3(str);
            return this;
        }

        public b g2(ByteString byteString) {
            j1();
            ((k0) this.f10481b).w3(byteString);
            return this;
        }

        public String getName() {
            return ((k0) this.f10481b).getName();
        }

        public int getNumber() {
            return ((k0) this.f10481b).getNumber();
        }

        public b h2(int i10) {
            j1();
            ((k0) this.f10481b).x3(i10);
            return this;
        }

        public b i2(int i10, m2.b bVar) {
            j1();
            ((k0) this.f10481b).y3(i10, bVar);
            return this;
        }

        public b k2(int i10, m2 m2Var) {
            j1();
            ((k0) this.f10481b).z3(i10, m2Var);
            return this;
        }
    }

    static {
        k0 k0Var = new k0();
        DEFAULT_INSTANCE = k0Var;
        GeneratedMessageLite.B2(k0.class, k0Var);
    }

    private k0() {
    }

    /* access modifiers changed from: private */
    public void T2(Iterable<? extends m2> iterable) {
        b3();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void U2(int i10, m2.b bVar) {
        b3();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void V2(int i10, m2 m2Var) {
        m2Var.getClass();
        b3();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void W2(m2.b bVar) {
        b3();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void X2(m2 m2Var) {
        m2Var.getClass();
        b3();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void Y2() {
        this.name_ = c3().getName();
    }

    /* access modifiers changed from: private */
    public void Z2() {
        this.number_ = 0;
    }

    /* access modifiers changed from: private */
    public void a3() {
        this.options_ = GeneratedMessageLite.f1();
    }

    private void b3() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.a2(this.options_);
        }
    }

    public static k0 c3() {
        return DEFAULT_INSTANCE;
    }

    public static b f3() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b g3(k0 k0Var) {
        return (b) DEFAULT_INSTANCE.T0(k0Var);
    }

    public static k0 h3(InputStream inputStream) throws IOException {
        return (k0) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static k0 i3(InputStream inputStream, o0 o0Var) throws IOException {
        return (k0) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static k0 j3(ByteString byteString) throws InvalidProtocolBufferException {
        return (k0) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static k0 k3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (k0) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static k0 l3(w wVar) throws IOException {
        return (k0) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static k0 m3(w wVar, o0 o0Var) throws IOException {
        return (k0) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static k0 n3(InputStream inputStream) throws IOException {
        return (k0) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static k0 o3(InputStream inputStream, o0 o0Var) throws IOException {
        return (k0) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static k0 p3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (k0) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static k0 q3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (k0) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static k0 r3(byte[] bArr) throws InvalidProtocolBufferException {
        return (k0) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static k0 s3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (k0) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<k0> t3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void u3(int i10) {
        b3();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void v3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void w3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void x3(int i10) {
        this.number_ = i10;
    }

    /* access modifiers changed from: private */
    public void y3(int i10, m2.b bVar) {
        b3();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void z3(int i10, m2 m2Var) {
        m2Var.getClass();
        b3();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10651a[methodToInvoke.ordinal()]) {
            case 1:
                return new k0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u001b", new Object[]{"name_", "number_", "options_", m2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<k0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (k0.class) {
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

    public List<m2> d() {
        return this.options_;
    }

    public n2 d3(int i10) {
        return this.options_.get(i10);
    }

    public int e() {
        return this.options_.size();
    }

    public List<? extends n2> e3() {
        return this.options_;
    }

    public m2 f(int i10) {
        return this.options_.get(i10);
    }

    public String getName() {
        return this.name_;
    }

    public int getNumber() {
        return this.number_;
    }
}
