package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.a3;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class i0 extends GeneratedMessageLite<i0, b> implements j0 {
    /* access modifiers changed from: private */
    public static final i0 DEFAULT_INSTANCE;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile o2<i0> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private h1.k<k0> enumvalue_ = GeneratedMessageLite.f1();
    private String name_ = "";
    private h1.k<m2> options_ = GeneratedMessageLite.f1();
    private a3 sourceContext_;
    private int syntax_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10625a;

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
                f10625a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10625a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10625a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10625a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10625a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10625a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10625a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.i0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<i0, b> implements j0 {
        private b() {
            super(i0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A2(int i10) {
            j1();
            ((i0) this.f10481b).e4(i10);
            return this;
        }

        public int E1() {
            return ((i0) this.f10481b).E1();
        }

        public b V1(Iterable<? extends k0> iterable) {
            j1();
            ((i0) this.f10481b).h3(iterable);
            return this;
        }

        public b W1(Iterable<? extends m2> iterable) {
            j1();
            ((i0) this.f10481b).i3(iterable);
            return this;
        }

        public b Y1(int i10, k0.b bVar) {
            j1();
            ((i0) this.f10481b).j3(i10, bVar);
            return this;
        }

        public b Z1(int i10, k0 k0Var) {
            j1();
            ((i0) this.f10481b).k3(i10, k0Var);
            return this;
        }

        public b a2(k0.b bVar) {
            j1();
            ((i0) this.f10481b).l3(bVar);
            return this;
        }

        public ByteString b() {
            return ((i0) this.f10481b).b();
        }

        public b b2(k0 k0Var) {
            j1();
            ((i0) this.f10481b).m3(k0Var);
            return this;
        }

        public b c2(int i10, m2.b bVar) {
            j1();
            ((i0) this.f10481b).n3(i10, bVar);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((i0) this.f10481b).d());
        }

        public b d2(int i10, m2 m2Var) {
            j1();
            ((i0) this.f10481b).o3(i10, m2Var);
            return this;
        }

        public int e() {
            return ((i0) this.f10481b).e();
        }

        public b e2(m2.b bVar) {
            j1();
            ((i0) this.f10481b).p3(bVar);
            return this;
        }

        public m2 f(int i10) {
            return ((i0) this.f10481b).f(i10);
        }

        public k0 f0(int i10) {
            return ((i0) this.f10481b).f0(i10);
        }

        public b f2(m2 m2Var) {
            j1();
            ((i0) this.f10481b).q3(m2Var);
            return this;
        }

        public Syntax g() {
            return ((i0) this.f10481b).g();
        }

        public b g2() {
            j1();
            ((i0) this.f10481b).r3();
            return this;
        }

        public String getName() {
            return ((i0) this.f10481b).getName();
        }

        public int h() {
            return ((i0) this.f10481b).h();
        }

        public b h2() {
            j1();
            ((i0) this.f10481b).s3();
            return this;
        }

        public List<k0> i0() {
            return Collections.unmodifiableList(((i0) this.f10481b).i0());
        }

        public b i2() {
            j1();
            ((i0) this.f10481b).t3();
            return this;
        }

        public boolean k() {
            return ((i0) this.f10481b).k();
        }

        public b k2() {
            j1();
            ((i0) this.f10481b).u3();
            return this;
        }

        public a3 l() {
            return ((i0) this.f10481b).l();
        }

        public b l2() {
            j1();
            ((i0) this.f10481b).v3();
            return this;
        }

        public b m2(a3 a3Var) {
            j1();
            ((i0) this.f10481b).D3(a3Var);
            return this;
        }

        public b n2(int i10) {
            j1();
            ((i0) this.f10481b).T3(i10);
            return this;
        }

        public b o2(int i10) {
            j1();
            ((i0) this.f10481b).U3(i10);
            return this;
        }

        public b p2(int i10, k0.b bVar) {
            j1();
            ((i0) this.f10481b).V3(i10, bVar);
            return this;
        }

        public b q2(int i10, k0 k0Var) {
            j1();
            ((i0) this.f10481b).W3(i10, k0Var);
            return this;
        }

        public b r2(String str) {
            j1();
            ((i0) this.f10481b).X3(str);
            return this;
        }

        public b s2(ByteString byteString) {
            j1();
            ((i0) this.f10481b).Y3(byteString);
            return this;
        }

        public b t2(int i10, m2.b bVar) {
            j1();
            ((i0) this.f10481b).Z3(i10, bVar);
            return this;
        }

        public b v2(int i10, m2 m2Var) {
            j1();
            ((i0) this.f10481b).a4(i10, m2Var);
            return this;
        }

        public b x2(a3.b bVar) {
            j1();
            ((i0) this.f10481b).b4(bVar);
            return this;
        }

        public b y2(a3 a3Var) {
            j1();
            ((i0) this.f10481b).c4(a3Var);
            return this;
        }

        public b z2(Syntax syntax) {
            j1();
            ((i0) this.f10481b).d4(syntax);
            return this;
        }
    }

    static {
        i0 i0Var = new i0();
        DEFAULT_INSTANCE = i0Var;
        GeneratedMessageLite.B2(i0.class, i0Var);
    }

    private i0() {
    }

    /* access modifiers changed from: private */
    public void D3(a3 a3Var) {
        a3Var.getClass();
        a3 a3Var2 = this.sourceContext_;
        if (!(a3Var2 == null || a3Var2 == a3.I2())) {
            a3Var = (a3) ((a3.b) a3.K2(this.sourceContext_).x1(a3Var)).x0();
        }
        this.sourceContext_ = a3Var;
    }

    public static b E3() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b F3(i0 i0Var) {
        return (b) DEFAULT_INSTANCE.T0(i0Var);
    }

    public static i0 G3(InputStream inputStream) throws IOException {
        return (i0) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static i0 H3(InputStream inputStream, o0 o0Var) throws IOException {
        return (i0) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i0 I3(ByteString byteString) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static i0 J3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static i0 K3(w wVar) throws IOException {
        return (i0) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static i0 L3(w wVar, o0 o0Var) throws IOException {
        return (i0) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static i0 M3(InputStream inputStream) throws IOException {
        return (i0) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static i0 N3(InputStream inputStream, o0 o0Var) throws IOException {
        return (i0) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i0 O3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static i0 P3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static i0 Q3(byte[] bArr) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static i0 R3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<i0> S3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void T3(int i10) {
        w3();
        this.enumvalue_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void U3(int i10) {
        x3();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void V3(int i10, k0.b bVar) {
        w3();
        this.enumvalue_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void W3(int i10, k0 k0Var) {
        k0Var.getClass();
        w3();
        this.enumvalue_.set(i10, k0Var);
    }

    /* access modifiers changed from: private */
    public void X3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void Y3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Z3(int i10, m2.b bVar) {
        x3();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void a4(int i10, m2 m2Var) {
        m2Var.getClass();
        x3();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void b4(a3.b bVar) {
        this.sourceContext_ = (a3) bVar.c();
    }

    /* access modifiers changed from: private */
    public void c4(a3 a3Var) {
        a3Var.getClass();
        this.sourceContext_ = a3Var;
    }

    /* access modifiers changed from: private */
    public void d4(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void e4(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void h3(Iterable<? extends k0> iterable) {
        w3();
        a.b0(iterable, this.enumvalue_);
    }

    /* access modifiers changed from: private */
    public void i3(Iterable<? extends m2> iterable) {
        x3();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void j3(int i10, k0.b bVar) {
        w3();
        this.enumvalue_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void k3(int i10, k0 k0Var) {
        k0Var.getClass();
        w3();
        this.enumvalue_.add(i10, k0Var);
    }

    /* access modifiers changed from: private */
    public void l3(k0.b bVar) {
        w3();
        this.enumvalue_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void m3(k0 k0Var) {
        k0Var.getClass();
        w3();
        this.enumvalue_.add(k0Var);
    }

    /* access modifiers changed from: private */
    public void n3(int i10, m2.b bVar) {
        x3();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void o3(int i10, m2 m2Var) {
        m2Var.getClass();
        x3();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void p3(m2.b bVar) {
        x3();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void q3(m2 m2Var) {
        m2Var.getClass();
        x3();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void r3() {
        this.enumvalue_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void s3() {
        this.name_ = y3().getName();
    }

    /* access modifiers changed from: private */
    public void t3() {
        this.options_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void u3() {
        this.sourceContext_ = null;
    }

    /* access modifiers changed from: private */
    public void v3() {
        this.syntax_ = 0;
    }

    private void w3() {
        if (!this.enumvalue_.F()) {
            this.enumvalue_ = GeneratedMessageLite.a2(this.enumvalue_);
        }
    }

    private void x3() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.a2(this.options_);
        }
    }

    public static i0 y3() {
        return DEFAULT_INSTANCE;
    }

    public List<? extends l0> A3() {
        return this.enumvalue_;
    }

    public n2 B3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> C3() {
        return this.options_;
    }

    public int E1() {
        return this.enumvalue_.size();
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10625a[methodToInvoke.ordinal()]) {
            case 1:
                return new i0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004\t\u0005\f", new Object[]{"name_", "enumvalue_", k0.class, "options_", m2.class, "sourceContext_", "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<i0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (i0.class) {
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

    public int e() {
        return this.options_.size();
    }

    public m2 f(int i10) {
        return this.options_.get(i10);
    }

    public k0 f0(int i10) {
        return this.enumvalue_.get(i10);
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

    public List<k0> i0() {
        return this.enumvalue_;
    }

    public boolean k() {
        return this.sourceContext_ != null;
    }

    public a3 l() {
        a3 a3Var = this.sourceContext_;
        return a3Var == null ? a3.I2() : a3Var;
    }

    public l0 z3(int i10) {
        return this.enumvalue_.get(i10);
    }
}
