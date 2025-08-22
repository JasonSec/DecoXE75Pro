package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.a3;
import androidx.datastore.preferences.protobuf.d2;
import androidx.datastore.preferences.protobuf.f2;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class i extends GeneratedMessageLite<i, b> implements j {
    /* access modifiers changed from: private */
    public static final i DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile o2<i> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private h1.k<d2> methods_ = GeneratedMessageLite.f1();
    private h1.k<f2> mixins_ = GeneratedMessageLite.f1();
    private String name_ = "";
    private h1.k<m2> options_ = GeneratedMessageLite.f1();
    private a3 sourceContext_;
    private int syntax_;
    private String version_ = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10624a;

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
                f10624a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10624a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10624a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10624a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10624a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10624a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10624a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.i.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<i, b> implements j {
        private b() {
            super(i.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A2(int i10, d2 d2Var) {
            j1();
            ((i) this.f10481b).u4(i10, d2Var);
            return this;
        }

        public b B2(int i10, f2.b bVar) {
            j1();
            ((i) this.f10481b).v4(i10, bVar);
            return this;
        }

        public b C2(int i10, f2 f2Var) {
            j1();
            ((i) this.f10481b).w4(i10, f2Var);
            return this;
        }

        public b D2(String str) {
            j1();
            ((i) this.f10481b).x4(str);
            return this;
        }

        public int E0() {
            return ((i) this.f10481b).E0();
        }

        public b E2(ByteString byteString) {
            j1();
            ((i) this.f10481b).y4(byteString);
            return this;
        }

        public b F2(int i10, m2.b bVar) {
            j1();
            ((i) this.f10481b).z4(i10, bVar);
            return this;
        }

        public b G2(int i10, m2 m2Var) {
            j1();
            ((i) this.f10481b).A4(i10, m2Var);
            return this;
        }

        public b H2(a3.b bVar) {
            j1();
            ((i) this.f10481b).B4(bVar);
            return this;
        }

        public b I2(a3 a3Var) {
            j1();
            ((i) this.f10481b).C4(a3Var);
            return this;
        }

        public b J2(Syntax syntax) {
            j1();
            ((i) this.f10481b).D4(syntax);
            return this;
        }

        public b K2(int i10) {
            j1();
            ((i) this.f10481b).E4(i10);
            return this;
        }

        public b L2(String str) {
            j1();
            ((i) this.f10481b).F4(str);
            return this;
        }

        public f2 N1(int i10) {
            return ((i) this.f10481b).N1(i10);
        }

        public b N2(ByteString byteString) {
            j1();
            ((i) this.f10481b).G4(byteString);
            return this;
        }

        public b V1(Iterable<? extends d2> iterable) {
            j1();
            ((i) this.f10481b).t3(iterable);
            return this;
        }

        public b W1(Iterable<? extends f2> iterable) {
            j1();
            ((i) this.f10481b).u3(iterable);
            return this;
        }

        public b Y1(Iterable<? extends m2> iterable) {
            j1();
            ((i) this.f10481b).v3(iterable);
            return this;
        }

        public b Z1(int i10, d2.b bVar) {
            j1();
            ((i) this.f10481b).w3(i10, bVar);
            return this;
        }

        public b a2(int i10, d2 d2Var) {
            j1();
            ((i) this.f10481b).x3(i10, d2Var);
            return this;
        }

        public ByteString b() {
            return ((i) this.f10481b).b();
        }

        public b b2(d2.b bVar) {
            j1();
            ((i) this.f10481b).y3(bVar);
            return this;
        }

        public b c2(d2 d2Var) {
            j1();
            ((i) this.f10481b).z3(d2Var);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((i) this.f10481b).d());
        }

        public b d2(int i10, f2.b bVar) {
            j1();
            ((i) this.f10481b).A3(i10, bVar);
            return this;
        }

        public int e() {
            return ((i) this.f10481b).e();
        }

        public List<f2> e0() {
            return Collections.unmodifiableList(((i) this.f10481b).e0());
        }

        public b e2(int i10, f2 f2Var) {
            j1();
            ((i) this.f10481b).B3(i10, f2Var);
            return this;
        }

        public m2 f(int i10) {
            return ((i) this.f10481b).f(i10);
        }

        public b f2(f2.b bVar) {
            j1();
            ((i) this.f10481b).C3(bVar);
            return this;
        }

        public Syntax g() {
            return ((i) this.f10481b).g();
        }

        public b g2(f2 f2Var) {
            j1();
            ((i) this.f10481b).D3(f2Var);
            return this;
        }

        public String getName() {
            return ((i) this.f10481b).getName();
        }

        public String getVersion() {
            return ((i) this.f10481b).getVersion();
        }

        public int h() {
            return ((i) this.f10481b).h();
        }

        public b h2(int i10, m2.b bVar) {
            j1();
            ((i) this.f10481b).E3(i10, bVar);
            return this;
        }

        public b i2(int i10, m2 m2Var) {
            j1();
            ((i) this.f10481b).F3(i10, m2Var);
            return this;
        }

        public boolean k() {
            return ((i) this.f10481b).k();
        }

        public d2 k0(int i10) {
            return ((i) this.f10481b).k0(i10);
        }

        public ByteString k1() {
            return ((i) this.f10481b).k1();
        }

        public b k2(m2.b bVar) {
            j1();
            ((i) this.f10481b).G3(bVar);
            return this;
        }

        public a3 l() {
            return ((i) this.f10481b).l();
        }

        public b l2(m2 m2Var) {
            j1();
            ((i) this.f10481b).H3(m2Var);
            return this;
        }

        public b m2() {
            j1();
            ((i) this.f10481b).I3();
            return this;
        }

        public int n1() {
            return ((i) this.f10481b).n1();
        }

        public b n2() {
            j1();
            ((i) this.f10481b).J3();
            return this;
        }

        public b o2() {
            j1();
            ((i) this.f10481b).K3();
            return this;
        }

        public b p2() {
            j1();
            ((i) this.f10481b).L3();
            return this;
        }

        public b q2() {
            j1();
            ((i) this.f10481b).M3();
            return this;
        }

        public b r2() {
            j1();
            ((i) this.f10481b).N3();
            return this;
        }

        public List<d2> s0() {
            return Collections.unmodifiableList(((i) this.f10481b).s0());
        }

        public b s2() {
            j1();
            ((i) this.f10481b).O3();
            return this;
        }

        public b t2(a3 a3Var) {
            j1();
            ((i) this.f10481b).Z3(a3Var);
            return this;
        }

        public b v2(int i10) {
            j1();
            ((i) this.f10481b).q4(i10);
            return this;
        }

        public b x2(int i10) {
            j1();
            ((i) this.f10481b).r4(i10);
            return this;
        }

        public b y2(int i10) {
            j1();
            ((i) this.f10481b).s4(i10);
            return this;
        }

        public b z2(int i10, d2.b bVar) {
            j1();
            ((i) this.f10481b).t4(i10, bVar);
            return this;
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        GeneratedMessageLite.B2(i.class, iVar);
    }

    private i() {
    }

    /* access modifiers changed from: private */
    public void A3(int i10, f2.b bVar) {
        Q3();
        this.mixins_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void A4(int i10, m2 m2Var) {
        m2Var.getClass();
        R3();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void B3(int i10, f2 f2Var) {
        f2Var.getClass();
        Q3();
        this.mixins_.add(i10, f2Var);
    }

    /* access modifiers changed from: private */
    public void B4(a3.b bVar) {
        this.sourceContext_ = (a3) bVar.c();
    }

    /* access modifiers changed from: private */
    public void C3(f2.b bVar) {
        Q3();
        this.mixins_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void C4(a3 a3Var) {
        a3Var.getClass();
        this.sourceContext_ = a3Var;
    }

    /* access modifiers changed from: private */
    public void D3(f2 f2Var) {
        f2Var.getClass();
        Q3();
        this.mixins_.add(f2Var);
    }

    /* access modifiers changed from: private */
    public void D4(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void E3(int i10, m2.b bVar) {
        R3();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void E4(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void F3(int i10, m2 m2Var) {
        m2Var.getClass();
        R3();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void F4(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* access modifiers changed from: private */
    public void G3(m2.b bVar) {
        R3();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void G4(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.version_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void H3(m2 m2Var) {
        m2Var.getClass();
        R3();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void I3() {
        this.methods_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void J3() {
        this.mixins_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void K3() {
        this.name_ = S3().getName();
    }

    /* access modifiers changed from: private */
    public void L3() {
        this.options_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void M3() {
        this.sourceContext_ = null;
    }

    /* access modifiers changed from: private */
    public void N3() {
        this.syntax_ = 0;
    }

    /* access modifiers changed from: private */
    public void O3() {
        this.version_ = S3().getVersion();
    }

    private void P3() {
        if (!this.methods_.F()) {
            this.methods_ = GeneratedMessageLite.a2(this.methods_);
        }
    }

    private void Q3() {
        if (!this.mixins_.F()) {
            this.mixins_ = GeneratedMessageLite.a2(this.mixins_);
        }
    }

    private void R3() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.a2(this.options_);
        }
    }

    public static i S3() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void Z3(a3 a3Var) {
        a3Var.getClass();
        a3 a3Var2 = this.sourceContext_;
        if (!(a3Var2 == null || a3Var2 == a3.I2())) {
            a3Var = (a3) ((a3.b) a3.K2(this.sourceContext_).x1(a3Var)).x0();
        }
        this.sourceContext_ = a3Var;
    }

    public static b a4() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b b4(i iVar) {
        return (b) DEFAULT_INSTANCE.T0(iVar);
    }

    public static i c4(InputStream inputStream) throws IOException {
        return (i) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static i d4(InputStream inputStream, o0 o0Var) throws IOException {
        return (i) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i e4(ByteString byteString) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static i f4(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static i g4(w wVar) throws IOException {
        return (i) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static i h4(w wVar, o0 o0Var) throws IOException {
        return (i) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static i i4(InputStream inputStream) throws IOException {
        return (i) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static i k4(InputStream inputStream, o0 o0Var) throws IOException {
        return (i) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i l4(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static i m4(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static i n4(byte[] bArr) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static i o4(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<i> p4() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void q4(int i10) {
        P3();
        this.methods_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void r4(int i10) {
        Q3();
        this.mixins_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void s4(int i10) {
        R3();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void t3(Iterable<? extends d2> iterable) {
        P3();
        a.b0(iterable, this.methods_);
    }

    /* access modifiers changed from: private */
    public void t4(int i10, d2.b bVar) {
        P3();
        this.methods_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void u3(Iterable<? extends f2> iterable) {
        Q3();
        a.b0(iterable, this.mixins_);
    }

    /* access modifiers changed from: private */
    public void u4(int i10, d2 d2Var) {
        d2Var.getClass();
        P3();
        this.methods_.set(i10, d2Var);
    }

    /* access modifiers changed from: private */
    public void v3(Iterable<? extends m2> iterable) {
        R3();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void v4(int i10, f2.b bVar) {
        Q3();
        this.mixins_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void w3(int i10, d2.b bVar) {
        P3();
        this.methods_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void w4(int i10, f2 f2Var) {
        f2Var.getClass();
        Q3();
        this.mixins_.set(i10, f2Var);
    }

    /* access modifiers changed from: private */
    public void x3(int i10, d2 d2Var) {
        d2Var.getClass();
        P3();
        this.methods_.add(i10, d2Var);
    }

    /* access modifiers changed from: private */
    public void x4(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void y3(d2.b bVar) {
        P3();
        this.methods_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void y4(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void z3(d2 d2Var) {
        d2Var.getClass();
        P3();
        this.methods_.add(d2Var);
    }

    /* access modifiers changed from: private */
    public void z4(int i10, m2.b bVar) {
        R3();
        this.options_.set(i10, bVar.c());
    }

    public int E0() {
        return this.mixins_.size();
    }

    public f2 N1(int i10) {
        return this.mixins_.get(i10);
    }

    public e2 T3(int i10) {
        return this.methods_.get(i10);
    }

    public List<? extends e2> U3() {
        return this.methods_;
    }

    public g2 V3(int i10) {
        return this.mixins_.get(i10);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10624a[methodToInvoke.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004Ȉ\u0005\t\u0006\u001b\u0007\f", new Object[]{"name_", "methods_", d2.class, "options_", m2.class, "version_", "sourceContext_", "mixins_", f2.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<i> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (i.class) {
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

    public List<? extends g2> W3() {
        return this.mixins_;
    }

    public n2 X3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> Y3() {
        return this.options_;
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

    public List<f2> e0() {
        return this.mixins_;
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

    public String getVersion() {
        return this.version_;
    }

    public int h() {
        return this.syntax_;
    }

    public boolean k() {
        return this.sourceContext_ != null;
    }

    public d2 k0(int i10) {
        return this.methods_.get(i10);
    }

    public ByteString k1() {
        return ByteString.copyFromUtf8(this.version_);
    }

    public a3 l() {
        a3 a3Var = this.sourceContext_;
        return a3Var == null ? a3.I2() : a3Var;
    }

    public int n1() {
        return this.methods_.size();
    }

    public List<d2> s0() {
        return this.methods_;
    }
}
