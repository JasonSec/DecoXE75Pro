package com.google.android.icing.proto;

import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import com.google.android.icing.protobuf.z1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class e1 extends GeneratedMessageLite<e1, b> implements f1 {
    /* access modifiers changed from: private */
    public static final e1 DEFAULT_INSTANCE;
    public static final int DOCUMENT_SIZE_FIELD_NUMBER = 5;
    public static final int DOCUMENT_STORE_LATENCY_MS_FIELD_NUMBER = 2;
    public static final int INDEX_LATENCY_MS_FIELD_NUMBER = 3;
    public static final int INDEX_MERGE_LATENCY_MS_FIELD_NUMBER = 4;
    public static final int LATENCY_MS_FIELD_NUMBER = 1;
    private static volatile o2<e1> PARSER = null;
    public static final int TOKENIZATION_STATS_FIELD_NUMBER = 6;
    private int bitField0_;
    private int documentSize_;
    private int documentStoreLatencyMs_;
    private int indexLatencyMs_;
    private int indexMergeLatencyMs_;
    private int latencyMs_;
    private c tokenizationStats_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15529a;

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
                f15529a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15529a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15529a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15529a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15529a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15529a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15529a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.e1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<e1, b> implements f1 {
        private b() {
            super(e1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean C4() {
            return ((e1) this.f15608b).C4();
        }

        public int G6() {
            return ((e1) this.f15608b).G6();
        }

        public int U3() {
            return ((e1) this.f15608b).U3();
        }

        public int X2() {
            return ((e1) this.f15608b).X2();
        }

        public boolean c4() {
            return ((e1) this.f15608b).c4();
        }

        public b c9() {
            U8();
            ((e1) this.f15608b).K9();
            return this;
        }

        public int d8() {
            return ((e1) this.f15608b).d8();
        }

        public b d9() {
            U8();
            ((e1) this.f15608b).L9();
            return this;
        }

        public b e9() {
            U8();
            ((e1) this.f15608b).M9();
            return this;
        }

        public b f9() {
            U8();
            ((e1) this.f15608b).N9();
            return this;
        }

        public b g9() {
            U8();
            ((e1) this.f15608b).O9();
            return this;
        }

        public b h9() {
            U8();
            ((e1) this.f15608b).P9();
            return this;
        }

        public boolean i() {
            return ((e1) this.f15608b).i();
        }

        public b i9(c cVar) {
            U8();
            ((e1) this.f15608b).R9(cVar);
            return this;
        }

        public int j() {
            return ((e1) this.f15608b).j();
        }

        public b j9(int i10) {
            U8();
            ((e1) this.f15608b).ha(i10);
            return this;
        }

        public boolean k4() {
            return ((e1) this.f15608b).k4();
        }

        public b k9(int i10) {
            U8();
            ((e1) this.f15608b).ia(i10);
            return this;
        }

        public b l9(int i10) {
            U8();
            ((e1) this.f15608b).ja(i10);
            return this;
        }

        public b m9(int i10) {
            U8();
            ((e1) this.f15608b).ka(i10);
            return this;
        }

        public b n9(int i10) {
            U8();
            ((e1) this.f15608b).la(i10);
            return this;
        }

        public b o9(c.a aVar) {
            U8();
            ((e1) this.f15608b).ma(aVar);
            return this;
        }

        public b p9(c cVar) {
            U8();
            ((e1) this.f15608b).na(cVar);
            return this;
        }

        public boolean t4() {
            return ((e1) this.f15608b).t4();
        }

        public boolean x5() {
            return ((e1) this.f15608b).x5();
        }

        public c y6() {
            return ((e1) this.f15608b).y6();
        }
    }

    public static final class c extends GeneratedMessageLite<c, a> implements d {
        /* access modifiers changed from: private */
        public static final c DEFAULT_INSTANCE;
        public static final int NUM_TOKENS_INDEXED_FIELD_NUMBER = 1;
        private static volatile o2<c> PARSER;
        private int bitField0_;
        private int numTokensIndexed_;

        public static final class a extends GeneratedMessageLite.b<c, a> implements d {
            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public int T2() {
                return ((c) this.f15608b).T2();
            }

            public a c9() {
                U8();
                ((c) this.f15608b).y9();
                return this;
            }

            public a d9(int i10) {
                U8();
                ((c) this.f15608b).P9(i10);
                return this;
            }

            public boolean g7() {
                return ((c) this.f15608b).g7();
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.t9(c.class, cVar);
        }

        private c() {
        }

        public static a A9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a B9(c cVar) {
            return (a) DEFAULT_INSTANCE.N7(cVar);
        }

        public static c C9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        public static c D9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c E9(ByteString byteString) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static c F9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static c G9(w wVar) throws IOException {
            return (c) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static c H9(w wVar, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static c I9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static c J9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c K9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static c L9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static c M9(byte[] bArr) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static c N9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<c> O9() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void P9(int i10) {
            this.bitField0_ |= 1;
            this.numTokensIndexed_ = i10;
        }

        /* access modifiers changed from: private */
        public void y9() {
            this.bitField0_ &= -2;
            this.numTokensIndexed_ = 0;
        }

        public static c z9() {
            return DEFAULT_INSTANCE;
        }

        public int T2() {
            return this.numTokensIndexed_;
        }

        public boolean g7() {
            return (this.bitField0_ & 1) != 0;
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15529a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"bitField0_", "numTokensIndexed_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<c> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (c.class) {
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

    public interface d extends z1 {
        int T2();

        boolean g7();
    }

    static {
        e1 e1Var = new e1();
        DEFAULT_INSTANCE = e1Var;
        GeneratedMessageLite.t9(e1.class, e1Var);
    }

    private e1() {
    }

    /* access modifiers changed from: private */
    public void K9() {
        this.bitField0_ &= -17;
        this.documentSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void L9() {
        this.bitField0_ &= -3;
        this.documentStoreLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void M9() {
        this.bitField0_ &= -5;
        this.indexLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void N9() {
        this.bitField0_ &= -9;
        this.indexMergeLatencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void O9() {
        this.bitField0_ &= -2;
        this.latencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void P9() {
        this.tokenizationStats_ = null;
        this.bitField0_ &= -33;
    }

    public static e1 Q9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void R9(c cVar) {
        cVar.getClass();
        c cVar2 = this.tokenizationStats_;
        if (!(cVar2 == null || cVar2 == c.z9())) {
            cVar = (c) ((c.a) c.B9(this.tokenizationStats_).Y8(cVar)).x0();
        }
        this.tokenizationStats_ = cVar;
        this.bitField0_ |= 32;
    }

    public static b S9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b T9(e1 e1Var) {
        return (b) DEFAULT_INSTANCE.N7(e1Var);
    }

    public static e1 U9(InputStream inputStream) throws IOException {
        return (e1) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static e1 V9(InputStream inputStream, o0 o0Var) throws IOException {
        return (e1) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static e1 W9(ByteString byteString) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static e1 X9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static e1 Y9(w wVar) throws IOException {
        return (e1) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static e1 Z9(w wVar, o0 o0Var) throws IOException {
        return (e1) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static e1 aa(InputStream inputStream) throws IOException {
        return (e1) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static e1 ba(InputStream inputStream, o0 o0Var) throws IOException {
        return (e1) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static e1 ca(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e1 da(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static e1 ea(byte[] bArr) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static e1 fa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<e1> ga() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ha(int i10) {
        this.bitField0_ |= 16;
        this.documentSize_ = i10;
    }

    /* access modifiers changed from: private */
    public void ia(int i10) {
        this.bitField0_ |= 2;
        this.documentStoreLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void ja(int i10) {
        this.bitField0_ |= 4;
        this.indexLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void ka(int i10) {
        this.bitField0_ |= 8;
        this.indexMergeLatencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void la(int i10) {
        this.bitField0_ |= 1;
        this.latencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void ma(c.a aVar) {
        this.tokenizationStats_ = (c) aVar.c();
        this.bitField0_ |= 32;
    }

    /* access modifiers changed from: private */
    public void na(c cVar) {
        cVar.getClass();
        this.tokenizationStats_ = cVar;
        this.bitField0_ |= 32;
    }

    public boolean C4() {
        return (this.bitField0_ & 4) != 0;
    }

    public int G6() {
        return this.documentStoreLatencyMs_;
    }

    public int U3() {
        return this.documentSize_;
    }

    public int X2() {
        return this.indexMergeLatencyMs_;
    }

    public boolean c4() {
        return (this.bitField0_ & 32) != 0;
    }

    public int d8() {
        return this.indexLatencyMs_;
    }

    public boolean i() {
        return (this.bitField0_ & 1) != 0;
    }

    public int j() {
        return this.latencyMs_;
    }

    public boolean k4() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean t4() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean x5() {
        return (this.bitField0_ & 2) != 0;
    }

    public c y6() {
        c cVar = this.tokenizationStats_;
        return cVar == null ? c.z9() : cVar;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15529a[methodToInvoke.ordinal()]) {
            case 1:
                return new e1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\t\u0005", new Object[]{"bitField0_", "latencyMs_", "documentStoreLatencyMs_", "indexLatencyMs_", "indexMergeLatencyMs_", "documentSize_", "tokenizationStats_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<e1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (e1.class) {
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
