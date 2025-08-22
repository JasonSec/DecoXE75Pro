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

public final class h0 extends GeneratedMessageLite<h0, b> implements i0 {
    public static final int BASE_DIR_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final h0 DEFAULT_INSTANCE;
    public static final int INDEX_MERGE_SIZE_FIELD_NUMBER = 4;
    public static final int MAX_TOKENS_PER_DOC_FIELD_NUMBER = 2;
    public static final int MAX_TOKEN_LENGTH_FIELD_NUMBER = 3;
    private static volatile o2<h0> PARSER;
    private String baseDir_ = "";
    private int bitField0_;
    private int indexMergeSize_ = 1048576;
    private int maxTokenLength_ = 30;
    private int maxTokensPerDoc_ = 13107;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15534a;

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
                f15534a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15534a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15534a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15534a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15534a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15534a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15534a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.h0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<h0, b> implements i0 {
        private b() {
            super(h0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean F5() {
            return ((h0) this.f15608b).F5();
        }

        public int H3() {
            return ((h0) this.f15608b).H3();
        }

        public String P7() {
            return ((h0) this.f15608b).P7();
        }

        public boolean W4() {
            return ((h0) this.f15608b).W4();
        }

        public boolean W6() {
            return ((h0) this.f15608b).W6();
        }

        public b c9() {
            U8();
            ((h0) this.f15608b).F9();
            return this;
        }

        public b d9() {
            U8();
            ((h0) this.f15608b).G9();
            return this;
        }

        public b e9() {
            U8();
            ((h0) this.f15608b).H9();
            return this;
        }

        public b f9() {
            U8();
            ((h0) this.f15608b).I9();
            return this;
        }

        public b g9(String str) {
            U8();
            ((h0) this.f15608b).Z9(str);
            return this;
        }

        public b h9(ByteString byteString) {
            U8();
            ((h0) this.f15608b).aa(byteString);
            return this;
        }

        public b i9(int i10) {
            U8();
            ((h0) this.f15608b).ba(i10);
            return this;
        }

        public b j9(int i10) {
            U8();
            ((h0) this.f15608b).ca(i10);
            return this;
        }

        public b k9(int i10) {
            U8();
            ((h0) this.f15608b).da(i10);
            return this;
        }

        public int m7() {
            return ((h0) this.f15608b).m7();
        }

        public ByteString n2() {
            return ((h0) this.f15608b).n2();
        }

        public boolean v5() {
            return ((h0) this.f15608b).v5();
        }

        public int y3() {
            return ((h0) this.f15608b).y3();
        }
    }

    static {
        h0 h0Var = new h0();
        DEFAULT_INSTANCE = h0Var;
        GeneratedMessageLite.t9(h0.class, h0Var);
    }

    private h0() {
    }

    /* access modifiers changed from: private */
    public void F9() {
        this.bitField0_ &= -2;
        this.baseDir_ = J9().P7();
    }

    /* access modifiers changed from: private */
    public void G9() {
        this.bitField0_ &= -9;
        this.indexMergeSize_ = 1048576;
    }

    /* access modifiers changed from: private */
    public void H9() {
        this.bitField0_ &= -5;
        this.maxTokenLength_ = 30;
    }

    /* access modifiers changed from: private */
    public void I9() {
        this.bitField0_ &= -3;
        this.maxTokensPerDoc_ = 13107;
    }

    public static h0 J9() {
        return DEFAULT_INSTANCE;
    }

    public static b K9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b L9(h0 h0Var) {
        return (b) DEFAULT_INSTANCE.N7(h0Var);
    }

    public static h0 M9(InputStream inputStream) throws IOException {
        return (h0) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static h0 N9(InputStream inputStream, o0 o0Var) throws IOException {
        return (h0) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static h0 O9(ByteString byteString) throws InvalidProtocolBufferException {
        return (h0) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static h0 P9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (h0) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static h0 Q9(w wVar) throws IOException {
        return (h0) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static h0 R9(w wVar, o0 o0Var) throws IOException {
        return (h0) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static h0 S9(InputStream inputStream) throws IOException {
        return (h0) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static h0 T9(InputStream inputStream, o0 o0Var) throws IOException {
        return (h0) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static h0 U9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (h0) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static h0 V9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (h0) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static h0 W9(byte[] bArr) throws InvalidProtocolBufferException {
        return (h0) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static h0 X9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (h0) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<h0> Y9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Z9(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.baseDir_ = str;
    }

    /* access modifiers changed from: private */
    public void aa(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.baseDir_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void ba(int i10) {
        this.bitField0_ |= 8;
        this.indexMergeSize_ = i10;
    }

    /* access modifiers changed from: private */
    public void ca(int i10) {
        this.bitField0_ |= 4;
        this.maxTokenLength_ = i10;
    }

    /* access modifiers changed from: private */
    public void da(int i10) {
        this.bitField0_ |= 2;
        this.maxTokensPerDoc_ = i10;
    }

    public boolean F5() {
        return (this.bitField0_ & 1) != 0;
    }

    public int H3() {
        return this.indexMergeSize_;
    }

    public String P7() {
        return this.baseDir_;
    }

    public boolean W4() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean W6() {
        return (this.bitField0_ & 4) != 0;
    }

    public int m7() {
        return this.maxTokensPerDoc_;
    }

    public ByteString n2() {
        return ByteString.copyFromUtf8(this.baseDir_);
    }

    public boolean v5() {
        return (this.bitField0_ & 8) != 0;
    }

    public int y3() {
        return this.maxTokenLength_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15534a[methodToInvoke.ordinal()]) {
            case 1:
                return new h0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003", new Object[]{"bitField0_", "baseDir_", "maxTokensPerDoc_", "maxTokenLength_", "indexMergeSize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<h0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (h0.class) {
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
