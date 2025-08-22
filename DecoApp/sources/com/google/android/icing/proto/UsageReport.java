package com.google.android.icing.proto;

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

public final class UsageReport extends GeneratedMessageLite<UsageReport, b> implements y2 {
    /* access modifiers changed from: private */
    public static final UsageReport DEFAULT_INSTANCE;
    public static final int DOCUMENT_NAMESPACE_FIELD_NUMBER = 1;
    public static final int DOCUMENT_URI_FIELD_NUMBER = 2;
    private static volatile o2<UsageReport> PARSER = null;
    public static final int USAGE_TIMESTAMP_MS_FIELD_NUMBER = 3;
    public static final int USAGE_TYPE_FIELD_NUMBER = 4;
    private int bitField0_;
    private String documentNamespace_ = "";
    private String documentUri_ = "";
    private long usageTimestampMs_;
    private int usageType_;

    public enum UsageType implements h1.c {
        USAGE_TYPE1(0),
        USAGE_TYPE2(1),
        USAGE_TYPE3(2);
        
        public static final int USAGE_TYPE1_VALUE = 0;
        public static final int USAGE_TYPE2_VALUE = 1;
        public static final int USAGE_TYPE3_VALUE = 2;
        private static final h1.d<UsageType> internalValueMap = null;
        private final int value;

        class a implements h1.d<UsageType> {
            a() {
            }

            /* renamed from: b */
            public UsageType a(int i10) {
                return UsageType.forNumber(i10);
            }
        }

        private static final class b implements h1.e {

            /* renamed from: a  reason: collision with root package name */
            static final h1.e f15519a = null;

            static {
                f15519a = new b();
            }

            private b() {
            }

            public boolean a(int i10) {
                return UsageType.forNumber(i10) != null;
            }
        }

        static {
            internalValueMap = new a();
        }

        private UsageType(int i10) {
            this.value = i10;
        }

        public static UsageType forNumber(int i10) {
            if (i10 == 0) {
                return USAGE_TYPE1;
            }
            if (i10 == 1) {
                return USAGE_TYPE2;
            }
            if (i10 != 2) {
                return null;
            }
            return USAGE_TYPE3;
        }

        public static h1.d<UsageType> internalGetValueMap() {
            return internalValueMap;
        }

        public static h1.e internalGetVerifier() {
            return b.f15519a;
        }

        @Deprecated
        public static UsageType valueOf(int i10) {
            return forNumber(i10);
        }

