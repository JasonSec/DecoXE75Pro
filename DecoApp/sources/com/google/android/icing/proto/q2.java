package com.google.android.icing.proto;

import com.google.android.icing.proto.StatusProto;
import com.google.android.icing.proto.o2;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class q2 extends GeneratedMessageLite<q2, b> implements r2 {
    /* access modifiers changed from: private */
    public static final q2 DEFAULT_INSTANCE;
    private static volatile o2<q2> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 1;
    public static final int STORAGE_INFO_FIELD_NUMBER = 2;
    private int bitField0_;
    private StatusProto status_;
    private o2 storageInfo_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15549a;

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
                f15549a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15549a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15549a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15549a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15549a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15549a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15549a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.q2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<q2, b> implements r2 {
        private b() {
            super(q2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean Q3() {
            return ((q2) this.f15608b).Q3();
        }

        public o2 W0() {
            return ((q2) this.f15608b).W0();
        }

        public boolean a() {
            return ((q2) this.f15608b).a();
        }

        public b c9() {
            U8();
            ((q2) this.f15608b).E9();
            return this;
        }

        public b d9() {
            U8();
            ((q2) this.f15608b).F9();
            return this;
        }

        public b e9(StatusProto statusProto) {
            U8();
            ((q2) this.f15608b).H9(statusProto);
            return this;
        }

        public b f9(o2 o2Var) {
            U8();
            ((q2) this.f15608b).I9(o2Var);
            return this;
        }

        public b g9(StatusProto.b bVar) {
            U8();
            ((q2) this.f15608b).Y9(bVar);
            return this;
        }

        public StatusProto getStatus() {
            return ((q2) this.f15608b).getStatus();
        }

        public b h9(StatusProto statusProto) {
            U8();
            ((q2) this.f15608b).Z9(statusProto);
            return this;
        }

        public b i9(o2.b bVar) {
            U8();
            ((q2) this.f15608b).aa(bVar);
            return this;
        }

        public b j9(o2 o2Var) {
            U8();
            ((q2) this.f15608b).ba(o2Var);
            return this;
        }
    }

    static {
        q2 q2Var = new q2();
        DEFAULT_INSTANCE = q2Var;
        GeneratedMessageLite.t9(q2.class, q2Var);
    }

    private q2() {
    }

    /* access modifiers changed from: private */
    public void E9() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void F9() {
        this.storageInfo_ = null;
        this.bitField0_ &= -3;
    }

    public static q2 G9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void H9(StatusProto statusProto) {
        statusProto.getClass();
        StatusProto statusProto2 = this.status_;
        if (!(statusProto2 == null || statusProto2 == StatusProto.D9())) {
            statusProto = (StatusProto) ((StatusProto.b) StatusProto.F9(this.status_).Y8(statusProto)).x0();
        }
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void I9(o2 o2Var) {
        o2Var.getClass();
        o2 o2Var2 = this.storageInfo_;
        if (!(o2Var2 == null || o2Var2 == o2.O9())) {
            o2Var = (o2) ((o2.b) o2.T9(this.storageInfo_).Y8(o2Var)).x0();
        }
        this.storageInfo_ = o2Var;
        this.bitField0_ |= 2;
    }

    public static b J9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b K9(q2 q2Var) {
        return (b) DEFAULT_INSTANCE.N7(q2Var);
    }

    public static q2 L9(InputStream inputStream) throws IOException {
        return (q2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static q2 M9(InputStream inputStream, o0 o0Var) throws IOException {
        return (q2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static q2 N9(ByteString byteString) throws InvalidProtocolBufferException {
        return (q2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static q2 O9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (q2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static q2 P9(w wVar) throws IOException {
        return (q2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static q2 Q9(w wVar, o0 o0Var) throws IOException {
        return (q2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static q2 R9(InputStream inputStream) throws IOException {
        return (q2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static q2 S9(InputStream inputStream, o0 o0Var) throws IOException {
        return (q2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static q2 T9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (q2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static q2 U9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (q2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static q2 V9(byte[] bArr) throws InvalidProtocolBufferException {
        return (q2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static q2 W9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (q2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static com.google.android.icing.protobuf.o2<q2> X9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Y9(StatusProto.b bVar) {
        this.status_ = (StatusProto) bVar.c();
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void Z9(StatusProto statusProto) {
        statusProto.getClass();
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void aa(o2.b bVar) {
        this.storageInfo_ = (o2) bVar.c();
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void ba(o2 o2Var) {
        o2Var.getClass();
        this.storageInfo_ = o2Var;
        this.bitField0_ |= 2;
    }

    public boolean Q3() {
        return (this.bitField0_ & 2) != 0;
    }

    public o2 W0() {
        o2 o2Var = this.storageInfo_;
        return o2Var == null ? o2.O9() : o2Var;
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    public StatusProto getStatus() {
        StatusProto statusProto = this.status_;
        return statusProto == null ? StatusProto.D9() : statusProto;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15549a[methodToInvoke.ordinal()]) {
            case 1:
                return new q2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001", new Object[]{"bitField0_", "status_", "storageInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.android.icing.protobuf.o2<q2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (q2.class) {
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
