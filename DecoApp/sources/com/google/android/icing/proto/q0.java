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

public final class q0 extends GeneratedMessageLite<q0, b> implements r0 {
    /* access modifiers changed from: private */
    public static final q0 DEFAULT_INSTANCE;
    public static final int NAMESPACE_FIELD_NUMBER = 1;
    public static final int NUM_ALIVE_DOCUMENTS_FIELD_NUMBER = 2;
    public static final int NUM_ALIVE_DOCUMENTS_USAGE_TYPE1_FIELD_NUMBER = 4;
    public static final int NUM_ALIVE_DOCUMENTS_USAGE_TYPE2_FIELD_NUMBER = 5;
    public static final int NUM_ALIVE_DOCUMENTS_USAGE_TYPE3_FIELD_NUMBER = 6;
    public static final int NUM_EXPIRED_DOCUMENTS_FIELD_NUMBER = 3;
    public static final int NUM_EXPIRED_DOCUMENTS_USAGE_TYPE1_FIELD_NUMBER = 7;
    public static final int NUM_EXPIRED_DOCUMENTS_USAGE_TYPE2_FIELD_NUMBER = 8;
    public static final int NUM_EXPIRED_DOCUMENTS_USAGE_TYPE3_FIELD_NUMBER = 9;
    private static volatile o2<q0> PARSER;
    private int bitField0_;
    private String namespace_ = "";
    private int numAliveDocumentsUsageType1_;
    private int numAliveDocumentsUsageType2_;
    private int numAliveDocumentsUsageType3_;
    private int numAliveDocuments_;
    private int numExpiredDocumentsUsageType1_;
    private int numExpiredDocumentsUsageType2_;
    private int numExpiredDocumentsUsageType3_;
    private int numExpiredDocuments_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15548a;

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
                f15548a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15548a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15548a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15548a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15548a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15548a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15548a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.q0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<q0, b> implements r0 {
        private b() {
            super(q0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean A4() {
            return ((q0) this.f15608b).A4();
        }

        public ByteString D1() {
            return ((q0) this.f15608b).D1();
        }

        public int F2() {
            return ((q0) this.f15608b).F2();
        }

        public int I() {
            return ((q0) this.f15608b).I();
        }

        public int P6() {
            return ((q0) this.f15608b).P6();
        }

        public boolean S7() {
            return ((q0) this.f15608b).S7();
        }

        public String U() {
            return ((q0) this.f15608b).U();
        }

        public int U2() {
            return ((q0) this.f15608b).U2();
        }

        public boolean U6() {
            return ((q0) this.f15608b).U6();
        }

        public int Y2() {
            return ((q0) this.f15608b).Y2();
        }

        public boolean b4() {
            return ((q0) this.f15608b).b4();
        }

        public boolean b5() {
            return ((q0) this.f15608b).b5();
        }

        public b c9() {
            U8();
            ((q0) this.f15608b).P9();
            return this;
        }

        public b d9() {
            U8();
            ((q0) this.f15608b).Q9();
            return this;
        }

        public b e9() {
            U8();
            ((q0) this.f15608b).R9();
            return this;
        }

        public b f9() {
            U8();
            ((q0) this.f15608b).S9();
            return this;
        }

        public b g9() {
            U8();
            ((q0) this.f15608b).T9();
            return this;
        }

        public b h9() {
            U8();
            ((q0) this.f15608b).U9();
            return this;
        }

        public b i9() {
            U8();
            ((q0) this.f15608b).V9();
            return this;
        }

        public b j9() {
            U8();
            ((q0) this.f15608b).W9();
            return this;
        }

        public b k9() {
            U8();
            ((q0) this.f15608b).X9();
            return this;
        }

        public int l3() {
            return ((q0) this.f15608b).l3();
        }

        public b l9(String str) {
            U8();
            ((q0) this.f15608b).oa(str);
            return this;
        }

        public boolean m0() {
            return ((q0) this.f15608b).m0();
        }

        public int m2() {
            return ((q0) this.f15608b).m2();
        }

        public b m9(ByteString byteString) {
            U8();
            ((q0) this.f15608b).pa(byteString);
            return this;
        }

        public b n9(int i10) {
            U8();
            ((q0) this.f15608b).qa(i10);
            return this;
        }

        public b o9(int i10) {
            U8();
            ((q0) this.f15608b).ra(i10);
            return this;
        }

        public b p9(int i10) {
            U8();
            ((q0) this.f15608b).sa(i10);
            return this;
        }

        public int q0() {
            return ((q0) this.f15608b).q0();
        }

        public b q9(int i10) {
            U8();
            ((q0) this.f15608b).ta(i10);
            return this;
        }

        public b r9(int i10) {
            U8();
            ((q0) this.f15608b).ua(i10);
            return this;
        }

        public b s9(int i10) {
            U8();
            ((q0) this.f15608b).va(i10);
            return this;
        }

        public boolean t() {
            return ((q0) this.f15608b).t();
        }

        public b t9(int i10) {
            U8();
            ((q0) this.f15608b).wa(i10);
            return this;
        }

        public b u9(int i10) {
            U8();
            ((q0) this.f15608b).xa(i10);
            return this;
        }

        public boolean w7() {
            return ((q0) this.f15608b).w7();
        }

        public boolean x1() {
            return ((q0) this.f15608b).x1();
        }
    }

    static {
        q0 q0Var = new q0();
        DEFAULT_INSTANCE = q0Var;
        GeneratedMessageLite.t9(q0.class, q0Var);
    }

    private q0() {
    }

    /* access modifiers changed from: private */
    public void P9() {
        this.bitField0_ &= -2;
        this.namespace_ = Y9().U();
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.bitField0_ &= -3;
        this.numAliveDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.bitField0_ &= -9;
        this.numAliveDocumentsUsageType1_ = 0;
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -17;
        this.numAliveDocumentsUsageType2_ = 0;
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.bitField0_ &= -33;
        this.numAliveDocumentsUsageType3_ = 0;
    }

    /* access modifiers changed from: private */
    public void U9() {
        this.bitField0_ &= -5;
        this.numExpiredDocuments_ = 0;
    }

    /* access modifiers changed from: private */
    public void V9() {
        this.bitField0_ &= -65;
        this.numExpiredDocumentsUsageType1_ = 0;
    }

    /* access modifiers changed from: private */
    public void W9() {
        this.bitField0_ &= -129;
        this.numExpiredDocumentsUsageType2_ = 0;
    }

    /* access modifiers changed from: private */
    public void X9() {
        this.bitField0_ &= -257;
        this.numExpiredDocumentsUsageType3_ = 0;
    }

    public static q0 Y9() {
        return DEFAULT_INSTANCE;
    }

    public static b Z9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b aa(q0 q0Var) {
        return (b) DEFAULT_INSTANCE.N7(q0Var);
    }

    public static q0 ba(InputStream inputStream) throws IOException {
        return (q0) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static q0 ca(InputStream inputStream, o0 o0Var) throws IOException {
        return (q0) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static q0 da(ByteString byteString) throws InvalidProtocolBufferException {
        return (q0) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static q0 ea(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (q0) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static q0 fa(w wVar) throws IOException {
        return (q0) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static q0 ga(w wVar, o0 o0Var) throws IOException {
        return (q0) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static q0 ha(InputStream inputStream) throws IOException {
        return (q0) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static q0 ia(InputStream inputStream, o0 o0Var) throws IOException {
        return (q0) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static q0 ja(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (q0) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static q0 ka(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (q0) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static q0 la(byte[] bArr) throws InvalidProtocolBufferException {
        return (q0) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static q0 ma(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (q0) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<q0> na() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void oa(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.namespace_ = str;
    }

    /* access modifiers changed from: private */
    public void pa(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.namespace_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void qa(int i10) {
        this.bitField0_ |= 2;
        this.numAliveDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void ra(int i10) {
        this.bitField0_ |= 8;
        this.numAliveDocumentsUsageType1_ = i10;
    }

    /* access modifiers changed from: private */
    public void sa(int i10) {
        this.bitField0_ |= 16;
        this.numAliveDocumentsUsageType2_ = i10;
    }

    /* access modifiers changed from: private */
    public void ta(int i10) {
        this.bitField0_ |= 32;
        this.numAliveDocumentsUsageType3_ = i10;
    }

    /* access modifiers changed from: private */
    public void ua(int i10) {
        this.bitField0_ |= 4;
        this.numExpiredDocuments_ = i10;
    }

    /* access modifiers changed from: private */
    public void va(int i10) {
        this.bitField0_ |= 64;
        this.numExpiredDocumentsUsageType1_ = i10;
    }

    /* access modifiers changed from: private */
    public void wa(int i10) {
        this.bitField0_ |= 128;
        this.numExpiredDocumentsUsageType2_ = i10;
    }

    /* access modifiers changed from: private */
    public void xa(int i10) {
        this.bitField0_ |= 256;
        this.numExpiredDocumentsUsageType3_ = i10;
    }

    public boolean A4() {
        return (this.bitField0_ & 128) != 0;
    }

    public ByteString D1() {
        return ByteString.copyFromUtf8(this.namespace_);
    }

    public int F2() {
        return this.numExpiredDocumentsUsageType2_;
    }

    public int I() {
        return this.numExpiredDocuments_;
    }

    public int P6() {
        return this.numAliveDocumentsUsageType1_;
    }

    public boolean S7() {
        return (this.bitField0_ & 32) != 0;
    }

    public String U() {
        return this.namespace_;
    }

    public int U2() {
        return this.numAliveDocumentsUsageType3_;
    }

    public boolean U6() {
        return (this.bitField0_ & 8) != 0;
    }

    public int Y2() {
        return this.numExpiredDocumentsUsageType3_;
    }

    public boolean b4() {
        return (this.bitField0_ & 64) != 0;
    }

    public boolean b5() {
        return (this.bitField0_ & 256) != 0;
    }

    public int l3() {
        return this.numAliveDocumentsUsageType2_;
    }

    public boolean m0() {
        return (this.bitField0_ & 2) != 0;
    }

    public int m2() {
        return this.numExpiredDocumentsUsageType1_;
    }

    public int q0() {
        return this.numAliveDocuments_;
    }

    public boolean t() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean w7() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean x1() {
        return (this.bitField0_ & 1) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15548a[methodToInvoke.ordinal()]) {
            case 1:
                return new q0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0004\u0006\b\u0004\u0007\t\u0004\b", new Object[]{"bitField0_", "namespace_", "numAliveDocuments_", "numExpiredDocuments_", "numAliveDocumentsUsageType1_", "numAliveDocumentsUsageType2_", "numAliveDocumentsUsageType3_", "numExpiredDocumentsUsageType1_", "numExpiredDocumentsUsageType2_", "numExpiredDocumentsUsageType3_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<q0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (q0.class) {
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
