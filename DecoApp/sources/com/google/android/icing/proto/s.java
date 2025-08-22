package com.google.android.icing.proto;

import com.google.android.icing.proto.o;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class s extends GeneratedMessageLite<s, b> implements t {
    /* access modifiers changed from: private */
    public static final s DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile o2<s> PARSER;
    private int bitField0_;
    private o document_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15550a;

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
                f15550a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15550a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15550a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15550a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15550a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15550a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15550a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.s.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<s, b> implements t {
        private b() {
            super(s.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public o C() {
            return ((s) this.f15608b).C();
        }

        public boolean E() {
            return ((s) this.f15608b).E();
        }

        public b c9() {
            U8();
            ((s) this.f15608b).A9();
            return this;
        }

        public b d9(o oVar) {
            U8();
            ((s) this.f15608b).C9(oVar);
            return this;
        }

        public b e9(o.b bVar) {
            U8();
            ((s) this.f15608b).S9(bVar);
            return this;
        }

        public b f9(o oVar) {
            U8();
            ((s) this.f15608b).T9(oVar);
            return this;
        }
    }

    static {
        s sVar = new s();
        DEFAULT_INSTANCE = sVar;
        GeneratedMessageLite.t9(s.class, sVar);
    }

    private s() {
    }

    /* access modifiers changed from: private */
    public void A9() {
        this.document_ = null;
        this.bitField0_ &= -2;
    }

    public static s B9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void C9(o oVar) {
        oVar.getClass();
        o oVar2 = this.document_;
        if (!(oVar2 == null || oVar2 == o.ma())) {
            oVar = (o) ((o.b) o.ra(this.document_).Y8(oVar)).x0();
        }
        this.document_ = oVar;
        this.bitField0_ |= 1;
    }

    public static b D9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b E9(s sVar) {
        return (b) DEFAULT_INSTANCE.N7(sVar);
    }

    public static s F9(InputStream inputStream) throws IOException {
        return (s) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static s G9(InputStream inputStream, o0 o0Var) throws IOException {
        return (s) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static s H9(ByteString byteString) throws InvalidProtocolBufferException {
        return (s) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static s I9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (s) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static s J9(w wVar) throws IOException {
        return (s) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static s K9(w wVar, o0 o0Var) throws IOException {
        return (s) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static s L9(InputStream inputStream) throws IOException {
        return (s) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static s M9(InputStream inputStream, o0 o0Var) throws IOException {
        return (s) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static s N9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (s) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static s O9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (s) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static s P9(byte[] bArr) throws InvalidProtocolBufferException {
        return (s) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static s Q9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (s) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<s> R9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void S9(o.b bVar) {
        this.document_ = (o) bVar.c();
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void T9(o oVar) {
        oVar.getClass();
        this.document_ = oVar;
        this.bitField0_ |= 1;
    }

    public o C() {
        o oVar = this.document_;
        return oVar == null ? o.ma() : oVar;
    }

    public boolean E() {
        return (this.bitField0_ & 1) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15550a[methodToInvoke.ordinal()]) {
            case 1:
                return new s();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t\u0000", new Object[]{"bitField0_", "document_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<s> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (s.class) {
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
