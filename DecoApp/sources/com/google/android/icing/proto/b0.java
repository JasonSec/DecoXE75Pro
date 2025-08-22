package com.google.android.icing.proto;

import com.google.android.icing.proto.v2;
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

public final class b0 extends GeneratedMessageLite<b0, b> implements c0 {
    /* access modifiers changed from: private */
    public static final b0 DEFAULT_INSTANCE;
    private static volatile o2<b0> PARSER = null;
    public static final int TYPE_PROPERTY_MASKS_FIELD_NUMBER = 1;
    private h1.k<v2> typePropertyMasks_ = GeneratedMessageLite.F8();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15522a;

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
                f15522a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15522a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15522a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15522a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15522a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15522a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15522a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.b0.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<b0, b> implements c0 {
        private b() {
            super(b0.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public v2 H0(int i10) {
            return ((b0) this.f15608b).H0(i10);
        }

        public List<v2> U0() {
            return Collections.unmodifiableList(((b0) this.f15608b).U0());
        }

        public b c9(Iterable<? extends v2> iterable) {
            U8();
            ((b0) this.f15608b).F9(iterable);
            return this;
        }

        public b d9(int i10, v2.b bVar) {
            U8();
            ((b0) this.f15608b).G9(i10, bVar);
            return this;
        }

        public b e9(int i10, v2 v2Var) {
            U8();
            ((b0) this.f15608b).H9(i10, v2Var);
            return this;
        }

        public b f9(v2.b bVar) {
            U8();
            ((b0) this.f15608b).I9(bVar);
            return this;
        }

        public b g9(v2 v2Var) {
            U8();
            ((b0) this.f15608b).J9(v2Var);
            return this;
        }

        public b h9() {
            U8();
            ((b0) this.f15608b).K9();
            return this;
        }

        public b i9(int i10) {
            U8();
            ((b0) this.f15608b).ea(i10);
            return this;
        }

        public int j0() {
            return ((b0) this.f15608b).j0();
        }

        public b j9(int i10, v2.b bVar) {
            U8();
            ((b0) this.f15608b).fa(i10, bVar);
            return this;
        }

        public b k9(int i10, v2 v2Var) {
            U8();
            ((b0) this.f15608b).ga(i10, v2Var);
            return this;
        }
    }

    static {
        b0 b0Var = new b0();
        DEFAULT_INSTANCE = b0Var;
        GeneratedMessageLite.t9(b0.class, b0Var);
    }

    private b0() {
    }

    /* access modifiers changed from: private */
    public void F9(Iterable<? extends v2> iterable) {
        L9();
        com.google.android.icing.protobuf.a.b0(iterable, this.typePropertyMasks_);
    }

    /* access modifiers changed from: private */
    public void G9(int i10, v2.b bVar) {
        L9();
        this.typePropertyMasks_.add(i10, (v2) bVar.c());
    }

    /* access modifiers changed from: private */
    public void H9(int i10, v2 v2Var) {
        v2Var.getClass();
        L9();
        this.typePropertyMasks_.add(i10, v2Var);
    }

    /* access modifiers changed from: private */
    public void I9(v2.b bVar) {
        L9();
        this.typePropertyMasks_.add((v2) bVar.c());
    }

    /* access modifiers changed from: private */
    public void J9(v2 v2Var) {
        v2Var.getClass();
        L9();
        this.typePropertyMasks_.add(v2Var);
    }

    /* access modifiers changed from: private */
    public void K9() {
        this.typePropertyMasks_ = GeneratedMessageLite.F8();
    }

    private void L9() {
        if (!this.typePropertyMasks_.F()) {
            this.typePropertyMasks_ = GeneratedMessageLite.V8(this.typePropertyMasks_);
        }
    }

    public static b0 M9() {
        return DEFAULT_INSTANCE;
    }

    public static b P9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Q9(b0 b0Var) {
        return (b) DEFAULT_INSTANCE.N7(b0Var);
    }

    public static b0 R9(InputStream inputStream) throws IOException {
        return (b0) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static b0 S9(InputStream inputStream, o0 o0Var) throws IOException {
        return (b0) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static b0 T9(ByteString byteString) throws InvalidProtocolBufferException {
        return (b0) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static b0 U9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (b0) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static b0 V9(w wVar) throws IOException {
        return (b0) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static b0 W9(w wVar, o0 o0Var) throws IOException {
        return (b0) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static b0 X9(InputStream inputStream) throws IOException {
        return (b0) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static b0 Y9(InputStream inputStream, o0 o0Var) throws IOException {
        return (b0) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static b0 Z9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (b0) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static b0 aa(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (b0) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static b0 ba(byte[] bArr) throws InvalidProtocolBufferException {
        return (b0) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static b0 ca(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (b0) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<b0> da() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ea(int i10) {
        L9();
        this.typePropertyMasks_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void fa(int i10, v2.b bVar) {
        L9();
        this.typePropertyMasks_.set(i10, (v2) bVar.c());
    }

    /* access modifiers changed from: private */
    public void ga(int i10, v2 v2Var) {
        v2Var.getClass();
        L9();
        this.typePropertyMasks_.set(i10, v2Var);
    }

    public v2 H0(int i10) {
        return this.typePropertyMasks_.get(i10);
    }

    public w2 N9(int i10) {
        return this.typePropertyMasks_.get(i10);
    }

    public List<? extends w2> O9() {
        return this.typePropertyMasks_;
    }

    public List<v2> U0() {
        return this.typePropertyMasks_;
    }

    public int j0() {
        return this.typePropertyMasks_.size();
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15522a[methodToInvoke.ordinal()]) {
            case 1:
                return new b0();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"typePropertyMasks_", v2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<b0> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (b0.class) {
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
