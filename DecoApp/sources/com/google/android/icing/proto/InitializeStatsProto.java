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

public final class InitializeStatsProto extends GeneratedMessageLite<InitializeStatsProto, b> implements o0 {
    /* access modifiers changed from: private */
    public static final InitializeStatsProto DEFAULT_INSTANCE;
    public static final int DOCUMENT_STORE_DATA_STATUS_FIELD_NUMBER = 8;
    public static final int DOCUMENT_STORE_RECOVERY_CAUSE_FIELD_NUMBER = 2;
    public static final int DOCUMENT_STORE_RECOVERY_LATENCY_MS_FIELD_NUMBER = 5;
    public static final int INDEX_RESTORATION_CAUSE_FIELD_NUMBER = 3;
    public static final int INDEX_RESTORATION_LATENCY_MS_FIELD_NUMBER = 6;
    public static final int LATENCY_MS_FIELD_NUMBER = 1;
    public static final int NUM_DOCUMENTS_FIELD_NUMBER = 9;
    public static final int NUM_PREVIOUS_INIT_FAILURES_FIELD_NUMBER = 11;
    public static final int NUM_SCHEMA_TYPES_FIELD_NUMBER = 10;
    private static volatile o2<InitializeStatsProto> PARSER = null;
    public static final int SCHEMA_STORE_RECOVERY_CAUSE_FIELD_NUMBER = 4;
    public static final int SCHEMA_STORE_RECOVERY_LATENCY_MS_FIELD_NUMBER = 7;
    private int bitField0_;
    private int documentStoreDataStatus_;
    private int documentStoreRecoveryCause_;
    private int documentStoreRecoveryLatencyMs_;
    private int indexRestorationCause_;
    private int indexRestorationLatencyMs_;
    private int latencyMs_;
    private int numDocuments_;
    private int numPreviousInitFailures_;
    private int numSchemaTypes_;
    private int schemaStoreRecoveryCause_;
    private int schemaStoreRecoveryLatencyMs_;

    public enum DocumentStoreDataStatus implements h1.c {
        NO_DATA_LOSS(0),
        PARTIAL_LOSS(1),
        COMPLETE_LOSS(2);
        
        public static final int COMPLETE_LOSS_VALUE = 2;
        public static final int NO_DATA_LOSS_VALUE = 0;
        public static final int PARTIAL_LOSS_VALUE = 1;
        private static final h1.d<DocumentStoreDataStatus> internalValueMap = null;
        private final int value;

        class a implements h1.d<DocumentStoreDataStatus> {
            a() {
            }

            /* renamed from: b */
            public DocumentStoreDataStatus a(int i10) {
                return DocumentStoreDataStatus.forNumber(i10);
            }
        }

        private static final class b implements h1.e {

            /* renamed from: a  reason: collision with root package name */
            static final h1.e f15502a = null;

            static {
                f15502a = new b();
            }

            private b() {
            }

            public boolean a(int i10) {
                return DocumentStoreDataStatus.forNumber(i10) != null;
            }
        }

        static {
            internalValueMap = new a();
        }

        private DocumentStoreDataStatus(int i10) {
            this.value = i10;
        }

        public static DocumentStoreDataStatus forNumber(int i10) {
            if (i10 == 0) {
                return NO_DATA_LOSS;
            }
            if (i10 == 1) {
                return PARTIAL_LOSS;
            }
            if (i10 != 2) {
                return null;
            }
            return COMPLETE_LOSS;
        }

        public static h1.d<DocumentStoreDataStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f15502a;
        }

        @Deprecated
        public static DocumentStoreDataStatus valueOf(int i10) {
            return forNumber(i10);
        }

