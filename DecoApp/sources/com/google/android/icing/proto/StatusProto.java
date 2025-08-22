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

public final class StatusProto extends GeneratedMessageLite<StatusProto, b> implements m2 {
    public static final int CODE_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final StatusProto DEFAULT_INSTANCE;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile o2<StatusProto> PARSER;
    private int bitField0_;
    private int code_;
    private String message_ = "";

    public enum Code implements h1.c {
        UNKNOWN(0),
        OK(1),
        WARNING_DATA_LOSS(2),
        INVALID_ARGUMENT(3),
        NOT_FOUND(4),
        FAILED_PRECONDITION(5),
        ABORTED(6),
        INTERNAL(7),
        OUT_OF_SPACE(8),
        ALREADY_EXISTS(9);
        
        public static final int ABORTED_VALUE = 6;
        public static final int ALREADY_EXISTS_VALUE = 9;
        public static final int FAILED_PRECONDITION_VALUE = 5;
        public static final int INTERNAL_VALUE = 7;
        public static final int INVALID_ARGUMENT_VALUE = 3;
        public static final int NOT_FOUND_VALUE = 4;
        public static final int OK_VALUE = 1;
        public static final int OUT_OF_SPACE_VALUE = 8;
        public static final int UNKNOWN_VALUE = 0;
        public static final int WARNING_DATA_LOSS_VALUE = 2;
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
            static final h1.e f15513a = null;

            static {
                f15513a = new b();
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
                    return OK;
                case 2:
                    return WARNING_DATA_LOSS;
                case 3:
                    return INVALID_ARGUMENT;
                case 4:
                    return NOT_FOUND;
                case 5:
                    return FAILED_PRECONDITION;
                case 6:
                    return ABORTED;
                case 7:
                    return INTERNAL;
                case 8:
                    return OUT_OF_SPACE;
                case 9:
                    return ALREADY_EXISTS;
                default:
                    return null;
            }
        }

        public static h1.d<Code> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f15513a;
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
        static final /* synthetic */ int[] f15514a;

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
                f15514a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15514a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15514a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15514a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15514a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15514a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15514a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.StatusProto.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<StatusProto, b> implements m2 {
        private b() {
            super(StatusProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString M5() {
            return ((StatusProto) this.f15608b).M5();
        }

        public Code V() {
            return ((StatusProto) this.f15608b).V();
        }

        public boolean W() {
            return ((StatusProto) this.f15608b).W();
        }

        public boolean Y3() {
            return ((StatusProto) this.f15608b).Y3();
        }

        public b c9() {
            U8();
            ((StatusProto) this.f15608b).B9();
            return this;
        }

        public b d9() {
            U8();
            ((StatusProto) this.f15608b).C9();
            return this;
        }

        public b e9(Code code) {
            U8();
            ((StatusProto) this.f15608b).T9(code);
            return this;
        }

        public b f9(String str) {
            U8();
            ((StatusProto) this.f15608b).U9(str);
            return this;
        }

        public b g9(ByteString byteString) {
            U8();
            ((StatusProto) this.f15608b).V9(byteString);
            return this;
        }

        public String getMessage() {
            return ((StatusProto) this.f15608b).getMessage();
        }
    }

    static {
        StatusProto statusProto = new StatusProto();
        DEFAULT_INSTANCE = statusProto;
        GeneratedMessageLite.t9(StatusProto.class, statusProto);
    }

    private StatusProto() {
    }

    /* access modifiers changed from: private */
    public void B9() {
        this.bitField0_ &= -2;
        this.code_ = 0;
    }

    /* access modifiers changed from: private */
    public void C9() {
        this.bitField0_ &= -3;
        this.message_ = D9().getMessage();
    }

    public static StatusProto D9() {
        return DEFAULT_INSTANCE;
    }

    public static b E9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b F9(StatusProto statusProto) {
        return (b) DEFAULT_INSTANCE.N7(statusProto);
    }

    public static StatusProto G9(InputStream inputStream) throws IOException {
        return (StatusProto) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static StatusProto H9(InputStream inputStream, o0 o0Var) throws IOException {
        return (StatusProto) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static StatusProto I9(ByteString byteString) throws InvalidProtocolBufferException {
        return (StatusProto) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static StatusProto J9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (StatusProto) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static StatusProto K9(w wVar) throws IOException {
        return (StatusProto) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static StatusProto L9(w wVar, o0 o0Var) throws IOException {
        return (StatusProto) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static StatusProto M9(InputStream inputStream) throws IOException {
        return (StatusProto) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static StatusProto N9(InputStream inputStream, o0 o0Var) throws IOException {
        return (StatusProto) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static StatusProto O9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (StatusProto) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static StatusProto P9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (StatusProto) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static StatusProto Q9(byte[] bArr) throws InvalidProtocolBufferException {
        return (StatusProto) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static StatusProto R9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (StatusProto) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<StatusProto> S9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void T9(Code code) {
        code.getClass();
        this.bitField0_ |= 1;
        this.code_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void U9(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.message_ = str;
    }

    /* access modifiers changed from: private */
    public void V9(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 2;
        this.message_ = byteString.toStringUtf8();
    }

    public ByteString M5() {
        return ByteString.copyFromUtf8(this.message_);
    }

    public Code V() {
        Code forNumber = Code.forNumber(this.code_);
        return forNumber == null ? Code.UNKNOWN : forNumber;
    }

    public boolean W() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean Y3() {
        return (this.bitField0_ & 2) != 0;
    }

    public String getMessage() {
        return this.message_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15514a[methodToInvoke.ordinal()]) {
            case 1:
                return new StatusProto();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001", new Object[]{"bitField0_", "code_", Code.internalGetVerifier(), "message_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<StatusProto> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (StatusProto.class) {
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
