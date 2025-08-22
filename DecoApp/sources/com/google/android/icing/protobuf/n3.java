package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.Field;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.a3;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class n3 extends GeneratedMessageLite<n3, b> implements o3 {
    /* access modifiers changed from: private */
    public static final n3 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private static volatile o2<n3> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private h1.k<Field> fields_ = GeneratedMessageLite.F8();
    private String name_ = "";
    private h1.k<String> oneofs_ = GeneratedMessageLite.F8();
    private h1.k<m2> options_ = GeneratedMessageLite.F8();
    private a3 sourceContext_;
    private int syntax_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15845a;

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
                f15845a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15845a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15845a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15845a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15845a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15845a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15845a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.n3.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<n3, b> implements o3 {
        private b() {
            super(n3.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(String str) {
            U8();
            ((n3) this.f15608b).Ya(str);
            return this;
        }

        public b B9(ByteString byteString) {
            U8();
            ((n3) this.f15608b).Za(byteString);
            return this;
        }

        public b C9(int i10, String str) {
            U8();
            ((n3) this.f15608b).ab(i10, str);
            return this;
        }

        public int D0() {
            return ((n3) this.f15608b).D0();
        }

        public b D9(int i10, m2.b bVar) {
            U8();
            ((n3) this.f15608b).bb(i10, bVar);
            return this;
        }

        public b E9(int i10, m2 m2Var) {
            U8();
            ((n3) this.f15608b).cb(i10, m2Var);
            return this;
        }

        public b F9(a3.b bVar) {
            U8();
            ((n3) this.f15608b).db(bVar);
            return this;
        }

        public b G9(a3 a3Var) {
            U8();
            ((n3) this.f15608b).eb(a3Var);
            return this;
        }

        public b H9(Syntax syntax) {
            U8();
            ((n3) this.f15608b).fb(syntax);
            return this;
        }

        public b I9(int i10) {
            U8();
            ((n3) this.f15608b).gb(i10);
            return this;
        }

        public List<String> K() {
            return Collections.unmodifiableList(((n3) this.f15608b).K());
        }

        public List<Field> Z() {
            return Collections.unmodifiableList(((n3) this.f15608b).Z());
        }

        public ByteString b() {
            return ((n3) this.f15608b).b();
        }

        public b c9(Iterable<? extends Field> iterable) {
            U8();
            ((n3) this.f15608b).da(iterable);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((n3) this.f15608b).d());
        }

        public b d9(Iterable<String> iterable) {
            U8();
            ((n3) this.f15608b).ea(iterable);
            return this;
        }

        public int e() {
            return ((n3) this.f15608b).e();
        }

        public b e9(Iterable<? extends m2> iterable) {
            U8();
            ((n3) this.f15608b).fa(iterable);
            return this;
        }

        public m2 f(int i10) {
            return ((n3) this.f15608b).f(i10);
        }

        public b f9(int i10, Field.b bVar) {
            U8();
            ((n3) this.f15608b).ga(i10, bVar);
            return this;
        }

        public Syntax g() {
            return ((n3) this.f15608b).g();
        }

        public b g9(int i10, Field field) {
            U8();
            ((n3) this.f15608b).ha(i10, field);
            return this;
        }

        public String getName() {
            return ((n3) this.f15608b).getName();
        }

        public int h() {
            return ((n3) this.f15608b).h();
        }

        public Field h1(int i10) {
            return ((n3) this.f15608b).h1(i10);
        }

        public b h9(Field.b bVar) {
            U8();
            ((n3) this.f15608b).ia(bVar);
            return this;
        }

        public b i9(Field field) {
            U8();
            ((n3) this.f15608b).ja(field);
            return this;
        }

        public b j9(String str) {
            U8();
            ((n3) this.f15608b).ka(str);
            return this;
        }

        public boolean k() {
            return ((n3) this.f15608b).k();
        }

        public b k9(ByteString byteString) {
            U8();
            ((n3) this.f15608b).la(byteString);
            return this;
        }

        public a3 l() {
            return ((n3) this.f15608b).l();
        }

        public b l9(int i10, m2.b bVar) {
            U8();
            ((n3) this.f15608b).ma(i10, bVar);
            return this;
        }

        public b m9(int i10, m2 m2Var) {
            U8();
            ((n3) this.f15608b).na(i10, m2Var);
            return this;
        }

        public b n9(m2.b bVar) {
            U8();
            ((n3) this.f15608b).oa(bVar);
            return this;
        }

        public int o() {
            return ((n3) this.f15608b).o();
        }

        public b o9(m2 m2Var) {
            U8();
            ((n3) this.f15608b).pa(m2Var);
            return this;
        }

        public b p9() {
            U8();
            ((n3) this.f15608b).qa();
            return this;
        }

        public b q9() {
            U8();
            ((n3) this.f15608b).ra();
            return this;
        }

        public b r9() {
            U8();
            ((n3) this.f15608b).sa();
            return this;
        }

        public String s1(int i10) {
            return ((n3) this.f15608b).s1(i10);
        }

        public b s9() {
            U8();
            ((n3) this.f15608b).ta();
            return this;
        }

        public b t9() {
            U8();
            ((n3) this.f15608b).ua();
            return this;
        }

        public b u9() {
            U8();
            ((n3) this.f15608b).va();
            return this;
        }

        public b v9(a3 a3Var) {
            U8();
            ((n3) this.f15608b).Ea(a3Var);
            return this;
        }

        public b w9(int i10) {
            U8();
            ((n3) this.f15608b).Ua(i10);
            return this;
        }

        public b x9(int i10) {
            U8();
            ((n3) this.f15608b).Va(i10);
            return this;
        }

        public ByteString y0(int i10) {
            return ((n3) this.f15608b).y0(i10);
        }

        public b y9(int i10, Field.b bVar) {
            U8();
            ((n3) this.f15608b).Wa(i10, bVar);
            return this;
        }

        public b z9(int i10, Field field) {
            U8();
            ((n3) this.f15608b).Xa(i10, field);
            return this;
        }
    }

    static {
        n3 n3Var = new n3();
        DEFAULT_INSTANCE = n3Var;
        GeneratedMessageLite.t9(n3.class, n3Var);
    }

    private n3() {
    }

    /* access modifiers changed from: private */
    public void Ea(a3 a3Var) {
        a3Var.getClass();
        a3 a3Var2 = this.sourceContext_;
        if (!(a3Var2 == null || a3Var2 == a3.A9())) {
            a3Var = (a3) ((a3.b) a3.C9(this.sourceContext_).Y8(a3Var)).x0();
        }
        this.sourceContext_ = a3Var;
    }

    public static b Fa() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Ga(n3 n3Var) {
        return (b) DEFAULT_INSTANCE.N7(n3Var);
    }

    public static n3 Ha(InputStream inputStream) throws IOException {
        return (n3) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static n3 Ia(InputStream inputStream, o0 o0Var) throws IOException {
        return (n3) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static n3 Ja(ByteString byteString) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static n3 Ka(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static n3 La(w wVar) throws IOException {
        return (n3) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static n3 Ma(w wVar, o0 o0Var) throws IOException {
        return (n3) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static n3 Na(InputStream inputStream) throws IOException {
        return (n3) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static n3 Oa(InputStream inputStream, o0 o0Var) throws IOException {
        return (n3) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static n3 Pa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static n3 Qa(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static n3 Ra(byte[] bArr) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static n3 Sa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<n3> Ta() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Ua(int i10) {
        wa();
        this.fields_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Va(int i10) {
        ya();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Wa(int i10, Field.b bVar) {
        wa();
        this.fields_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void Xa(int i10, Field field) {
        field.getClass();
        wa();
        this.fields_.set(i10, field);
    }

    /* access modifiers changed from: private */
    public void Ya(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void Za(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void ab(int i10, String str) {
        str.getClass();
        xa();
        this.oneofs_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void bb(int i10, m2.b bVar) {
        ya();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void cb(int i10, m2 m2Var) {
        m2Var.getClass();
        ya();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void da(Iterable<? extends Field> iterable) {
        wa();
        a.b0(iterable, this.fields_);
    }

    /* access modifiers changed from: private */
    public void db(a3.b bVar) {
        this.sourceContext_ = (a3) bVar.c();
    }

    /* access modifiers changed from: private */
    public void ea(Iterable<String> iterable) {
        xa();
        a.b0(iterable, this.oneofs_);
    }

    /* access modifiers changed from: private */
    public void eb(a3 a3Var) {
        a3Var.getClass();
        this.sourceContext_ = a3Var;
    }

    /* access modifiers changed from: private */
    public void fa(Iterable<? extends m2> iterable) {
        ya();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void fb(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void ga(int i10, Field.b bVar) {
        wa();
        this.fields_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void gb(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void ha(int i10, Field field) {
        field.getClass();
        wa();
        this.fields_.add(i10, field);
    }

    /* access modifiers changed from: private */
    public void ia(Field.b bVar) {
        wa();
        this.fields_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void ja(Field field) {
        field.getClass();
        wa();
        this.fields_.add(field);
    }

    /* access modifiers changed from: private */
    public void ka(String str) {
        str.getClass();
        xa();
        this.oneofs_.add(str);
    }

    /* access modifiers changed from: private */
    public void la(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        xa();
        this.oneofs_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void ma(int i10, m2.b bVar) {
        ya();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void na(int i10, m2 m2Var) {
        m2Var.getClass();
        ya();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void oa(m2.b bVar) {
        ya();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void pa(m2 m2Var) {
        m2Var.getClass();
        ya();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void qa() {
        this.fields_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ra() {
        this.name_ = za().getName();
    }

    /* access modifiers changed from: private */
    public void sa() {
        this.oneofs_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ta() {
        this.options_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ua() {
        this.sourceContext_ = null;
    }

    /* access modifiers changed from: private */
    public void va() {
        this.syntax_ = 0;
    }

    private void wa() {
        if (!this.fields_.F()) {
            this.fields_ = GeneratedMessageLite.V8(this.fields_);
        }
    }

    private void xa() {
        if (!this.oneofs_.F()) {
            this.oneofs_ = GeneratedMessageLite.V8(this.oneofs_);
        }
    }

    private void ya() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.V8(this.options_);
        }
    }

    public static n3 za() {
        return DEFAULT_INSTANCE;
    }

    public w0 Aa(int i10) {
        return this.fields_.get(i10);
    }

    public List<? extends w0> Ba() {
        return this.fields_;
    }

    public n2 Ca(int i10) {
        return this.options_.get(i10);
    }

    public int D0() {
        return this.oneofs_.size();
    }

    public List<? extends n2> Da() {
        return this.options_;
    }

    public List<String> K() {
        return this.oneofs_;
    }

    public List<Field> Z() {
        return this.fields_;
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

    public Field h1(int i10) {
        return this.fields_.get(i10);
    }

    public boolean k() {
        return this.sourceContext_ != null;
    }

    public a3 l() {
        a3 a3Var = this.sourceContext_;
        return a3Var == null ? a3.A9() : a3Var;
    }

    public int o() {
        return this.fields_.size();
    }

    public String s1(int i10) {
        return this.oneofs_.get(i10);
    }

    public ByteString y0(int i10) {
        return ByteString.copyFromUtf8(this.oneofs_.get(i10));
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15845a[methodToInvoke.ordinal()]) {
            case 1:
                return new n3();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003Ț\u0004\u001b\u0005\t\u0006\f", new Object[]{"name_", "fields_", Field.class, "oneofs_", "options_", m2.class, "sourceContext_", "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<n3> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (n3.class) {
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
