package com.google.android.icing.proto;

import com.google.android.icing.proto.TermMatchType;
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

public final class StringIndexingConfig extends GeneratedMessageLite<StringIndexingConfig, b> implements s2 {
    /* access modifiers changed from: private */
    public static final StringIndexingConfig DEFAULT_INSTANCE;
    private static volatile o2<StringIndexingConfig> PARSER = null;
    public static final int TERM_MATCH_TYPE_FIELD_NUMBER = 1;
    public static final int TOKENIZER_TYPE_FIELD_NUMBER = 2;
    private int bitField0_;
    private int termMatchType_;
    private int tokenizerType_;

    public static final class TokenizerType extends GeneratedMessageLite<TokenizerType, a> implements c {
        /* access modifiers changed from: private */
        public static final TokenizerType DEFAULT_INSTANCE;
        private static volatile o2<TokenizerType> PARSER;

        public enum Code implements h1.c {
            NONE(0),
            PLAIN(1);
            
            public static final int NONE_VALUE = 0;
            public static final int PLAIN_VALUE = 1;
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
                static final h1.e f15515a = null;

                static {
                    f15515a = new b();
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
                    return NONE;
                }
                if (i10 != 1) {
                    return null;
                }
                return PLAIN;
            }

            public static h1.d<Code> internalGetValueMap() {
                return internalValueMap;
            }

            public static h1.e internalGetVerifier() {
                return b.f15515a;
            }

            @Deprecated
            public static Code valueOf(int i10) {
                return forNumber(i10);
            }

            public final int getNumber() {
                return this.value;
            }
        }

        public static final class a extends GeneratedMessageLite.b<TokenizerType, a> implements c {
            private a() {
                super(TokenizerType.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }
        }

        static {
            TokenizerType tokenizerType = new TokenizerType();
            DEFAULT_INSTANCE = tokenizerType;
            GeneratedMessageLite.t9(TokenizerType.class, tokenizerType);
        }

        private TokenizerType() {
        }

