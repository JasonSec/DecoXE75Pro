package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.f;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class m2 extends GeneratedMessageLite<m2, b> implements n2 {
    /* access modifiers changed from: private */
    public static final m2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o2<m2> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String name_ = "";
    private f value_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15810a;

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
                f15810a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15810a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15810a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15810a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15810a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15810a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15810a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.m2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<m2, b> implements n2 {
        private b() {
            super(m2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString b() {
            return ((m2) this.f15608b).b();
        }

        public b c9() {
            U8();
            ((m2) this.f15608b).D9();
            return this;
        }

        public b d9() {
            U8();
            ((m2) this.f15608b).E9();
            return this;
        }

        public b e9(f fVar) {
            U8();
            ((m2) this.f15608b).G9(fVar);
            return this;
        }

        public b f9(String str) {
            U8();
            ((m2) this.f15608b).W9(str);
            return this;
        }

        public b g9(ByteString byteString) {
            U8();
            ((m2) this.f15608b).X9(byteString);
            return this;
        }

        public String getName() {
            return ((m2) this.f15608b).getName();
        }

        public f getValue() {
            return ((m2) this.f15608b).getValue();
        }

        public b h9(f.b bVar) {
            U8();
            ((m2) this.f15608b).Y9(bVar);
            return this;
        }

        public b i9(f fVar) {
            U8();
            ((m2) this.f15608b).Z9(fVar);
            return this;
        }

        public boolean t1() {
            return ((m2) this.f15608b).t1();
        }
    }

    static {
        m2 m2Var = new m2();
        DEFAULT_INSTANCE = m2Var;
        GeneratedMessageLite.t9(m2.class, m2Var);
    }

    private m2() {
    }

    /* access modifiers changed from: private */
    public void D9() {
        this.name_ = F9().getName();
    }

    /* access modifiers changed from: private */
    public void E9() {
        this.value_ = null;
    }

    public static m2 F9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void G9(f fVar) {
        fVar.getClass();
        f fVar2 = this.value_;
        if (!(fVar2 == null || fVar2 == f.D9())) {
            fVar = (f) ((f.b) f.F9(this.value_).Y8(fVar)).x0();
        }
        this.value_ = fVar;
    }

    public static b H9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b I9(m2 m2Var) {
        return (b) DEFAULT_INSTANCE.N7(m2Var);
    }

    public static m2 J9(InputStream inputStream) throws IOException {
        return (m2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static m2 K9(InputStream inputStream, o0 o0Var) throws IOException {
        return (m2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static m2 L9(ByteString byteString) throws InvalidProtocolBufferException {
        return (m2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static m2 M9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (m2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static m2 N9(w wVar) throws IOException {
        return (m2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static m2 O9(w wVar, o0 o0Var) throws IOException {
        return (m2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static m2 P9(InputStream inputStream) throws IOException {
        return (m2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static m2 Q9(InputStream inputStream, o0 o0Var) throws IOException {
        return (m2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static m2 R9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (m2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static m2 S9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (m2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static m2 T9(byte[] bArr) throws InvalidProtocolBufferException {
        return (m2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static m2 U9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (m2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<m2> V9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void W9(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void X9(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Y9(f.b bVar) {
        this.value_ = (f) bVar.c();
    }

    /* access modifiers changed from: private */
    public void Z9(f fVar) {
        fVar.getClass();
        this.value_ = fVar;
    }

    public ByteString b() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public String getName() {
        return this.name_;
    }

    public f getValue() {
        f fVar = this.value_;
        return fVar == null ? f.D9() : fVar;
    }

    public boolean t1() {
        return this.value_ != null;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15810a[methodToInvoke.ordinal()]) {
            case 1:
                return new m2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"name_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<m2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (m2.class) {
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
