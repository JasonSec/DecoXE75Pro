package com.google.android.icing.proto;

import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PersistType extends GeneratedMessageLite<PersistType, b> implements a1 {
    public static final int CODE_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final PersistType DEFAULT_INSTANCE;
    private static volatile o2<PersistType> PARSER;
    private int bitField0_;
    private int code_;

    public enum Code implements h1.c {
        UNKNOWN(0),
        LITE(1),
        FULL(2);
        
        public static final int FULL_VALUE = 2;
        public static final int LITE_VALUE = 1;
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
            static final h1.e f15505a = null;

            static {
                f15505a = new b();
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
                return LITE;
            }
            if (i10 != 2) {
                return null;
            }
            return FULL;
        }

        public static h1.d<Code> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f15505a;
        }

        @Deprecated
        public static Code valueOf(int i10) {
            return forNumber(i10);
        }

        public final int getNumber() {
            return this.value;
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15506a;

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
                f15506a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15506a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15506a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15506a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15506a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15506a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15506a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.PersistType.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<PersistType, b> implements a1 {
        private b() {
            super(PersistType.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public Code V() {
            return ((PersistType) this.f15608b).V();
        }

        public boolean W() {
            return ((PersistType) this.f15608b).W();
        }

        public b c9() {
            U8();
            ((PersistType) this.f15608b).y9();
            return this;
        }

        public b d9(Code code) {
            U8();
            ((PersistType) this.f15608b).P9(code);
            return this;
        }
    }

    static {
        PersistType persistType = new PersistType();
        DEFAULT_INSTANCE = persistType;
        GeneratedMessageLite.t9(PersistType.class, persistType);
    }

    private PersistType() {
    }

    public static b A9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b B9(PersistType persistType) {
        return (b) DEFAULT_INSTANCE.N7(persistType);
    }

    public static PersistType C9(InputStream inputStream) throws IOException {
        return (PersistType) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static PersistType D9(InputStream inputStream, o0 o0Var) throws IOException {
        return (PersistType) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static PersistType E9(ByteString byteString) throws InvalidProtocolBufferException {
        return (PersistType) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static PersistType F9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (PersistType) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static PersistType G9(w wVar) throws IOException {
        return (PersistType) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static PersistType H9(w wVar, o0 o0Var) throws IOException {
        return (PersistType) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static PersistType I9(InputStream inputStream) throws IOException {
        return (PersistType) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static PersistType J9(InputStream inputStream, o0 o0Var) throws IOException {
        return (PersistType) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static PersistType K9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PersistType) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static PersistType L9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (PersistType) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static PersistType M9(byte[] bArr) throws InvalidProtocolBufferException {
        return (PersistType) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static PersistType N9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (PersistType) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<PersistType> O9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void P9(Code code) {
        code.getClass();
        this.bitField0_ |= 1;
        this.code_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void y9() {
        this.bitField0_ &= -2;
        this.code_ = 0;
    }

    public static PersistType z9() {
        return DEFAULT_INSTANCE;
    }

    public Code V() {
        Code forNumber = Code.forNumber(this.code_);
        return forNumber == null ? Code.UNKNOWN : forNumber;
    }

    public boolean W() {
        return (this.bitField0_ & 1) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15506a[methodToInvoke.ordinal()]) {
            case 1:
                return new PersistType();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"bitField0_", "code_", Code.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<PersistType> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (PersistType.class) {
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
