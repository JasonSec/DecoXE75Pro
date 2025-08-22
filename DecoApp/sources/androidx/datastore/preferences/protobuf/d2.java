package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class d2 extends GeneratedMessageLite<d2, b> implements e2 {
    /* access modifiers changed from: private */
    public static final d2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    private static volatile o2<d2> PARSER = null;
    public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private String name_ = "";
    private h1.k<m2> options_ = GeneratedMessageLite.f1();
    private boolean requestStreaming_;
    private String requestTypeUrl_ = "";
    private boolean responseStreaming_;
    private String responseTypeUrl_ = "";
    private int syntax_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10592a;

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
                f10592a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10592a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10592a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10592a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10592a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10592a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10592a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.d2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<d2, b> implements e2 {
        private b() {
            super(d2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public String F0() {
            return ((d2) this.f10481b).F0();
        }

        public boolean G1() {
            return ((d2) this.f10481b).G1();
        }

        public ByteString N() {
            return ((d2) this.f10481b).N();
        }

        public ByteString S1() {
            return ((d2) this.f10481b).S1();
        }

        public b V1(Iterable<? extends m2> iterable) {
            j1();
            ((d2) this.f10481b).e3(iterable);
            return this;
        }

        public b W1(int i10, m2.b bVar) {
            j1();
            ((d2) this.f10481b).f3(i10, bVar);
            return this;
        }

        public String X0() {
            return ((d2) this.f10481b).X0();
        }

        public b Y1(int i10, m2 m2Var) {
            j1();
            ((d2) this.f10481b).g3(i10, m2Var);
            return this;
        }

        public b Z1(m2.b bVar) {
            j1();
            ((d2) this.f10481b).h3(bVar);
            return this;
        }

        public b a2(m2 m2Var) {
            j1();
            ((d2) this.f10481b).i3(m2Var);
            return this;
        }

        public ByteString b() {
            return ((d2) this.f10481b).b();
        }

        public b b2() {
            j1();
            ((d2) this.f10481b).j3();
            return this;
        }

        public b c2() {
            j1();
            ((d2) this.f10481b).k3();
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((d2) this.f10481b).d());
        }

        public b d2() {
            j1();
            ((d2) this.f10481b).l3();
            return this;
        }

        public int e() {
            return ((d2) this.f10481b).e();
        }

        public b e2() {
            j1();
            ((d2) this.f10481b).m3();
            return this;
        }

        public m2 f(int i10) {
            return ((d2) this.f10481b).f(i10);
        }

        public b f2() {
            j1();
            ((d2) this.f10481b).n3();
            return this;
        }

        public Syntax g() {
            return ((d2) this.f10481b).g();
        }

        public b g2() {
            j1();
            ((d2) this.f10481b).o3();
            return this;
        }

        public String getName() {
            return ((d2) this.f10481b).getName();
        }

        public int h() {
            return ((d2) this.f10481b).h();
        }

        public b h2() {
            j1();
            ((d2) this.f10481b).p3();
            return this;
        }

        public b i2(int i10) {
            j1();
            ((d2) this.f10481b).J3(i10);
            return this;
        }

        public b k2(String str) {
            j1();
            ((d2) this.f10481b).K3(str);
            return this;
        }

        public b l2(ByteString byteString) {
            j1();
            ((d2) this.f10481b).L3(byteString);
            return this;
        }

        public b m2(int i10, m2.b bVar) {
            j1();
            ((d2) this.f10481b).M3(i10, bVar);
            return this;
        }

        public b n2(int i10, m2 m2Var) {
            j1();
            ((d2) this.f10481b).N3(i10, m2Var);
            return this;
        }

        public b o2(boolean z10) {
            j1();
            ((d2) this.f10481b).O3(z10);
            return this;
        }

        public boolean p0() {
            return ((d2) this.f10481b).p0();
        }

        public b p2(String str) {
            j1();
            ((d2) this.f10481b).P3(str);
            return this;
        }

        public b q2(ByteString byteString) {
            j1();
            ((d2) this.f10481b).Q3(byteString);
            return this;
        }

        public b r2(boolean z10) {
            j1();
            ((d2) this.f10481b).R3(z10);
            return this;
        }

        public b s2(String str) {
            j1();
            ((d2) this.f10481b).S3(str);
            return this;
        }

        public b t2(ByteString byteString) {
            j1();
            ((d2) this.f10481b).T3(byteString);
            return this;
        }

        public b v2(Syntax syntax) {
            j1();
            ((d2) this.f10481b).U3(syntax);
            return this;
        }

        public b x2(int i10) {
            j1();
            ((d2) this.f10481b).V3(i10);
            return this;
        }
    }

    static {
        d2 d2Var = new d2();
        DEFAULT_INSTANCE = d2Var;
        GeneratedMessageLite.B2(d2.class, d2Var);
    }

    private d2() {
    }

    public static d2 A3(w wVar) throws IOException {
        return (d2) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static d2 B3(w wVar, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static d2 C3(InputStream inputStream) throws IOException {
        return (d2) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static d2 D3(InputStream inputStream, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d2 E3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static d2 F3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static d2 G3(byte[] bArr) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static d2 H3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<d2> I3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void J3(int i10) {
        q3();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void K3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void L3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void M3(int i10, m2.b bVar) {
        q3();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void N3(int i10, m2 m2Var) {
        m2Var.getClass();
        q3();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void O3(boolean z10) {
        this.requestStreaming_ = z10;
    }

    /* access modifiers changed from: private */
    public void P3(String str) {
        str.getClass();
        this.requestTypeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void Q3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.requestTypeUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void R3(boolean z10) {
        this.responseStreaming_ = z10;
    }

    /* access modifiers changed from: private */
    public void S3(String str) {
        str.getClass();
        this.responseTypeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void T3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.responseTypeUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void U3(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void V3(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void e3(Iterable<? extends m2> iterable) {
        q3();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void f3(int i10, m2.b bVar) {
        q3();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void g3(int i10, m2 m2Var) {
        m2Var.getClass();
        q3();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void h3(m2.b bVar) {
        q3();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void i3(m2 m2Var) {
        m2Var.getClass();
        q3();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void j3() {
        this.name_ = r3().getName();
    }

    /* access modifiers changed from: private */
    public void k3() {
        this.options_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void l3() {
        this.requestStreaming_ = false;
    }

    /* access modifiers changed from: private */
    public void m3() {
        this.requestTypeUrl_ = r3().F0();
    }

    /* access modifiers changed from: private */
    public void n3() {
        this.responseStreaming_ = false;
    }

    /* access modifiers changed from: private */
    public void o3() {
        this.responseTypeUrl_ = r3().X0();
    }

    /* access modifiers changed from: private */
    public void p3() {
        this.syntax_ = 0;
    }

    private void q3() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.a2(this.options_);
        }
    }

    public static d2 r3() {
        return DEFAULT_INSTANCE;
    }

    public static b u3() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b v3(d2 d2Var) {
        return (b) DEFAULT_INSTANCE.T0(d2Var);
    }

    public static d2 w3(InputStream inputStream) throws IOException {
        return (d2) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static d2 x3(InputStream inputStream, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d2 y3(ByteString byteString) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static d2 z3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public String F0() {
        return this.requestTypeUrl_;
    }

    public boolean G1() {
        return this.responseStreaming_;
    }

    public ByteString N() {
        return ByteString.copyFromUtf8(this.requestTypeUrl_);
    }

    public ByteString S1() {
        return ByteString.copyFromUtf8(this.responseTypeUrl_);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10592a[methodToInvoke.ordinal()]) {
            case 1:
                return new d2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ȉ\u0005\u0007\u0006\u001b\u0007\f", new Object[]{"name_", "requestTypeUrl_", "requestStreaming_", "responseTypeUrl_", "responseStreaming_", "options_", m2.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<d2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (d2.class) {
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

    public String X0() {
        return this.responseTypeUrl_;
    }

    public ByteString b() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public List<m2> d() {
        return this.options_;
    }

    public int e() {
        return this.options_.size();
    }

    public m2 f(int i10) {
        return this.options_.get(i10);
    }

    public Syntax g() {
        Syntax forNumber = Syntax.forNumber(this.syntax_);
        return forNumber == null ? Syntax.UNRECOGNIZED : forNumber;
    }

    public String getName() {
        return this.name_;
    }

    public int h() {
        return this.syntax_;
    }

    public boolean p0() {
        return this.requestStreaming_;
    }

    public n2 s3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> t3() {
        return this.options_;
    }
}
