package com.google.android.icing.proto;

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

public final class DeleteStatsProto extends GeneratedMessageLite<DeleteStatsProto, b> implements k {
    /* access modifiers changed from: private */
    public static final DeleteStatsProto DEFAULT_INSTANCE;
    public static final int DELETE_TYPE_FIELD_NUMBER = 2;
    public static final int LATENCY_MS_FIELD_NUMBER = 1;
    public static final int NUM_DOCUMENTS_DELETED_FIELD_NUMBER = 3;
    private static volatile o2<DeleteStatsProto> PARSER;
    private int bitField0_;
    private int deleteType_;
    private int latencyMs_;
    private int numDocumentsDeleted_;

    public static final class DeleteType extends GeneratedMessageLite<DeleteType, a> implements c {
        /* access modifiers changed from: private */
        public static final DeleteType DEFAULT_INSTANCE;
        private static volatile o2<DeleteType> PARSER;

        public enum Code implements h1.c {
            UNKNOWN(0),
            SINGLE(1),
            DEPRECATED_QUERY(2),
            NAMESPACE(3),
            SCHEMA_TYPE(4);
            
            public static final int DEPRECATED_QUERY_VALUE = 2;
            public static final int NAMESPACE_VALUE = 3;
            public static final int SCHEMA_TYPE_VALUE = 4;
            public static final int SINGLE_VALUE = 1;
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
                static final h1.e f15500a = null;

                static {
                    f15500a = new b();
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
                    return SINGLE;
                }
                if (i10 == 2) {
                    return DEPRECATED_QUERY;
                }
                if (i10 == 3) {
                    return NAMESPACE;
                }
                if (i10 != 4) {
                    return null;
                }
                return SCHEMA_TYPE;
            }

            public static h1.d<Code> internalGetValueMap() {
                return internalValueMap;
            }

            public static h1.e internalGetVerifier() {
                return b.f15500a;
            }

            @Deprecated
            public static Code valueOf(int i10) {
                return forNumber(i10);
            }

            public final int getNumber() {
                return this.value;
            }
        }

        public static final class a extends GeneratedMessageLite.b<DeleteType, a> implements c {
            private a() {
                super(DeleteType.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }
        }

        static {
            DeleteType deleteType = new DeleteType();
            DEFAULT_INSTANCE = deleteType;
            GeneratedMessageLite.t9(DeleteType.class, deleteType);
        }

        private DeleteType() {
        }

