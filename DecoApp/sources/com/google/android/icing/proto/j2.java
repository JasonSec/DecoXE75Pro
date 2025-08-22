package com.google.android.icing.proto;

import com.google.android.icing.proto.h2;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import com.google.android.icing.protobuf.z1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class j2 extends GeneratedMessageLite<j2, b> implements k2 {
    /* access modifiers changed from: private */
    public static final j2 DEFAULT_INSTANCE;
    public static final int ENTRIES_FIELD_NUMBER = 1;
    private static volatile o2<j2> PARSER;
    private h1.k<c> entries_ = GeneratedMessageLite.F8();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15539a;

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
                f15539a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15539a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15539a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15539a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15539a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15539a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15539a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.j2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<j2, b> implements k2 {
        private b() {
            super(j2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public int L4() {
            return ((j2) this.f15608b).L4();
        }

        public List<c> X5() {
            return Collections.unmodifiableList(((j2) this.f15608b).X5());
        }

        public b c9(Iterable<? extends c> iterable) {
            U8();
            ((j2) this.f15608b).F9(iterable);
            return this;
        }

        public b d9(int i10, c.a aVar) {
            U8();
            ((j2) this.f15608b).G9(i10, aVar);
            return this;
        }

        public b e9(int i10, c cVar) {
            U8();
            ((j2) this.f15608b).H9(i10, cVar);
            return this;
        }

        public b f9(c.a aVar) {
            U8();
            ((j2) this.f15608b).I9(aVar);
            return this;
        }

        public b g9(c cVar) {
            U8();
            ((j2) this.f15608b).J9(cVar);
            return this;
        }

        public b h9() {
            U8();
            ((j2) this.f15608b).K9();
            return this;
        }

        public b i9(int i10) {
            U8();
            ((j2) this.f15608b).ea(i10);
            return this;
        }

        public c j8(int i10) {
            return ((j2) this.f15608b).j8(i10);
        }

        public b j9(int i10, c.a aVar) {
            U8();
            ((j2) this.f15608b).fa(i10, aVar);
            return this;
        }

        public b k9(int i10, c cVar) {
            U8();
            ((j2) this.f15608b).ga(i10, cVar);
            return this;
        }
    }

    public static final class c extends GeneratedMessageLite<c, a> implements d {
        /* access modifiers changed from: private */
        public static final c DEFAULT_INSTANCE;
        private static volatile o2<c> PARSER = null;
        public static final int PROPERTY_NAME_FIELD_NUMBER = 1;
        public static final int SNIPPET_MATCHES_FIELD_NUMBER = 2;
        private int bitField0_;
        private String propertyName_ = "";
        private h1.k<h2> snippetMatches_ = GeneratedMessageLite.F8();

        public static final class a extends GeneratedMessageLite.b<c, a> implements d {
            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public boolean H1() {
                return ((c) this.f15608b).H1();
            }

            public ByteString R() {
                return ((c) this.f15608b).R();
            }

            public List<h2> U1() {
                return Collections.unmodifiableList(((c) this.f15608b).U1());
            }

            public h2 V5(int i10) {
                return ((c) this.f15608b).V5(i10);
            }

            public a c9(Iterable<? extends h2> iterable) {
                U8();
                ((c) this.f15608b).I9(iterable);
                return this;
            }

            public a d9(int i10, h2.b bVar) {
                U8();
                ((c) this.f15608b).J9(i10, bVar);
                return this;
            }

            public a e9(int i10, h2 h2Var) {
                U8();
                ((c) this.f15608b).K9(i10, h2Var);
                return this;
            }

            public a f9(h2.b bVar) {
                U8();
                ((c) this.f15608b).L9(bVar);
                return this;
            }

            public a g9(h2 h2Var) {
                U8();
                ((c) this.f15608b).M9(h2Var);
                return this;
            }

            public a h9() {
                U8();
                ((c) this.f15608b).N9();
                return this;
            }

            public a i9() {
                U8();
                ((c) this.f15608b).O9();
                return this;
            }

            public a j9(int i10) {
                U8();
                ((c) this.f15608b).ia(i10);
                return this;
            }

            public a k9(String str) {
                U8();
                ((c) this.f15608b).ja(str);
                return this;
            }

            public a l9(ByteString byteString) {
                U8();
                ((c) this.f15608b).ka(byteString);
                return this;
            }

            public a m9(int i10, h2.b bVar) {
                U8();
                ((c) this.f15608b).la(i10, bVar);
                return this;
            }

            public a n9(int i10, h2 h2Var) {
                U8();
                ((c) this.f15608b).ma(i10, h2Var);
                return this;
            }

            public String q1() {
                return ((c) this.f15608b).q1();
            }

            public int r5() {
                return ((c) this.f15608b).r5();
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.t9(c.class, cVar);
        }

        private c() {
        }

        /* access modifiers changed from: private */
        public void I9(Iterable<? extends h2> iterable) {
            P9();
            com.google.android.icing.protobuf.a.b0(iterable, this.snippetMatches_);
        }

        /* access modifiers changed from: private */
        public void J9(int i10, h2.b bVar) {
            P9();
            this.snippetMatches_.add(i10, (h2) bVar.c());
        }

        /* access modifiers changed from: private */
        public void K9(int i10, h2 h2Var) {
            h2Var.getClass();
            P9();
            this.snippetMatches_.add(i10, h2Var);
        }

        /* access modifiers changed from: private */
        public void L9(h2.b bVar) {
            P9();
            this.snippetMatches_.add((h2) bVar.c());
        }

        /* access modifiers changed from: private */
        public void M9(h2 h2Var) {
            h2Var.getClass();
            P9();
            this.snippetMatches_.add(h2Var);
        }

        /* access modifiers changed from: private */
        public void N9() {
            this.bitField0_ &= -2;
            this.propertyName_ = Q9().q1();
        }

        /* access modifiers changed from: private */
        public void O9() {
            this.snippetMatches_ = GeneratedMessageLite.F8();
        }

        private void P9() {
            if (!this.snippetMatches_.F()) {
                this.snippetMatches_ = GeneratedMessageLite.V8(this.snippetMatches_);
            }
        }

        public static c Q9() {
            return DEFAULT_INSTANCE;
        }

        public static a T9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a U9(c cVar) {
            return (a) DEFAULT_INSTANCE.N7(cVar);
        }

        public static c V9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        public static c W9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c X9(ByteString byteString) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static c Y9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static c Z9(w wVar) throws IOException {
            return (c) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static c aa(w wVar, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static c ba(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static c ca(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c da(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static c ea(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static c fa(byte[] bArr) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static c ga(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<c> ha() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void ia(int i10) {
            P9();
            this.snippetMatches_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void ja(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.propertyName_ = str;
        }

        /* access modifiers changed from: private */
        public void ka(ByteString byteString) {
            byteString.getClass();
            this.bitField0_ |= 1;
            this.propertyName_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void la(int i10, h2.b bVar) {
            P9();
            this.snippetMatches_.set(i10, (h2) bVar.c());
        }

        /* access modifiers changed from: private */
        public void ma(int i10, h2 h2Var) {
            h2Var.getClass();
            P9();
            this.snippetMatches_.set(i10, h2Var);
        }

        public boolean H1() {
            return (this.bitField0_ & 1) != 0;
        }

        public ByteString R() {
            return ByteString.copyFromUtf8(this.propertyName_);
        }

        public i2 R9(int i10) {
            return this.snippetMatches_.get(i10);
        }

        public List<? extends i2> S9() {
            return this.snippetMatches_;
        }

        public List<h2> U1() {
            return this.snippetMatches_;
        }

        public h2 V5(int i10) {
            return this.snippetMatches_.get(i10);
        }

        public String q1() {
            return this.propertyName_;
        }

        public int r5() {
            return this.snippetMatches_.size();
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15539a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\b\u0000\u0002\u001b", new Object[]{"bitField0_", "propertyName_", "snippetMatches_", h2.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<c> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (c.class) {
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

    public interface d extends z1 {
        boolean H1();

        ByteString R();

        List<h2> U1();

        h2 V5(int i10);

        String q1();

        int r5();
    }

    static {
        j2 j2Var = new j2();
        DEFAULT_INSTANCE = j2Var;
        GeneratedMessageLite.t9(j2.class, j2Var);
    }

    private j2() {
    }

    /* access modifiers changed from: private */
    public void F9(Iterable<? extends c> iterable) {
        L9();
        com.google.android.icing.protobuf.a.b0(iterable, this.entries_);
    }

    /* access modifiers changed from: private */
    public void G9(int i10, c.a aVar) {
        L9();
        this.entries_.add(i10, (c) aVar.c());
    }

    /* access modifiers changed from: private */
    public void H9(int i10, c cVar) {
        cVar.getClass();
        L9();
        this.entries_.add(i10, cVar);
    }

    /* access modifiers changed from: private */
    public void I9(c.a aVar) {
        L9();
        this.entries_.add((c) aVar.c());
    }

    /* access modifiers changed from: private */
    public void J9(c cVar) {
        cVar.getClass();
        L9();
        this.entries_.add(cVar);
    }

    /* access modifiers changed from: private */
    public void K9() {
        this.entries_ = GeneratedMessageLite.F8();
    }

    private void L9() {
        if (!this.entries_.F()) {
            this.entries_ = GeneratedMessageLite.V8(this.entries_);
        }
    }

    public static j2 M9() {
        return DEFAULT_INSTANCE;
    }

    public static b P9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Q9(j2 j2Var) {
        return (b) DEFAULT_INSTANCE.N7(j2Var);
    }

    public static j2 R9(InputStream inputStream) throws IOException {
        return (j2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static j2 S9(InputStream inputStream, o0 o0Var) throws IOException {
        return (j2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static j2 T9(ByteString byteString) throws InvalidProtocolBufferException {
        return (j2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static j2 U9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (j2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static j2 V9(w wVar) throws IOException {
        return (j2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static j2 W9(w wVar, o0 o0Var) throws IOException {
        return (j2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static j2 X9(InputStream inputStream) throws IOException {
        return (j2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static j2 Y9(InputStream inputStream, o0 o0Var) throws IOException {
        return (j2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static j2 Z9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (j2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static j2 aa(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (j2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static j2 ba(byte[] bArr) throws InvalidProtocolBufferException {
        return (j2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static j2 ca(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (j2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<j2> da() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ea(int i10) {
        L9();
        this.entries_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void fa(int i10, c.a aVar) {
        L9();
        this.entries_.set(i10, (c) aVar.c());
    }

    /* access modifiers changed from: private */
    public void ga(int i10, c cVar) {
        cVar.getClass();
        L9();
        this.entries_.set(i10, cVar);
    }

    public int L4() {
        return this.entries_.size();
    }

    public d N9(int i10) {
        return this.entries_.get(i10);
    }

    public List<? extends d> O9() {
        return this.entries_;
    }

    public List<c> X5() {
        return this.entries_;
    }

    public c j8(int i10) {
        return this.entries_.get(i10);
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15539a[methodToInvoke.ordinal()]) {
            case 1:
                return new j2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"entries_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<j2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (j2.class) {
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
