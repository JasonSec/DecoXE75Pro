package com.google.android.icing.proto;

import com.google.android.icing.proto.v2;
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

public final class p1 extends GeneratedMessageLite<p1, b> implements q1 {
    public static final int DEBUG_INFO_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final p1 DEFAULT_INSTANCE;
    public static final int NUM_PER_PAGE_FIELD_NUMBER = 1;
    private static volatile o2<p1> PARSER = null;
    public static final int RESULT_GROUPINGS_FIELD_NUMBER = 5;
    public static final int SNIPPET_SPEC_FIELD_NUMBER = 3;
    public static final int TYPE_PROPERTY_MASKS_FIELD_NUMBER = 4;
    private int bitField0_;
    private boolean debugInfo_;
    private int numPerPage_ = 10;
    private h1.k<c> resultGroupings_ = GeneratedMessageLite.F8();
    private e snippetSpec_;
    private h1.k<v2> typePropertyMasks_ = GeneratedMessageLite.F8();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15546a;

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
                f15546a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15546a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15546a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15546a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15546a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15546a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15546a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.p1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<p1, b> implements q1 {
        private b() {
            super(p1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(int i10, v2.b bVar) {
            U8();
            ((p1) this.f15608b).Qa(i10, bVar);
            return this;
        }

        public b B9(int i10, v2 v2Var) {
            U8();
            ((p1) this.f15608b).Ra(i10, v2Var);
            return this;
        }

        public int F4() {
            return ((p1) this.f15608b).F4();
        }

        public e G7() {
            return ((p1) this.f15608b).G7();
        }

        public v2 H0(int i10) {
            return ((p1) this.f15608b).H0(i10);
        }

        public c H7(int i10) {
            return ((p1) this.f15608b).H7(i10);
        }

        public List<v2> U0() {
            return Collections.unmodifiableList(((p1) this.f15608b).U0());
        }

        public boolean Y0() {
            return ((p1) this.f15608b).Y0();
        }

        public boolean a0() {
            return ((p1) this.f15608b).a0();
        }

        public b c9(Iterable<? extends c> iterable) {
            U8();
            ((p1) this.f15608b).W9(iterable);
            return this;
        }

        public b d9(Iterable<? extends v2> iterable) {
            U8();
            ((p1) this.f15608b).X9(iterable);
            return this;
        }

        public List<c> e2() {
            return Collections.unmodifiableList(((p1) this.f15608b).e2());
        }

        public b e9(int i10, c.a aVar) {
            U8();
            ((p1) this.f15608b).Y9(i10, aVar);
            return this;
        }

        public b f9(int i10, c cVar) {
            U8();
            ((p1) this.f15608b).Z9(i10, cVar);
            return this;
        }

        public b g9(c.a aVar) {
            U8();
            ((p1) this.f15608b).aa(aVar);
            return this;
        }

        public b h9(c cVar) {
            U8();
            ((p1) this.f15608b).ba(cVar);
            return this;
        }

        public b i9(int i10, v2.b bVar) {
            U8();
            ((p1) this.f15608b).ca(i10, bVar);
            return this;
        }

        public int j0() {
            return ((p1) this.f15608b).j0();
        }

        public boolean j6() {
            return ((p1) this.f15608b).j6();
        }

        public b j9(int i10, v2 v2Var) {
            U8();
            ((p1) this.f15608b).da(i10, v2Var);
            return this;
        }

        public int k6() {
            return ((p1) this.f15608b).k6();
        }

        public b k9(v2.b bVar) {
            U8();
            ((p1) this.f15608b).ea(bVar);
            return this;
        }

        public b l9(v2 v2Var) {
            U8();
            ((p1) this.f15608b).fa(v2Var);
            return this;
        }

        public b m9() {
            U8();
            ((p1) this.f15608b).ga();
            return this;
        }

        public b n9() {
            U8();
            ((p1) this.f15608b).ha();
            return this;
        }

        public b o9() {
            U8();
            ((p1) this.f15608b).ia();
            return this;
        }

        public b p9() {
            U8();
            ((p1) this.f15608b).ja();
            return this;
        }

        public b q9() {
            U8();
            ((p1) this.f15608b).ka();
            return this;
        }

        public b r9(e eVar) {
            U8();
            ((p1) this.f15608b).sa(eVar);
            return this;
        }

        public b s9(int i10) {
            U8();
            ((p1) this.f15608b).Ia(i10);
            return this;
        }

        public b t9(int i10) {
            U8();
            ((p1) this.f15608b).Ja(i10);
            return this;
        }

        public boolean u5() {
            return ((p1) this.f15608b).u5();
        }

        public b u9(boolean z10) {
            U8();
            ((p1) this.f15608b).Ka(z10);
            return this;
        }

        public b v9(int i10) {
            U8();
            ((p1) this.f15608b).La(i10);
            return this;
        }

        public b w9(int i10, c.a aVar) {
            U8();
            ((p1) this.f15608b).Ma(i10, aVar);
            return this;
        }

        public b x9(int i10, c cVar) {
            U8();
            ((p1) this.f15608b).Na(i10, cVar);
            return this;
        }

        public b y9(e.a aVar) {
            U8();
            ((p1) this.f15608b).Oa(aVar);
            return this;
        }

        public b z9(e eVar) {
            U8();
            ((p1) this.f15608b).Pa(eVar);
            return this;
        }
    }

    public static final class c extends GeneratedMessageLite<c, a> implements d {
        /* access modifiers changed from: private */
        public static final c DEFAULT_INSTANCE;
        public static final int MAX_RESULTS_FIELD_NUMBER = 2;
        public static final int NAMESPACES_FIELD_NUMBER = 1;
        private static volatile o2<c> PARSER;
        private int bitField0_;
        private int maxResults_;
        private h1.k<String> namespaces_ = GeneratedMessageLite.F8();

        public static final class a extends GeneratedMessageLite.b<c, a> implements d {
            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public String C0(int i10) {
                return ((c) this.f15608b).C0(i10);
            }

            public List<String> S() {
                return Collections.unmodifiableList(((c) this.f15608b).S());
            }

            public a c9(Iterable<String> iterable) {
                U8();
                ((c) this.f15608b).D9(iterable);
                return this;
            }

            public a d9(String str) {
                U8();
                ((c) this.f15608b).E9(str);
                return this;
            }

            public a e9(ByteString byteString) {
                U8();
                ((c) this.f15608b).F9(byteString);
                return this;
            }

            public a f9() {
                U8();
                ((c) this.f15608b).G9();
                return this;
            }

            public int g5() {
                return ((c) this.f15608b).g5();
            }

            public a g9() {
                U8();
                ((c) this.f15608b).H9();
                return this;
            }

            public a h9(int i10) {
                U8();
                ((c) this.f15608b).Z9(i10);
                return this;
            }

            public a i9(int i10, String str) {
                U8();
                ((c) this.f15608b).aa(i10, str);
                return this;
            }

            public boolean s8() {
                return ((c) this.f15608b).s8();
            }

            public ByteString v0(int i10) {
                return ((c) this.f15608b).v0(i10);
            }

            public int w0() {
                return ((c) this.f15608b).w0();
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
        public void D9(Iterable<String> iterable) {
            I9();
            com.google.android.icing.protobuf.a.b0(iterable, this.namespaces_);
        }

        /* access modifiers changed from: private */
        public void E9(String str) {
            str.getClass();
            I9();
            this.namespaces_.add(str);
        }

        /* access modifiers changed from: private */
        public void F9(ByteString byteString) {
            byteString.getClass();
            I9();
            this.namespaces_.add(byteString.toStringUtf8());
        }

        /* access modifiers changed from: private */
        public void G9() {
            this.bitField0_ &= -2;
            this.maxResults_ = 0;
        }

        /* access modifiers changed from: private */
        public void H9() {
            this.namespaces_ = GeneratedMessageLite.F8();
        }

        private void I9() {
            if (!this.namespaces_.F()) {
                this.namespaces_ = GeneratedMessageLite.V8(this.namespaces_);
            }
        }

        public static c J9() {
            return DEFAULT_INSTANCE;
        }

        public static a K9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a L9(c cVar) {
            return (a) DEFAULT_INSTANCE.N7(cVar);
        }

        public static c M9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        public static c N9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c O9(ByteString byteString) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static c P9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static c Q9(w wVar) throws IOException {
            return (c) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static c R9(w wVar, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static c S9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static c T9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c U9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static c V9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static c W9(byte[] bArr) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static c X9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<c> Y9() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void Z9(int i10) {
            this.bitField0_ |= 1;
            this.maxResults_ = i10;
        }

        /* access modifiers changed from: private */
        public void aa(int i10, String str) {
            str.getClass();
            I9();
            this.namespaces_.set(i10, str);
        }

        public String C0(int i10) {
            return this.namespaces_.get(i10);
        }

        public List<String> S() {
            return this.namespaces_;
        }

        public int g5() {
            return this.maxResults_;
        }

        public boolean s8() {
            return (this.bitField0_ & 1) != 0;
        }

        public ByteString v0(int i10) {
            return ByteString.copyFromUtf8(this.namespaces_.get(i10));
        }

        public int w0() {
            return this.namespaces_.size();
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15546a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002\u0004\u0000", new Object[]{"bitField0_", "namespaces_", "maxResults_"});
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
        String C0(int i10);

        List<String> S();

        int g5();

        boolean s8();

        ByteString v0(int i10);

        int w0();
    }

    public static final class e extends GeneratedMessageLite<e, a> implements f {
        /* access modifiers changed from: private */
        public static final e DEFAULT_INSTANCE;
        public static final int MAX_WINDOW_BYTES_FIELD_NUMBER = 3;
        public static final int NUM_MATCHES_PER_PROPERTY_FIELD_NUMBER = 2;
        public static final int NUM_TO_SNIPPET_FIELD_NUMBER = 1;
        private static volatile o2<e> PARSER;
        private int bitField0_;
        private int maxWindowBytes_;
        private int numMatchesPerProperty_;
        private int numToSnippet_;

        public static final class a extends GeneratedMessageLite.b<e, a> implements f {
            private a() {
                super(e.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public boolean I6() {
                return ((e) this.f15608b).I6();
            }

            public boolean M7() {
                return ((e) this.f15608b).M7();
            }

            public int P5() {
                return ((e) this.f15608b).P5();
            }

            public a c9() {
                U8();
                ((e) this.f15608b).C9();
                return this;
            }

            public a d9() {
                U8();
                ((e) this.f15608b).D9();
                return this;
            }

            public a e9() {
                U8();
                ((e) this.f15608b).E9();
                return this;
            }

            public a f9(int i10) {
                U8();
                ((e) this.f15608b).V9(i10);
                return this;
            }

            public a g9(int i10) {
                U8();
                ((e) this.f15608b).W9(i10);
                return this;
            }

            public a h9(int i10) {
                U8();
                ((e) this.f15608b).X9(i10);
                return this;
            }

            public boolean p2() {
                return ((e) this.f15608b).p2();
            }

            public int p4() {
                return ((e) this.f15608b).p4();
            }

            public int u3() {
                return ((e) this.f15608b).u3();
            }
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            GeneratedMessageLite.t9(e.class, eVar);
        }

        private e() {
        }

        /* access modifiers changed from: private */
        public void C9() {
            this.bitField0_ &= -5;
            this.maxWindowBytes_ = 0;
        }

        /* access modifiers changed from: private */
        public void D9() {
            this.bitField0_ &= -3;
            this.numMatchesPerProperty_ = 0;
        }

        /* access modifiers changed from: private */
        public void E9() {
            this.bitField0_ &= -2;
            this.numToSnippet_ = 0;
        }

        public static e F9() {
            return DEFAULT_INSTANCE;
        }

        public static a G9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a H9(e eVar) {
            return (a) DEFAULT_INSTANCE.N7(eVar);
        }

        public static e I9(InputStream inputStream) throws IOException {
            return (e) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        public static e J9(InputStream inputStream, o0 o0Var) throws IOException {
            return (e) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static e K9(ByteString byteString) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static e L9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static e M9(w wVar) throws IOException {
            return (e) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static e N9(w wVar, o0 o0Var) throws IOException {
            return (e) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static e O9(InputStream inputStream) throws IOException {
            return (e) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static e P9(InputStream inputStream, o0 o0Var) throws IOException {
            return (e) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static e Q9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static e R9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static e S9(byte[] bArr) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static e T9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<e> U9() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void V9(int i10) {
            this.bitField0_ |= 4;
            this.maxWindowBytes_ = i10;
        }

        /* access modifiers changed from: private */
        public void W9(int i10) {
            this.bitField0_ |= 2;
            this.numMatchesPerProperty_ = i10;
        }

        /* access modifiers changed from: private */
        public void X9(int i10) {
            this.bitField0_ |= 1;
            this.numToSnippet_ = i10;
        }

        public boolean I6() {
            return (this.bitField0_ & 4) != 0;
        }

        public boolean M7() {
            return (this.bitField0_ & 2) != 0;
        }

        public int P5() {
            return this.numMatchesPerProperty_;
        }

        public boolean p2() {
            return (this.bitField0_ & 1) != 0;
        }

        public int p4() {
            return this.maxWindowBytes_;
        }

        public int u3() {
            return this.numToSnippet_;
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15546a[methodToInvoke.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"bitField0_", "numToSnippet_", "numMatchesPerProperty_", "maxWindowBytes_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<e> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (e.class) {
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

    public interface f extends z1 {
        boolean I6();

        boolean M7();

        int P5();

        boolean p2();

        int p4();

        int u3();
    }

    static {
        p1 p1Var = new p1();
        DEFAULT_INSTANCE = p1Var;
        GeneratedMessageLite.t9(p1.class, p1Var);
    }

    private p1() {
    }

    public static p1 Aa(w wVar, o0 o0Var) throws IOException {
        return (p1) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static p1 Ba(InputStream inputStream) throws IOException {
        return (p1) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static p1 Ca(InputStream inputStream, o0 o0Var) throws IOException {
        return (p1) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static p1 Da(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (p1) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static p1 Ea(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (p1) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static p1 Fa(byte[] bArr) throws InvalidProtocolBufferException {
        return (p1) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static p1 Ga(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (p1) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<p1> Ha() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Ia(int i10) {
        la();
        this.resultGroupings_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Ja(int i10) {
        ma();
        this.typePropertyMasks_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Ka(boolean z10) {
        this.bitField0_ |= 2;
        this.debugInfo_ = z10;
    }

    /* access modifiers changed from: private */
    public void La(int i10) {
        this.bitField0_ |= 1;
        this.numPerPage_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ma(int i10, c.a aVar) {
        la();
        this.resultGroupings_.set(i10, (c) aVar.c());
    }

    /* access modifiers changed from: private */
    public void Na(int i10, c cVar) {
        cVar.getClass();
        la();
        this.resultGroupings_.set(i10, cVar);
    }

    /* access modifiers changed from: private */
    public void Oa(e.a aVar) {
        this.snippetSpec_ = (e) aVar.c();
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void Pa(e eVar) {
        eVar.getClass();
        this.snippetSpec_ = eVar;
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void Qa(int i10, v2.b bVar) {
        ma();
        this.typePropertyMasks_.set(i10, (v2) bVar.c());
    }

    /* access modifiers changed from: private */
    public void Ra(int i10, v2 v2Var) {
        v2Var.getClass();
        ma();
        this.typePropertyMasks_.set(i10, v2Var);
    }

    /* access modifiers changed from: private */
    public void W9(Iterable<? extends c> iterable) {
        la();
        com.google.android.icing.protobuf.a.b0(iterable, this.resultGroupings_);
    }

    /* access modifiers changed from: private */
    public void X9(Iterable<? extends v2> iterable) {
        ma();
        com.google.android.icing.protobuf.a.b0(iterable, this.typePropertyMasks_);
    }

    /* access modifiers changed from: private */
    public void Y9(int i10, c.a aVar) {
        la();
        this.resultGroupings_.add(i10, (c) aVar.c());
    }

    /* access modifiers changed from: private */
    public void Z9(int i10, c cVar) {
        cVar.getClass();
        la();
        this.resultGroupings_.add(i10, cVar);
    }

    /* access modifiers changed from: private */
    public void aa(c.a aVar) {
        la();
        this.resultGroupings_.add((c) aVar.c());
    }

    /* access modifiers changed from: private */
    public void ba(c cVar) {
        cVar.getClass();
        la();
        this.resultGroupings_.add(cVar);
    }

    /* access modifiers changed from: private */
    public void ca(int i10, v2.b bVar) {
        ma();
        this.typePropertyMasks_.add(i10, (v2) bVar.c());
    }

    /* access modifiers changed from: private */
    public void da(int i10, v2 v2Var) {
        v2Var.getClass();
        ma();
        this.typePropertyMasks_.add(i10, v2Var);
    }

    /* access modifiers changed from: private */
    public void ea(v2.b bVar) {
        ma();
        this.typePropertyMasks_.add((v2) bVar.c());
    }

    /* access modifiers changed from: private */
    public void fa(v2 v2Var) {
        v2Var.getClass();
        ma();
        this.typePropertyMasks_.add(v2Var);
    }

    /* access modifiers changed from: private */
    public void ga() {
        this.bitField0_ &= -3;
        this.debugInfo_ = false;
    }

    /* access modifiers changed from: private */
    public void ha() {
        this.bitField0_ &= -2;
        this.numPerPage_ = 10;
    }

    /* access modifiers changed from: private */
    public void ia() {
        this.resultGroupings_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ja() {
        this.snippetSpec_ = null;
        this.bitField0_ &= -5;
    }

    /* access modifiers changed from: private */
    public void ka() {
        this.typePropertyMasks_ = GeneratedMessageLite.F8();
    }

    private void la() {
        if (!this.resultGroupings_.F()) {
            this.resultGroupings_ = GeneratedMessageLite.V8(this.resultGroupings_);
        }
    }

    private void ma() {
        if (!this.typePropertyMasks_.F()) {
            this.typePropertyMasks_ = GeneratedMessageLite.V8(this.typePropertyMasks_);
        }
    }

    public static p1 na() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void sa(e eVar) {
        eVar.getClass();
        e eVar2 = this.snippetSpec_;
        if (!(eVar2 == null || eVar2 == e.F9())) {
            eVar = (e) ((e.a) e.H9(this.snippetSpec_).Y8(eVar)).x0();
        }
        this.snippetSpec_ = eVar;
        this.bitField0_ |= 4;
    }

    public static b ta() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b ua(p1 p1Var) {
        return (b) DEFAULT_INSTANCE.N7(p1Var);
    }

    public static p1 va(InputStream inputStream) throws IOException {
        return (p1) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static p1 wa(InputStream inputStream, o0 o0Var) throws IOException {
        return (p1) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static p1 xa(ByteString byteString) throws InvalidProtocolBufferException {
        return (p1) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static p1 ya(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (p1) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static p1 za(w wVar) throws IOException {
        return (p1) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public int F4() {
        return this.numPerPage_;
    }

    public e G7() {
        e eVar = this.snippetSpec_;
        return eVar == null ? e.F9() : eVar;
    }

    public v2 H0(int i10) {
        return this.typePropertyMasks_.get(i10);
    }

    public c H7(int i10) {
        return this.resultGroupings_.get(i10);
    }

    public List<v2> U0() {
        return this.typePropertyMasks_;
    }

    public boolean Y0() {
        return this.debugInfo_;
    }

    public boolean a0() {
        return (this.bitField0_ & 2) != 0;
    }

    public List<c> e2() {
        return this.resultGroupings_;
    }

    public int j0() {
        return this.typePropertyMasks_.size();
    }

    public boolean j6() {
        return (this.bitField0_ & 4) != 0;
    }

    public int k6() {
        return this.resultGroupings_.size();
    }

    public d oa(int i10) {
        return this.resultGroupings_.get(i10);
    }

    public List<? extends d> pa() {
        return this.resultGroupings_;
    }

    public w2 qa(int i10) {
        return this.typePropertyMasks_.get(i10);
    }

    public List<? extends w2> ra() {
        return this.typePropertyMasks_;
    }

    public boolean u5() {
        return (this.bitField0_ & 1) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15546a[methodToInvoke.ordinal()]) {
            case 1:
                return new p1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0004\u0000\u0002\u0007\u0001\u0003\t\u0002\u0004\u001b\u0005\u001b", new Object[]{"bitField0_", "numPerPage_", "debugInfo_", "snippetSpec_", "typePropertyMasks_", v2.class, "resultGroupings_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<p1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (p1.class) {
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
