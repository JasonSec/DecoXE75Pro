package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Field;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.a3;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.m2;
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
    private h1.k<Field> fields_ = GeneratedMessageLite.f1();
    private String name_ = "";
    private h1.k<String> oneofs_ = GeneratedMessageLite.f1();
    private h1.k<m2> options_ = GeneratedMessageLite.f1();
    private a3 sourceContext_;
    private int syntax_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10718a;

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
                f10718a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10718a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10718a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10718a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10718a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10718a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10718a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.n3.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<n3, b> implements o3 {
        private b() {
            super(n3.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A2(int i10, m2.b bVar) {
            j1();
            ((n3) this.f10481b).l4(i10, bVar);
            return this;
        }

        public b B2(int i10, m2 m2Var) {
            j1();
            ((n3) this.f10481b).m4(i10, m2Var);
            return this;
        }

        public b C2(a3.b bVar) {
            j1();
            ((n3) this.f10481b).n4(bVar);
            return this;
        }

        public int D0() {
            return ((n3) this.f10481b).D0();
        }

        public b D2(a3 a3Var) {
            j1();
            ((n3) this.f10481b).o4(a3Var);
            return this;
        }

        public b E2(Syntax syntax) {
            j1();
            ((n3) this.f10481b).p4(syntax);
            return this;
        }

        public b F2(int i10) {
            j1();
            ((n3) this.f10481b).q4(i10);
            return this;
        }

        public List<String> K() {
            return Collections.unmodifiableList(((n3) this.f10481b).K());
        }

        public b V1(Iterable<? extends Field> iterable) {
            j1();
            ((n3) this.f10481b).m3(iterable);
            return this;
        }

        public b W1(Iterable<String> iterable) {
            j1();
            ((n3) this.f10481b).n3(iterable);
            return this;
        }

        public b Y1(Iterable<? extends m2> iterable) {
            j1();
            ((n3) this.f10481b).o3(iterable);
            return this;
        }

        public List<Field> Z() {
            return Collections.unmodifiableList(((n3) this.f10481b).Z());
        }

        public b Z1(int i10, Field.b bVar) {
            j1();
            ((n3) this.f10481b).p3(i10, bVar);
            return this;
        }

        public b a2(int i10, Field field) {
            j1();
            ((n3) this.f10481b).q3(i10, field);
            return this;
        }

        public ByteString b() {
            return ((n3) this.f10481b).b();
        }

        public b b2(Field.b bVar) {
            j1();
            ((n3) this.f10481b).r3(bVar);
            return this;
        }

        public b c2(Field field) {
            j1();
            ((n3) this.f10481b).s3(field);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((n3) this.f10481b).d());
        }

        public b d2(String str) {
            j1();
            ((n3) this.f10481b).t3(str);
            return this;
        }

        public int e() {
            return ((n3) this.f10481b).e();
        }

        public b e2(ByteString byteString) {
            j1();
            ((n3) this.f10481b).u3(byteString);
            return this;
        }

        public m2 f(int i10) {
            return ((n3) this.f10481b).f(i10);
        }

        public b f2(int i10, m2.b bVar) {
            j1();
            ((n3) this.f10481b).v3(i10, bVar);
            return this;
        }

        public Syntax g() {
            return ((n3) this.f10481b).g();
        }

        public b g2(int i10, m2 m2Var) {
            j1();
            ((n3) this.f10481b).w3(i10, m2Var);
            return this;
        }

        public String getName() {
            return ((n3) this.f10481b).getName();
        }

        public int h() {
            return ((n3) this.f10481b).h();
        }

        public Field h1(int i10) {
            return ((n3) this.f10481b).h1(i10);
        }

        public b h2(m2.b bVar) {
            j1();
            ((n3) this.f10481b).x3(bVar);
            return this;
        }

        public b i2(m2 m2Var) {
            j1();
            ((n3) this.f10481b).y3(m2Var);
            return this;
        }

        public boolean k() {
            return ((n3) this.f10481b).k();
        }

        public b k2() {
            j1();
            ((n3) this.f10481b).z3();
            return this;
        }

        public a3 l() {
            return ((n3) this.f10481b).l();
        }

        public b l2() {
            j1();
            ((n3) this.f10481b).A3();
            return this;
        }

        public b m2() {
            j1();
            ((n3) this.f10481b).B3();
            return this;
        }

        public b n2() {
            j1();
            ((n3) this.f10481b).C3();
            return this;
        }

        public int o() {
            return ((n3) this.f10481b).o();
        }

        public b o2() {
            j1();
            ((n3) this.f10481b).D3();
            return this;
        }

        public b p2() {
            j1();
            ((n3) this.f10481b).E3();
            return this;
        }

        public b q2(a3 a3Var) {
            j1();
            ((n3) this.f10481b).N3(a3Var);
            return this;
        }

        public b r2(int i10) {
            j1();
            ((n3) this.f10481b).d4(i10);
            return this;
        }

        public String s1(int i10) {
            return ((n3) this.f10481b).s1(i10);
        }

        public b s2(int i10) {
            j1();
            ((n3) this.f10481b).e4(i10);
            return this;
        }

        public b t2(int i10, Field.b bVar) {
            j1();
            ((n3) this.f10481b).f4(i10, bVar);
            return this;
        }

        public b v2(int i10, Field field) {
            j1();
            ((n3) this.f10481b).g4(i10, field);
            return this;
        }

        public b x2(String str) {
            j1();
            ((n3) this.f10481b).h4(str);
            return this;
        }

        public ByteString y0(int i10) {
            return ((n3) this.f10481b).y0(i10);
        }

        public b y2(ByteString byteString) {
            j1();
            ((n3) this.f10481b).i4(byteString);
            return this;
        }

        public b z2(int i10, String str) {
            j1();
            ((n3) this.f10481b).k4(i10, str);
            return this;
        }
    }

    static {
        n3 n3Var = new n3();
        DEFAULT_INSTANCE = n3Var;
        GeneratedMessageLite.B2(n3.class, n3Var);
    }

    private n3() {
    }

    /* access modifiers changed from: private */
    public void A3() {
        this.name_ = I3().getName();
    }

    /* access modifiers changed from: private */
    public void B3() {
        this.oneofs_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void C3() {
        this.options_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void D3() {
        this.sourceContext_ = null;
    }

    /* access modifiers changed from: private */
    public void E3() {
        this.syntax_ = 0;
    }

    private void F3() {
        if (!this.fields_.F()) {
            this.fields_ = GeneratedMessageLite.a2(this.fields_);
        }
    }

    private void G3() {
        if (!this.oneofs_.F()) {
            this.oneofs_ = GeneratedMessageLite.a2(this.oneofs_);
        }
    }

    private void H3() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.a2(this.options_);
        }
    }

    public static n3 I3() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void N3(a3 a3Var) {
        a3Var.getClass();
        a3 a3Var2 = this.sourceContext_;
        if (!(a3Var2 == null || a3Var2 == a3.I2())) {
            a3Var = (a3) ((a3.b) a3.K2(this.sourceContext_).x1(a3Var)).x0();
        }
        this.sourceContext_ = a3Var;
    }

    public static b O3() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b P3(n3 n3Var) {
        return (b) DEFAULT_INSTANCE.T0(n3Var);
    }

    public static n3 Q3(InputStream inputStream) throws IOException {
        return (n3) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static n3 R3(InputStream inputStream, o0 o0Var) throws IOException {
        return (n3) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static n3 S3(ByteString byteString) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static n3 T3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static n3 U3(w wVar) throws IOException {
        return (n3) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static n3 V3(w wVar, o0 o0Var) throws IOException {
        return (n3) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static n3 W3(InputStream inputStream) throws IOException {
        return (n3) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static n3 X3(InputStream inputStream, o0 o0Var) throws IOException {
        return (n3) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static n3 Y3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static n3 Z3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static n3 a4(byte[] bArr) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static n3 b4(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (n3) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<n3> c4() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void d4(int i10) {
        F3();
        this.fields_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void e4(int i10) {
        H3();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void f4(int i10, Field.b bVar) {
        F3();
        this.fields_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void g4(int i10, Field field) {
        field.getClass();
        F3();
        this.fields_.set(i10, field);
    }

    /* access modifiers changed from: private */
    public void h4(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void i4(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void k4(int i10, String str) {
        str.getClass();
        G3();
        this.oneofs_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void l4(int i10, m2.b bVar) {
        H3();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void m3(Iterable<? extends Field> iterable) {
        F3();
        a.b0(iterable, this.fields_);
    }

    /* access modifiers changed from: private */
    public void m4(int i10, m2 m2Var) {
        m2Var.getClass();
        H3();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void n3(Iterable<String> iterable) {
        G3();
        a.b0(iterable, this.oneofs_);
    }

    /* access modifiers changed from: private */
    public void n4(a3.b bVar) {
        this.sourceContext_ = (a3) bVar.c();
    }

    /* access modifiers changed from: private */
    public void o3(Iterable<? extends m2> iterable) {
        H3();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void o4(a3 a3Var) {
        a3Var.getClass();
        this.sourceContext_ = a3Var;
    }

    /* access modifiers changed from: private */
    public void p3(int i10, Field.b bVar) {
        F3();
        this.fields_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void p4(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void q3(int i10, Field field) {
        field.getClass();
        F3();
        this.fields_.add(i10, field);
    }

    /* access modifiers changed from: private */
    public void q4(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void r3(Field.b bVar) {
        F3();
        this.fields_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void s3(Field field) {
        field.getClass();
        F3();
        this.fields_.add(field);
    }

    /* access modifiers changed from: private */
    public void t3(String str) {
        str.getClass();
        G3();
        this.oneofs_.add(str);
    }

    /* access modifiers changed from: private */
    public void u3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        G3();
        this.oneofs_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void v3(int i10, m2.b bVar) {
        H3();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void w3(int i10, m2 m2Var) {
        m2Var.getClass();
        H3();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void x3(m2.b bVar) {
        H3();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void y3(m2 m2Var) {
        m2Var.getClass();
        H3();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void z3() {
        this.fields_ = GeneratedMessageLite.f1();
    }

    public int D0() {
        return this.oneofs_.size();
    }

    public w0 J3(int i10) {
        return this.fields_.get(i10);
    }

    public List<String> K() {
        return this.oneofs_;
    }

    public List<? extends w0> K3() {
        return this.fields_;
    }

    public n2 L3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> M3() {
        return this.options_;
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10718a[methodToInvoke.ordinal()]) {
            case 1:
                return new n3();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003Ț\u0004\u001b\u0005\t\u0006\f", new Object[]{"name_", "fields_", Field.class, "oneofs_", "options_", m2.class, "sourceContext_", "syntax_"});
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
        return a3Var == null ? a3.I2() : a3Var;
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
}
