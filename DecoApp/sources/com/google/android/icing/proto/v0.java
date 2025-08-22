package com.google.android.icing.proto;

import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class v0 extends GeneratedMessageLite<v0, b> implements w0 {
    /* access modifiers changed from: private */
    public static final v0 DEFAULT_INSTANCE;
    public static final int DOCUMENT_STORE_OPTIMIZE_LATENCY_MS_FIELD_NUMBER = 2;
    public static final int INDEX_RESTORATION_LATENCY_MS_FIELD_NUMBER = 3;
    public static final int LATENCY_MS_FIELD_NUMBER = 1;
    public static final int NUM_DELETED_DOCUMENTS_FIELD_NUMBER = 5;
    public static final int NUM_EXPIRED_DOCUMENTS_FIELD_NUMBER = 6;
    public static final int NUM_ORIGINAL_DOCUMENTS_FIELD_NUMBER = 4;
    private static volatile o2<v0> PARSER = null;
    public static final int STORAGE_SIZE_AFTER_FIELD_NUMBER = 8;
    public static final int STORAGE_SIZE_BEFORE_FIELD_NUMBER = 7;
    public static final int TIME_SINCE_LAST_OPTIMIZE_MS_FIELD_NUMBER = 9;
    private int bitField0_;
    private int documentStoreOptimizeLatencyMs_;
    private int indexRestorationLatencyMs_;
    private int latencyMs_;
    private int numDeletedDocuments_;
    private int numExpiredDocuments_;
    private int numOriginalDocuments_;
    private long storageSizeAfter_;
    private long storageSizeBefore_;
    private long timeSinceLastOptimizeMs_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15555a;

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
                f15555a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15555a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15555a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15555a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15555a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15555a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15555a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.v0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<v0, b> implements w0 {
        private b() {
            super(v0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public int A6() {
            return ((v0) this.f15608b).A6();
        }

        public int I() {
            return ((v0) this.f15608b).I();
        }

        public int J3() {
            return ((v0) this.f15608b).J3();
        }

        public long O6() {
            return ((v0) this.f15608b).O6();
        }

        public long P() {
            return ((v0) this.f15608b).P();
        }

        public boolean T() {
            return ((v0) this.f15608b).T();
        }

        public boolean a1() {
            return ((v0) this.f15608b).a1();
        }

        public int c1() {
            return ((v0) this.f15608b).c1();
        }

        public b c9() {
            U8();
            ((v0) this.f15608b).O9();
            return this;
        }

        public b d9() {
            U8();
            ((v0) this.f15608b).P9();
            return this;
        }

        public b e9() {
            U8();
            ((v0) this.f15608b).Q9();
            return this;
        }

        public b f9() {
            U8();
            ((v0) this.f15608b).R9();
            return this;
        }

        public boolean g3() {
            return ((v0) this.f15608b).g3();
        }

        public b g9() {
            U8();
            ((v0) this.f15608b).S9();
            return this;
        }

        public b h9() {
            U8();
            ((v0) this.f15608b).T9();
            return this;
        }

        public boolean i() {
            return ((v0) this.f15608b).i();
        }

        public boolean i1() {
            return ((v0) this.f15608b).i1();
        }

        public b i9() {
            U8();
            ((v0) this.f15608b).U9();
            return this;
        }

        public int j() {
            return ((v0) this.f15608b).j();
        }

        public b j9() {
            U8();
            ((v0) this.f15608b).V9();
            return this;
        }

        public boolean k5() {
            return ((v0) this.f15608b).k5();
        }

        public b k9() {
            U8();
            ((v0) this.f15608b).W9();
            return this;
        }

        public int l0() {
            return ((v0) this.f15608b).l0();
        }

        public b l9(int i10) {
            U8();
            ((v0) this.f15608b).na(i10);
            return this;
        }

        public b m9(int i10) {
            U8();
            ((v0) this.f15608b).oa(i10);
            return this;
        }

        public b n9(int i10) {
            U8();
            ((v0) this.f15608b).pa(i10);
            return this;
        }

        public boolean o4() {
            return ((v0) this.f15608b).o4();
        }

        public b o9(int i10) {
            U8();
            ((v0) this.f15608b).qa(i10);
            return this;
        }

        public b p9(int i10) {
            U8();
            ((v0) this.f15608b).ra(i10);
            return this;
        }

        public b q9(int i10) {
            U8();
            ((v0) this.f15608b).sa(i10);
            return this;
        }

        public boolean r8() {
            return ((v0) this.f15608b).r8();
        }

        public b r9(long j10) {
            U8();
            ((v0) this.f15608b).ta(j10);
            return this;
        }

        public b s9(long j10) {
            U8();
            ((v0) this.f15608b).ua(j10);
            return this;
        }

        public boolean t() {
            return ((v0) this.f15608b).t();
        }

        public long t6() {
            return ((v0) this.f15608b).t6();
        }

        public b t9(long j10) {
            U8();
            ((v0) this.f15608b).va(j10);
            return this;
        }
    }

    static {
        v0 v0Var = new v0();
        DEFAULT_INSTANCE = v0Var;
        GeneratedMessageLite.t9(v0.class, v0Var);
    }

    private v0() {
    }

    /* access modifiers changed from: private */
    public void O9() {
        this.bitField0_ &= -3;
        this.documentStoreOptimizeLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void P9() {
        this.bitField0_ &= -5;
        this.indexRestorationLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.bitField0_ &= -2;
        this.latencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.bitField0_ &= -17;
        this.numDeletedDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -33;
        this.numExpiredDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.bitField0_ &= -9;
        this.numOriginalDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void U9() {
        this.bitField0_ &= -129;
        this.storageSizeAfter_ = 0;
    }

    /* access modifiers changed from: private */
    public void V9() {
        this.bitField0_ &= -65;
        this.storageSizeBefore_ = 0;
    }

    /* access modifiers changed from: private */
    public void W9() {
        this.bitField0_ &= -257;
        this.timeSinceLastOptimizeMs_ = 0;
    }

    public static v0 X9() {
        return DEFAULT_INSTANCE;
    }

    public static b Y9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Z9(v0 v0Var) {
        return (b) DEFAULT_INSTANCE.N7(v0Var);
    }

    public static v0 aa(InputStream inputStream) throws IOException {
        return (v0) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static v0 ba(InputStream inputStream, o0 o0Var) throws IOException {
        return (v0) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static v0 ca(ByteString byteString) throws InvalidProtocolBufferException {
        return (v0) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static v0 da(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (v0) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static v0 ea(w wVar) throws IOException {
        return (v0) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static v0 fa(w wVar, o0 o0Var) throws IOException {
        return (v0) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static v0 ga(InputStream inputStream) throws IOException {
        return (v0) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static v0 ha(InputStream inputStream, o0 o0Var) throws IOException {
        return (v0) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static v0 ia(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (v0) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static v0 ja(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (v0) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static v0 ka(byte[] bArr) throws InvalidProtocolBufferException {
        return (v0) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static v0 la(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (v0) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<v0> ma() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void na(int i10) {
        this.bitField0_ |= 2;
        this.documentStoreOptimizeLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void oa(int i10) {
        this.bitField0_ |= 4;
        this.indexRestorationLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void pa(int i10) {
        this.bitField0_ |= 1;
        this.latencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void qa(int i10) {
        this.bitField0_ |= 16;
        this.numDeletedDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void ra(int i10) {
        this.bitField0_ |= 32;
        this.numExpiredDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void sa(int i10) {
        this.bitField0_ |= 8;
        this.numOriginalDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void ta(long j10) {
        this.bitField0_ |= 128;
        this.storageSizeAfter_ = j10;
    }

    /* access modifiers changed from: private */
    public void ua(long j10) {
        this.bitField0_ |= 64;
        this.storageSizeBefore_ = j10;
    }

    /* access modifiers changed from: private */
    public void va(long j10) {
        this.bitField0_ |= 256;
        this.timeSinceLastOptimizeMs_ = j10;
    }

    public int A6() {
        return this.numOriginalDocuments_;
    }

    public int I() {
        return this.numExpiredDocuments_;
    }

    public int J3() {
        return this.documentStoreOptimizeLatencyMs_;
    }

    public long O6() {
        return this.storageSizeAfter_;
    }

    public long P() {
        return this.timeSinceLastOptimizeMs_;
    }

    public boolean T() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean a1() {
        return (this.bitField0_ & 4) != 0;
    }

    public int c1() {
        return this.numDeletedDocuments_;
    }

    public boolean g3() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean i() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean i1() {
        return (this.bitField0_ & 256) != 0;
    }

    public int j() {
        return this.latencyMs_;
    }

    public boolean k5() {
        return (this.bitField0_ & 128) != 0;
    }

    public int l0() {
        return this.indexRestorationLatencyMs_;
    }

    public boolean o4() {
        return (this.bitField0_ & 64) != 0;
    }

    public boolean r8() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean t() {
        return (this.bitField0_ & 32) != 0;
    }

    public long t6() {
        return this.storageSizeBefore_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15555a[methodToInvoke.ordinal()]) {
            case 1:
                return new v0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0002\u0006\b\u0002\u0007\t\u0002\b", new Object[]{"bitField0_", "latencyMs_", "documentStoreOptimizeLatencyMs_", "indexRestorationLatencyMs_", "numOriginalDocuments_", "numDeletedDocuments_", "numExpiredDocuments_", "storageSizeBefore_", "storageSizeAfter_", "timeSinceLastOptimizeMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<v0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (v0.class) {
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
