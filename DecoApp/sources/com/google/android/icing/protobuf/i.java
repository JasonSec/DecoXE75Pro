package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.a3;
import com.google.android.icing.protobuf.d2;
import com.google.android.icing.protobuf.f2;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.m2;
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
    private h1.k<d2> methods_ = GeneratedMessageLite.F8();
    private h1.k<f2> mixins_ = GeneratedMessageLite.F8();
    private String name_ = "";
    private h1.k<m2> options_ = GeneratedMessageLite.F8();
    private a3 sourceContext_;
    private int syntax_;
    private String version_ = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15751a;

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
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke[] r0 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15751a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15751a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15751a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15751a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15751a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15751a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15751a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.i.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<i, b> implements j {
        private b() {
            super(i.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(int i10) {
            U8();
            ((i) this.f15608b).hb(i10);
            return this;
        }

        public b B9(int i10) {
            U8();
            ((i) this.f15608b).ib(i10);
            return this;
        }

        public b C9(int i10, d2.b bVar) {
            U8();
            ((i) this.f15608b).jb(i10, bVar);
            return this;
        }

        public b D9(int i10, d2 d2Var) {
            U8();
            ((i) this.f15608b).kb(i10, d2Var);
            return this;
        }

        public int E0() {
            return ((i) this.f15608b).E0();
        }

        public b E9(int i10, f2.b bVar) {
            U8();
            ((i) this.f15608b).lb(i10, bVar);
            return this;
        }

        public b F9(int i10, f2 f2Var) {
            U8();
            ((i) this.f15608b).mb(i10, f2Var);
            return this;
        }

        public b G9(String str) {
            U8();
            ((i) this.f15608b).nb(str);
            return this;
        }

        public b H9(ByteString byteString) {
            U8();
            ((i) this.f15608b).ob(byteString);
            return this;
        }

        public b I9(int i10, m2.b bVar) {
            U8();
            ((i) this.f15608b).pb(i10, bVar);
            return this;
        }

        public b J9(int i10, m2 m2Var) {
            U8();
            ((i) this.f15608b).qb(i10, m2Var);
            return this;
        }

        public b K9(a3.b bVar) {
            U8();
            ((i) this.f15608b).rb(bVar);
            return this;
        }

        public b L9(a3 a3Var) {
            U8();
            ((i) this.f15608b).sb(a3Var);
            return this;
        }

        public b M9(Syntax syntax) {
            U8();
            ((i) this.f15608b).tb(syntax);
            return this;
        }

        public f2 N1(int i10) {
            return ((i) this.f15608b).N1(i10);
        }

        public b N9(int i10) {
            U8();
            ((i) this.f15608b).ub(i10);
            return this;
        }

        public b O9(String str) {
            U8();
            ((i) this.f15608b).vb(str);
            return this;
        }

        public b P9(ByteString byteString) {
            U8();
            ((i) this.f15608b).wb(byteString);
            return this;
        }

        public ByteString b() {
            return ((i) this.f15608b).b();
        }

        public b c9(Iterable<? extends d2> iterable) {
            U8();
            ((i) this.f15608b).ka(iterable);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((i) this.f15608b).d());
        }

        public b d9(Iterable<? extends f2> iterable) {
            U8();
            ((i) this.f15608b).la(iterable);
            return this;
        }

        public int e() {
            return ((i) this.f15608b).e();
        }

        public List<f2> e0() {
            return Collections.unmodifiableList(((i) this.f15608b).e0());
        }

        public b e9(Iterable<? extends m2> iterable) {
            U8();
            ((i) this.f15608b).ma(iterable);
            return this;
        }

        public m2 f(int i10) {
            return ((i) this.f15608b).f(i10);
        }

        public b f9(int i10, d2.b bVar) {
            U8();
            ((i) this.f15608b).na(i10, bVar);
            return this;
        }

        public Syntax g() {
            return ((i) this.f15608b).g();
        }

        public b g9(int i10, d2 d2Var) {
            U8();
            ((i) this.f15608b).oa(i10, d2Var);
            return this;
        }

        public String getName() {
            return ((i) this.f15608b).getName();
        }

        public String getVersion() {
            return ((i) this.f15608b).getVersion();
        }

        public int h() {
            return ((i) this.f15608b).h();
        }

        public b h9(d2.b bVar) {
            U8();
            ((i) this.f15608b).pa(bVar);
            return this;
        }

        public b i9(d2 d2Var) {
            U8();
            ((i) this.f15608b).qa(d2Var);
            return this;
        }

        public b j9(int i10, f2.b bVar) {
            U8();
            ((i) this.f15608b).ra(i10, bVar);
            return this;
        }

        public boolean k() {
            return ((i) this.f15608b).k();
        }

        public d2 k0(int i10) {
            return ((i) this.f15608b).k0(i10);
        }

        public ByteString k1() {
            return ((i) this.f15608b).k1();
        }

        public b k9(int i10, f2 f2Var) {
            U8();
            ((i) this.f15608b).sa(i10, f2Var);
            return this;
        }

        public a3 l() {
            return ((i) this.f15608b).l();
        }

        public b l9(f2.b bVar) {
            U8();
            ((i) this.f15608b).ta(bVar);
            return this;
        }

        public b m9(f2 f2Var) {
            U8();
            ((i) this.f15608b).ua(f2Var);
            return this;
        }

        public int n1() {
            return ((i) this.f15608b).n1();
        }

        public b n9(int i10, m2.b bVar) {
            U8();
            ((i) this.f15608b).va(i10, bVar);
            return this;
        }

        public b o9(int i10, m2 m2Var) {
            U8();
            ((i) this.f15608b).wa(i10, m2Var);
            return this;
        }

        public b p9(m2.b bVar) {
            U8();
            ((i) this.f15608b).xa(bVar);
            return this;
        }

        public b q9(m2 m2Var) {
            U8();
            ((i) this.f15608b).ya(m2Var);
            return this;
        }

        public b r9() {
            U8();
            ((i) this.f15608b).za();
            return this;
        }

        public List<d2> s0() {
            return Collections.unmodifiableList(((i) this.f15608b).s0());
        }

        public b s9() {
            U8();
            ((i) this.f15608b).Aa();
            return this;
        }

        public b t9() {
            U8();
            ((i) this.f15608b).Ba();
            return this;
        }

        public b u9() {
            U8();
            ((i) this.f15608b).Ca();
            return this;
        }

        public b v9() {
            U8();
            ((i) this.f15608b).Da();
            return this;
        }

        public b w9() {
            U8();
            ((i) this.f15608b).Ea();
            return this;
        }

        public b x9() {
            U8();
            ((i) this.f15608b).Fa();
            return this;
        }

        public b y9(a3 a3Var) {
            U8();
            ((i) this.f15608b).Qa(a3Var);
            return this;
        }

        public b z9(int i10) {
            U8();
            ((i) this.f15608b).gb(i10);
            return this;
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        GeneratedMessageLite.t9(i.class, iVar);
    }

    private i() {
    }

    /* access modifiers changed from: private */
    public void Aa() {
        this.mixins_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void Ba() {
        this.name_ = Ja().getName();
    }

    /* access modifiers changed from: private */
    public void Ca() {
        this.options_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void Da() {
        this.sourceContext_ = null;
    }

    /* access modifiers changed from: private */
    public void Ea() {
        this.syntax_ = 0;
    }

    /* access modifiers changed from: private */
    public void Fa() {
        this.version_ = Ja().getVersion();
    }

    private void Ga() {
        if (!this.methods_.F()) {
            this.methods_ = GeneratedMessageLite.V8(this.methods_);
        }
    }

    private void Ha() {
        if (!this.mixins_.F()) {
            this.mixins_ = GeneratedMessageLite.V8(this.mixins_);
        }
    }

    private void Ia() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.V8(this.options_);
        }
    }

    public static i Ja() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void Qa(a3 a3Var) {
        a3Var.getClass();
        a3 a3Var2 = this.sourceContext_;
        if (!(a3Var2 == null || a3Var2 == a3.A9())) {
            a3Var = (a3) ((a3.b) a3.C9(this.sourceContext_).Y8(a3Var)).x0();
        }
        this.sourceContext_ = a3Var;
    }

    public static b Ra() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Sa(i iVar) {
        return (b) DEFAULT_INSTANCE.N7(iVar);
    }

    public static i Ta(InputStream inputStream) throws IOException {
        return (i) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static i Ua(InputStream inputStream, o0 o0Var) throws IOException {
        return (i) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i Va(ByteString byteString) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static i Wa(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static i Xa(w wVar) throws IOException {
        return (i) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static i Ya(w wVar, o0 o0Var) throws IOException {
        return (i) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static i Za(InputStream inputStream) throws IOException {
        return (i) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static i ab(InputStream inputStream, o0 o0Var) throws IOException {
        return (i) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i bb(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static i cb(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static i db(byte[] bArr) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static i eb(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (i) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<i> fb() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void gb(int i10) {
        Ga();
        this.methods_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void hb(int i10) {
        Ha();
        this.mixins_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void ib(int i10) {
        Ia();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void jb(int i10, d2.b bVar) {
        Ga();
        this.methods_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void ka(Iterable<? extends d2> iterable) {
        Ga();
        a.b0(iterable, this.methods_);
    }

    /* access modifiers changed from: private */
    public void kb(int i10, d2 d2Var) {
        d2Var.getClass();
        Ga();
        this.methods_.set(i10, d2Var);
    }

    /* access modifiers changed from: private */
    public void la(Iterable<? extends f2> iterable) {
        Ha();
        a.b0(iterable, this.mixins_);
    }

    /* access modifiers changed from: private */
    public void lb(int i10, f2.b bVar) {
        Ha();
        this.mixins_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void ma(Iterable<? extends m2> iterable) {
        Ia();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void mb(int i10, f2 f2Var) {
        f2Var.getClass();
        Ha();
        this.mixins_.set(i10, f2Var);
    }

    /* access modifiers changed from: private */
    public void na(int i10, d2.b bVar) {
        Ga();
        this.methods_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void nb(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void oa(int i10, d2 d2Var) {
        d2Var.getClass();
        Ga();
        this.methods_.add(i10, d2Var);
    }

    /* access modifiers changed from: private */
    public void ob(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void pa(d2.b bVar) {
        Ga();
        this.methods_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void pb(int i10, m2.b bVar) {
        Ia();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void qa(d2 d2Var) {
        d2Var.getClass();
        Ga();
        this.methods_.add(d2Var);
    }

    /* access modifiers changed from: private */
    public void qb(int i10, m2 m2Var) {
        m2Var.getClass();
        Ia();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void ra(int i10, f2.b bVar) {
        Ha();
        this.mixins_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void rb(a3.b bVar) {
        this.sourceContext_ = (a3) bVar.c();
    }

    /* access modifiers changed from: private */
    public void sa(int i10, f2 f2Var) {
        f2Var.getClass();
        Ha();
        this.mixins_.add(i10, f2Var);
    }

    /* access modifiers changed from: private */
    public void sb(a3 a3Var) {
        a3Var.getClass();
        this.sourceContext_ = a3Var;
    }

    /* access modifiers changed from: private */
    public void ta(f2.b bVar) {
        Ha();
        this.mixins_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void tb(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void ua(f2 f2Var) {
        f2Var.getClass();
        Ha();
        this.mixins_.add(f2Var);
    }

    /* access modifiers changed from: private */
    public void ub(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void va(int i10, m2.b bVar) {
        Ia();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void vb(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* access modifiers changed from: private */
    public void wa(int i10, m2 m2Var) {
        m2Var.getClass();
        Ia();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void wb(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.version_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void xa(m2.b bVar) {
        Ia();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void ya(m2 m2Var) {
        m2Var.getClass();
        Ia();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void za() {
        this.methods_ = GeneratedMessageLite.F8();
    }

    public int E0() {
        return this.mixins_.size();
    }

    public e2 Ka(int i10) {
        return this.methods_.get(i10);
    }

    public List<? extends e2> La() {
        return this.methods_;
    }

    public g2 Ma(int i10) {
        return this.mixins_.get(i10);
    }

    public f2 N1(int i10) {
        return this.mixins_.get(i10);
    }

    public List<? extends g2> Na() {
        return this.mixins_;
    }

    public n2 Oa(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> Pa() {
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
        return a3Var == null ? a3.A9() : a3Var;
    }

    public int n1() {
        return this.methods_.size();
    }

    public List<d2> s0() {
        return this.methods_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15751a[methodToInvoke.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004Ȉ\u0005\t\u0006\u001b\u0007\f", new Object[]{"name_", "methods_", d2.class, "options_", m2.class, "version_", "sourceContext_", "mixins_", f2.class, "syntax_"});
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
}
