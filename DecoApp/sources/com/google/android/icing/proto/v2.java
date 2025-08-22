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
import java.util.Collections;
import java.util.List;

public final class v2 extends GeneratedMessageLite<v2, b> implements w2 {
    /* access modifiers changed from: private */
    public static final v2 DEFAULT_INSTANCE;
    private static volatile o2<v2> PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 2;
    public static final int SCHEMA_TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private h1.k<String> paths_ = GeneratedMessageLite.F8();
    private String schemaType_ = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15556a;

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
                f15556a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15556a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15556a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15556a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15556a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15556a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15556a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.v2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<v2, b> implements w2 {
        private b() {
            super(v2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString B() {
            return ((v2) this.f15608b).B();
        }

        public String G(int i10) {
            return ((v2) this.f15608b).G(i10);
        }

        public b c9(Iterable<String> iterable) {
            U8();
            ((v2) this.f15608b).E9(iterable);
            return this;
        }

        public b d9(String str) {
            U8();
            ((v2) this.f15608b).F9(str);
            return this;
        }

        public b e9(ByteString byteString) {
            U8();
            ((v2) this.f15608b).G9(byteString);
            return this;
        }

        public b f9() {
            U8();
            ((v2) this.f15608b).H9();
            return this;
        }

        public b g9() {
            U8();
            ((v2) this.f15608b).I9();
            return this;
        }

        public String getSchemaType() {
            return ((v2) this.f15608b).getSchemaType();
        }

        public b h9(int i10, String str) {
            U8();
            ((v2) this.f15608b).aa(i10, str);
            return this;
        }

        public b i9(String str) {
            U8();
            ((v2) this.f15608b).ba(str);
            return this;
        }

        public b j9(ByteString byteString) {
            U8();
            ((v2) this.f15608b).ca(byteString);
            return this;
        }

        public List<String> v() {
            return Collections.unmodifiableList(((v2) this.f15608b).v());
        }

        public int w() {
            return ((v2) this.f15608b).w();
        }

        public boolean x() {
            return ((v2) this.f15608b).x();
        }

        public ByteString y(int i10) {
            return ((v2) this.f15608b).y(i10);
        }
    }

    static {
        v2 v2Var = new v2();
        DEFAULT_INSTANCE = v2Var;
        GeneratedMessageLite.t9(v2.class, v2Var);
    }

    private v2() {
    }

    /* access modifiers changed from: private */
    public void E9(Iterable<String> iterable) {
        J9();
        com.google.android.icing.protobuf.a.b0(iterable, this.paths_);
    }

    /* access modifiers changed from: private */
    public void F9(String str) {
        str.getClass();
        J9();
        this.paths_.add(str);
    }

    /* access modifiers changed from: private */
    public void G9(ByteString byteString) {
        byteString.getClass();
        J9();
        this.paths_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void H9() {
        this.paths_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void I9() {
        this.bitField0_ &= -2;
        this.schemaType_ = K9().getSchemaType();
    }

    private void J9() {
        if (!this.paths_.F()) {
            this.paths_ = GeneratedMessageLite.V8(this.paths_);
        }
    }

    public static v2 K9() {
        return DEFAULT_INSTANCE;
    }

    public static b L9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b M9(v2 v2Var) {
        return (b) DEFAULT_INSTANCE.N7(v2Var);
    }

    public static v2 N9(InputStream inputStream) throws IOException {
        return (v2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static v2 O9(InputStream inputStream, o0 o0Var) throws IOException {
        return (v2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static v2 P9(ByteString byteString) throws InvalidProtocolBufferException {
        return (v2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static v2 Q9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (v2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static v2 R9(w wVar) throws IOException {
        return (v2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static v2 S9(w wVar, o0 o0Var) throws IOException {
        return (v2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static v2 T9(InputStream inputStream) throws IOException {
        return (v2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static v2 U9(InputStream inputStream, o0 o0Var) throws IOException {
        return (v2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static v2 V9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (v2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static v2 W9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (v2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static v2 X9(byte[] bArr) throws InvalidProtocolBufferException {
        return (v2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static v2 Y9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (v2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<v2> Z9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void aa(int i10, String str) {
        str.getClass();
        J9();
        this.paths_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void ba(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.schemaType_ = str;
    }

    /* access modifiers changed from: private */
    public void ca(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.schemaType_ = byteString.toStringUtf8();
    }

    public ByteString B() {
        return ByteString.copyFromUtf8(this.schemaType_);
    }

    public String G(int i10) {
        return this.paths_.get(i10);
    }

    public String getSchemaType() {
        return this.schemaType_;
    }

    public List<String> v() {
        return this.paths_;
    }

    public int w() {
        return this.paths_.size();
    }

    public boolean x() {
        return (this.bitField0_ & 1) != 0;
    }

    public ByteString y(int i10) {
        return ByteString.copyFromUtf8(this.paths_.get(i10));
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15556a[methodToInvoke.ordinal()]) {
            case 1:
                return new v2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\b\u0000\u0002\u001a", new Object[]{"bitField0_", "schemaType_", "paths_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<v2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (v2.class) {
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
