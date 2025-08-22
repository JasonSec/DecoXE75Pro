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

public final class e extends GeneratedMessageLite<e, b> implements f {
    /* access modifiers changed from: private */
    public static final e DEFAULT_INSTANCE;
    public static final int DOCUMENT_REMOVAL_LATENCY_MS_FIELD_NUMBER = 8;
    public static final int LATENCY_MS_FIELD_NUMBER = 1;
    public static final int NUM_DOCUMENTS_DELETED_FIELD_NUMBER = 2;
    public static final int NUM_NAMESPACES_FILTERED_FIELD_NUMBER = 5;
    public static final int NUM_SCHEMA_TYPES_FILTERED_FIELD_NUMBER = 6;
    public static final int NUM_TERMS_FIELD_NUMBER = 4;
    private static volatile o2<e> PARSER = null;
    public static final int PARSE_QUERY_LATENCY_MS_FIELD_NUMBER = 7;
    public static final int QUERY_LENGTH_FIELD_NUMBER = 3;
    private int bitField0_;
    private int documentRemovalLatencyMs_;
    private int latencyMs_;
    private int numDocumentsDeleted_;
    private int numNamespacesFiltered_;
    private int numSchemaTypesFiltered_;
    private int numTerms_;
    private int parseQueryLatencyMs_;
    private int queryLength_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15528a;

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
                f15528a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15528a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15528a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15528a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15528a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15528a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15528a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.e.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<e, b> implements f {
        private b() {
            super(e.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public int A0() {
            return ((e) this.f15608b).A0();
        }

        public int G0() {
            return ((e) this.f15608b).G0();
        }

        public boolean I0() {
            return ((e) this.f15608b).I0();
        }

        public boolean L() {
            return ((e) this.f15608b).L();
        }

        public boolean N0() {
            return ((e) this.f15608b).N0();
        }

        public int T0() {
            return ((e) this.f15608b).T0();
        }

        public boolean V0() {
            return ((e) this.f15608b).V0();
        }

        public int Z0() {
            return ((e) this.f15608b).Z0();
        }

        public b c9() {
            U8();
            ((e) this.f15608b).M9();
            return this;
        }

        public b d9() {
            U8();
            ((e) this.f15608b).N9();
            return this;
        }

        public int e1() {
            return ((e) this.f15608b).e1();
        }

        public b e9() {
            U8();
            ((e) this.f15608b).O9();
            return this;
        }

        public b f9() {
            U8();
            ((e) this.f15608b).P9();
            return this;
        }

        public int g0() {
            return ((e) this.f15608b).g0();
        }

        public b g9() {
            U8();
            ((e) this.f15608b).Q9();
            return this;
        }

        public b h9() {
            U8();
            ((e) this.f15608b).R9();
            return this;
        }

        public boolean i() {
            return ((e) this.f15608b).i();
        }

        public b i9() {
            U8();
            ((e) this.f15608b).S9();
            return this;
        }

        public int j() {
            return ((e) this.f15608b).j();
        }

        public b j9() {
            U8();
            ((e) this.f15608b).T9();
            return this;
        }

        public b k9(int i10) {
            U8();
            ((e) this.f15608b).ka(i10);
            return this;
        }

        public b l9(int i10) {
            U8();
            ((e) this.f15608b).la(i10);
            return this;
        }

        public b m9(int i10) {
            U8();
            ((e) this.f15608b).ma(i10);
            return this;
        }

        public boolean n0() {
            return ((e) this.f15608b).n0();
        }

        public b n9(int i10) {
            U8();
            ((e) this.f15608b).na(i10);
            return this;
        }

        public b o9(int i10) {
            U8();
            ((e) this.f15608b).oa(i10);
            return this;
        }

        public b p9(int i10) {
            U8();
            ((e) this.f15608b).pa(i10);
            return this;
        }

        public int q2() {
            return ((e) this.f15608b).q2();
        }

        public b q9(int i10) {
            U8();
            ((e) this.f15608b).qa(i10);
            return this;
        }

        public b r9(int i10) {
            U8();
            ((e) this.f15608b).ra(i10);
            return this;
        }

        public boolean u0() {
            return ((e) this.f15608b).u0();
        }

        public boolean y4() {
            return ((e) this.f15608b).y4();
        }
    }

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        GeneratedMessageLite.t9(e.class, eVar);
    }

    private e() {
    }

    /* access modifiers changed from: private */
    public void M9() {
        this.bitField0_ &= -129;
        this.documentRemovalLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void N9() {
        this.bitField0_ &= -2;
        this.latencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void O9() {
        this.bitField0_ &= -3;
        this.numDocumentsDeleted_ = 0;
    }

    /* access modifiers changed from: private */
    public void P9() {
        this.bitField0_ &= -17;
        this.numNamespacesFiltered_ = 0;
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.bitField0_ &= -33;
        this.numSchemaTypesFiltered_ = 0;
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.bitField0_ &= -9;
        this.numTerms_ = 0;
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -65;
        this.parseQueryLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.bitField0_ &= -5;
        this.queryLength_ = 0;
    }

    public static e U9() {
        return DEFAULT_INSTANCE;
    }

    public static b V9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b W9(e eVar) {
        return (b) DEFAULT_INSTANCE.N7(eVar);
    }

    public static e X9(InputStream inputStream) throws IOException {
        return (e) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static e Y9(InputStream inputStream, o0 o0Var) throws IOException {
        return (e) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static e Z9(ByteString byteString) throws InvalidProtocolBufferException {
        return (e) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static e aa(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (e) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static e ba(w wVar) throws IOException {
        return (e) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static e ca(w wVar, o0 o0Var) throws IOException {
        return (e) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static e da(InputStream inputStream) throws IOException {
        return (e) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static e ea(InputStream inputStream, o0 o0Var) throws IOException {
        return (e) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static e fa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (e) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e ga(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (e) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static e ha(byte[] bArr) throws InvalidProtocolBufferException {
        return (e) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static e ia(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (e) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<e> ja() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ka(int i10) {
        this.bitField0_ |= 128;
        this.documentRemovalLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void la(int i10) {
        this.bitField0_ |= 1;
        this.latencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void ma(int i10) {
        this.bitField0_ |= 2;
        this.numDocumentsDeleted_ = i10;
    }

    /* access modifiers changed from: private */
    public void na(int i10) {
        this.bitField0_ |= 16;
        this.numNamespacesFiltered_ = i10;
    }

    /* access modifiers changed from: private */
    public void oa(int i10) {
        this.bitField0_ |= 32;
        this.numSchemaTypesFiltered_ = i10;
    }

    /* access modifiers changed from: private */
    public void pa(int i10) {
        this.bitField0_ |= 8;
        this.numTerms_ = i10;
    }

    /* access modifiers changed from: private */
    public void qa(int i10) {
        this.bitField0_ |= 64;
        this.parseQueryLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void ra(int i10) {
        this.bitField0_ |= 4;
        this.queryLength_ = i10;
    }

    public int A0() {
        return this.parseQueryLatencyMs_;
    }

    public int G0() {
        return this.queryLength_;
    }

    public boolean I0() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean L() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean N0() {
        return (this.bitField0_ & 4) != 0;
    }

    public int T0() {
        return this.numNamespacesFiltered_;
    }

    public boolean V0() {
        return (this.bitField0_ & 32) != 0;
    }

    public int Z0() {
        return this.numDocumentsDeleted_;
    }

    public int e1() {
        return this.numSchemaTypesFiltered_;
    }

    public int g0() {
        return this.numTerms_;
    }

    public boolean i() {
        return (this.bitField0_ & 1) != 0;
    }

    public int j() {
        return this.latencyMs_;
    }

    public boolean n0() {
        return (this.bitField0_ & 16) != 0;
    }

    public int q2() {
        return this.documentRemovalLatencyMs_;
    }

    public boolean u0() {
        return (this.bitField0_ & 64) != 0;
    }

    public boolean y4() {
        return (this.bitField0_ & 128) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15528a[methodToInvoke.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0004\u0006\b\u0004\u0007", new Object[]{"bitField0_", "latencyMs_", "numDocumentsDeleted_", "queryLength_", "numTerms_", "numNamespacesFiltered_", "numSchemaTypesFiltered_", "parseQueryLatencyMs_", "documentRemovalLatencyMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<e> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (e.class) {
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
