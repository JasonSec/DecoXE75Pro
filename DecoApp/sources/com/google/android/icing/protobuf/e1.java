package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class e1 extends GeneratedMessageLite<e1, b> implements f1 {
    /* access modifiers changed from: private */
    public static final e1 DEFAULT_INSTANCE;
    private static volatile o2<e1> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15723a;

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
                f15723a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15723a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15723a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15723a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15723a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15723a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15723a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.e1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<e1, b> implements f1 {
        private b() {
            super(e1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b c9() {
            U8();
            ((e1) this.f15608b).y9();
            return this;
        }

        public b d9(long j10) {
            U8();
            ((e1) this.f15608b).Q9(j10);
            return this;
        }

        public long getValue() {
            return ((e1) this.f15608b).getValue();
        }
    }

    static {
        e1 e1Var = new e1();
        DEFAULT_INSTANCE = e1Var;
        GeneratedMessageLite.t9(e1.class, e1Var);
    }

    private e1() {
    }

    public static b A9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b B9(e1 e1Var) {
        return (b) DEFAULT_INSTANCE.N7(e1Var);
    }

    public static e1 C9(long j10) {
        return (e1) A9().d9(j10).c();
    }

    public static e1 D9(InputStream inputStream) throws IOException {
        return (e1) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static e1 E9(InputStream inputStream, o0 o0Var) throws IOException {
        return (e1) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static e1 F9(ByteString byteString) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static e1 G9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static e1 H9(w wVar) throws IOException {
        return (e1) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static e1 I9(w wVar, o0 o0Var) throws IOException {
        return (e1) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static e1 J9(InputStream inputStream) throws IOException {
        return (e1) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static e1 K9(InputStream inputStream, o0 o0Var) throws IOException {
        return (e1) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static e1 L9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e1 M9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static e1 N9(byte[] bArr) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static e1 O9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (e1) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<e1> P9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Q9(long j10) {
        this.value_ = j10;
    }

    /* access modifiers changed from: private */
    public void y9() {
        this.value_ = 0;
    }

    public static e1 z9() {
        return DEFAULT_INSTANCE;
    }

    public long getValue() {
        return this.value_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15723a[methodToInvoke.ordinal()]) {
            case 1:
                return new e1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<e1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (e1.class) {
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
