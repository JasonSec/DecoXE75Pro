package com.google.android.icing.proto;

import com.google.android.icing.proto.StatusProto;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class x extends GeneratedMessageLite<x, b> implements y {
    /* access modifiers changed from: private */
    public static final x DEFAULT_INSTANCE;
    public static final int ESTIMATED_OPTIMIZABLE_BYTES_FIELD_NUMBER = 3;
    public static final int OPTIMIZABLE_DOCS_FIELD_NUMBER = 2;
    private static volatile o2<x> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 1;
    public static final int TIME_SINCE_LAST_OPTIMIZE_MS_FIELD_NUMBER = 4;
    private int bitField0_;
    private long estimatedOptimizableBytes_;
    private long optimizableDocs_;
    private StatusProto status_;
    private long timeSinceLastOptimizeMs_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15558a;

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
                f15558a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15558a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15558a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15558a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15558a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15558a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15558a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.x.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<x, b> implements y {
        private b() {
            super(x.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean D7() {
            return ((x) this.f15608b).D7();
        }

        public long J5() {
            return ((x) this.f15608b).J5();
        }

        public long K4() {
            return ((x) this.f15608b).K4();
        }

        public long P() {
            return ((x) this.f15608b).P();
        }

        public boolean Y7() {
            return ((x) this.f15608b).Y7();
        }

        public boolean a() {
            return ((x) this.f15608b).a();
        }

        public b c9() {
            U8();
            ((x) this.f15608b).G9();
            return this;
        }

        public b d9() {
            U8();
            ((x) this.f15608b).H9();
            return this;
        }

        public b e9() {
            U8();
            ((x) this.f15608b).I9();
            return this;
        }

        public b f9() {
            U8();
            ((x) this.f15608b).J9();
            return this;
        }

        public b g9(StatusProto statusProto) {
            U8();
            ((x) this.f15608b).L9(statusProto);
            return this;
        }

        public StatusProto getStatus() {
            return ((x) this.f15608b).getStatus();
        }

        public b h9(long j10) {
            U8();
            ((x) this.f15608b).ba(j10);
            return this;
        }

        public boolean i1() {
            return ((x) this.f15608b).i1();
        }

        public b i9(long j10) {
            U8();
            ((x) this.f15608b).ca(j10);
            return this;
        }

        public b j9(StatusProto.b bVar) {
            U8();
            ((x) this.f15608b).da(bVar);
            return this;
        }

        public b k9(StatusProto statusProto) {
            U8();
            ((x) this.f15608b).ea(statusProto);
            return this;
        }

        public b l9(long j10) {
            U8();
            ((x) this.f15608b).fa(j10);
            return this;
        }
    }

    static {
        x xVar = new x();
        DEFAULT_INSTANCE = xVar;
        GeneratedMessageLite.t9(x.class, xVar);
    }

    private x() {
    }

    /* access modifiers changed from: private */
    public void G9() {
        this.bitField0_ &= -5;
        this.estimatedOptimizableBytes_ = 0;
    }

    /* access modifiers changed from: private */
    public void H9() {
        this.bitField0_ &= -3;
        this.optimizableDocs_ = 0;
    }

    /* access modifiers changed from: private */
    public void I9() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void J9() {
        this.bitField0_ &= -9;
        this.timeSinceLastOptimizeMs_ = 0;
    }

    public static x K9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void L9(StatusProto statusProto) {
        statusProto.getClass();
        StatusProto statusProto2 = this.status_;
        if (!(statusProto2 == null || statusProto2 == StatusProto.D9())) {
            statusProto = (StatusProto) ((StatusProto.b) StatusProto.F9(this.status_).Y8(statusProto)).x0();
        }
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    public static b M9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b N9(x xVar) {
        return (b) DEFAULT_INSTANCE.N7(xVar);
    }

    public static x O9(InputStream inputStream) throws IOException {
        return (x) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static x P9(InputStream inputStream, o0 o0Var) throws IOException {
        return (x) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static x Q9(ByteString byteString) throws InvalidProtocolBufferException {
        return (x) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static x R9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (x) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static x S9(w wVar) throws IOException {
        return (x) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static x T9(w wVar, o0 o0Var) throws IOException {
        return (x) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static x U9(InputStream inputStream) throws IOException {
        return (x) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static x V9(InputStream inputStream, o0 o0Var) throws IOException {
        return (x) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static x W9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (x) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static x X9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (x) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static x Y9(byte[] bArr) throws InvalidProtocolBufferException {
        return (x) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static x Z9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (x) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<x> aa() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ba(long j10) {
        this.bitField0_ |= 4;
        this.estimatedOptimizableBytes_ = j10;
    }

    /* access modifiers changed from: private */
    public void ca(long j10) {
        this.bitField0_ |= 2;
        this.optimizableDocs_ = j10;
    }

    /* access modifiers changed from: private */
    public void da(StatusProto.b bVar) {
        this.status_ = (StatusProto) bVar.c();
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void ea(StatusProto statusProto) {
        statusProto.getClass();
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void fa(long j10) {
        this.bitField0_ |= 8;
        this.timeSinceLastOptimizeMs_ = j10;
    }

    public boolean D7() {
        return (this.bitField0_ & 4) != 0;
    }

    public long J5() {
        return this.estimatedOptimizableBytes_;
    }

    public long K4() {
        return this.optimizableDocs_;
    }

    public long P() {
        return this.timeSinceLastOptimizeMs_;
    }

    public boolean Y7() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    public StatusProto getStatus() {
        StatusProto statusProto = this.status_;
        return statusProto == null ? StatusProto.D9() : statusProto;
    }

    public boolean i1() {
        return (this.bitField0_ & 8) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15558a[methodToInvoke.ordinal()]) {
            case 1:
                return new x();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"bitField0_", "status_", "optimizableDocs_", "estimatedOptimizableBytes_", "timeSinceLastOptimizeMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<x> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (x.class) {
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