        public final int getNumber() {
            return this.value;
        }
    }

    public enum RecoveryCause implements h1.c {
        NONE(0),
        DATA_LOSS(1),
        INCONSISTENT_WITH_GROUND_TRUTH(2),
        SCHEMA_CHANGES_OUT_OF_SYNC(3),
        IO_ERROR(4);
        
        public static final int DATA_LOSS_VALUE = 1;
        public static final int INCONSISTENT_WITH_GROUND_TRUTH_VALUE = 2;
        public static final int IO_ERROR_VALUE = 4;
        public static final int NONE_VALUE = 0;
        public static final int SCHEMA_CHANGES_OUT_OF_SYNC_VALUE = 3;
        private static final h1.d<RecoveryCause> internalValueMap = null;
        private final int value;

        class a implements h1.d<RecoveryCause> {
            a() {
            }

            /* renamed from: b */
            public RecoveryCause a(int i10) {
                return RecoveryCause.forNumber(i10);
            }
        }

        private static final class b implements h1.e {

            /* renamed from: a  reason: collision with root package name */
            static final h1.e f15503a = null;

            static {
                f15503a = new b();
            }

            private b() {
            }

            public boolean a(int i10) {
                return RecoveryCause.forNumber(i10) != null;
            }
        }

        static {
            internalValueMap = new a();
        }

        private RecoveryCause(int i10) {
            this.value = i10;
        }

        public static RecoveryCause forNumber(int i10) {
            if (i10 == 0) {
                return NONE;
            }
            if (i10 == 1) {
                return DATA_LOSS;
            }
            if (i10 == 2) {
                return INCONSISTENT_WITH_GROUND_TRUTH;
            }
            if (i10 == 3) {
                return SCHEMA_CHANGES_OUT_OF_SYNC;
            }
            if (i10 != 4) {
                return null;
            }
            return IO_ERROR;
        }

        public static h1.d<RecoveryCause> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f15503a;
        }

        @Deprecated
        public static RecoveryCause valueOf(int i10) {
            return forNumber(i10);
        }

        public final int getNumber() {
            return this.value;
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15504a;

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
                f15504a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15504a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15504a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15504a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15504a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15504a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15504a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.InitializeStatsProto.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<InitializeStatsProto, b> implements o0 {
        private b() {
            super(InitializeStatsProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean E4() {
            return ((InitializeStatsProto) this.f15608b).E4();
        }

        public RecoveryCause G5() {
            return ((InitializeStatsProto) this.f15608b).G5();
        }

        public int L3() {
            return ((InitializeStatsProto) this.f15608b).L3();
        }

        public int M() {
            return ((InitializeStatsProto) this.f15608b).M();
        }

        public boolean N4() {
            return ((InitializeStatsProto) this.f15608b).N4();
        }

        public boolean R3() {
            return ((InitializeStatsProto) this.f15608b).R3();
        }

        public boolean S4() {
            return ((InitializeStatsProto) this.f15608b).S4();
        }

        public boolean W5() {
            return ((InitializeStatsProto) this.f15608b).W5();
        }

        public RecoveryCause X7() {
            return ((InitializeStatsProto) this.f15608b).X7();
        }

        public boolean a1() {
            return ((InitializeStatsProto) this.f15608b).a1();
        }

        public b c9() {
            U8();
            ((InitializeStatsProto) this.f15608b).S9();
            return this;
        }

        public DocumentStoreDataStatus d2() {
            return ((InitializeStatsProto) this.f15608b).d2();
        }

        public b d9() {
            U8();
            ((InitializeStatsProto) this.f15608b).T9();
            return this;
        }

        public int e6() {
            return ((InitializeStatsProto) this.f15608b).e6();
        }

        public b e9() {
            U8();
            ((InitializeStatsProto) this.f15608b).U9();
            return this;
        }

        public b f9() {
            U8();
            ((InitializeStatsProto) this.f15608b).V9();
            return this;
        }

        public b g9() {
            U8();
            ((InitializeStatsProto) this.f15608b).W9();
            return this;
        }

        public b h9() {
            U8();
            ((InitializeStatsProto) this.f15608b).X9();
            return this;
        }

        public boolean i() {
            return ((InitializeStatsProto) this.f15608b).i();
        }

        public RecoveryCause i6() {
            return ((InitializeStatsProto) this.f15608b).i6();
        }

        public int i7() {
            return ((InitializeStatsProto) this.f15608b).i7();
        }

        public b i9() {
            U8();
            ((InitializeStatsProto) this.f15608b).Y9();
            return this;
        }

        public int j() {
            return ((InitializeStatsProto) this.f15608b).j();
        }

        public b j9() {
            U8();
            ((InitializeStatsProto) this.f15608b).Z9();
            return this;
        }

        public b k9() {
            U8();
            ((InitializeStatsProto) this.f15608b).aa();
            return this;
        }

        public int l0() {
            return ((InitializeStatsProto) this.f15608b).l0();
        }

        public boolean l6() {
            return ((InitializeStatsProto) this.f15608b).l6();
        }

        public b l9() {
            U8();
            ((InitializeStatsProto) this.f15608b).ba();
            return this;
        }

        public boolean m5() {
            return ((InitializeStatsProto) this.f15608b).m5();
        }

        public b m9() {
            U8();
            ((InitializeStatsProto) this.f15608b).ca();
            return this;
        }

        public b n9(DocumentStoreDataStatus documentStoreDataStatus) {
            U8();
            ((InitializeStatsProto) this.f15608b).ta(documentStoreDataStatus);
            return this;
        }

        public b o9(RecoveryCause recoveryCause) {
            U8();
            ((InitializeStatsProto) this.f15608b).ua(recoveryCause);
            return this;
        }

        public b p9(int i10) {
            U8();
            ((InitializeStatsProto) this.f15608b).va(i10);
            return this;
        }

        public int q7() {
            return ((InitializeStatsProto) this.f15608b).q7();
        }

        public b q9(RecoveryCause recoveryCause) {
            U8();
            ((InitializeStatsProto) this.f15608b).wa(recoveryCause);
            return this;
        }

        public b r9(int i10) {
            U8();
            ((InitializeStatsProto) this.f15608b).xa(i10);
            return this;
        }

        public boolean s6() {
            return ((InitializeStatsProto) this.f15608b).s6();
        }

        public b s9(int i10) {
            U8();
            ((InitializeStatsProto) this.f15608b).ya(i10);
            return this;
        }

        public b t9(int i10) {
            U8();
            ((InitializeStatsProto) this.f15608b).za(i10);
            return this;
        }

        public b u9(int i10) {
            U8();
            ((InitializeStatsProto) this.f15608b).Aa(i10);
            return this;
        }

        public b v9(int i10) {
            U8();
            ((InitializeStatsProto) this.f15608b).Ba(i10);
            return this;
        }

        public b w9(RecoveryCause recoveryCause) {
            U8();
            ((InitializeStatsProto) this.f15608b).Ca(recoveryCause);
            return this;
        }

        public b x9(int i10) {
            U8();
            ((InitializeStatsProto) this.f15608b).Da(i10);
            return this;
        }

        public boolean z1() {
            return ((InitializeStatsProto) this.f15608b).z1();
        }
    }

    static {
        InitializeStatsProto initializeStatsProto = new InitializeStatsProto();
        DEFAULT_INSTANCE = initializeStatsProto;
        GeneratedMessageLite.t9(InitializeStatsProto.class, initializeStatsProto);
    }

    private InitializeStatsProto() {
    }

    /* access modifiers changed from: private */
    public void Aa(int i10) {
        this.bitField0_ |= 1024;
        this.numPreviousInitFailures_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ba(int i10) {
        this.bitField0_ |= 512;
        this.numSchemaTypes_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ca(RecoveryCause recoveryCause) {
        recoveryCause.getClass();
        this.bitField0_ |= 8;
        this.schemaStoreRecoveryCause_ = recoveryCause.getNumber();
    }

    /* access modifiers changed from: private */
    public void Da(int i10) {
        this.bitField0_ |= 64;
        this.schemaStoreRecoveryLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -129;
        this.documentStoreDataStatus_ = 0;
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.bitField0_ &= -3;
        this.documentStoreRecoveryCause_ = 0;
    }

    /* access modifiers changed from: private */
    public void U9() {
        this.bitField0_ &= -17;
        this.documentStoreRecoveryLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void V9() {
        this.bitField0_ &= -5;
        this.indexRestorationCause_ = 0;
    }

    /* access modifiers changed from: private */
    public void W9() {
        this.bitField0_ &= -33;
        this.indexRestorationLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void X9() {
        this.bitField0_ &= -2;
        this.latencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void Y9() {
        this.bitField0_ &= -257;
        this.numDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void Z9() {
        this.bitField0_ &= -1025;
        this.numPreviousInitFailures_ = 0;
    }

    /* access modifiers changed from: private */
    public void aa() {
        this.bitField0_ &= -513;
        this.numSchemaTypes_ = 0;
    }

    /* access modifiers changed from: private */
    public void ba() {
        this.bitField0_ &= -9;
        this.schemaStoreRecoveryCause_ = 0;
    }

    /* access modifiers changed from: private */
    public void ca() {
        this.bitField0_ &= -65;
        this.schemaStoreRecoveryLatencyMs_ = 0;
    }

    public static InitializeStatsProto da() {
        return DEFAULT_INSTANCE;
    }

    public static b ea() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b fa(InitializeStatsProto initializeStatsProto) {
        return (b) DEFAULT_INSTANCE.N7(initializeStatsProto);
    }

    public static InitializeStatsProto ga(InputStream inputStream) throws IOException {
        return (InitializeStatsProto) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static InitializeStatsProto ha(InputStream inputStream, o0 o0Var) throws IOException {
        return (InitializeStatsProto) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static InitializeStatsProto ia(ByteString byteString) throws InvalidProtocolBufferException {
        return (InitializeStatsProto) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static InitializeStatsProto ja(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (InitializeStatsProto) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static InitializeStatsProto ka(w wVar) throws IOException {
        return (InitializeStatsProto) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static InitializeStatsProto la(w wVar, o0 o0Var) throws IOException {
        return (InitializeStatsProto) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static InitializeStatsProto ma(InputStream inputStream) throws IOException {
        return (InitializeStatsProto) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static InitializeStatsProto na(InputStream inputStream, o0 o0Var) throws IOException {
        return (InitializeStatsProto) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static InitializeStatsProto oa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (InitializeStatsProto) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static InitializeStatsProto pa(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (InitializeStatsProto) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static InitializeStatsProto qa(byte[] bArr) throws InvalidProtocolBufferException {
        return (InitializeStatsProto) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static InitializeStatsProto ra(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (InitializeStatsProto) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<InitializeStatsProto> sa() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ta(DocumentStoreDataStatus documentStoreDataStatus) {
        documentStoreDataStatus.getClass();
        this.bitField0_ |= 128;
        this.documentStoreDataStatus_ = documentStoreDataStatus.getNumber();
    }

    /* access modifiers changed from: private */
    public void ua(RecoveryCause recoveryCause) {
        recoveryCause.getClass();
        this.bitField0_ |= 2;
        this.documentStoreRecoveryCause_ = recoveryCause.getNumber();
    }

    /* access modifiers changed from: private */
    public void va(int i10) {
        this.bitField0_ |= 16;
        this.documentStoreRecoveryLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void wa(RecoveryCause recoveryCause) {
        recoveryCause.getClass();
        this.bitField0_ |= 4;
        this.indexRestorationCause_ = recoveryCause.getNumber();
    }

    /* access modifiers changed from: private */
    public void xa(int i10) {
        this.bitField0_ |= 32;
        this.indexRestorationLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void ya(int i10) {
        this.bitField0_ |= 1;
        this.latencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void za(int i10) {
        this.bitField0_ |= 256;
        this.numDocuments_ = i10;
    }

    public boolean E4() {
        return (this.bitField0_ & 4) != 0;
    }

    public RecoveryCause G5() {
        RecoveryCause forNumber = RecoveryCause.forNumber(this.indexRestorationCause_);
        return forNumber == null ? RecoveryCause.NONE : forNumber;
    }

    public int L3() {
        return this.numPreviousInitFailures_;
    }

    public int M() {
        return this.numSchemaTypes_;
    }

    public boolean N4() {
        return (this.bitField0_ & 1024) != 0;
    }

    public boolean R3() {
        return (this.bitField0_ & 256) != 0;
    }

    public boolean S4() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean W5() {
        return (this.bitField0_ & 64) != 0;
    }

    public RecoveryCause X7() {
        RecoveryCause forNumber = RecoveryCause.forNumber(this.documentStoreRecoveryCause_);
        return forNumber == null ? RecoveryCause.NONE : forNumber;
    }

    public boolean a1() {
        return (this.bitField0_ & 32) != 0;
    }

    public DocumentStoreDataStatus d2() {
        DocumentStoreDataStatus forNumber = DocumentStoreDataStatus.forNumber(this.documentStoreDataStatus_);
        return forNumber == null ? DocumentStoreDataStatus.NO_DATA_LOSS : forNumber;
    }

    public int e6() {
        return this.numDocuments_;
    }

    public boolean i() {
        return (this.bitField0_ & 1) != 0;
    }

    public RecoveryCause i6() {
        RecoveryCause forNumber = RecoveryCause.forNumber(this.schemaStoreRecoveryCause_);
        return forNumber == null ? RecoveryCause.NONE : forNumber;
    }

    public int i7() {
        return this.schemaStoreRecoveryLatencyMs_;
    }

    public int j() {
        return this.latencyMs_;
    }

    public int l0() {
        return this.indexRestorationLatencyMs_;
    }

    public boolean l6() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean m5() {
        return (this.bitField0_ & 2) != 0;
    }

    public int q7() {
        return this.documentStoreRecoveryLatencyMs_;
    }

    public boolean s6() {
        return (this.bitField0_ & 128) != 0;
    }

    public boolean z1() {
        return (this.bitField0_ & 512) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15504a[methodToInvoke.ordinal()]) {
            case 1:
                return new InitializeStatsProto();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001\u0004\u0000\u0002\f\u0001\u0003\f\u0002\u0004\f\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0004\u0006\b\f\u0007\t\u0004\b\n\u0004\t\u000b\u0004\n", new Object[]{"bitField0_", "latencyMs_", "documentStoreRecoveryCause_", RecoveryCause.internalGetVerifier(), "indexRestorationCause_", RecoveryCause.internalGetVerifier(), "schemaStoreRecoveryCause_", RecoveryCause.internalGetVerifier(), "documentStoreRecoveryLatencyMs_", "indexRestorationLatencyMs_", "schemaStoreRecoveryLatencyMs_", "documentStoreDataStatus_", DocumentStoreDataStatus.internalGetVerifier(), "numDocuments_", "numSchemaTypes_", "numPreviousInitFailures_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<InitializeStatsProto> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (InitializeStatsProto.class) {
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
