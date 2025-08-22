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

public final class j0 extends GeneratedMessageLite<j0, b> implements k0 {
    /* access modifiers changed from: private */
    public static final j0 DEFAULT_INSTANCE;
    public static final int INDEX_SIZE_FIELD_NUMBER = 1;
    public static final int LITE_INDEX_HIT_BUFFER_SIZE_FIELD_NUMBER = 3;
    public static final int LITE_INDEX_LEXICON_SIZE_FIELD_NUMBER = 2;
    public static final int MAIN_INDEX_BLOCK_SIZE_FIELD_NUMBER = 6;
    public static final int MAIN_INDEX_LEXICON_SIZE_FIELD_NUMBER = 4;
    public static final int MAIN_INDEX_STORAGE_SIZE_FIELD_NUMBER = 5;
    public static final int MIN_FREE_FRACTION_FIELD_NUMBER = 8;
    public static final int NUM_BLOCKS_FIELD_NUMBER = 7;
    private static volatile o2<j0> PARSER;
    private int bitField0_;
    private long indexSize_;
    private long liteIndexHitBufferSize_;
    private long liteIndexLexiconSize_;
    private long mainIndexBlockSize_;
    private long mainIndexLexiconSize_;
    private long mainIndexStorageSize_;
    private float minFreeFraction_;
    private int numBlocks_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15538a;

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
                f15538a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15538a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15538a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15538a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15538a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15538a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15538a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.j0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<j0, b> implements k0 {
        private b() {
            super(j0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public long B2() {
            return ((j0) this.f15608b).B2();
        }

        public int I7() {
            return ((j0) this.f15608b).I7();
        }

        public boolean K6() {
            return ((j0) this.f15608b).K6();
        }

        public boolean P3() {
            return ((j0) this.f15608b).P3();
        }

        public float T5() {
            return ((j0) this.f15608b).T5();
        }

        public long a3() {
            return ((j0) this.f15608b).a3();
        }

        public long c2() {
            return ((j0) this.f15608b).c2();
        }

        public b c9() {
            U8();
            ((j0) this.f15608b).M9();
            return this;
        }

        public b d9() {
            U8();
            ((j0) this.f15608b).N9();
            return this;
        }

        public b e9() {
            U8();
            ((j0) this.f15608b).O9();
            return this;
        }

        public b f9() {
            U8();
            ((j0) this.f15608b).P9();
            return this;
        }

        public boolean g2() {
            return ((j0) this.f15608b).g2();
        }

        public b g9() {
            U8();
            ((j0) this.f15608b).Q9();
            return this;
        }

        public boolean h7() {
            return ((j0) this.f15608b).h7();
        }

        public b h9() {
            U8();
            ((j0) this.f15608b).R9();
            return this;
        }

        public boolean i8() {
            return ((j0) this.f15608b).i8();
        }

        public b i9() {
            U8();
            ((j0) this.f15608b).S9();
            return this;
        }

        public b j9() {
            U8();
            ((j0) this.f15608b).T9();
            return this;
        }

        public b k9(long j10) {
            U8();
            ((j0) this.f15608b).ka(j10);
            return this;
        }

        public b l9(long j10) {
            U8();
            ((j0) this.f15608b).la(j10);
            return this;
        }

        public long m3() {
            return ((j0) this.f15608b).m3();
        }

        public b m9(long j10) {
            U8();
            ((j0) this.f15608b).ma(j10);
            return this;
        }

        public b n9(long j10) {
            U8();
            ((j0) this.f15608b).na(j10);
            return this;
        }

        public b o9(long j10) {
            U8();
            ((j0) this.f15608b).oa(j10);
            return this;
        }

        public b p9(long j10) {
            U8();
            ((j0) this.f15608b).pa(j10);
            return this;
        }

        public b q9(float f10) {
            U8();
            ((j0) this.f15608b).qa(f10);
            return this;
        }

        public boolean r7() {
            return ((j0) this.f15608b).r7();
        }

        public b r9(int i10) {
            U8();
            ((j0) this.f15608b).ra(i10);
            return this;
        }

        public boolean t2() {
            return ((j0) this.f15608b).t2();
        }

        public long t5() {
            return ((j0) this.f15608b).t5();
        }

        public boolean w6() {
            return ((j0) this.f15608b).w6();
        }

        public long x6() {
            return ((j0) this.f15608b).x6();
        }
    }

    static {
        j0 j0Var = new j0();
        DEFAULT_INSTANCE = j0Var;
        GeneratedMessageLite.t9(j0.class, j0Var);
    }

    private j0() {
    }

    /* access modifiers changed from: private */
    public void M9() {
        this.bitField0_ &= -2;
        this.indexSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void N9() {
        this.bitField0_ &= -5;
        this.liteIndexHitBufferSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void O9() {
        this.bitField0_ &= -3;
        this.liteIndexLexiconSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void P9() {
        this.bitField0_ &= -33;
        this.mainIndexBlockSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.bitField0_ &= -9;
        this.mainIndexLexiconSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.bitField0_ &= -17;
        this.mainIndexStorageSize_ = 0;
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -129;
        this.minFreeFraction_ = 0.0f;
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.bitField0_ &= -65;
        this.numBlocks_ = 0;
    }

    public static j0 U9() {
        return DEFAULT_INSTANCE;
    }

    public static b V9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b W9(j0 j0Var) {
        return (b) DEFAULT_INSTANCE.N7(j0Var);
    }

    public static j0 X9(InputStream inputStream) throws IOException {
        return (j0) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static j0 Y9(InputStream inputStream, o0 o0Var) throws IOException {
        return (j0) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static j0 Z9(ByteString byteString) throws InvalidProtocolBufferException {
        return (j0) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static j0 aa(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (j0) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static j0 ba(w wVar) throws IOException {
        return (j0) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static j0 ca(w wVar, o0 o0Var) throws IOException {
        return (j0) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static j0 da(InputStream inputStream) throws IOException {
        return (j0) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static j0 ea(InputStream inputStream, o0 o0Var) throws IOException {
        return (j0) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static j0 fa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (j0) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static j0 ga(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (j0) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static j0 ha(byte[] bArr) throws InvalidProtocolBufferException {
        return (j0) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static j0 ia(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (j0) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<j0> ja() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ka(long j10) {
        this.bitField0_ |= 1;
        this.indexSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void la(long j10) {
        this.bitField0_ |= 4;
        this.liteIndexHitBufferSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void ma(long j10) {
        this.bitField0_ |= 2;
        this.liteIndexLexiconSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void na(long j10) {
        this.bitField0_ |= 32;
        this.mainIndexBlockSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void oa(long j10) {
        this.bitField0_ |= 8;
        this.mainIndexLexiconSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void pa(long j10) {
        this.bitField0_ |= 16;
        this.mainIndexStorageSize_ = j10;
    }

    /* access modifiers changed from: private */
    public void qa(float f10) {
        this.bitField0_ |= 128;
        this.minFreeFraction_ = f10;
    }

    /* access modifiers changed from: private */
    public void ra(int i10) {
        this.bitField0_ |= 64;
        this.numBlocks_ = i10;
    }

    public long B2() {
        return this.mainIndexBlockSize_;
    }

    public int I7() {
        return this.numBlocks_;
    }

    public boolean K6() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean P3() {
        return (this.bitField0_ & 2) != 0;
    }

    public float T5() {
        return this.minFreeFraction_;
    }

    public long a3() {
        return this.liteIndexHitBufferSize_;
    }

    public long c2() {
        return this.mainIndexLexiconSize_;
    }

    public boolean g2() {
        return (this.bitField0_ & 64) != 0;
    }

    public boolean h7() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean i8() {
        return (this.bitField0_ & 1) != 0;
    }

    public long m3() {
        return this.indexSize_;
    }

    public boolean r7() {
        return (this.bitField0_ & 32) != 0;
    }

    public boolean t2() {
        return (this.bitField0_ & 4) != 0;
    }

    public long t5() {
        return this.liteIndexLexiconSize_;
    }

    public boolean w6() {
        return (this.bitField0_ & 128) != 0;
    }

    public long x6() {
        return this.mainIndexStorageSize_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15538a[methodToInvoke.ordinal()]) {
            case 1:
                return new j0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0002\u0003\u0005\u0002\u0004\u0006\u0002\u0005\u0007\u0004\u0006\b\u0001\u0007", new Object[]{"bitField0_", "indexSize_", "liteIndexLexiconSize_", "liteIndexHitBufferSize_", "mainIndexLexiconSize_", "mainIndexStorageSize_", "mainIndexBlockSize_", "numBlocks_", "minFreeFraction_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<j0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (j0.class) {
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