        public static DeleteType A9(InputStream inputStream, o0 o0Var) throws IOException {
            return (DeleteType) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static DeleteType B9(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeleteType) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static DeleteType C9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (DeleteType) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static DeleteType D9(w wVar) throws IOException {
            return (DeleteType) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static DeleteType E9(w wVar, o0 o0Var) throws IOException {
            return (DeleteType) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static DeleteType F9(InputStream inputStream) throws IOException {
            return (DeleteType) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static DeleteType G9(InputStream inputStream, o0 o0Var) throws IOException {
            return (DeleteType) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static DeleteType H9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeleteType) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static DeleteType I9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (DeleteType) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static DeleteType J9(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeleteType) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static DeleteType K9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (DeleteType) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<DeleteType> L9() {
            return DEFAULT_INSTANCE.O1();
        }

        public static DeleteType w9() {
            return DEFAULT_INSTANCE;
        }

        public static a x9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a y9(DeleteType deleteType) {
            return (a) DEFAULT_INSTANCE.N7(deleteType);
        }

        public static DeleteType z9(InputStream inputStream) throws IOException {
            return (DeleteType) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15501a[methodToInvoke.ordinal()]) {
                case 1:
                    return new DeleteType();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<DeleteType> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (DeleteType.class) {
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
        static final /* synthetic */ int[] f15501a;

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
                f15501a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15501a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15501a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15501a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15501a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15501a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15501a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.DeleteStatsProto.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<DeleteStatsProto, b> implements k {
        private b() {
            super(DeleteStatsProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean L() {
            return ((DeleteStatsProto) this.f15608b).L();
        }

        public int Z0() {
            return ((DeleteStatsProto) this.f15608b).Z0();
        }

        public b c9() {
            U8();
            ((DeleteStatsProto) this.f15608b).C9();
            return this;
        }

        public b d9() {
            U8();
            ((DeleteStatsProto) this.f15608b).D9();
            return this;
        }

        public b e9() {
            U8();
            ((DeleteStatsProto) this.f15608b).E9();
            return this;
        }

        public boolean f5() {
            return ((DeleteStatsProto) this.f15608b).f5();
        }

        public b f9(DeleteType.Code code) {
            U8();
            ((DeleteStatsProto) this.f15608b).V9(code);
            return this;
        }

        public b g9(int i10) {
            U8();
            ((DeleteStatsProto) this.f15608b).W9(i10);
            return this;
        }

        public b h9(int i10) {
            U8();
            ((DeleteStatsProto) this.f15608b).X9(i10);
            return this;
        }

        public boolean i() {
            return ((DeleteStatsProto) this.f15608b).i();
        }

        public int j() {
            return ((DeleteStatsProto) this.f15608b).j();
        }

        public DeleteType.Code p8() {
            return ((DeleteStatsProto) this.f15608b).p8();
        }
    }

    public interface c extends z1 {
    }

    static {
        DeleteStatsProto deleteStatsProto = new DeleteStatsProto();
        DEFAULT_INSTANCE = deleteStatsProto;
        GeneratedMessageLite.t9(DeleteStatsProto.class, deleteStatsProto);
    }

    private DeleteStatsProto() {
    }

    /* access modifiers changed from: private */
    public void C9() {
        this.bitField0_ &= -3;
        this.deleteType_ = 0;
    }

    /* access modifiers changed from: private */
    public void D9() {
        this.bitField0_ &= -2;
        this.latencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void E9() {
        this.bitField0_ &= -5;
        this.numDocumentsDeleted_ = 0;
    }

    public static DeleteStatsProto F9() {
        return DEFAULT_INSTANCE;
    }

    public static b G9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b H9(DeleteStatsProto deleteStatsProto) {
        return (b) DEFAULT_INSTANCE.N7(deleteStatsProto);
    }

    public static DeleteStatsProto I9(InputStream inputStream) throws IOException {
        return (DeleteStatsProto) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static DeleteStatsProto J9(InputStream inputStream, o0 o0Var) throws IOException {
        return (DeleteStatsProto) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static DeleteStatsProto K9(ByteString byteString) throws InvalidProtocolBufferException {
        return (DeleteStatsProto) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static DeleteStatsProto L9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (DeleteStatsProto) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static DeleteStatsProto M9(w wVar) throws IOException {
        return (DeleteStatsProto) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static DeleteStatsProto N9(w wVar, o0 o0Var) throws IOException {
        return (DeleteStatsProto) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static DeleteStatsProto O9(InputStream inputStream) throws IOException {
        return (DeleteStatsProto) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static DeleteStatsProto P9(InputStream inputStream, o0 o0Var) throws IOException {
        return (DeleteStatsProto) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static DeleteStatsProto Q9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DeleteStatsProto) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static DeleteStatsProto R9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (DeleteStatsProto) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static DeleteStatsProto S9(byte[] bArr) throws InvalidProtocolBufferException {
        return (DeleteStatsProto) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static DeleteStatsProto T9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (DeleteStatsProto) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<DeleteStatsProto> U9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void V9(DeleteType.Code code) {
        code.getClass();
        this.bitField0_ |= 2;
        this.deleteType_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void W9(int i10) {
        this.bitField0_ |= 1;
        this.latencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void X9(int i10) {
        this.bitField0_ |= 4;
        this.numDocumentsDeleted_ = i10;
    }

    public boolean L() {
        return (this.bitField0_ & 4) != 0;
    }

    public int Z0() {
        return this.numDocumentsDeleted_;
    }

    public boolean f5() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean i() {
        return (this.bitField0_ & 1) != 0;
    }

    public int j() {
        return this.latencyMs_;
    }

    public DeleteType.Code p8() {
        DeleteType.Code forNumber = DeleteType.Code.forNumber(this.deleteType_);
        return forNumber == null ? DeleteType.Code.UNKNOWN : forNumber;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15501a[methodToInvoke.ordinal()]) {
            case 1:
                return new DeleteStatsProto();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\f\u0001\u0003\u0004\u0002", new Object[]{"bitField0_", "latencyMs_", "deleteType_", DeleteType.Code.internalGetVerifier(), "numDocumentsDeleted_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<DeleteStatsProto> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (DeleteStatsProto.class) {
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
