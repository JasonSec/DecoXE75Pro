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

public final class TermMatchType extends GeneratedMessageLite<TermMatchType, b> implements u2 {
    /* access modifiers changed from: private */
    public static final TermMatchType DEFAULT_INSTANCE;
    private static volatile o2<TermMatchType> PARSER;

    public enum Code implements h1.c {
        UNKNOWN(0),
        EXACT_ONLY(1),
        PREFIX(2);
        
        public static final int EXACT_ONLY_VALUE = 1;
        public static final int PREFIX_VALUE = 2;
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
            static final h1.e f15517a = null;

            static {
                f15517a = new b();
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
                return EXACT_ONLY;
            }
            if (i10 != 2) {
                return null;
            }
            return PREFIX;
        }

        public static h1.d<Code> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f15517a;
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
        static final /* synthetic */ int[] f15518a;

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
                f15518a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15518a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15518a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15518a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15518a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15518a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15518a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.TermMatchType.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<TermMatchType, b> implements u2 {
        private b() {
            super(TermMatchType.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    static {
        TermMatchType termMatchType = new TermMatchType();
        DEFAULT_INSTANCE = termMatchType;
        GeneratedMessageLite.t9(TermMatchType.class, termMatchType);
    }

    private TermMatchType() {
    }

    public static TermMatchType A9(InputStream inputStream, o0 o0Var) throws IOException {
        return (TermMatchType) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static TermMatchType B9(ByteString byteString) throws InvalidProtocolBufferException {
        return (TermMatchType) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static TermMatchType C9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (TermMatchType) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static TermMatchType D9(w wVar) throws IOException {
        return (TermMatchType) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static TermMatchType E9(w wVar, o0 o0Var) throws IOException {
        return (TermMatchType) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static TermMatchType F9(InputStream inputStream) throws IOException {
        return (TermMatchType) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static TermMatchType G9(InputStream inputStream, o0 o0Var) throws IOException {
        return (TermMatchType) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static TermMatchType H9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TermMatchType) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static TermMatchType I9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (TermMatchType) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static TermMatchType J9(byte[] bArr) throws InvalidProtocolBufferException {
        return (TermMatchType) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static TermMatchType K9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (TermMatchType) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<TermMatchType> L9() {
        return DEFAULT_INSTANCE.O1();
    }

    public static TermMatchType w9() {
        return DEFAULT_INSTANCE;
    }

    public static b x9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b y9(TermMatchType termMatchType) {
        return (b) DEFAULT_INSTANCE.N7(termMatchType);
    }

    public static TermMatchType z9(InputStream inputStream) throws IOException {
        return (TermMatchType) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15518a[methodToInvoke.ordinal()]) {
            case 1:
                return new TermMatchType();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<TermMatchType> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (TermMatchType.class) {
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
