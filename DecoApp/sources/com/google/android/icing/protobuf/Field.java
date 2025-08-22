package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.m2;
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
    private h1.k<m2> options_ = GeneratedMessageLite.F8();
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
            static final h1.e f15600a = null;

            static {
                f15600a = new b();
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
            return b.f15600a;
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
            static final h1.e f15601a = null;

            static {
                f15601a = new b();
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
            return b.f15601a;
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
        static final /* synthetic */ int[] f15602a;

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
                f15602a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15602a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15602a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15602a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15602a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15602a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15602a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.Field.a.<clinit>():void");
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
            return ((Field) this.f15608b).A();
        }

        public b A9(String str) {
            U8();
            ((Field) this.f15608b).Ua(str);
            return this;
        }

        public b B9(ByteString byteString) {
            U8();
            ((Field) this.f15608b).Va(byteString);
            return this;
        }

        public b C9(int i10) {
            U8();
            ((Field) this.f15608b).Wa(i10);
            return this;
        }

        public String D() {
            return ((Field) this.f15608b).D();
        }

        public b D9(int i10) {
            U8();
            ((Field) this.f15608b).Xa(i10);
            return this;
        }

        public b E9(int i10, m2.b bVar) {
            U8();
            ((Field) this.f15608b).Ya(i10, bVar);
            return this;
        }

        public b F9(int i10, m2 m2Var) {
            U8();
            ((Field) this.f15608b).Za(i10, m2Var);
            return this;
        }

        public b G9(boolean z10) {
            U8();
            ((Field) this.f15608b).ab(z10);
            return this;
        }

        public b H9(String str) {
            U8();
            ((Field) this.f15608b).bb(str);
            return this;
        }

        public String I1() {
            return ((Field) this.f15608b).I1();
        }

        public b I9(ByteString byteString) {
            U8();
            ((Field) this.f15608b).cb(byteString);
            return this;
        }

        public int J1() {
            return ((Field) this.f15608b).J1();
        }

        public ByteString Q1() {
            return ((Field) this.f15608b).Q1();
        }

        public boolean X() {
            return ((Field) this.f15608b).X();
        }

        public ByteString Y() {
            return ((Field) this.f15608b).Y();
        }

        public ByteString b() {
            return ((Field) this.f15608b).b();
        }

        public b c9(Iterable<? extends m2> iterable) {
            U8();
            ((Field) this.f15608b).da(iterable);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((Field) this.f15608b).d());
        }

        public b d9(int i10, m2.b bVar) {
            U8();
            ((Field) this.f15608b).ea(i10, bVar);
            return this;
        }

        public int e() {
            return ((Field) this.f15608b).e();
        }

        public b e9(int i10, m2 m2Var) {
            U8();
            ((Field) this.f15608b).fa(i10, m2Var);
            return this;
        }

        public m2 f(int i10) {
            return ((Field) this.f15608b).f(i10);
        }

        public b f9(m2.b bVar) {
            U8();
            ((Field) this.f15608b).ga(bVar);
            return this;
        }

        public b g9(m2 m2Var) {
            U8();
            ((Field) this.f15608b).ha(m2Var);
            return this;
        }

        public String getName() {
            return ((Field) this.f15608b).getName();
        }

        public int getNumber() {
            return ((Field) this.f15608b).getNumber();
        }

        public int h0() {
            return ((Field) this.f15608b).h0();
        }

        public b h9() {
            U8();
            ((Field) this.f15608b).ia();
            return this;
        }

        public b i9() {
            U8();
            ((Field) this.f15608b).ja();
            return this;
        }

        public b j9() {
            U8();
            ((Field) this.f15608b).ka();
            return this;
        }

        public b k9() {
            U8();
            ((Field) this.f15608b).la();
            return this;
        }

        public b l9() {
            U8();
            ((Field) this.f15608b).ma();
            return this;
        }

        public b m9() {
            U8();
            ((Field) this.f15608b).na();
            return this;
        }

        public b n9() {
            U8();
            ((Field) this.f15608b).oa();
            return this;
        }

        public b o9() {
            U8();
            ((Field) this.f15608b).pa();
            return this;
        }

        public ByteString p() {
            return ((Field) this.f15608b).p();
        }

        public b p9() {
            U8();
            ((Field) this.f15608b).qa();
            return this;
        }

        public String q() {
            return ((Field) this.f15608b).q();
        }

        public b q9() {
            U8();
            ((Field) this.f15608b).ra();
            return this;
        }

        public b r9(int i10) {
            U8();
            ((Field) this.f15608b).La(i10);
            return this;
        }

        public b s9(Cardinality cardinality) {
            U8();
            ((Field) this.f15608b).Ma(cardinality);
            return this;
        }

        public b t9(int i10) {
            U8();
            ((Field) this.f15608b).Na(i10);
            return this;
        }

        public Cardinality u() {
            return ((Field) this.f15608b).u();
        }

        public b u9(String str) {
            U8();
            ((Field) this.f15608b).Oa(str);
            return this;
        }

        public b v9(ByteString byteString) {
            U8();
            ((Field) this.f15608b).Pa(byteString);
            return this;
        }

        public b w9(String str) {
            U8();
            ((Field) this.f15608b).Qa(str);
            return this;
        }

        public b x9(ByteString byteString) {
            U8();
            ((Field) this.f15608b).Ra(byteString);
            return this;
        }

        public b y9(Kind kind) {
            U8();
            ((Field) this.f15608b).Sa(kind);
            return this;
        }

        public int z0() {
            return ((Field) this.f15608b).z0();
        }

        public b z9(int i10) {
            U8();
            ((Field) this.f15608b).Ta(i10);
            return this;
        }
    }

    static {
        Field field = new Field();
        DEFAULT_INSTANCE = field;
        GeneratedMessageLite.t9(Field.class, field);
    }

    private Field() {
    }

    public static Field Aa(ByteString byteString) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static Field Ba(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static Field Ca(w wVar) throws IOException {
        return (Field) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static Field Da(w wVar, o0 o0Var) throws IOException {
        return (Field) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static Field Ea(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static Field Fa(InputStream inputStream, o0 o0Var) throws IOException {
        return (Field) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static Field Ga(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Field Ha(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static Field Ia(byte[] bArr) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static Field Ja(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (Field) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<Field> Ka() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void La(int i10) {
        sa();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Ma(Cardinality cardinality) {
        cardinality.getClass();
        this.cardinality_ = cardinality.getNumber();
    }

    /* access modifiers changed from: private */
    public void Na(int i10) {
        this.cardinality_ = i10;
    }

    /* access modifiers changed from: private */
    public void Oa(String str) {
        str.getClass();
        this.defaultValue_ = str;
    }

    /* access modifiers changed from: private */
    public void Pa(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.defaultValue_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Qa(String str) {
        str.getClass();
        this.jsonName_ = str;
    }

    /* access modifiers changed from: private */
    public void Ra(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.jsonName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Sa(Kind kind) {
        kind.getClass();
        this.kind_ = kind.getNumber();
    }

    /* access modifiers changed from: private */
    public void Ta(int i10) {
        this.kind_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ua(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void Va(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Wa(int i10) {
        this.number_ = i10;
    }

    /* access modifiers changed from: private */
    public void Xa(int i10) {
        this.oneofIndex_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ya(int i10, m2.b bVar) {
        sa();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void Za(int i10, m2 m2Var) {
        m2Var.getClass();
        sa();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void ab(boolean z10) {
        this.packed_ = z10;
    }

    /* access modifiers changed from: private */
    public void bb(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void cb(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.typeUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void da(Iterable<? extends m2> iterable) {
        sa();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void ea(int i10, m2.b bVar) {
        sa();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void fa(int i10, m2 m2Var) {
        m2Var.getClass();
        sa();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void ga(m2.b bVar) {
        sa();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void ha(m2 m2Var) {
        m2Var.getClass();
        sa();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void ia() {
        this.cardinality_ = 0;
    }

    /* access modifiers changed from: private */
    public void ja() {
        this.defaultValue_ = ta().D();
    }

    /* access modifiers changed from: private */
    public void ka() {
        this.jsonName_ = ta().I1();
    }

    /* access modifiers changed from: private */
    public void la() {
        this.kind_ = 0;
    }

    /* access modifiers changed from: private */
    public void ma() {
        this.name_ = ta().getName();
    }

    /* access modifiers changed from: private */
    public void na() {
        this.number_ = 0;
    }

    /* access modifiers changed from: private */
    public void oa() {
        this.oneofIndex_ = 0;
    }

    /* access modifiers changed from: private */
    public void pa() {
        this.options_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void qa() {
        this.packed_ = false;
    }

    /* access modifiers changed from: private */
    public void ra() {
        this.typeUrl_ = ta().q();
    }

    private void sa() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.V8(this.options_);
        }
    }

    public static Field ta() {
        return DEFAULT_INSTANCE;
    }

    public static b wa() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b xa(Field field) {
        return (b) DEFAULT_INSTANCE.N7(field);
    }

    public static Field ya(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static Field za(InputStream inputStream, o0 o0Var) throws IOException {
        return (Field) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public Kind A() {
        Kind forNumber = Kind.forNumber(this.kind_);
        return forNumber == null ? Kind.UNRECOGNIZED : forNumber;
    }

    public String D() {
        return this.defaultValue_;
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

    public n2 ua(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> va() {
        return this.options_;
    }

    public int z0() {
        return this.cardinality_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15602a[methodToInvoke.ordinal()]) {
            case 1:
                return new Field();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\u000b\n\u0000\u0001\u0000\u0001\f\u0002\f\u0003\u0004\u0004Ȉ\u0006Ȉ\u0007\u0004\b\u0007\t\u001b\nȈ\u000bȈ", new Object[]{"kind_", "cardinality_", "number_", "name_", "typeUrl_", "oneofIndex_", "packed_", "options_", m2.class, "jsonName_", "defaultValue_"});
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
}
