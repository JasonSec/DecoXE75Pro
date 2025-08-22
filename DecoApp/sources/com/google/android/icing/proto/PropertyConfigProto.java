package com.google.android.icing.proto;

import com.google.android.icing.proto.StringIndexingConfig;
import com.google.android.icing.proto.m;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import com.google.android.icing.protobuf.z1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PropertyConfigProto extends GeneratedMessageLite<PropertyConfigProto, b> implements b1 {
    public static final int CARDINALITY_FIELD_NUMBER = 4;
    public static final int DATA_TYPE_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final PropertyConfigProto DEFAULT_INSTANCE;
    public static final int DOCUMENT_INDEXING_CONFIG_FIELD_NUMBER = 6;
    private static volatile o2<PropertyConfigProto> PARSER = null;
    public static final int PROPERTY_NAME_FIELD_NUMBER = 1;
    public static final int SCHEMA_TYPE_FIELD_NUMBER = 3;
    public static final int STRING_INDEXING_CONFIG_FIELD_NUMBER = 5;
    private int bitField0_;
    private int cardinality_;
    private int dataType_;
    private m documentIndexingConfig_;
    private String propertyName_ = "";
    private String schemaType_ = "";
    private StringIndexingConfig stringIndexingConfig_;

    public static final class Cardinality extends GeneratedMessageLite<Cardinality, a> implements c {
        /* access modifiers changed from: private */
        public static final Cardinality DEFAULT_INSTANCE;
        private static volatile o2<Cardinality> PARSER;

        public enum Code implements h1.c {
            UNKNOWN(0),
            REPEATED(1),
            OPTIONAL(2),
            REQUIRED(3);
            
            public static final int OPTIONAL_VALUE = 2;
            public static final int REPEATED_VALUE = 1;
            public static final int REQUIRED_VALUE = 3;
            public static final int UNKNOWN_VALUE = 0;
            private static final h1.d<Code> internalValueMap = null;
            private final int value;

            class a implements h1.d<Code> {
                a() {
                }

                /* renamed from: b */
                public Code a(int i10) {
                    return Code.forNumber(i10);
                }
            }

            private static final class b implements h1.e {

                /* renamed from: a  reason: collision with root package name */
                static final h1.e f15507a = null;

                static {
                    f15507a = new b();
                }

                private b() {
                }

                public boolean a(int i10) {
                    return Code.forNumber(i10) != null;
                }
            }

            static {
                internalValueMap = new a();
            }

            private Code(int i10) {
                this.value = i10;
            }

            public static Code forNumber(int i10) {
                if (i10 == 0) {
                    return UNKNOWN;
                }
                if (i10 == 1) {
                    return REPEATED;
                }
                if (i10 == 2) {
                    return OPTIONAL;
                }
                if (i10 != 3) {
                    return null;
                }
                return REQUIRED;
            }

            public static h1.d<Code> internalGetValueMap() {
                return internalValueMap;
            }

            public static h1.e internalGetVerifier() {
                return b.f15507a;
            }

            @Deprecated
            public static Code valueOf(int i10) {
                return forNumber(i10);
            }

            public final int getNumber() {
                return this.value;
            }
        }

        public static final class a extends GeneratedMessageLite.b<Cardinality, a> implements c {
            private a() {
                super(Cardinality.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }
        }

        static {
            Cardinality cardinality = new Cardinality();
            DEFAULT_INSTANCE = cardinality;
            GeneratedMessageLite.t9(Cardinality.class, cardinality);
        }

        private Cardinality() {
        }

        public static Cardinality A9(InputStream inputStream, o0 o0Var) throws IOException {
            return (Cardinality) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static Cardinality B9(ByteString byteString) throws InvalidProtocolBufferException {
            return (Cardinality) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static Cardinality C9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (Cardinality) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static Cardinality D9(w wVar) throws IOException {
            return (Cardinality) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static Cardinality E9(w wVar, o0 o0Var) throws IOException {
            return (Cardinality) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static Cardinality F9(InputStream inputStream) throws IOException {
            return (Cardinality) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static Cardinality G9(InputStream inputStream, o0 o0Var) throws IOException {
            return (Cardinality) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static Cardinality H9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Cardinality) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Cardinality I9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (Cardinality) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static Cardinality J9(byte[] bArr) throws InvalidProtocolBufferException {
            return (Cardinality) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static Cardinality K9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (Cardinality) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<Cardinality> L9() {
            return DEFAULT_INSTANCE.O1();
        }

        public static Cardinality w9() {
            return DEFAULT_INSTANCE;
        }

        public static a x9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a y9(Cardinality cardinality) {
            return (a) DEFAULT_INSTANCE.N7(cardinality);
        }

        public static Cardinality z9(InputStream inputStream) throws IOException {
            return (Cardinality) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15509a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Cardinality();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<Cardinality> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (Cardinality.class) {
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

    public static final class DataType extends GeneratedMessageLite<DataType, a> implements d {
        /* access modifiers changed from: private */
        public static final DataType DEFAULT_INSTANCE;
        private static volatile o2<DataType> PARSER;

        public enum Code implements h1.c {
            UNKNOWN(0),
            STRING(1),
            INT64(2),
            DOUBLE(3),
            BOOLEAN(4),
            BYTES(5),
            DOCUMENT(6);
            
            public static final int BOOLEAN_VALUE = 4;
            public static final int BYTES_VALUE = 5;
            public static final int DOCUMENT_VALUE = 6;
            public static final int DOUBLE_VALUE = 3;
            public static final int INT64_VALUE = 2;
            public static final int STRING_VALUE = 1;
            public static final int UNKNOWN_VALUE = 0;
            private static final h1.d<Code> internalValueMap = null;
            private final int value;

            class a implements h1.d<Code> {
                a() {
                }

                /* renamed from: b */
                public Code a(int i10) {
                    return Code.forNumber(i10);
                }
            }

            private static final class b implements h1.e {

                /* renamed from: a  reason: collision with root package name */
                static final h1.e f15508a = null;

                static {
                    f15508a = new b();
                }

                private b() {
                }

                public boolean a(int i10) {
                    return Code.forNumber(i10) != null;
                }
            }

            static {
                internalValueMap = new a();
            }

            private Code(int i10) {
                this.value = i10;
            }

            public static Code forNumber(int i10) {
                switch (i10) {
                    case 0:
                        return UNKNOWN;
                    case 1:
                        return STRING;
                    case 2:
                        return INT64;
                    case 3:
                        return DOUBLE;
                    case 4:
                        return BOOLEAN;
                    case 5:
                        return BYTES;
                    case 6:
                        return DOCUMENT;
                    default:
                        return null;
                }
            }

            public static h1.d<Code> internalGetValueMap() {
                return internalValueMap;
            }

            public static h1.e internalGetVerifier() {
                return b.f15508a;
            }

            @Deprecated
            public static Code valueOf(int i10) {
                return forNumber(i10);
            }

            public final int getNumber() {
                return this.value;
            }
        }

        public static final class a extends GeneratedMessageLite.b<DataType, a> implements d {
            private a() {
                super(DataType.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }
        }

        static {
            DataType dataType = new DataType();
            DEFAULT_INSTANCE = dataType;
            GeneratedMessageLite.t9(DataType.class, dataType);
        }

        private DataType() {
        }

        public static DataType A9(InputStream inputStream, o0 o0Var) throws IOException {
            return (DataType) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static DataType B9(ByteString byteString) throws InvalidProtocolBufferException {
            return (DataType) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static DataType C9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (DataType) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static DataType D9(w wVar) throws IOException {
            return (DataType) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static DataType E9(w wVar, o0 o0Var) throws IOException {
            return (DataType) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static DataType F9(InputStream inputStream) throws IOException {
            return (DataType) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static DataType G9(InputStream inputStream, o0 o0Var) throws IOException {
            return (DataType) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static DataType H9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DataType) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static DataType I9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (DataType) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static DataType J9(byte[] bArr) throws InvalidProtocolBufferException {
            return (DataType) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static DataType K9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (DataType) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<DataType> L9() {
            return DEFAULT_INSTANCE.O1();
        }

        public static DataType w9() {
            return DEFAULT_INSTANCE;
        }

        public static a x9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a y9(DataType dataType) {
            return (a) DEFAULT_INSTANCE.N7(dataType);
        }

        public static DataType z9(InputStream inputStream) throws IOException {
            return (DataType) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15509a[methodToInvoke.ordinal()]) {
                case 1:
                    return new DataType();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<DataType> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (DataType.class) {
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

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15509a;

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
                f15509a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15509a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15509a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15509a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15509a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15509a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15509a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.PropertyConfigProto.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<PropertyConfigProto, b> implements b1 {
        private b() {
            super(PropertyConfigProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString B() {
            return ((PropertyConfigProto) this.f15608b).B();
        }

        public boolean H1() {
            return ((PropertyConfigProto) this.f15608b).H1();
        }

        public ByteString R() {
            return ((PropertyConfigProto) this.f15608b).R();
        }

        public DataType.Code U7() {
            return ((PropertyConfigProto) this.f15608b).U7();
        }

        public m V4() {
            return ((PropertyConfigProto) this.f15608b).V4();
        }

        public b c9() {
            U8();
            ((PropertyConfigProto) this.f15608b).O9();
            return this;
        }

        public b d9() {
            U8();
            ((PropertyConfigProto) this.f15608b).P9();
            return this;
        }

        public b e9() {
            U8();
            ((PropertyConfigProto) this.f15608b).Q9();
            return this;
        }

        public b f9() {
            U8();
            ((PropertyConfigProto) this.f15608b).R9();
            return this;
        }

        public b g9() {
            U8();
            ((PropertyConfigProto) this.f15608b).S9();
            return this;
        }

        public String getSchemaType() {
            return ((PropertyConfigProto) this.f15608b).getSchemaType();
        }

        public b h9() {
            U8();
            ((PropertyConfigProto) this.f15608b).T9();
            return this;
        }

        public b i9(m mVar) {
            U8();
            ((PropertyConfigProto) this.f15608b).V9(mVar);
            return this;
        }

        public b j9(StringIndexingConfig stringIndexingConfig) {
            U8();
            ((PropertyConfigProto) this.f15608b).W9(stringIndexingConfig);
            return this;
        }

        public boolean k7() {
            return ((PropertyConfigProto) this.f15608b).k7();
        }

        public b k9(Cardinality.Code code) {
            U8();
            ((PropertyConfigProto) this.f15608b).ma(code);
            return this;
        }

        public b l9(DataType.Code code) {
            U8();
            ((PropertyConfigProto) this.f15608b).na(code);
            return this;
        }

        public b m9(m.b bVar) {
            U8();
            ((PropertyConfigProto) this.f15608b).oa(bVar);
            return this;
        }

        public b n9(m mVar) {
            U8();
            ((PropertyConfigProto) this.f15608b).pa(mVar);
            return this;
        }

        public b o9(String str) {
            U8();
            ((PropertyConfigProto) this.f15608b).qa(str);
            return this;
        }

        public b p9(ByteString byteString) {
            U8();
            ((PropertyConfigProto) this.f15608b).ra(byteString);
            return this;
        }

        public String q1() {
            return ((PropertyConfigProto) this.f15608b).q1();
        }

        public boolean q4() {
            return ((PropertyConfigProto) this.f15608b).q4();
        }

        public b q9(String str) {
            U8();
            ((PropertyConfigProto) this.f15608b).sa(str);
            return this;
        }

        public b r9(ByteString byteString) {
            U8();
            ((PropertyConfigProto) this.f15608b).ta(byteString);
            return this;
        }

        public StringIndexingConfig s5() {
            return ((PropertyConfigProto) this.f15608b).s5();
        }

        public b s9(StringIndexingConfig.b bVar) {
            U8();
            ((PropertyConfigProto) this.f15608b).ua(bVar);
            return this;
        }

        public boolean t8() {
            return ((PropertyConfigProto) this.f15608b).t8();
        }

        public b t9(StringIndexingConfig stringIndexingConfig) {
            U8();
            ((PropertyConfigProto) this.f15608b).va(stringIndexingConfig);
            return this;
        }

        public Cardinality.Code u() {
            return ((PropertyConfigProto) this.f15608b).u();
        }

        public boolean w4() {
            return ((PropertyConfigProto) this.f15608b).w4();
        }

        public boolean x() {
            return ((PropertyConfigProto) this.f15608b).x();
        }
    }

    public interface c extends z1 {
    }

    public interface d extends z1 {
    }

    static {
        PropertyConfigProto propertyConfigProto = new PropertyConfigProto();
        DEFAULT_INSTANCE = propertyConfigProto;
        GeneratedMessageLite.t9(PropertyConfigProto.class, propertyConfigProto);
    }

    private PropertyConfigProto() {
    }

    /* access modifiers changed from: private */
    public void O9() {
        this.bitField0_ &= -9;
        this.cardinality_ = 0;
    }

    /* access modifiers changed from: private */
    public void P9() {
        this.bitField0_ &= -3;
        this.dataType_ = 0;
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.documentIndexingConfig_ = null;
        this.bitField0_ &= -33;
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.bitField0_ &= -2;
        this.propertyName_ = U9().q1();
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -5;
        this.schemaType_ = U9().getSchemaType();
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.stringIndexingConfig_ = null;
        this.bitField0_ &= -17;
    }

    public static PropertyConfigProto U9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void V9(m mVar) {
        mVar.getClass();
        m mVar2 = this.documentIndexingConfig_;
        if (!(mVar2 == null || mVar2 == m.z9())) {
            mVar = (m) ((m.b) m.B9(this.documentIndexingConfig_).Y8(mVar)).x0();
        }
        this.documentIndexingConfig_ = mVar;
        this.bitField0_ |= 32;
    }

    /* access modifiers changed from: private */
    public void W9(StringIndexingConfig stringIndexingConfig) {
        stringIndexingConfig.getClass();
        StringIndexingConfig stringIndexingConfig2 = this.stringIndexingConfig_;
        if (!(stringIndexingConfig2 == null || stringIndexingConfig2 == StringIndexingConfig.C9())) {
            stringIndexingConfig = (StringIndexingConfig) ((StringIndexingConfig.b) StringIndexingConfig.E9(this.stringIndexingConfig_).Y8(stringIndexingConfig)).x0();
        }
        this.stringIndexingConfig_ = stringIndexingConfig;
        this.bitField0_ |= 16;
    }

    public static b X9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Y9(PropertyConfigProto propertyConfigProto) {
        return (b) DEFAULT_INSTANCE.N7(propertyConfigProto);
    }

    public static PropertyConfigProto Z9(InputStream inputStream) throws IOException {
        return (PropertyConfigProto) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static PropertyConfigProto aa(InputStream inputStream, o0 o0Var) throws IOException {
        return (PropertyConfigProto) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static PropertyConfigProto ba(ByteString byteString) throws InvalidProtocolBufferException {
        return (PropertyConfigProto) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static PropertyConfigProto ca(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (PropertyConfigProto) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static PropertyConfigProto da(w wVar) throws IOException {
        return (PropertyConfigProto) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static PropertyConfigProto ea(w wVar, o0 o0Var) throws IOException {
        return (PropertyConfigProto) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static PropertyConfigProto fa(InputStream inputStream) throws IOException {
        return (PropertyConfigProto) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static PropertyConfigProto ga(InputStream inputStream, o0 o0Var) throws IOException {
        return (PropertyConfigProto) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static PropertyConfigProto ha(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PropertyConfigProto) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static PropertyConfigProto ia(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (PropertyConfigProto) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static PropertyConfigProto ja(byte[] bArr) throws InvalidProtocolBufferException {
        return (PropertyConfigProto) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static PropertyConfigProto ka(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (PropertyConfigProto) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<PropertyConfigProto> la() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ma(Cardinality.Code code) {
        code.getClass();
        this.bitField0_ |= 8;
        this.cardinality_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void na(DataType.Code code) {
        code.getClass();
        this.bitField0_ |= 2;
        this.dataType_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void oa(m.b bVar) {
        this.documentIndexingConfig_ = (m) bVar.c();
        this.bitField0_ |= 32;
    }

    /* access modifiers changed from: private */
    public void pa(m mVar) {
        mVar.getClass();
        this.documentIndexingConfig_ = mVar;
        this.bitField0_ |= 32;
    }

    /* access modifiers changed from: private */
    public void qa(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.propertyName_ = str;
    }

    /* access modifiers changed from: private */
    public void ra(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.propertyName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void sa(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.schemaType_ = str;
    }

    /* access modifiers changed from: private */
    public void ta(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 4;
        this.schemaType_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void ua(StringIndexingConfig.b bVar) {
        this.stringIndexingConfig_ = (StringIndexingConfig) bVar.c();
        this.bitField0_ |= 16;
    }

    /* access modifiers changed from: private */
    public void va(StringIndexingConfig stringIndexingConfig) {
        stringIndexingConfig.getClass();
        this.stringIndexingConfig_ = stringIndexingConfig;
        this.bitField0_ |= 16;
    }

    public ByteString B() {
        return ByteString.copyFromUtf8(this.schemaType_);
    }

    public boolean H1() {
        return (this.bitField0_ & 1) != 0;
    }

    public ByteString R() {
        return ByteString.copyFromUtf8(this.propertyName_);
    }

    public DataType.Code U7() {
        DataType.Code forNumber = DataType.Code.forNumber(this.dataType_);
        return forNumber == null ? DataType.Code.UNKNOWN : forNumber;
    }

    public m V4() {
        m mVar = this.documentIndexingConfig_;
        return mVar == null ? m.z9() : mVar;
    }

    public String getSchemaType() {
        return this.schemaType_;
    }

    public boolean k7() {
        return (this.bitField0_ & 32) != 0;
    }

    public String q1() {
        return this.propertyName_;
    }

    public boolean q4() {
        return (this.bitField0_ & 8) != 0;
    }

    public StringIndexingConfig s5() {
        StringIndexingConfig stringIndexingConfig = this.stringIndexingConfig_;
        return stringIndexingConfig == null ? StringIndexingConfig.C9() : stringIndexingConfig;
    }

    public boolean t8() {
        return (this.bitField0_ & 2) != 0;
    }

    public Cardinality.Code u() {
        Cardinality.Code forNumber = Cardinality.Code.forNumber(this.cardinality_);
        return forNumber == null ? Cardinality.Code.UNKNOWN : forNumber;
    }

    public boolean w4() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean x() {
        return (this.bitField0_ & 4) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15509a[methodToInvoke.ordinal()]) {
            case 1:
                return new PropertyConfigProto();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\b\u0000\u0002\f\u0001\u0003\b\u0002\u0004\f\u0003\u0005\t\u0004\u0006\t\u0005", new Object[]{"bitField0_", "propertyName_", "dataType_", DataType.Code.internalGetVerifier(), "schemaType_", "cardinality_", Cardinality.Code.internalGetVerifier(), "stringIndexingConfig_", "documentIndexingConfig_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<PropertyConfigProto> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (PropertyConfigProto.class) {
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