        public static TokenizerType A9(InputStream inputStream, o0 o0Var) throws IOException {
            return (TokenizerType) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static TokenizerType B9(ByteString byteString) throws InvalidProtocolBufferException {
            return (TokenizerType) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static TokenizerType C9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (TokenizerType) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static TokenizerType D9(w wVar) throws IOException {
            return (TokenizerType) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static TokenizerType E9(w wVar, o0 o0Var) throws IOException {
            return (TokenizerType) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static TokenizerType F9(InputStream inputStream) throws IOException {
            return (TokenizerType) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static TokenizerType G9(InputStream inputStream, o0 o0Var) throws IOException {
            return (TokenizerType) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static TokenizerType H9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TokenizerType) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static TokenizerType I9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (TokenizerType) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static TokenizerType J9(byte[] bArr) throws InvalidProtocolBufferException {
            return (TokenizerType) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static TokenizerType K9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (TokenizerType) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<TokenizerType> L9() {
            return DEFAULT_INSTANCE.O1();
        }

        public static TokenizerType w9() {
            return DEFAULT_INSTANCE;
        }

        public static a x9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a y9(TokenizerType tokenizerType) {
            return (a) DEFAULT_INSTANCE.N7(tokenizerType);
        }

        public static TokenizerType z9(InputStream inputStream) throws IOException {
            return (TokenizerType) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15516a[methodToInvoke.ordinal()]) {
                case 1:
                    return new TokenizerType();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<TokenizerType> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (TokenizerType.class) {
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
        static final /* synthetic */ int[] f15516a;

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
                f15516a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15516a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15516a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15516a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15516a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15516a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15516a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.StringIndexingConfig.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<StringIndexingConfig, b> implements s2 {
        private b() {
            super(StringIndexingConfig.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean B0() {
            return ((StringIndexingConfig) this.f15608b).B0();
        }

        public TokenizerType.Code R2() {
            return ((StringIndexingConfig) this.f15608b).R2();
        }

        public b c9() {
            U8();
            ((StringIndexingConfig) this.f15608b).A9();
            return this;
        }

        public b d9() {
            U8();
            ((StringIndexingConfig) this.f15608b).B9();
            return this;
        }

        public b e9(TermMatchType.Code code) {
            U8();
            ((StringIndexingConfig) this.f15608b).S9(code);
            return this;
        }

        public TermMatchType.Code f1() {
            return ((StringIndexingConfig) this.f15608b).f1();
        }

        public b f9(TokenizerType.Code code) {
            U8();
            ((StringIndexingConfig) this.f15608b).T9(code);
            return this;
        }

        public boolean o7() {
            return ((StringIndexingConfig) this.f15608b).o7();
        }
    }

    public interface c extends z1 {
    }

    static {
        StringIndexingConfig stringIndexingConfig = new StringIndexingConfig();
        DEFAULT_INSTANCE = stringIndexingConfig;
        GeneratedMessageLite.t9(StringIndexingConfig.class, stringIndexingConfig);
    }

    private StringIndexingConfig() {
    }

    /* access modifiers changed from: private */
    public void A9() {
        this.bitField0_ &= -2;
        this.termMatchType_ = 0;
    }

    /* access modifiers changed from: private */
    public void B9() {
        this.bitField0_ &= -3;
        this.tokenizerType_ = 0;
    }

    public static StringIndexingConfig C9() {
        return DEFAULT_INSTANCE;
    }

    public static b D9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b E9(StringIndexingConfig stringIndexingConfig) {
        return (b) DEFAULT_INSTANCE.N7(stringIndexingConfig);
    }

    public static StringIndexingConfig F9(InputStream inputStream) throws IOException {
        return (StringIndexingConfig) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static StringIndexingConfig G9(InputStream inputStream, o0 o0Var) throws IOException {
        return (StringIndexingConfig) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static StringIndexingConfig H9(ByteString byteString) throws InvalidProtocolBufferException {
        return (StringIndexingConfig) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static StringIndexingConfig I9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (StringIndexingConfig) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static StringIndexingConfig J9(w wVar) throws IOException {
        return (StringIndexingConfig) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static StringIndexingConfig K9(w wVar, o0 o0Var) throws IOException {
        return (StringIndexingConfig) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static StringIndexingConfig L9(InputStream inputStream) throws IOException {
        return (StringIndexingConfig) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static StringIndexingConfig M9(InputStream inputStream, o0 o0Var) throws IOException {
        return (StringIndexingConfig) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static StringIndexingConfig N9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (StringIndexingConfig) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static StringIndexingConfig O9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (StringIndexingConfig) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static StringIndexingConfig P9(byte[] bArr) throws InvalidProtocolBufferException {
        return (StringIndexingConfig) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static StringIndexingConfig Q9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (StringIndexingConfig) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<StringIndexingConfig> R9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void S9(TermMatchType.Code code) {
        code.getClass();
        this.bitField0_ |= 1;
        this.termMatchType_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void T9(TokenizerType.Code code) {
        code.getClass();
        this.bitField0_ |= 2;
        this.tokenizerType_ = code.getNumber();
    }

    public boolean B0() {
        return (this.bitField0_ & 1) != 0;
    }

    public TokenizerType.Code R2() {
        TokenizerType.Code forNumber = TokenizerType.Code.forNumber(this.tokenizerType_);
        return forNumber == null ? TokenizerType.Code.NONE : forNumber;
    }

    public TermMatchType.Code f1() {
        TermMatchType.Code forNumber = TermMatchType.Code.forNumber(this.termMatchType_);
        return forNumber == null ? TermMatchType.Code.UNKNOWN : forNumber;
    }

    public boolean o7() {
        return (this.bitField0_ & 2) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15516a[methodToInvoke.ordinal()]) {
            case 1:
                return new StringIndexingConfig();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001", new Object[]{"bitField0_", "termMatchType_", TermMatchType.Code.internalGetVerifier(), "tokenizerType_", TokenizerType.Code.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<StringIndexingConfig> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (StringIndexingConfig.class) {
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
