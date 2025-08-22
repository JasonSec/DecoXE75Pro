package com.google.android.icing.proto;

import com.google.android.icing.proto.StatusProto;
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

public final class v extends GeneratedMessageLite<v, b> implements w {
    /* access modifiers changed from: private */
    public static final v DEFAULT_INSTANCE;
    public static final int NAMESPACES_FIELD_NUMBER = 2;
    private static volatile o2<v> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 1;
    private int bitField0_;
    private h1.k<String> namespaces_ = GeneratedMessageLite.F8();
    private StatusProto status_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15554a;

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
                f15554a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15554a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15554a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15554a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15554a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15554a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15554a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.v.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<v, b> implements w {
        private b() {
            super(v.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public String C0(int i10) {
            return ((v) this.f15608b).C0(i10);
        }

        public List<String> S() {
            return Collections.unmodifiableList(((v) this.f15608b).S());
        }

        public boolean a() {
            return ((v) this.f15608b).a();
        }

        public b c9(Iterable<String> iterable) {
            U8();
            ((v) this.f15608b).F9(iterable);
            return this;
        }

        public b d9(String str) {
            U8();
            ((v) this.f15608b).G9(str);
            return this;
        }

        public b e9(ByteString byteString) {
            U8();
            ((v) this.f15608b).H9(byteString);
            return this;
        }

        public b f9() {
            U8();
            ((v) this.f15608b).I9();
            return this;
        }

        public b g9() {
            U8();
            ((v) this.f15608b).J9();
            return this;
        }

        public StatusProto getStatus() {
            return ((v) this.f15608b).getStatus();
        }

        public b h9(StatusProto statusProto) {
            U8();
            ((v) this.f15608b).M9(statusProto);
            return this;
        }

        public b i9(int i10, String str) {
            U8();
            ((v) this.f15608b).ca(i10, str);
            return this;
        }

        public b j9(StatusProto.b bVar) {
            U8();
            ((v) this.f15608b).da(bVar);
            return this;
        }

        public b k9(StatusProto statusProto) {
            U8();
            ((v) this.f15608b).ea(statusProto);
            return this;
        }

        public ByteString v0(int i10) {
            return ((v) this.f15608b).v0(i10);
        }

        public int w0() {
            return ((v) this.f15608b).w0();
        }
    }

    static {
        v vVar = new v();
        DEFAULT_INSTANCE = vVar;
        GeneratedMessageLite.t9(v.class, vVar);
    }

    private v() {
    }

    /* access modifiers changed from: private */
    public void F9(Iterable<String> iterable) {
        K9();
        com.google.android.icing.protobuf.a.b0(iterable, this.namespaces_);
    }

    /* access modifiers changed from: private */
    public void G9(String str) {
        str.getClass();
        K9();
        this.namespaces_.add(str);
    }

    /* access modifiers changed from: private */
    public void H9(ByteString byteString) {
        byteString.getClass();
        K9();
        this.namespaces_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void I9() {
        this.namespaces_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void J9() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    private void K9() {
        if (!this.namespaces_.F()) {
            this.namespaces_ = GeneratedMessageLite.V8(this.namespaces_);
        }
    }

    public static v L9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void M9(StatusProto statusProto) {
        statusProto.getClass();
        StatusProto statusProto2 = this.status_;
        if (!(statusProto2 == null || statusProto2 == StatusProto.D9())) {
            statusProto = (StatusProto) ((StatusProto.b) StatusProto.F9(this.status_).Y8(statusProto)).x0();
        }
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    public static b N9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b O9(v vVar) {
        return (b) DEFAULT_INSTANCE.N7(vVar);
    }

    public static v P9(InputStream inputStream) throws IOException {
        return (v) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static v Q9(InputStream inputStream, o0 o0Var) throws IOException {
        return (v) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static v R9(ByteString byteString) throws InvalidProtocolBufferException {
        return (v) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static v S9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (v) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static v T9(w wVar) throws IOException {
        return (v) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static v U9(w wVar, o0 o0Var) throws IOException {
        return (v) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static v V9(InputStream inputStream) throws IOException {
        return (v) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static v W9(InputStream inputStream, o0 o0Var) throws IOException {
        return (v) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static v X9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (v) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static v Y9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (v) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static v Z9(byte[] bArr) throws InvalidProtocolBufferException {
        return (v) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static v aa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (v) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<v> ba() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ca(int i10, String str) {
        str.getClass();
        K9();
        this.namespaces_.set(i10, str);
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

    public String C0(int i10) {
        return this.namespaces_.get(i10);
    }

    public List<String> S() {
        return this.namespaces_;
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    public StatusProto getStatus() {
        StatusProto statusProto = this.status_;
        return statusProto == null ? StatusProto.D9() : statusProto;
    }

    public ByteString v0(int i10) {
        return ByteString.copyFromUtf8(this.namespaces_.get(i10));
    }

    public int w0() {
        return this.namespaces_.size();
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15554a[methodToInvoke.ordinal()]) {
            case 1:
                return new v();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\t\u0000\u0002\u001a", new Object[]{"bitField0_", "status_", "namespaces_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<v> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (v.class) {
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
