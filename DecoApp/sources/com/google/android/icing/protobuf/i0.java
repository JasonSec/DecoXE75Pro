package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.a3;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.k0;
import com.google.android.icing.protobuf.m2;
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
    private h1.k<k0> enumvalue_ = GeneratedMessageLite.F8();
    private String name_ = "";
    private h1.k<m2> options_ = GeneratedMessageLite.F8();
    private a3 sourceContext_;
    private int syntax_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15752a;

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
                f15752a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15752a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15752a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15752a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15752a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15752a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15752a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.i0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<i0, b> implements j0 {
        private b() {
            super(i0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(a3.b bVar) {
            U8();
            ((i0) this.f15608b).Sa(bVar);
            return this;
        }

        public b B9(a3 a3Var) {
            U8();
            ((i0) this.f15608b).Ta(a3Var);
            return this;
        }

        public b C9(Syntax syntax) {
            U8();
            ((i0) this.f15608b).Ua(syntax);
            return this;
        }

        public b D9(int i10) {
            U8();
            ((i0) this.f15608b).Va(i10);
            return this;
        }

        public int E1() {
            return ((i0) this.f15608b).E1();
        }

        public ByteString b() {
            return ((i0) this.f15608b).b();
        }

        public b c9(Iterable<? extends k0> iterable) {
            U8();
            ((i0) this.f15608b).Y9(iterable);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((i0) this.f15608b).d());
        }

        public b d9(Iterable<? extends m2> iterable) {
            U8();
            ((i0) this.f15608b).Z9(iterable);
            return this;
        }

        public int e() {
            return ((i0) this.f15608b).e();
        }

        public b e9(int i10, k0.b bVar) {
            U8();
            ((i0) this.f15608b).aa(i10, bVar);
            return this;
        }

        public m2 f(int i10) {
            return ((i0) this.f15608b).f(i10);
        }

        public k0 f0(int i10) {
            return ((i0) this.f15608b).f0(i10);
        }

        public b f9(int i10, k0 k0Var) {
            U8();
            ((i0) this.f15608b).ba(i10, k0Var);
            return this;
        }

        public Syntax g() {
            return ((i0) this.f15608b).g();
        }

        public b g9(k0.b bVar) {
            U8();
            ((i0) this.f15608b).ca(bVar);
            return this;
        }

        public String getName() {
            return ((i0) this.f15608b).getName();
        }

        public int h() {
            return ((i0) this.f15608b).h();
        }

        public b h9(k0 k0Var) {
            U8();
            ((i0) this.f15608b).da(k0Var);
            return this;
        }

        public List<k0> i0() {
            return Collections.unmodifiableList(((i0) this.f15608b).i0());
        }

        public b i9(int i10, m2.b bVar) {
            U8();
            ((i0) this.f15608b).ea(i10, bVar);
            return this;
        }

        public b j9(int i10, m2 m2Var) {
            U8();
            ((i0) this.f15608b).fa(i10, m2Var);
            return this;
        }

        public boolean k() {
            return ((i0) this.f15608b).k();
        }

        public b k9(m2.b bVar) {
            U8();
            ((i0) this.f15608b).ga(bVar);
            return this;
        }

        public a3 l() {
            return ((i0) this.f15608b).l();
        }

        public b l9(m2 m2Var) {
            U8();
            ((i0) this.f15608b).ha(m2Var);
            return this;
        }

        public b m9() {
            U8();
            ((i0) this.f15608b).ia();
            return this;
        }

        public b n9() {
            U8();
            ((i0) this.f15608b).ja();
            return this;
        }

        public b o9() {
            U8();
            ((i0) this.f15608b).ka();
            return this;
        }

        public b p9() {
            U8();
            ((i0) this.f15608b).la();
            return this;
        }

        public b q9() {
            U8();
            ((i0) this.f15608b).ma();
            return this;
        }

        public b r9(a3 a3Var) {
            U8();
            ((i0) this.f15608b).ua(a3Var);
            return this;
        }

        public b s9(int i10) {
            U8();
            ((i0) this.f15608b).Ka(i10);
            return this;
        }

        public b t9(int i10) {
            U8();
            ((i0) this.f15608b).La(i10);
            return this;
        }

        public b u9(int i10, k0.b bVar) {
            U8();
            ((i0) this.f15608b).Ma(i10, bVar);
            return this;
        }

        public b v9(int i10, k0 k0Var) {
            U8();
            ((i0) this.f15608b).Na(i10, k0Var);
            return this;
        }

        public b w9(String str) {
            U8();
            ((i0) this.f15608b).Oa(str);
            return this;
        }

        public b x9(ByteString byteString) {
            U8();
            ((i0) this.f15608b).Pa(byteString);
            return this;
        }

        public b y9(int i10, m2.b bVar) {
            U8();
            ((i0) this.f15608b).Qa(i10, bVar);
            return this;
        }

        public b z9(int i10, m2 m2Var) {
            U8();
            ((i0) this.f15608b).Ra(i10, m2Var);
            return this;
        }
    }

    static {
        i0 i0Var = new i0();
        DEFAULT_INSTANCE = i0Var;
        GeneratedMessageLite.t9(i0.class, i0Var);
    }

    private i0() {
    }

    public static i0 Aa(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static i0 Ba(w wVar) throws IOException {
        return (i0) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static i0 Ca(w wVar, o0 o0Var) throws IOException {
        return (i0) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static i0 Da(InputStream inputStream) throws IOException {
        return (i0) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static i0 Ea(InputStream inputStream, o0 o0Var) throws IOException {
        return (i0) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i0 Fa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static i0 Ga(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static i0 Ha(byte[] bArr) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static i0 Ia(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<i0> Ja() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Ka(int i10) {
        na();
        this.enumvalue_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void La(int i10) {
        oa();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Ma(int i10, k0.b bVar) {
        na();
        this.enumvalue_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void Na(int i10, k0 k0Var) {
        k0Var.getClass();
        na();
        this.enumvalue_.set(i10, k0Var);
    }

    /* access modifiers changed from: private */
    public void Oa(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void Pa(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Qa(int i10, m2.b bVar) {
        oa();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void Ra(int i10, m2 m2Var) {
        m2Var.getClass();
        oa();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void Sa(a3.b bVar) {
        this.sourceContext_ = (a3) bVar.c();
    }

    /* access modifiers changed from: private */
    public void Ta(a3 a3Var) {
        a3Var.getClass();
        this.sourceContext_ = a3Var;
    }

    /* access modifiers changed from: private */
    public void Ua(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void Va(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void Y9(Iterable<? extends k0> iterable) {
        na();
        a.b0(iterable, this.enumvalue_);
    }

    /* access modifiers changed from: private */
    public void Z9(Iterable<? extends m2> iterable) {
        oa();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void aa(int i10, k0.b bVar) {
        na();
        this.enumvalue_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void ba(int i10, k0 k0Var) {
        k0Var.getClass();
        na();
        this.enumvalue_.add(i10, k0Var);
    }

    /* access modifiers changed from: private */
    public void ca(k0.b bVar) {
        na();
        this.enumvalue_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void da(k0 k0Var) {
        k0Var.getClass();
        na();
        this.enumvalue_.add(k0Var);
    }

    /* access modifiers changed from: private */
    public void ea(int i10, m2.b bVar) {
        oa();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void fa(int i10, m2 m2Var) {
        m2Var.getClass();
        oa();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void ga(m2.b bVar) {
        oa();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void ha(m2 m2Var) {
        m2Var.getClass();
        oa();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void ia() {
        this.enumvalue_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ja() {
        this.name_ = pa().getName();
    }

    /* access modifiers changed from: private */
    public void ka() {
        this.options_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void la() {
        this.sourceContext_ = null;
    }

    /* access modifiers changed from: private */
    public void ma() {
        this.syntax_ = 0;
    }

    private void na() {
        if (!this.enumvalue_.F()) {
            this.enumvalue_ = GeneratedMessageLite.V8(this.enumvalue_);
        }
    }

    private void oa() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.V8(this.options_);
        }
    }

    public static i0 pa() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void ua(a3 a3Var) {
        a3Var.getClass();
        a3 a3Var2 = this.sourceContext_;
        if (!(a3Var2 == null || a3Var2 == a3.A9())) {
            a3Var = (a3) ((a3.b) a3.C9(this.sourceContext_).Y8(a3Var)).x0();
        }
        this.sourceContext_ = a3Var;
    }

    public static b va() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b wa(i0 i0Var) {
        return (b) DEFAULT_INSTANCE.N7(i0Var);
    }

    public static i0 xa(InputStream inputStream) throws IOException {
        return (i0) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static i0 ya(InputStream inputStream, o0 o0Var) throws IOException {
        return (i0) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i0 za(ByteString byteString) throws InvalidProtocolBufferException {
        return (i0) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public int E1() {
        return this.enumvalue_.size();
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
        return a3Var == null ? a3.A9() : a3Var;
    }

    public l0 qa(int i10) {
        return this.enumvalue_.get(i10);
    }

    public List<? extends l0> ra() {
        return this.enumvalue_;
    }

    public n2 sa(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> ta() {
        return this.options_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15752a[methodToInvoke.ordinal()]) {
            case 1:
                return new i0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004\t\u0005\f", new Object[]{"name_", "enumvalue_", k0.class, "options_", m2.class, "sourceContext_", "syntax_"});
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
}
