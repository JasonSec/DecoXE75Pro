package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class Field extends GeneratedMessageLite<Field, b> implements w0 {
    public static final int CARDINALITY_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Field DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    public static final int KIND_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int NUMBER_FIELD_NUMBER = 3;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
    public static final int OPTIONS_FIELD_NUMBER = 9;
    public static final int PACKED_FIELD_NUMBER = 8;
    private static volatile o2<Field> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 6;
    private int cardinality_;
    private String defaultValue_ = "";
    private String jsonName_ = "";
    private int kind_;
    private String name_ = "";
    private int number_;
    private int oneofIndex_;
    private h1.k<m2> options_ = GeneratedMessageLite.f1();
    private boolean packed_;
    private String typeUrl_ = "";

    public enum Cardinality implements h1.c {
        CARDINALITY_UNKNOWN(0),
        CARDINALITY_OPTIONAL(1),
        CARDINALITY_REQUIRED(2),
        CARDINALITY_REPEATED(3),
        UNRECOGNIZED(-1);
        
        public static final int CARDINALITY_OPTIONAL_VALUE = 1;
        public static final int CARDINALITY_REPEATED_VALUE = 3;
        public static final int CARDINALITY_REQUIRED_VALUE = 2;
        public static final int CARDINALITY_UNKNOWN_VALUE = 0;
        private static final h1.d<Cardinality> internalValueMap = null;
        private final int value;

        static class a implements h1.d<Cardinality> {
            a() {
            }

            /* renamed from: b */
            public Cardinality a(int i10) {
                return Cardinality.forNumber(i10);
            }
        }

        private static final class b implements h1.e {

            /* renamed from: a  reason: collision with root package name */
            static final h1.e f10473a = null;

            static {
                f10473a = new b();
            }

            private b() {
            }

            public boolean a(int i10) {
                return Cardinality.forNumber(i10) != null;
            }
        }

        static {
            internalValueMap = new a();
        }

        private Cardinality(int i10) {
            this.value = i10;
        }

        public static Cardinality forNumber(int i10) {
            if (i10 == 0) {
                return CARDINALITY_UNKNOWN;
            }
            if (i10 == 1) {
                return CARDINALITY_OPTIONAL;
            }
            if (i10 == 2) {
                return CARDINALITY_REQUIRED;
            }
            if (i10 != 3) {
                return null;
            }
            return CARDINALITY_REPEATED;
        }

        public static h1.d<Cardinality> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f10473a;
        }

        @Deprecated
        public static Cardinality valueOf(int i10) {
            return forNumber(i10);
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public enum Kind implements h1.c {
        TYPE_UNKNOWN(0),
        TYPE_DOUBLE(1),
        TYPE_FLOAT(2),
        TYPE_INT64(3),
        TYPE_UINT64(4),
        TYPE_INT32(5),
        TYPE_FIXED64(6),
        TYPE_FIXED32(7),
        TYPE_BOOL(8),
        TYPE_STRING(9),
        TYPE_GROUP(10),
        TYPE_MESSAGE(11),
        TYPE_BYTES(12),
        TYPE_UINT32(13),
        TYPE_ENUM(14),
        TYPE_SFIXED32(15),
        TYPE_SFIXED64(16),
        TYPE_SINT32(17),
        TYPE_SINT64(18),
        UNRECOGNIZED(-1);
        
        public static final int TYPE_BOOL_VALUE = 8;
        public static final int TYPE_BYTES_VALUE = 12;
        public static final int TYPE_DOUBLE_VALUE = 1;
        public static final int TYPE_ENUM_VALUE = 14;
        public static final int TYPE_FIXED32_VALUE = 7;
        public static final int TYPE_FIXED64_VALUE = 6;
        public static final int TYPE_FLOAT_VALUE = 2;
        public static final int TYPE_GROUP_VALUE = 10;
        public static final int TYPE_INT32_VALUE = 5;
        public static final int TYPE_INT64_VALUE = 3;
        public static final int TYPE_MESSAGE_VALUE = 11;
        public static final int TYPE_SFIXED32_VALUE = 15;
        public static final int TYPE_SFIXED64_VALUE = 16;
        public static final int TYPE_SINT32_VALUE = 17;
        public static final int TYPE_SINT64_VALUE = 18;
        public static final int TYPE_STRING_VALUE = 9;
        public static final int TYPE_UINT32_VALUE = 13;
        public static final int TYPE_UINT64_VALUE = 4;
        public static final int TYPE_UNKNOWN_VALUE = 0;
        private static final h1.d<Kind> internalValueMap = null;
        private final int value;

        static class a implements h1.d<Kind> {
            a() {
            }

            /* renamed from: b */
            public Kind a(int i10) {
                return Kind.forNumber(i10);
            }
        }

        private static final class b implements h1.e {

            /* renamed from: a  reason: collision with root package name */
            static final h1.e f10474a = null;

            static {
                f10474a = new b();
            }

            private b() {
            }

            public boolean a(int i10) {
                return Kind.forNumber(i10) != null;
            }
        }

        static {
            internalValueMap = new a();
        }

        private Kind(int i10) {
            this.value = i10;
        }

        public static Kind forNumber(int i10) {
            switch (i10) {
                case 0:
                    return TYPE_UNKNOWN;
                case 1:
                    return TYPE_DOUBLE;
                case 2:
                    return TYPE_FLOAT;
                case 3:
                    return TYPE_INT64;
                case 4:
                    return TYPE_UINT64;
                case 5:
                    return TYPE_INT32;
                case 6:
                    return TYPE_FIXED64;
                case 7:
                    return TYPE_FIXED32;
                case 8:
                    return TYPE_BOOL;
                case 9:
                    return TYPE_STRING;
                case 10:
                    return TYPE_GROUP;
                case 11:
                    return TYPE_MESSAGE;
                case 12:
                    return TYPE_BYTES;
                case 13:
                    return TYPE_UINT32;
                case 14:
                    return TYPE_ENUM;
                case 15:
                    return TYPE_SFIXED32;
                case 16:
                    return TYPE_SFIXED64;
                case 17:
                    return TYPE_SINT32;
                case 18:
                    return TYPE_SINT64;
                default:
                    return null;
            }
        }

        public static h1.d<Kind> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f10474a;
        }

        @Deprecated
        public static Kind valueOf(int i10) {
            return forNumber(i10);
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10475a;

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
                f10475a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10475a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10475a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10475a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10475a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10475a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10475a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Field.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<Field, b> implements w0 {
        private b() {
            super(Field.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public Kind A() {
            return ((Field) this.f10481b).A();
        }

        public b A2(int i10) {
            j1();
            ((Field) this.f10481b).g4(i10);
            return this;
        }

        public b B2(int i10, m2.b bVar) {
            j1();
            ((Field) this.f10481b).h4(i10, bVar);
            return this;
        }

        public b C2(int i10, m2 m2Var) {
            j1();
            ((Field) this.f10481b).i4(i10, m2Var);
            return this;
        }

        public String D() {
            return ((Field) this.f10481b).D();
        }

        public b D2(boolean z10) {
            j1();
            ((Field) this.f10481b).k4(z10);
            return this;
        }

        public b E2(String str) {
            j1();
            ((Field) this.f10481b).l4(str);
            return this;
        }

        public b F2(ByteString byteString) {
            j1();
            ((Field) this.f10481b).m4(byteString);
            return this;
        }

        public String I1() {
            return ((Field) this.f10481b).I1();
        }

        public int J1() {
            return ((Field) this.f10481b).J1();
        }

        public ByteString Q1() {
            return ((Field) this.f10481b).Q1();
        }

        public b V1(Iterable<? extends m2> iterable) {
            j1();
            ((Field) this.f10481b).m3(iterable);
            return this;
        }

        public b W1(int i10, m2.b bVar) {
            j1();
            ((Field) this.f10481b).n3(i10, bVar);
            return this;
        }

        public boolean X() {
            return ((Field) this.f10481b).X();
        }

        public ByteString Y() {
            return ((Field) this.f10481b).Y();
        }

        public b Y1(int i10, m2 m2Var) {
            j1();
            ((Field) this.f10481b).o3(i10, m2Var);
            return this;
        }

        public b Z1(m2.b bVar) {
            j1();
            ((Field) this.f10481b).p3(bVar);
            return this;
        }

        public b a2(m2 m2Var) {
            j1();
            ((Field) this.f10481b).q3(m2Var);
            return this;
        }

        public ByteString b() {
            return ((Field) this.f10481b).b();
        }

        public b b2() {
            j1();
            ((Field) this.f10481b).r3();
            return this;
        }

        public b c2() {
            j1();
            ((Field) this.f10481b).s3();
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((Field) this.f10481b).d());
        }

        public b d2() {
            j1();
            ((Field) this.f10481b).t3();
            return this;
        }

        public int e() {
            return ((Field) this.f10481b).e();
        }

        public b e2() {
            j1();
            ((Field) this.f10481b).u3();
            return this;
        }

        public m2 f(int i10) {
            return ((Field) this.f10481b).f(i10);
        }

        public b f2() {
            j1();
            ((Field) this.f10481b).v3();
            return this;
        }

        public b g2() {
            j1();
            ((Field) this.f10481b).w3();
            return this;
        }

        public String getName() {
            return ((Field) this.f10481b).getName();
        }

        public int getNumber() {
            return ((Field) this.f10481b).getNumber();
        }

        public int h0() {
            return ((Field) this.f10481b).h0();
        }

        public b h2() {
            j1();
            ((Field) this.f10481b).x3();
            return this;
        }

        public b i2() {
            j1();
            ((Field) this.f10481b).y3();
            return this;
        }

        public b k2() {
            j1();
            ((Field) this.f10481b).z3();
            return this;
        }

        public b l2() {
            j1();
            ((Field) this.f10481b).A3();
            return this;
        }

        public b m2(int i10) {
            j1();
            ((Field) this.f10481b).U3(i10);
            return this;
        }

        public b n2(Cardinality cardinality) {
            j1();
            ((Field) this.f10481b).V3(cardinality);
            return this;
        }

        public b o2(int i10) {
            j1();
            ((Field) this.f10481b).W3(i10);
            return this;
        }

        public ByteString p() {
            return ((Field) this.f10481b).p();
        }

        public b p2(String str) {
            j1();
            ((Field) this.f10481b).X3(str);
            return this;
        }

        public String q() {
            return ((Field) this.f10481b).q();
        }

        public b q2(ByteString byteString) {
            j1();
            ((Field) this.f10481b).Y3(byteString);
            return this;
        }

        public b r2(String str) {
            j1();
            ((Field) this.f10481b).Z3(str);
            return this;
        }

        public b s2(ByteString byteString) {
            j1();
            ((Field) this.f10481b).a4(byteString);
            return this;
        }

        public b t2(Kind kind) {
            j1();
            ((Field) this.f10481b).b4(kind);
            return this;
        }

        public Cardinality u() {
            return ((Field) this.f10481b).u();
        }

        public b v2(int i10) {
            j1();
            ((Field) this.f10481b).c4(i10);
            return this;
        }

        public b x2(String str) {
            j1();
            ((Field) this.f10481b).d4(str);
            return this;
        }

        public b y2(ByteString byteString) {
            j1();
            ((Field) this.f10481b).e4(byteString);
            return this;
        }

        public int z0() {
            return ((Field) this.f10481b).z0();
        }

        public b z2(int i10) {
            j1();
            ((Field) this.f10481b).f4(i10);
            return this;
        }
    }

    static {
        Field field = new Field();
        DEFAULT_INSTANCE = field;
        GeneratedMessageLite.B2(Field.class, field);
    }

    private Field() {
    }

    /* access modifiers changed from: private */
    public void A3() {
        this.typeUrl_ = C3().q();
    }

    private void B3() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.a2(this.options_);
        }
    }

    public static Field C3() {
        return DEFAULT_INSTANCE;
    }

    public static b F3() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b G3(Field field) {
        return (b) DEFAULT_INSTANCE.T0(field);
    }

    public static Field H3(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static Field I3(InputStream inputStream, o0 o0Var) throws IOException {
        return (Field) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static Field J3(ByteString byteString) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static Field K3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static Field L3(w wVar) throws IOException {
        return (Field) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static Field M3(w wVar, o0 o0Var) throws IOException {
        return (Field) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static Field N3(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static Field O3(InputStream inputStream, o0 o0Var) throws IOException {
        return (Field) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static Field P3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Field Q3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static Field R3(byte[] bArr) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static Field S3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<Field> T3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void U3(int i10) {
        B3();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void V3(Cardinality cardinality) {
        cardinality.getClass();
        this.cardinality_ = cardinality.getNumber();
    }

    /* access modifiers changed from: private */
    public void W3(int i10) {
        this.cardinality_ = i10;
    }

    /* access modifiers changed from: private */
    public void X3(String str) {
        str.getClass();
        this.defaultValue_ = str;
    }

    /* access modifiers changed from: private */
    public void Y3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.defaultValue_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Z3(String str) {
        str.getClass();
        this.jsonName_ = str;
    }

    /* access modifiers changed from: private */
    public void a4(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.jsonName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void b4(Kind kind) {
        kind.getClass();
        this.kind_ = kind.getNumber();
    }

    /* access modifiers changed from: private */
    public void c4(int i10) {
        this.kind_ = i10;
    }

    /* access modifiers changed from: private */
    public void d4(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void e4(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void f4(int i10) {
        this.number_ = i10;
    }

    /* access modifiers changed from: private */
    public void g4(int i10) {
        this.oneofIndex_ = i10;
    }

    /* access modifiers changed from: private */
    public void h4(int i10, m2.b bVar) {
        B3();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void i4(int i10, m2 m2Var) {
        m2Var.getClass();
        B3();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void k4(boolean z10) {
        this.packed_ = z10;
    }

    /* access modifiers changed from: private */
    public void l4(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void m3(Iterable<? extends m2> iterable) {
        B3();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void m4(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.typeUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void n3(int i10, m2.b bVar) {
        B3();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void o3(int i10, m2 m2Var) {
        m2Var.getClass();
        B3();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void p3(m2.b bVar) {
        B3();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void q3(m2 m2Var) {
        m2Var.getClass();
        B3();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void r3() {
        this.cardinality_ = 0;
    }

    /* access modifiers changed from: private */
    public void s3() {
        this.defaultValue_ = C3().D();
    }

    /* access modifiers changed from: private */
    public void t3() {
        this.jsonName_ = C3().I1();
    }

    /* access modifiers changed from: private */
    public void u3() {
        this.kind_ = 0;
    }

    /* access modifiers changed from: private */
    public void v3() {
        this.name_ = C3().getName();
    }

    /* access modifiers changed from: private */
    public void w3() {
        this.number_ = 0;
    }

    /* access modifiers changed from: private */
    public void x3() {
        this.oneofIndex_ = 0;
    }

    /* access modifiers changed from: private */
    public void y3() {
        this.options_ = GeneratedMessageLite.f1();
    }

    /* access modifiers changed from: private */
    public void z3() {
        this.packed_ = false;
    }

    public Kind A() {
        Kind forNumber = Kind.forNumber(this.kind_);
        return forNumber == null ? Kind.UNRECOGNIZED : forNumber;
    }

    public String D() {
        return this.defaultValue_;
    }

    public n2 D3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> E3() {
        return this.options_;
    }

    public String I1() {
        return this.jsonName_;
    }

    public int J1() {
        return this.kind_;
    }

    public ByteString Q1() {
        return ByteString.copyFromUtf8(this.jsonName_);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10475a[methodToInvoke.ordinal()]) {
            case 1:
                return new Field();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\u000b\n\u0000\u0001\u0000\u0001\f\u0002\f\u0003\u0004\u0004Ȉ\u0006Ȉ\u0007\u0004\b\u0007\t\u001b\nȈ\u000bȈ", new Object[]{"kind_", "cardinality_", "number_", "name_", "typeUrl_", "oneofIndex_", "packed_", "options_", m2.class, "jsonName_", "defaultValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<Field> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (Field.class) {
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

    public boolean X() {
        return this.packed_;
    }

    public ByteString Y() {
        return ByteString.copyFromUtf8(this.defaultValue_);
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

    public String getName() {
        return this.name_;
    }

    public int getNumber() {
        return this.number_;
    }

    public int h0() {
        return this.oneofIndex_;
    }

    public ByteString p() {
        return ByteString.copyFromUtf8(this.typeUrl_);
    }

    public String q() {
        return this.typeUrl_;
    }

    public Cardinality u() {
        Cardinality forNumber = Cardinality.forNumber(this.cardinality_);
        return forNumber == null ? Cardinality.UNRECOGNIZED : forNumber;
    }

    public int z0() {
        return this.cardinality_;
    }
}
