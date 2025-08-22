package com.google.android.icing.proto;

import com.google.android.icing.proto.ScoringSpecProto;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class i1 extends GeneratedMessageLite<i1, b> implements j1 {
    /* access modifiers changed from: private */
    public static final i1 DEFAULT_INSTANCE;
    public static final int DOCUMENT_RETRIEVAL_LATENCY_MS_FIELD_NUMBER = 14;
    public static final int IS_FIRST_PAGE_FIELD_NUMBER = 5;
    public static final int LATENCY_MS_FIELD_NUMBER = 10;
    public static final int NUM_DOCUMENTS_SCORED_FIELD_NUMBER = 8;
    public static final int NUM_NAMESPACES_FILTERED_FIELD_NUMBER = 2;
    public static final int NUM_RESULTS_RETURNED_CURRENT_PAGE_FIELD_NUMBER = 7;
    public static final int NUM_RESULTS_WITH_SNIPPETS_FIELD_NUMBER = 15;
    public static final int NUM_SCHEMA_TYPES_FILTERED_FIELD_NUMBER = 3;
    public static final int NUM_TERMS_FIELD_NUMBER = 1;
    private static volatile o2<i1> PARSER = null;
    public static final int PARSE_QUERY_LATENCY_MS_FIELD_NUMBER = 11;
    public static final int QUERY_LENGTH_FIELD_NUMBER = 16;
    public static final int RANKING_LATENCY_MS_FIELD_NUMBER = 13;
    public static final int RANKING_STRATEGY_FIELD_NUMBER = 4;
    public static final int REQUESTED_PAGE_SIZE_FIELD_NUMBER = 6;
    public static final int SCORING_LATENCY_MS_FIELD_NUMBER = 12;
    private int bitField0_;
    private int documentRetrievalLatencyMs_;
    private boolean isFirstPage_;
    private int latencyMs_;
    private int numDocumentsScored_;
    private int numNamespacesFiltered_;
    private int numResultsReturnedCurrentPage_;
    private int numResultsWithSnippets_;
    private int numSchemaTypesFiltered_;
    private int numTerms_;
    private int parseQueryLatencyMs_;
    private int queryLength_;
    private int rankingLatencyMs_;
    private int rankingStrategy_;
    private int requestedPageSize_;
    private int scoringLatencyMs_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15537a;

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
                f15537a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15537a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15537a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15537a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15537a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15537a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15537a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.i1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<i1, b> implements j1 {
        private b() {
            super(i1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public int A0() {
            return ((i1) this.f15608b).A0();
        }

        public int A5() {
            return ((i1) this.f15608b).A5();
        }

        public b A9(int i10) {
            U8();
            ((i1) this.f15608b).Oa(i10);
            return this;
        }

        public int B4() {
            return ((i1) this.f15608b).B4();
        }

        public b B9(int i10) {
            U8();
            ((i1) this.f15608b).Pa(i10);
            return this;
        }

        public b C9(int i10) {
            U8();
            ((i1) this.f15608b).Qa(i10);
            return this;
        }

        public b D9(ScoringSpecProto.RankingStrategy.Code code) {
            U8();
            ((i1) this.f15608b).Ra(code);
            return this;
        }

        public boolean E3() {
            return ((i1) this.f15608b).E3();
        }

        public b E9(int i10) {
            U8();
            ((i1) this.f15608b).Sa(i10);
            return this;
        }

        public boolean F6() {
            return ((i1) this.f15608b).F6();
        }

        public b F9(int i10) {
            U8();
            ((i1) this.f15608b).Ta(i10);
            return this;
        }

        public int G0() {
            return ((i1) this.f15608b).G0();
        }

        public boolean I0() {
            return ((i1) this.f15608b).I0();
        }

        public int J7() {
            return ((i1) this.f15608b).J7();
        }

        public boolean N0() {
            return ((i1) this.f15608b).N0();
        }

        public int N2() {
            return ((i1) this.f15608b).N2();
        }

        public int T0() {
            return ((i1) this.f15608b).T0();
        }

        public boolean T3() {
            return ((i1) this.f15608b).T3();
        }

        public boolean V0() {
            return ((i1) this.f15608b).V0();
        }

        public boolean W3() {
            return ((i1) this.f15608b).W3();
        }

        public b c9() {
            U8();
            ((i1) this.f15608b).aa();
            return this;
        }

        public boolean d3() {
            return ((i1) this.f15608b).d3();
        }

        public b d9() {
            U8();
            ((i1) this.f15608b).ba();
            return this;
        }

        public int e1() {
            return ((i1) this.f15608b).e1();
        }

        public boolean e7() {
            return ((i1) this.f15608b).e7();
        }

        public b e9() {
            U8();
            ((i1) this.f15608b).ca();
            return this;
        }

        public b f9() {
            U8();
            ((i1) this.f15608b).da();
            return this;
        }

        public int g0() {
            return ((i1) this.f15608b).g0();
        }

        public boolean g8() {
            return ((i1) this.f15608b).g8();
        }

        public b g9() {
            U8();
            ((i1) this.f15608b).ea();
            return this;
        }

        public b h9() {
            U8();
            ((i1) this.f15608b).fa();
            return this;
        }

        public boolean i() {
            return ((i1) this.f15608b).i();
        }

        public b i9() {
            U8();
            ((i1) this.f15608b).ga();
            return this;
        }

        public int j() {
            return ((i1) this.f15608b).j();
        }

        public b j9() {
            U8();
            ((i1) this.f15608b).ha();
            return this;
        }

        public boolean k2() {
            return ((i1) this.f15608b).k2();
        }

        public b k9() {
            U8();
            ((i1) this.f15608b).ia();
            return this;
        }

        public b l9() {
            U8();
            ((i1) this.f15608b).ja();
            return this;
        }

        public b m9() {
            U8();
            ((i1) this.f15608b).ka();
            return this;
        }

        public boolean n0() {
            return ((i1) this.f15608b).n0();
        }

        public b n9() {
            U8();
            ((i1) this.f15608b).la();
            return this;
        }

        public b o9() {
            U8();
            ((i1) this.f15608b).ma();
            return this;
        }

        public int p5() {
            return ((i1) this.f15608b).p5();
        }

        public b p9() {
            U8();
            ((i1) this.f15608b).na();
            return this;
        }

        public b q9() {
            U8();
            ((i1) this.f15608b).oa();
            return this;
        }

        public boolean r3() {
            return ((i1) this.f15608b).r3();
        }

        public b r9(int i10) {
            U8();
            ((i1) this.f15608b).Fa(i10);
            return this;
        }

        public b s9(boolean z10) {
            U8();
            ((i1) this.f15608b).Ga(z10);
            return this;
        }

        public b t9(int i10) {
            U8();
            ((i1) this.f15608b).Ha(i10);
            return this;
        }

        public boolean u0() {
            return ((i1) this.f15608b).u0();
        }

        public int u8() {
            return ((i1) this.f15608b).u8();
        }

        public b u9(int i10) {
            U8();
            ((i1) this.f15608b).Ia(i10);
            return this;
        }

        public boolean v7() {
            return ((i1) this.f15608b).v7();
        }

        public b v9(int i10) {
            U8();
            ((i1) this.f15608b).Ja(i10);
            return this;
        }

        public b w9(int i10) {
            U8();
            ((i1) this.f15608b).Ka(i10);
            return this;
        }

        public int x4() {
            return ((i1) this.f15608b).x4();
        }

        public ScoringSpecProto.RankingStrategy.Code x7() {
            return ((i1) this.f15608b).x7();
        }

        public b x9(int i10) {
            U8();
            ((i1) this.f15608b).La(i10);
            return this;
        }

        public b y9(int i10) {
            U8();
            ((i1) this.f15608b).Ma(i10);
            return this;
        }

        public b z9(int i10) {
            U8();
            ((i1) this.f15608b).Na(i10);
            return this;
        }
    }

    static {
        i1 i1Var = new i1();
        DEFAULT_INSTANCE = i1Var;
        GeneratedMessageLite.t9(i1.class, i1Var);
    }

    private i1() {
    }

    public static i1 Aa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (i1) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static i1 Ba(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (i1) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static i1 Ca(byte[] bArr) throws InvalidProtocolBufferException {
        return (i1) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static i1 Da(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (i1) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<i1> Ea() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Fa(int i10) {
        this.bitField0_ |= 16384;
        this.documentRetrievalLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ga(boolean z10) {
        this.bitField0_ |= 32;
        this.isFirstPage_ = z10;
    }

    /* access modifiers changed from: private */
    public void Ha(int i10) {
        this.bitField0_ |= 1024;
        this.latencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ia(int i10) {
        this.bitField0_ |= 256;
        this.numDocumentsScored_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ja(int i10) {
        this.bitField0_ |= 4;
        this.numNamespacesFiltered_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ka(int i10) {
        this.bitField0_ |= 128;
        this.numResultsReturnedCurrentPage_ = i10;
    }

    /* access modifiers changed from: private */
    public void La(int i10) {
        this.bitField0_ |= 512;
        this.numResultsWithSnippets_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ma(int i10) {
        this.bitField0_ |= 8;
        this.numSchemaTypesFiltered_ = i10;
    }

    /* access modifiers changed from: private */
    public void Na(int i10) {
        this.bitField0_ |= 2;
        this.numTerms_ = i10;
    }

    /* access modifiers changed from: private */
    public void Oa(int i10) {
        this.bitField0_ |= 2048;
        this.parseQueryLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void Pa(int i10) {
        this.bitField0_ |= 1;
        this.queryLength_ = i10;
    }

    /* access modifiers changed from: private */
    public void Qa(int i10) {
        this.bitField0_ |= 8192;
        this.rankingLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ra(ScoringSpecProto.RankingStrategy.Code code) {
        code.getClass();
        this.bitField0_ |= 16;
        this.rankingStrategy_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void Sa(int i10) {
        this.bitField0_ |= 64;
        this.requestedPageSize_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ta(int i10) {
        this.bitField0_ |= 4096;
        this.scoringLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void aa() {
        this.bitField0_ &= -16385;
        this.documentRetrievalLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void ba() {
        this.bitField0_ &= -33;
        this.isFirstPage_ = false;
    }

    /* access modifiers changed from: private */
    public void ca() {
        this.bitField0_ &= -1025;
        this.latencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void da() {
        this.bitField0_ &= -257;
        this.numDocumentsScored_ = 0;
    }

    /* access modifiers changed from: private */
    public void ea() {
        this.bitField0_ &= -5;
        this.numNamespacesFiltered_ = 0;
    }

    /* access modifiers changed from: private */
    public void fa() {
        this.bitField0_ &= -129;
        this.numResultsReturnedCurrentPage_ = 0;
    }

    /* access modifiers changed from: private */
    public void ga() {
        this.bitField0_ &= -513;
        this.numResultsWithSnippets_ = 0;
    }

    /* access modifiers changed from: private */
    public void ha() {
        this.bitField0_ &= -9;
        this.numSchemaTypesFiltered_ = 0;
    }

    /* access modifiers changed from: private */
    public void ia() {
        this.bitField0_ &= -3;
        this.numTerms_ = 0;
    }

    /* access modifiers changed from: private */
    public void ja() {
        this.bitField0_ &= -2049;
        this.parseQueryLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void ka() {
        this.bitField0_ &= -2;
        this.queryLength_ = 0;
    }

    /* access modifiers changed from: private */
    public void la() {
        this.bitField0_ &= -8193;
        this.rankingLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void ma() {
        this.bitField0_ &= -17;
        this.rankingStrategy_ = 0;
    }

    /* access modifiers changed from: private */
    public void na() {
        this.bitField0_ &= -65;
        this.requestedPageSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void oa() {
        this.bitField0_ &= -4097;
        this.scoringLatencyMs_ = 0;
    }

    public static i1 pa() {
        return DEFAULT_INSTANCE;
    }

    public static b qa() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b ra(i1 i1Var) {
        return (b) DEFAULT_INSTANCE.N7(i1Var);
    }

    public static i1 sa(InputStream inputStream) throws IOException {
        return (i1) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static i1 ta(InputStream inputStream, o0 o0Var) throws IOException {
        return (i1) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static i1 ua(ByteString byteString) throws InvalidProtocolBufferException {
        return (i1) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static i1 va(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (i1) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static i1 wa(w wVar) throws IOException {
        return (i1) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static i1 xa(w wVar, o0 o0Var) throws IOException {
        return (i1) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static i1 ya(InputStream inputStream) throws IOException {
        return (i1) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static i1 za(InputStream inputStream, o0 o0Var) throws IOException {
        return (i1) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public int A0() {
        return this.parseQueryLatencyMs_;
    }

    public int A5() {
        return this.scoringLatencyMs_;
    }

    public int B4() {
        return this.numResultsReturnedCurrentPage_;
    }

    public boolean E3() {
        return (this.bitField0_ & 512) != 0;
    }

    public boolean F6() {
        return (this.bitField0_ & 32) != 0;
    }

    public int G0() {
        return this.queryLength_;
    }

    public boolean I0() {
        return (this.bitField0_ & 2) != 0;
    }

    public int J7() {
        return this.rankingLatencyMs_;
    }

    public boolean N0() {
        return (this.bitField0_ & 1) != 0;
    }

    public int N2() {
        return this.numResultsWithSnippets_;
    }

    public int T0() {
        return this.numNamespacesFiltered_;
    }

    public boolean T3() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean V0() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean W3() {
        return (this.bitField0_ & 8192) != 0;
    }

    public boolean d3() {
        return (this.bitField0_ & 4096) != 0;
    }

    public int e1() {
        return this.numSchemaTypesFiltered_;
    }

    public boolean e7() {
        return (this.bitField0_ & 128) != 0;
    }

    public int g0() {
        return this.numTerms_;
    }

    public boolean g8() {
        return (this.bitField0_ & 16384) != 0;
    }

    public boolean i() {
        return (this.bitField0_ & 1024) != 0;
    }

    public int j() {
        return this.latencyMs_;
    }

    public boolean k2() {
        return (this.bitField0_ & 256) != 0;
    }

    public boolean n0() {
        return (this.bitField0_ & 4) != 0;
    }

    public int p5() {
        return this.numDocumentsScored_;
    }

    public boolean r3() {
        return this.isFirstPage_;
    }

    public boolean u0() {
        return (this.bitField0_ & 2048) != 0;
    }

    public int u8() {
        return this.requestedPageSize_;
    }

    public boolean v7() {
        return (this.bitField0_ & 64) != 0;
    }

    public int x4() {
        return this.documentRetrievalLatencyMs_;
    }

    public ScoringSpecProto.RankingStrategy.Code x7() {
        ScoringSpecProto.RankingStrategy.Code forNumber = ScoringSpecProto.RankingStrategy.Code.forNumber(this.rankingStrategy_);
        return forNumber == null ? ScoringSpecProto.RankingStrategy.Code.NONE : forNumber;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15537a[methodToInvoke.ordinal()]) {
            case 1:
                return new i1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u000f\u0000\u0001\u0001\u0010\u000f\u0000\u0000\u0000\u0001\u0004\u0001\u0002\u0004\u0002\u0003\u0004\u0003\u0004\f\u0004\u0005\u0007\u0005\u0006\u0004\u0006\u0007\u0004\u0007\b\u0004\b\n\u0004\n\u000b\u0004\u000b\f\u0004\f\r\u0004\r\u000e\u0004\u000e\u000f\u0004\t\u0010\u0004\u0000", new Object[]{"bitField0_", "numTerms_", "numNamespacesFiltered_", "numSchemaTypesFiltered_", "rankingStrategy_", ScoringSpecProto.RankingStrategy.Code.internalGetVerifier(), "isFirstPage_", "requestedPageSize_", "numResultsReturnedCurrentPage_", "numDocumentsScored_", "latencyMs_", "parseQueryLatencyMs_", "scoringLatencyMs_", "rankingLatencyMs_", "documentRetrievalLatencyMs_", "numResultsWithSnippets_", "queryLength_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<i1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (i1.class) {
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
