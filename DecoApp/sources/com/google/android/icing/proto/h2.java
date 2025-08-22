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

public final class h2 extends GeneratedMessageLite<h2, b> implements i2 {
    /* access modifiers changed from: private */
    public static final h2 DEFAULT_INSTANCE;
    public static final int EXACT_MATCH_BYTE_LENGTH_FIELD_NUMBER = 3;
    public static final int EXACT_MATCH_BYTE_POSITION_FIELD_NUMBER = 2;
    public static final int EXACT_MATCH_UTF16_LENGTH_FIELD_NUMBER = 7;
    public static final int EXACT_MATCH_UTF16_POSITION_FIELD_NUMBER = 6;
    private static volatile o2<h2> PARSER = null;
    public static final int SUBMATCH_BYTE_LENGTH_FIELD_NUMBER = 10;
    public static final int SUBMATCH_UTF16_LENGTH_FIELD_NUMBER = 11;
    public static final int WINDOW_BYTE_LENGTH_FIELD_NUMBER = 5;
    public static final int WINDOW_BYTE_POSITION_FIELD_NUMBER = 4;
    public static final int WINDOW_UTF16_LENGTH_FIELD_NUMBER = 9;
    public static final int WINDOW_UTF16_POSITION_FIELD_NUMBER = 8;
    private int bitField0_;
    private int exactMatchByteLength_;
    private int exactMatchBytePosition_;
    private int exactMatchUtf16Length_;
    private int exactMatchUtf16Position_;
    private int submatchByteLength_;
    private int submatchUtf16Length_;
    private int windowByteLength_;
    private int windowBytePosition_;
    private int windowUtf16Length_;
    private int windowUtf16Position_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15535a;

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
                f15535a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15535a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15535a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15535a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15535a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15535a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15535a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.h2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<h2, b> implements i2 {
        private b() {
            super(h2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public int C5() {
            return ((h2) this.f15608b).C5();
        }

        public boolean E2() {
            return ((h2) this.f15608b).E2();
        }

        public boolean H2() {
            return ((h2) this.f15608b).H2();
        }

        public int M3() {
            return ((h2) this.f15608b).M3();
        }

        public boolean M4() {
            return ((h2) this.f15608b).M4();
        }

        public boolean O7() {
            return ((h2) this.f15608b).O7();
        }

        public boolean R6() {
            return ((h2) this.f15608b).R6();
        }

        public int S6() {
            return ((h2) this.f15608b).S6();
        }

        public int X3() {
            return ((h2) this.f15608b).X3();
        }

        public int Z3() {
            return ((h2) this.f15608b).Z3();
        }

        public boolean Z7() {
            return ((h2) this.f15608b).Z7();
        }

        public int a6() {
            return ((h2) this.f15608b).a6();
        }

        public boolean a8() {
            return ((h2) this.f15608b).a8();
        }

        public b c9() {
            U8();
            ((h2) this.f15608b).Q9();
            return this;
        }

        public b d9() {
            U8();
            ((h2) this.f15608b).R9();
            return this;
        }

        public b e9() {
            U8();
            ((h2) this.f15608b).S9();
            return this;
        }

        public b f9() {
            U8();
            ((h2) this.f15608b).T9();
            return this;
        }

        public b g9() {
            U8();
            ((h2) this.f15608b).U9();
            return this;
        }

        public b h9() {
            U8();
            ((h2) this.f15608b).V9();
            return this;
        }

        public boolean i2() {
            return ((h2) this.f15608b).i2();
        }

        public int i5() {
            return ((h2) this.f15608b).i5();
        }

        public b i9() {
            U8();
            ((h2) this.f15608b).W9();
            return this;
        }

        public b j9() {
            U8();
            ((h2) this.f15608b).X9();
            return this;
        }

        public b k9() {
            U8();
            ((h2) this.f15608b).Y9();
            return this;
        }

        public b l9() {
            U8();
            ((h2) this.f15608b).Z9();
            return this;
        }

        public b m9(int i10) {
            U8();
            ((h2) this.f15608b).qa(i10);
            return this;
        }

        public boolean n4() {
            return ((h2) this.f15608b).n4();
        }

        public b n9(int i10) {
            U8();
            ((h2) this.f15608b).ra(i10);
            return this;
        }

        public b o9(int i10) {
            U8();
            ((h2) this.f15608b).sa(i10);
            return this;
        }

        public b p9(int i10) {
            U8();
            ((h2) this.f15608b).ta(i10);
            return this;
        }

        public int q5() {
            return ((h2) this.f15608b).q5();
        }

        public b q9(int i10) {
            U8();
            ((h2) this.f15608b).ua(i10);
            return this;
        }

        public b r9(int i10) {
            U8();
            ((h2) this.f15608b).va(i10);
            return this;
        }

        public boolean s3() {
            return ((h2) this.f15608b).s3();
        }

        public b s9(int i10) {
            U8();
            ((h2) this.f15608b).wa(i10);
            return this;
        }

        public b t9(int i10) {
            U8();
            ((h2) this.f15608b).xa(i10);
            return this;
        }

        public int u6() {
            return ((h2) this.f15608b).u6();
        }

        public b u9(int i10) {
            U8();
            ((h2) this.f15608b).ya(i10);
            return this;
        }

        public b v9(int i10) {
            U8();
            ((h2) this.f15608b).za(i10);
            return this;
        }

        public int z6() {
            return ((h2) this.f15608b).z6();
        }
    }

    static {
        h2 h2Var = new h2();
        DEFAULT_INSTANCE = h2Var;
        GeneratedMessageLite.t9(h2.class, h2Var);
    }

    private h2() {
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.bitField0_ &= -3;
        this.exactMatchByteLength_ = 0;
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.bitField0_ &= -2;
        this.exactMatchBytePosition_ = 0;
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -17;
        this.exactMatchUtf16Length_ = 0;
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.bitField0_ &= -9;
        this.exactMatchUtf16Position_ = 0;
    }

    /* access modifiers changed from: private */
    public void U9() {
        this.bitField0_ &= -5;
        this.submatchByteLength_ = 0;
    }

    /* access modifiers changed from: private */
    public void V9() {
        this.bitField0_ &= -33;
        this.submatchUtf16Length_ = 0;
    }

    /* access modifiers changed from: private */
    public void W9() {
        this.bitField0_ &= -129;
        this.windowByteLength_ = 0;
    }

    /* access modifiers changed from: private */
    public void X9() {
        this.bitField0_ &= -65;
        this.windowBytePosition_ = 0;
    }

    /* access modifiers changed from: private */
    public void Y9() {
        this.bitField0_ &= -513;
        this.windowUtf16Length_ = 0;
    }

    /* access modifiers changed from: private */
    public void Z9() {
        this.bitField0_ &= -257;
        this.windowUtf16Position_ = 0;
    }

    public static h2 aa() {
        return DEFAULT_INSTANCE;
    }

    public static b ba() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b ca(h2 h2Var) {
        return (b) DEFAULT_INSTANCE.N7(h2Var);
    }

    public static h2 da(InputStream inputStream) throws IOException {
        return (h2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static h2 ea(InputStream inputStream, o0 o0Var) throws IOException {
        return (h2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static h2 fa(ByteString byteString) throws InvalidProtocolBufferException {
        return (h2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static h2 ga(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (h2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static h2 ha(w wVar) throws IOException {
        return (h2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static h2 ia(w wVar, o0 o0Var) throws IOException {
        return (h2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static h2 ja(InputStream inputStream) throws IOException {
        return (h2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static h2 ka(InputStream inputStream, o0 o0Var) throws IOException {
        return (h2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static h2 la(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (h2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static h2 ma(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (h2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static h2 na(byte[] bArr) throws InvalidProtocolBufferException {
        return (h2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static h2 oa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (h2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<h2> pa() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void qa(int i10) {
        this.bitField0_ |= 2;
        this.exactMatchByteLength_ = i10;
    }

    /* access modifiers changed from: private */
    public void ra(int i10) {
        this.bitField0_ |= 1;
        this.exactMatchBytePosition_ = i10;
    }

    /* access modifiers changed from: private */
    public void sa(int i10) {
        this.bitField0_ |= 16;
        this.exactMatchUtf16Length_ = i10;
    }

    /* access modifiers changed from: private */
    public void ta(int i10) {
        this.bitField0_ |= 8;
        this.exactMatchUtf16Position_ = i10;
    }

    /* access modifiers changed from: private */
    public void ua(int i10) {
        this.bitField0_ |= 4;
        this.submatchByteLength_ = i10;
    }

    /* access modifiers changed from: private */
    public void va(int i10) {
        this.bitField0_ |= 32;
        this.submatchUtf16Length_ = i10;
    }

    /* access modifiers changed from: private */
    public void wa(int i10) {
        this.bitField0_ |= 128;
        this.windowByteLength_ = i10;
    }

    /* access modifiers changed from: private */
    public void xa(int i10) {
        this.bitField0_ |= 64;
        this.windowBytePosition_ = i10;
    }

    /* access modifiers changed from: private */
    public void ya(int i10) {
        this.bitField0_ |= 512;
        this.windowUtf16Length_ = i10;
    }

    /* access modifiers changed from: private */
    public void za(int i10) {
        this.bitField0_ |= 256;
        this.windowUtf16Position_ = i10;
    }

    public int C5() {
        return this.submatchUtf16Length_;
    }

    public boolean E2() {
        return (this.bitField0_ & 32) != 0;
    }

    public boolean H2() {
        return (this.bitField0_ & 4) != 0;
    }

    public int M3() {
        return this.exactMatchUtf16Length_;
    }

    public boolean M4() {
        return (this.bitField0_ & 256) != 0;
    }

    public boolean O7() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean R6() {
        return (this.bitField0_ & 1) != 0;
    }

    public int S6() {
        return this.exactMatchUtf16Position_;
    }

    public int X3() {
        return this.windowUtf16Position_;
    }

    public int Z3() {
        return this.submatchByteLength_;
    }

    public boolean Z7() {
        return (this.bitField0_ & 512) != 0;
    }

    public int a6() {
        return this.windowUtf16Length_;
    }

    public boolean a8() {
        return (this.bitField0_ & 64) != 0;
    }

    public boolean i2() {
        return (this.bitField0_ & 128) != 0;
    }

    public int i5() {
        return this.exactMatchBytePosition_;
    }

    public boolean n4() {
        return (this.bitField0_ & 16) != 0;
    }

    public int q5() {
        return this.windowBytePosition_;
    }

    public boolean s3() {
        return (this.bitField0_ & 2) != 0;
    }

    public int u6() {
        return this.windowByteLength_;
    }

    public int z6() {
        return this.exactMatchByteLength_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15535a[methodToInvoke.ordinal()]) {
            case 1:
                return new h2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\n\u0000\u0001\u0002\u000b\n\u0000\u0000\u0000\u0002\u0004\u0000\u0003\u0004\u0001\u0004\u0004\u0006\u0005\u0004\u0007\u0006\u0004\u0003\u0007\u0004\u0004\b\u0004\b\t\u0004\t\n\u0004\u0002\u000b\u0004\u0005", new Object[]{"bitField0_", "exactMatchBytePosition_", "exactMatchByteLength_", "windowBytePosition_", "windowByteLength_", "exactMatchUtf16Position_", "exactMatchUtf16Length_", "windowUtf16Position_", "windowUtf16Length_", "submatchByteLength_", "submatchUtf16Length_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<h2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (h2.class) {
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
