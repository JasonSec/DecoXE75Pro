package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class f extends GeneratedMessageLite<f, b> implements g {
    /* access modifiers changed from: private */
    public static final f DEFAULT_INSTANCE;
    private static volatile o2<f> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = "";
    private ByteString value_ = ByteString.EMPTY;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15724a;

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
                f15724a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15724a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15724a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15724a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15724a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15724a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15724a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.f.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<f, b> implements g {
        private b() {
            super(f.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b c9() {
            U8();
            ((f) this.f15608b).B9();
            return this;
        }

        public b d9() {
            U8();
            ((f) this.f15608b).C9();
            return this;
        }

        public b e9(String str) {
            U8();
            ((f) this.f15608b).T9(str);
            return this;
        }

        public b f9(ByteString byteString) {
            U8();
            ((f) this.f15608b).U9(byteString);
            return this;
        }

        public b g9(ByteString byteString) {
            U8();
            ((f) this.f15608b).V9(byteString);
            return this;
        }

        public ByteString getValue() {
            return ((f) this.f15608b).getValue();
        }

        public ByteString p() {
            return ((f) this.f15608b).p();
        }

        public String q() {
            return ((f) this.f15608b).q();
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        GeneratedMessageLite.t9(f.class, fVar);
    }

    private f() {
    }

    /* access modifiers changed from: private */
    public void B9() {
        this.typeUrl_ = D9().q();
    }

    /* access modifiers changed from: private */
    public void C9() {
        this.value_ = D9().getValue();
    }

    public static f D9() {
        return DEFAULT_INSTANCE;
    }

    public static b E9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b F9(f fVar) {
        return (b) DEFAULT_INSTANCE.N7(fVar);
    }

    public static f G9(InputStream inputStream) throws IOException {
        return (f) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static f H9(InputStream inputStream, o0 o0Var) throws IOException {
        return (f) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f I9(ByteString byteString) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static f J9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static f K9(w wVar) throws IOException {
        return (f) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static f L9(w wVar, o0 o0Var) throws IOException {
        return (f) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static f M9(InputStream inputStream) throws IOException {
        return (f) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static f N9(InputStream inputStream, o0 o0Var) throws IOException {
        return (f) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f O9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f P9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static f Q9(byte[] bArr) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static f R9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<f> S9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void T9(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void U9(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.typeUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void V9(ByteString byteString) {
        byteString.getClass();
        this.value_ = byteString;
    }

    public ByteString getValue() {
        return this.value_;
    }

    public ByteString p() {
        return ByteString.copyFromUtf8(this.typeUrl_);
    }

    public String q() {
        return this.typeUrl_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15724a[methodToInvoke.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<f> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (f.class) {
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
