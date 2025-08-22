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

public final class u1 extends GeneratedMessageLite<u1, b> implements v1 {
    /* access modifiers changed from: private */
    public static final u1 DEFAULT_INSTANCE;
    public static final int NUM_SCHEMA_TYPES_FIELD_NUMBER = 2;
    public static final int NUM_SCHEMA_TYPES_SECTIONS_EXHAUSTED_FIELD_NUMBER = 4;
    public static final int NUM_TOTAL_SECTIONS_FIELD_NUMBER = 3;
    private static volatile o2<u1> PARSER = null;
    public static final int SCHEMA_STORE_SIZE_FIELD_NUMBER = 1;
    private int bitField0_;
    private int numSchemaTypesSectionsExhausted_;
    private int numSchemaTypes_;
    private int numTotalSections_;
    private long schemaStoreSize_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15553a;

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
                f15553a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15553a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15553a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15553a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15553a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15553a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15553a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.u1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<u1, b> implements v1 {
        private b() {
            super(u1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean D3() {
            return ((u1) this.f15608b).D3();
        }

        public int M() {
            return ((u1) this.f15608b).M();
        }

        public int W7() {
            return ((u1) this.f15608b).W7();
        }

        public int Y4() {
            return ((u1) this.f15608b).Y4();
        }

        public b c9() {
            U8();
            ((u1) this.f15608b).E9();
            return this;
        }

        public boolean d6() {
            return ((u1) this.f15608b).d6();
        }

        public b d9() {
            U8();
            ((u1) this.f15608b).F9();
            return this;
        }

        public b e9() {
            U8();
            ((u1) this.f15608b).G9();
            return this;
        }

        public b f9() {
            U8();
            ((u1) this.f15608b).H9();
            return this;
        }

        public b g9(int i10) {
            U8();
            ((u1) this.f15608b).Y9(i10);
            return this;
        }

        public b h9(int i10) {
            U8();
            ((u1) this.f15608b).Z9(i10);
            return this;
        }

        public b i9(int i10) {
            U8();
            ((u1) this.f15608b).aa(i10);
            return this;
        }

        public b j9(long j10) {
            U8();
            ((u1) this.f15608b).ba(j10);
            return this;
        }

        public boolean n3() {
            return ((u1) this.f15608b).n3();
        }

        public long u4() {
            return ((u1) this.f15608b).u4();
        }

        public boolean z1() {
            return ((u1) this.f15608b).z1();
        }
    }

    static {
        u1 u1Var = new u1();
        DEFAULT_INSTANCE = u1Var;
        GeneratedMessageLite.t9(u1.class, u1Var);
    }

    private u1() {
    }

    /* access modifiers changed from: private */
    public void E9() {
        this.bitField0_ &= -3;
        this.numSchemaTypes_ = 0;
    }

    /* access modifiers changed from: private */
    public void F9() {
        this.bitField0_ &= -9;
        this.numSchemaTypesSectionsExhausted_ = 0;
    }

    /* access modifiers changed from: private */
    public void G9() {
        this.bitField0_ &= -5;
        this.numTotalSections_ = 0;
    }

    /* access modifiers changed from: private */
    public void H9() {
        this.bitField0_ &= -2;
        this.schemaStoreSize_ = 0;
    }

    public static u1 I9() {
        return DEFAULT_INSTANCE;
    }

    public static b J9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b K9(u1 u1Var) {
        return (b) DEFAULT_INSTANCE.N7(u1Var);
    }

    public static u1 L9(InputStream inputStream) throws IOException {
        return (u1) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static u1 M9(InputStream inputStream, o0 o0Var) throws IOException {
        return (u1) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static u1 N9(ByteString byteString) throws InvalidProtocolBufferException {
        return (u1) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static u1 O9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (u1) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static u1 P9(w wVar) throws IOException {
        return (u1) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static u1 Q9(w wVar, o0 o0Var) throws IOException {
        return (u1) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static u1 R9(InputStream inputStream) throws IOException {
        return (u1) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static u1 S9(InputStream inputStream, o0 o0Var) throws IOException {
        return (u1) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static u1 T9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (u1) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static u1 U9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (u1) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static u1 V9(byte[] bArr) throws InvalidProtocolBufferException {
        return (u1) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static u1 W9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (u1) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<u1> X9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Y9(int i10) {
        this.bitField0_ |= 2;
        this.numSchemaTypes_ = i10;
    }

    /* access modifiers changed from: private */
    public void Z9(int i10) {
        this.bitField0_ |= 8;
        this.numSchemaTypesSectionsExhausted_ = i10;
    }

    /* access modifiers changed from: private */
    public void aa(int i10) {
        this.bitField0_ |= 4;
        this.numTotalSections_ = i10;
    }

    /* access modifiers changed from: private */
    public void ba(long j10) {
        this.bitField0_ |= 1;
        this.schemaStoreSize_ = j10;
    }

    public boolean D3() {
        return (this.bitField0_ & 4) != 0;
    }

    public int M() {
        return this.numSchemaTypes_;
    }

    public int W7() {
        return this.numTotalSections_;
    }

    public int Y4() {
        return this.numSchemaTypesSectionsExhausted_;
    }

    public boolean d6() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean n3() {
        return (this.bitField0_ & 8) != 0;
    }

    public long u4() {
        return this.schemaStoreSize_;
    }

    public boolean z1() {
        return (this.bitField0_ & 2) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15553a[methodToInvoke.ordinal()]) {
            case 1:
                return new u1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003", new Object[]{"bitField0_", "schemaStoreSize_", "numSchemaTypes_", "numTotalSections_", "numSchemaTypesSectionsExhausted_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<u1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (u1.class) {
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
