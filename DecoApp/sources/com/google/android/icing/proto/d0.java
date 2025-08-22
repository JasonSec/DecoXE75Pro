package com.google.android.icing.proto;

import com.google.android.icing.proto.StatusProto;
import com.google.android.icing.proto.s1;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class d0 extends GeneratedMessageLite<d0, b> implements e0 {
    /* access modifiers changed from: private */
    public static final d0 DEFAULT_INSTANCE;
    private static volatile o2<d0> PARSER = null;
    public static final int SCHEMA_FIELD_NUMBER = 2;
    public static final int STATUS_FIELD_NUMBER = 1;
    private int bitField0_;
    private s1 schema_;
    private StatusProto status_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15526a;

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
                f15526a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15526a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15526a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15526a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15526a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15526a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15526a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.d0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<d0, b> implements e0 {
        private b() {
            super(d0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean a() {
            return ((d0) this.f15608b).a();
        }

        public b c9() {
            U8();
            ((d0) this.f15608b).E9();
            return this;
        }

        public b d9() {
            U8();
            ((d0) this.f15608b).F9();
            return this;
        }

        public b e9(s1 s1Var) {
            U8();
            ((d0) this.f15608b).H9(s1Var);
            return this;
        }

        public b f9(StatusProto statusProto) {
            U8();
            ((d0) this.f15608b).I9(statusProto);
            return this;
        }

        public b g9(s1.b bVar) {
            U8();
            ((d0) this.f15608b).Y9(bVar);
            return this;
        }

        public s1 getSchema() {
            return ((d0) this.f15608b).getSchema();
        }

        public StatusProto getStatus() {
            return ((d0) this.f15608b).getStatus();
        }

        public b h9(s1 s1Var) {
            U8();
            ((d0) this.f15608b).Z9(s1Var);
            return this;
        }

        public b i9(StatusProto.b bVar) {
            U8();
            ((d0) this.f15608b).aa(bVar);
            return this;
        }

        public b j9(StatusProto statusProto) {
            U8();
            ((d0) this.f15608b).ba(statusProto);
            return this;
        }

        public boolean w1() {
            return ((d0) this.f15608b).w1();
        }
    }

    static {
        d0 d0Var = new d0();
        DEFAULT_INSTANCE = d0Var;
        GeneratedMessageLite.t9(d0.class, d0Var);
    }

    private d0() {
    }

    /* access modifiers changed from: private */
    public void E9() {
        this.schema_ = null;
        this.bitField0_ &= -3;
    }

    /* access modifiers changed from: private */
    public void F9() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    public static d0 G9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void H9(s1 s1Var) {
        s1Var.getClass();
        s1 s1Var2 = this.schema_;
        if (!(s1Var2 == null || s1Var2 == s1.M9())) {
            s1Var = (s1) ((s1.b) s1.Q9(this.schema_).Y8(s1Var)).x0();
        }
        this.schema_ = s1Var;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void I9(StatusProto statusProto) {
        statusProto.getClass();
        StatusProto statusProto2 = this.status_;
        if (!(statusProto2 == null || statusProto2 == StatusProto.D9())) {
            statusProto = (StatusProto) ((StatusProto.b) StatusProto.F9(this.status_).Y8(statusProto)).x0();
        }
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    public static b J9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b K9(d0 d0Var) {
        return (b) DEFAULT_INSTANCE.N7(d0Var);
    }

    public static d0 L9(InputStream inputStream) throws IOException {
        return (d0) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static d0 M9(InputStream inputStream, o0 o0Var) throws IOException {
        return (d0) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d0 N9(ByteString byteString) throws InvalidProtocolBufferException {
        return (d0) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static d0 O9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (d0) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static d0 P9(w wVar) throws IOException {
        return (d0) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static d0 Q9(w wVar, o0 o0Var) throws IOException {
        return (d0) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static d0 R9(InputStream inputStream) throws IOException {
        return (d0) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static d0 S9(InputStream inputStream, o0 o0Var) throws IOException {
        return (d0) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d0 T9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (d0) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static d0 U9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (d0) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static d0 V9(byte[] bArr) throws InvalidProtocolBufferException {
        return (d0) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static d0 W9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (d0) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<d0> X9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Y9(s1.b bVar) {
        this.schema_ = (s1) bVar.c();
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void Z9(s1 s1Var) {
        s1Var.getClass();
        this.schema_ = s1Var;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void aa(StatusProto.b bVar) {
        this.status_ = (StatusProto) bVar.c();
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void ba(StatusProto statusProto) {
        statusProto.getClass();
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    public s1 getSchema() {
        s1 s1Var = this.schema_;
        return s1Var == null ? s1.M9() : s1Var;
    }

    public StatusProto getStatus() {
        StatusProto statusProto = this.status_;
        return statusProto == null ? StatusProto.D9() : statusProto;
    }

    public boolean w1() {
        return (this.bitField0_ & 2) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15526a[methodToInvoke.ordinal()]) {
            case 1:
                return new d0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001", new Object[]{"bitField0_", "status_", "schema_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<d0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (d0.class) {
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
