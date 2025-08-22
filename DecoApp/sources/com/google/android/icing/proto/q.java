package com.google.android.icing.proto;

import com.google.android.icing.proto.q0;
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
import java.util.Collections;
import java.util.List;

public final class q extends GeneratedMessageLite<q, b> implements r {
    public static final int CORPUS_MAPPER_SIZE_FIELD_NUMBER = 10;
    public static final int CORPUS_SCORE_CACHE_SIZE_FIELD_NUMBER = 11;
    /* access modifiers changed from: private */
    public static final q DEFAULT_INSTANCE;
    public static final int DOCUMENT_ID_MAPPER_SIZE_FIELD_NUMBER = 7;
    public static final int DOCUMENT_LOG_SIZE_FIELD_NUMBER = 5;
    public static final int DOCUMENT_STORE_SIZE_FIELD_NUMBER = 4;
    public static final int FILTER_CACHE_SIZE_FIELD_NUMBER = 9;
    public static final int KEY_MAPPER_SIZE_FIELD_NUMBER = 6;
    public static final int NAMESPACE_ID_MAPPER_SIZE_FIELD_NUMBER = 12;
    public static final int NAMESPACE_STORAGE_INFO_FIELD_NUMBER = 14;
    public static final int NUM_ALIVE_DOCUMENTS_FIELD_NUMBER = 1;
    public static final int NUM_DELETED_DOCUMENTS_FIELD_NUMBER = 2;
    public static final int NUM_EXPIRED_DOCUMENTS_FIELD_NUMBER = 3;
    public static final int NUM_NAMESPACES_FIELD_NUMBER = 13;
    private static volatile o2<q> PARSER = null;
    public static final int SCORE_CACHE_SIZE_FIELD_NUMBER = 8;
    private int bitField0_;
    private long corpusMapperSize_;
    private long corpusScoreCacheSize_;
    private long documentIdMapperSize_;
    private long documentLogSize_;
    private long documentStoreSize_;
    private long filterCacheSize_;
    private long keyMapperSize_;
    private long namespaceIdMapperSize_;
    private h1.k<q0> namespaceStorageInfo_ = GeneratedMessageLite.F8();
    private int numAliveDocuments_;
    private int numDeletedDocuments_;
    private int numExpiredDocuments_;
    private int numNamespaces_;
    private long scoreCacheSize_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15547a;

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
                f15547a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15547a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15547a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15547a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15547a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15547a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15547a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.q.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<q, b> implements r {
        private b() {
            super(q.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean A3() {
            return ((q) this.f15608b).A3();
        }

        public b A9(long j10) {
            U8();
            ((q) this.f15608b).Wa(j10);
            return this;
        }

        public long B6() {
            return ((q) this.f15608b).B6();
        }

        public b B9(long j10) {
            U8();
            ((q) this.f15608b).Xa(j10);
            return this;
        }

        public long C7() {
            return ((q) this.f15608b).C7();
        }

        public b C9(long j10) {
            U8();
            ((q) this.f15608b).Ya(j10);
            return this;
        }

        public long D6() {
            return ((q) this.f15608b).D6();
        }

        public b D9(long j10) {
            U8();
            ((q) this.f15608b).Za(j10);
            return this;
        }

        public b E9(int i10, q0.b bVar) {
            U8();
            ((q) this.f15608b).ab(i10, bVar);
            return this;
        }

        public boolean F3() {
            return ((q) this.f15608b).F3();
        }

        public b F9(int i10, q0 q0Var) {
            U8();
            ((q) this.f15608b).bb(i10, q0Var);
            return this;
        }

        public long G2() {
            return ((q) this.f15608b).G2();
        }

        public b G9(int i10) {
            U8();
            ((q) this.f15608b).cb(i10);
            return this;
        }

        public b H9(int i10) {
            U8();
            ((q) this.f15608b).db(i10);
            return this;
        }

        public int I() {
            return ((q) this.f15608b).I();
        }

        public b I9(int i10) {
            U8();
            ((q) this.f15608b).eb(i10);
            return this;
        }

        public boolean J6() {
            return ((q) this.f15608b).J6();
        }

        public b J9(int i10) {
            U8();
            ((q) this.f15608b).fb(i10);
            return this;
        }

        public b K9(long j10) {
            U8();
            ((q) this.f15608b).gb(j10);
            return this;
        }

        public boolean L6() {
            return ((q) this.f15608b).L6();
        }

        public long L7() {
            return ((q) this.f15608b).L7();
        }

        public boolean O3() {
            return ((q) this.f15608b).O3();
        }

        public q0 O4(int i10) {
            return ((q) this.f15608b).O4(i10);
        }

        public List<q0> R5() {
            return Collections.unmodifiableList(((q) this.f15608b).R5());
        }

        public boolean R7() {
            return ((q) this.f15608b).R7();
        }

        public boolean T() {
            return ((q) this.f15608b).T();
        }

        public boolean W2() {
            return ((q) this.f15608b).W2();
        }

        public long b2() {
            return ((q) this.f15608b).b2();
        }

        public long b3() {
            return ((q) this.f15608b).b3();
        }

        public int c1() {
            return ((q) this.f15608b).c1();
        }

        public int c5() {
            return ((q) this.f15608b).c5();
        }

        public b c9(Iterable<? extends q0> iterable) {
            U8();
            ((q) this.f15608b).fa(iterable);
            return this;
        }

        public b d9(int i10, q0.b bVar) {
            U8();
            ((q) this.f15608b).ga(i10, bVar);
            return this;
        }

        public boolean e4() {
            return ((q) this.f15608b).e4();
        }

        public b e9(int i10, q0 q0Var) {
            U8();
            ((q) this.f15608b).ha(i10, q0Var);
            return this;
        }

        public long f2() {
            return ((q) this.f15608b).f2();
        }

        public b f9(q0.b bVar) {
            U8();
            ((q) this.f15608b).ia(bVar);
            return this;
        }

        public b g9(q0 q0Var) {
            U8();
            ((q) this.f15608b).ja(q0Var);
            return this;
        }

        public boolean h2() {
            return ((q) this.f15608b).h2();
        }

        public int h4() {
            return ((q) this.f15608b).h4();
        }

        public b h9() {
            U8();
            ((q) this.f15608b).ka();
            return this;
        }

        public b i9() {
            U8();
            ((q) this.f15608b).la();
            return this;
        }

        public b j9() {
            U8();
            ((q) this.f15608b).ma();
            return this;
        }

        public b k9() {
            U8();
            ((q) this.f15608b).na();
            return this;
        }

        public b l9() {
            U8();
            ((q) this.f15608b).oa();
            return this;
        }

        public boolean m0() {
            return ((q) this.f15608b).m0();
        }

        public boolean m4() {
            return ((q) this.f15608b).m4();
        }

        public b m9() {
            U8();
            ((q) this.f15608b).pa();
            return this;
        }

        public b n9() {
            U8();
            ((q) this.f15608b).qa();
            return this;
        }

        public long o3() {
            return ((q) this.f15608b).o3();
        }

        public b o9() {
            U8();
            ((q) this.f15608b).ra();
            return this;
        }

        public b p9() {
            U8();
            ((q) this.f15608b).sa();
            return this;
        }

        public int q0() {
            return ((q) this.f15608b).q0();
        }

        public b q9() {
            U8();
            ((q) this.f15608b).ta();
            return this;
        }

        public b r9() {
            U8();
            ((q) this.f15608b).ua();
            return this;
        }

        public b s9() {
            U8();
            ((q) this.f15608b).va();
            return this;
        }

        public boolean t() {
            return ((q) this.f15608b).t();
        }

        public b t9() {
            U8();
            ((q) this.f15608b).wa();
            return this;
        }

        public b u9() {
            U8();
            ((q) this.f15608b).xa();
            return this;
        }

        public b v9(int i10) {
            U8();
            ((q) this.f15608b).Ra(i10);
            return this;
        }

        public b w9(long j10) {
            U8();
            ((q) this.f15608b).Sa(j10);
            return this;
        }

        public b x9(long j10) {
            U8();
            ((q) this.f15608b).Ta(j10);
            return this;
        }

        public b y9(long j10) {
            U8();
            ((q) this.f15608b).Ua(j10);
            return this;
        }

        public b z9(long j10) {
            U8();
            ((q) this.f15608b).Va(j10);
            return this;
        }
    }

    static {
        q qVar = new q();
        DEFAULT_INSTANCE = qVar;
        GeneratedMessageLite.t9(q.class, qVar);
    }

    private q() {
    }

    public static b Ca() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Da(q qVar) {
        return (b) DEFAULT_INSTANCE.N7(qVar);
    }

    public static q Ea(InputStream inputStream) throws IOException {
        return (q) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static q Fa(InputStream inputStream, o0 o0Var) throws IOException {
        return (q) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static q Ga(ByteString byteString) throws InvalidProtocolBufferException {
        return (q) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static q Ha(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (q) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static q Ia(w wVar) throws IOException {
        return (q) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static q Ja(w wVar, o0 o0Var) throws IOException {
        return (q) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static q Ka(InputStream inputStream) throws IOException {
        return (q) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static q La(InputStream inputStream, o0 o0Var) throws IOException {
        return (q) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static q Ma(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (q) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static q Na(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (q) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static q Oa(byte[] bArr) throws InvalidProtocolBufferException {
        return (q) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static q Pa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (q) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<q> Qa() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Ra(int i10) {
        ya();
        this.namespaceStorageInfo_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Sa(long j10) {
        this.bitField0_ |= 512;
        this.corpusMapperSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void Ta(long j10) {
        this.bitField0_ |= 1024;
        this.corpusScoreCacheSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void Ua(long j10) {
        this.bitField0_ |= 64;
        this.documentIdMapperSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void Va(long j10) {
        this.bitField0_ |= 16;
        this.documentLogSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void Wa(long j10) {
        this.bitField0_ |= 8;
        this.documentStoreSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void Xa(long j10) {
        this.bitField0_ |= 256;
        this.filterCacheSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void Ya(long j10) {
        this.bitField0_ |= 32;
        this.keyMapperSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void Za(long j10) {
        this.bitField0_ |= 2048;
        this.namespaceIdMapperSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void ab(int i10, q0.b bVar) {
        ya();
        this.namespaceStorageInfo_.set(i10, (q0) bVar.c());
    }

    /* access modifiers changed from: private */
    public void bb(int i10, q0 q0Var) {
        q0Var.getClass();
        ya();
        this.namespaceStorageInfo_.set(i10, q0Var);
    }

    /* access modifiers changed from: private */
    public void cb(int i10) {
        this.bitField0_ |= 1;
        this.numAliveDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void db(int i10) {
        this.bitField0_ |= 2;
        this.numDeletedDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void eb(int i10) {
        this.bitField0_ |= 4;
        this.numExpiredDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void fa(Iterable<? extends q0> iterable) {
        ya();
        com.google.android.icing.protobuf.a.b0(iterable, this.namespaceStorageInfo_);
    }

    /* access modifiers changed from: private */
    public void fb(int i10) {
        this.bitField0_ |= 4096;
        this.numNamespaces_ = i10;
    }

    /* access modifiers changed from: private */
    public void ga(int i10, q0.b bVar) {
        ya();
        this.namespaceStorageInfo_.add(i10, (q0) bVar.c());
    }

    /* access modifiers changed from: private */
    public void gb(long j10) {
        this.bitField0_ |= 128;
        this.scoreCacheSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void ha(int i10, q0 q0Var) {
        q0Var.getClass();
        ya();
        this.namespaceStorageInfo_.add(i10, q0Var);
    }

    /* access modifiers changed from: private */
    public void ia(q0.b bVar) {
        ya();
        this.namespaceStorageInfo_.add((q0) bVar.c());
    }

    /* access modifiers changed from: private */
    public void ja(q0 q0Var) {
        q0Var.getClass();
        ya();
        this.namespaceStorageInfo_.add(q0Var);
    }

    /* access modifiers changed from: private */
    public void ka() {
        this.bitField0_ &= -513;
        this.corpusMapperSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void la() {
        this.bitField0_ &= -1025;
        this.corpusScoreCacheSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void ma() {
        this.bitField0_ &= -65;
        this.documentIdMapperSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void na() {
        this.bitField0_ &= -17;
        this.documentLogSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void oa() {
        this.bitField0_ &= -9;
        this.documentStoreSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void pa() {
        this.bitField0_ &= -257;
        this.filterCacheSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void qa() {
        this.bitField0_ &= -33;
        this.keyMapperSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void ra() {
        this.bitField0_ &= -2049;
        this.namespaceIdMapperSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void sa() {
        this.namespaceStorageInfo_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ta() {
        this.bitField0_ &= -2;
        this.numAliveDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void ua() {
        this.bitField0_ &= -3;
        this.numDeletedDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void va() {
        this.bitField0_ &= -5;
        this.numExpiredDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void wa() {
        this.bitField0_ &= -4097;
        this.numNamespaces_ = 0;
    }

    /* access modifiers changed from: private */
    public void xa() {
        this.bitField0_ &= -129;
        this.scoreCacheSize_ = 0;
    }

    private void ya() {
        if (!this.namespaceStorageInfo_.F()) {
            this.namespaceStorageInfo_ = GeneratedMessageLite.V8(this.namespaceStorageInfo_);
        }
    }

    public static q za() {
        return DEFAULT_INSTANCE;
    }

    public boolean A3() {
        return (this.bitField0_ & 64) != 0;
    }

    public r0 Aa(int i10) {
        return this.namespaceStorageInfo_.get(i10);
    }

    public long B6() {
        return this.corpusScoreCacheSize_;
    }

    public List<? extends r0> Ba() {
        return this.namespaceStorageInfo_;
    }

    public long C7() {
        return this.filterCacheSize_;
    }

    public long D6() {
        return this.namespaceIdMapperSize_;
    }

    public boolean F3() {
        return (this.bitField0_ & 256) != 0;
    }

    public long G2() {
        return this.keyMapperSize_;
    }

    public int I() {
        return this.numExpiredDocuments_;
    }

    public boolean J6() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean L6() {
        return (this.bitField0_ & 1024) != 0;
    }

    public long L7() {
        return this.corpusMapperSize_;
    }

    public boolean O3() {
        return (this.bitField0_ & 32) != 0;
    }

    public q0 O4(int i10) {
        return this.namespaceStorageInfo_.get(i10);
    }

    public List<q0> R5() {
        return this.namespaceStorageInfo_;
    }

    public boolean R7() {
        return (this.bitField0_ & 4096) != 0;
    }

    public boolean T() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean W2() {
        return (this.bitField0_ & 2048) != 0;
    }

    public long b2() {
        return this.documentLogSize_;
    }

    public long b3() {
        return this.scoreCacheSize_;
    }

    public int c1() {
        return this.numDeletedDocuments_;
    }

    public int c5() {
        return this.namespaceStorageInfo_.size();
    }

    public boolean e4() {
        return (this.bitField0_ & 512) != 0;
    }

    public long f2() {
        return this.documentStoreSize_;
    }

    public boolean h2() {
        return (this.bitField0_ & 16) != 0;
    }

    public int h4() {
        return this.numNamespaces_;
    }

    public boolean m0() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean m4() {
        return (this.bitField0_ & 128) != 0;
    }

    public long o3() {
        return this.documentIdMapperSize_;
    }

    public int q0() {
        return this.numAliveDocuments_;
    }

    public boolean t() {
        return (this.bitField0_ & 4) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15547a[methodToInvoke.ordinal()]) {
            case 1:
                return new q();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0001\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0002\u0003\u0005\u0002\u0004\u0006\u0002\u0005\u0007\u0002\u0006\b\u0002\u0007\t\u0002\b\n\u0002\t\u000b\u0002\n\f\u0002\u000b\r\u0004\f\u000e\u001b", new Object[]{"bitField0_", "numAliveDocuments_", "numDeletedDocuments_", "numExpiredDocuments_", "documentStoreSize_", "documentLogSize_", "keyMapperSize_", "documentIdMapperSize_", "scoreCacheSize_", "filterCacheSize_", "corpusMapperSize_", "corpusScoreCacheSize_", "namespaceIdMapperSize_", "numNamespaces_", "namespaceStorageInfo_", q0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<q> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (q.class) {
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
