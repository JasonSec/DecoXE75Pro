package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class f2 extends GeneratedMessageLite<f2, b> implements g2 {
    /* access modifiers changed from: private */
    public static final f2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o2<f2> PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String name_ = "";
    private String root_ = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15726a;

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
                f15726a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15726a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15726a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15726a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15726a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15726a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15726a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.f2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<f2, b> implements g2 {
        private b() {
            super(f2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString J() {
            return ((f2) this.f15608b).J();
        }

        public ByteString b() {
            return ((f2) this.f15608b).b();
        }

        public b c9() {
            U8();
            ((f2) this.f15608b).C9();
            return this;
        }

        public b d9() {
            U8();
            ((f2) this.f15608b).D9();
            return this;
        }

        public b e9(String str) {
            U8();
            ((f2) this.f15608b).U9(str);
            return this;
        }

        public b f9(ByteString byteString) {
            U8();
            ((f2) this.f15608b).V9(byteString);
            return this;
        }

        public b g9(String str) {
            U8();
            ((f2) this.f15608b).W9(str);
            return this;
        }

        public String getName() {
            return ((f2) this.f15608b).getName();
        }

        public String getRoot() {
            return ((f2) this.f15608b).getRoot();
        }

        public b h9(ByteString byteString) {
            U8();
            ((f2) this.f15608b).X9(byteString);
            return this;
        }
    }

    static {
        f2 f2Var = new f2();
        DEFAULT_INSTANCE = f2Var;
        GeneratedMessageLite.t9(f2.class, f2Var);
    }

    private f2() {
    }

    /* access modifiers changed from: private */
    public void C9() {
        this.name_ = E9().getName();
    }

    /* access modifiers changed from: private */
    public void D9() {
        this.root_ = E9().getRoot();
    }

    public static f2 E9() {
        return DEFAULT_INSTANCE;
    }

    public static b F9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b G9(f2 f2Var) {
        return (b) DEFAULT_INSTANCE.N7(f2Var);
    }

    public static f2 H9(InputStream inputStream) throws IOException {
        return (f2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static f2 I9(InputStream inputStream, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f2 J9(ByteString byteString) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static f2 K9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static f2 L9(w wVar) throws IOException {
        return (f2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static f2 M9(w wVar, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static f2 N9(InputStream inputStream) throws IOException {
        return (f2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static f2 O9(InputStream inputStream, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f2 P9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f2 Q9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static f2 R9(byte[] bArr) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static f2 S9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<f2> T9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void U9(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void V9(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void W9(String str) {
        str.getClass();
        this.root_ = str;
    }

    /* access modifiers changed from: private */
    public void X9(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.root_ = byteString.toStringUtf8();
    }

    public ByteString J() {
        return ByteString.copyFromUtf8(this.root_);
    }

    public ByteString b() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public String getName() {
        return this.name_;
    }

    public String getRoot() {
        return this.root_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15726a[methodToInvoke.ordinal()]) {
            case 1:
                return new f2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "root_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<f2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (f2.class) {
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
