package com.google.android.icing.internal.proto;

import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class b extends GeneratedMessageLite<b, C0153b> implements c {
    /* access modifiers changed from: private */
    public static final b DEFAULT_INSTANCE;
    public static final int LAST_SUCCESSFUL_OPTIMIZE_RUN_TIME_MS_FIELD_NUMBER = 1;
    private static volatile o2<b> PARSER;
    private int bitField0_;
    private long lastSuccessfulOptimizeRunTimeMs_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15499a;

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
                f15499a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15499a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15499a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15499a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15499a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15499a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15499a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.internal.proto.b.a.<clinit>():void");
        }
    }

    /* renamed from: com.google.android.icing.internal.proto.b$b  reason: collision with other inner class name */
    public static final class C0153b extends GeneratedMessageLite.b<b, C0153b> implements c {
        private C0153b() {
            super(b.DEFAULT_INSTANCE);
        }

        /* synthetic */ C0153b(a aVar) {
            this();
        }

        public C0153b c9() {
            U8();
            ((b) this.f15608b).y9();
            return this;
        }

        public C0153b d9(long j10) {
            U8();
            ((b) this.f15608b).P9(j10);
            return this;
        }

        public boolean l5() {
            return ((b) this.f15608b).l5();
        }

        public long v6() {
            return ((b) this.f15608b).v6();
        }
    }

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        GeneratedMessageLite.t9(b.class, bVar);
    }

    private b() {
    }

    public static C0153b A9() {
        return (C0153b) DEFAULT_INSTANCE.Q5();
    }

    public static C0153b B9(b bVar) {
        return (C0153b) DEFAULT_INSTANCE.N7(bVar);
    }

    public static b C9(InputStream inputStream) throws IOException {
        return (b) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static b D9(InputStream inputStream, o0 o0Var) throws IOException {
        return (b) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static b E9(ByteString byteString) throws InvalidProtocolBufferException {
        return (b) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static b F9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (b) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static b G9(w wVar) throws IOException {
        return (b) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static b H9(w wVar, o0 o0Var) throws IOException {
        return (b) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static b I9(InputStream inputStream) throws IOException {
        return (b) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static b J9(InputStream inputStream, o0 o0Var) throws IOException {
        return (b) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static b K9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (b) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static b L9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (b) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static b M9(byte[] bArr) throws InvalidProtocolBufferException {
        return (b) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static b N9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (b) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<b> O9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void P9(long j10) {
        this.bitField0_ |= 1;
        this.lastSuccessfulOptimizeRunTimeMs_ = j10;
    }

    /* access modifiers changed from: private */
    public void y9() {
        this.bitField0_ &= -2;
        this.lastSuccessfulOptimizeRunTimeMs_ = 0;
    }

    public static b z9() {
        return DEFAULT_INSTANCE;
    }

    public boolean l5() {
        return (this.bitField0_ & 1) != 0;
    }

    public long v6() {
        return this.lastSuccessfulOptimizeRunTimeMs_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15499a[methodToInvoke.ordinal()]) {
            case 1:
                return new b();
            case 2:
                return new C0153b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002\u0000", new Object[]{"bitField0_", "lastSuccessfulOptimizeRunTimeMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<b> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (b.class) {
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