        public final int getNumber() {
            return this.value;
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15520a;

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
                f15520a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15520a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15520a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15520a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15520a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15520a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15520a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.UsageReport.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<UsageReport, b> implements y2 {
        private b() {
            super(UsageReport.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean K3() {
            return ((UsageReport) this.f15608b).K3();
        }

        public long K7() {
            return ((UsageReport) this.f15608b).K7();
        }

        public String V3() {
            return ((UsageReport) this.f15608b).V3();
        }

        public boolean b6() {
            return ((UsageReport) this.f15608b).b6();
        }

        public UsageType b8() {
            return ((UsageReport) this.f15608b).b8();
        }

        public b c9() {
            U8();
            ((UsageReport) this.f15608b).G9();
            return this;
        }

        public b d9() {
            U8();
            ((UsageReport) this.f15608b).H9();
            return this;
        }

        public b e9() {
            U8();
            ((UsageReport) this.f15608b).I9();
            return this;
        }

        public b f9() {
            U8();
            ((UsageReport) this.f15608b).J9();
            return this;
        }

        public b g9(String str) {
            U8();
            ((UsageReport) this.f15608b).aa(str);
            return this;
        }

        public b h9(ByteString byteString) {
            U8();
            ((UsageReport) this.f15608b).ba(byteString);
            return this;
        }

        public ByteString i3() {
            return ((UsageReport) this.f15608b).i3();
        }

        public b i9(String str) {
            U8();
            ((UsageReport) this.f15608b).ca(str);
            return this;
        }

        public ByteString j5() {
            return ((UsageReport) this.f15608b).j5();
        }

        public boolean j7() {
            return ((UsageReport) this.f15608b).j7();
        }

        public b j9(ByteString byteString) {
            U8();
            ((UsageReport) this.f15608b).da(byteString);
            return this;
        }

        public b k9(long j10) {
            U8();
            ((UsageReport) this.f15608b).ea(j10);
            return this;
        }

        public b l9(UsageType usageType) {
            U8();
            ((UsageReport) this.f15608b).fa(usageType);
            return this;
        }

        public String o8() {
            return ((UsageReport) this.f15608b).o8();
        }

        public boolean s4() {
            return ((UsageReport) this.f15608b).s4();
        }
    }

    static {
        UsageReport usageReport = new UsageReport();
        DEFAULT_INSTANCE = usageReport;
        GeneratedMessageLite.t9(UsageReport.class, usageReport);
    }

    private UsageReport() {
    }

    /* access modifiers changed from: private */
    public void G9() {
        this.bitField0_ &= -2;
        this.documentNamespace_ = K9().o8();
    }

    /* access modifiers changed from: private */
    public void H9() {
        this.bitField0_ &= -3;
        this.documentUri_ = K9().V3();
    }

    /* access modifiers changed from: private */
    public void I9() {
        this.bitField0_ &= -5;
        this.usageTimestampMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void J9() {
        this.bitField0_ &= -9;
        this.usageType_ = 0;
    }

    public static UsageReport K9() {
        return DEFAULT_INSTANCE;
    }

    public static b L9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b M9(UsageReport usageReport) {
        return (b) DEFAULT_INSTANCE.N7(usageReport);
    }

    public static UsageReport N9(InputStream inputStream) throws IOException {
        return (UsageReport) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static UsageReport O9(InputStream inputStream, o0 o0Var) throws IOException {
        return (UsageReport) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static UsageReport P9(ByteString byteString) throws InvalidProtocolBufferException {
        return (UsageReport) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static UsageReport Q9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (UsageReport) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static UsageReport R9(w wVar) throws IOException {
        return (UsageReport) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static UsageReport S9(w wVar, o0 o0Var) throws IOException {
        return (UsageReport) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static UsageReport T9(InputStream inputStream) throws IOException {
        return (UsageReport) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static UsageReport U9(InputStream inputStream, o0 o0Var) throws IOException {
        return (UsageReport) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static UsageReport V9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (UsageReport) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static UsageReport W9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (UsageReport) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static UsageReport X9(byte[] bArr) throws InvalidProtocolBufferException {
        return (UsageReport) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static UsageReport Y9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (UsageReport) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<UsageReport> Z9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void aa(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.documentNamespace_ = str;
    }

    /* access modifiers changed from: private */
    public void ba(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.documentNamespace_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void ca(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.documentUri_ = str;
    }

    /* access modifiers changed from: private */
    public void da(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 2;
        this.documentUri_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void ea(long j10) {
        this.bitField0_ |= 4;
        this.usageTimestampMs_ = j10;
    }

    /* access modifiers changed from: private */
    public void fa(UsageType usageType) {
        usageType.getClass();
        this.bitField0_ |= 8;
        this.usageType_ = usageType.getNumber();
    }

    public boolean K3() {
        return (this.bitField0_ & 8) != 0;
    }

    public long K7() {
        return this.usageTimestampMs_;
    }

    public String V3() {
        return this.documentUri_;
    }

    public boolean b6() {
        return (this.bitField0_ & 2) != 0;
    }

    public UsageType b8() {
        UsageType forNumber = UsageType.forNumber(this.usageType_);
        return forNumber == null ? UsageType.USAGE_TYPE1 : forNumber;
    }

    public ByteString i3() {
        return ByteString.copyFromUtf8(this.documentUri_);
    }

    public ByteString j5() {
        return ByteString.copyFromUtf8(this.documentNamespace_);
    }

    public boolean j7() {
        return (this.bitField0_ & 1) != 0;
    }

    public String o8() {
        return this.documentNamespace_;
    }

    public boolean s4() {
        return (this.bitField0_ & 4) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15520a[methodToInvoke.ordinal()]) {
            case 1:
                return new UsageReport();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\f\u0003", new Object[]{"bitField0_", "documentNamespace_", "documentUri_", "usageTimestampMs_", "usageType_", UsageType.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<UsageReport> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (UsageReport.class) {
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
