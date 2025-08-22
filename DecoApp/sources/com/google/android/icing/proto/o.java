package com.google.android.icing.proto;

import com.google.android.icing.proto.c1;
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

public final class o extends GeneratedMessageLite<o, b> implements p {
    public static final int CREATION_TIMESTAMP_MS_FIELD_NUMBER = 4;
    /* access modifiers changed from: private */
    public static final o DEFAULT_INSTANCE;
    public static final int INTERNAL_FIELDS_FIELD_NUMBER = 9;
    public static final int NAMESPACE_FIELD_NUMBER = 1;
    private static volatile o2<o> PARSER = null;
    public static final int PROPERTIES_FIELD_NUMBER = 5;
    public static final int SCHEMA_FIELD_NUMBER = 3;
    public static final int SCORE_FIELD_NUMBER = 7;
    public static final int TTL_MS_FIELD_NUMBER = 8;
    public static final int URI_FIELD_NUMBER = 2;
    private int bitField0_;
    private long creationTimestampMs_;
    private c internalFields_;
    private String namespace_ = "";
    private h1.k<c1> properties_ = GeneratedMessageLite.F8();
    private String schema_ = "";
    private int score_;
    private long ttlMs_;
    private String uri_ = "";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15544a;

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
                f15544a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15544a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15544a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15544a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15544a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15544a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15544a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.o.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<o, b> implements p {
        private b() {
            super(o.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(int i10) {
            U8();
            ((o) this.f15608b).Pa(i10);
            return this;
        }

        public b B9(long j10) {
            U8();
            ((o) this.f15608b).Qa(j10);
            return this;
        }

        public b C9(String str) {
            U8();
            ((o) this.f15608b).Ra(str);
            return this;
        }

        public ByteString D1() {
            return ((o) this.f15608b).D1();
        }

        public b D9(ByteString byteString) {
            U8();
            ((o) this.f15608b).Sa(byteString);
            return this;
        }

        public c E6() {
            return ((o) this.f15608b).E6();
        }

        public boolean H5() {
            return ((o) this.f15608b).H5();
        }

        public long L2() {
            return ((o) this.f15608b).L2();
        }

        public c1 M0(int i10) {
            return ((o) this.f15608b).M0(i10);
        }

        public List<c1> R1() {
            return Collections.unmodifiableList(((o) this.f15608b).R1());
        }

        public boolean S0() {
            return ((o) this.f15608b).S0();
        }

        public boolean S2() {
            return ((o) this.f15608b).S2();
        }

        public String U() {
            return ((o) this.f15608b).U();
        }

        public boolean W1() {
            return ((o) this.f15608b).W1();
        }

        public long Z1() {
            return ((o) this.f15608b).Z1();
        }

        public ByteString c7() {
            return ((o) this.f15608b).c7();
        }

        public b c9(Iterable<? extends c1> iterable) {
            U8();
            ((o) this.f15608b).Y9(iterable);
            return this;
        }

        public ByteString d7() {
            return ((o) this.f15608b).d7();
        }

        public b d9(int i10, c1.b bVar) {
            U8();
            ((o) this.f15608b).Z9(i10, bVar);
            return this;
        }

        public boolean e3() {
            return ((o) this.f15608b).e3();
        }

        public b e9(int i10, c1 c1Var) {
            U8();
            ((o) this.f15608b).aa(i10, c1Var);
            return this;
        }

        public b f9(c1.b bVar) {
            U8();
            ((o) this.f15608b).ba(bVar);
            return this;
        }

        public b g9(c1 c1Var) {
            U8();
            ((o) this.f15608b).ca(c1Var);
            return this;
        }

        public String getSchema() {
            return ((o) this.f15608b).getSchema();
        }

        public String getUri() {
            return ((o) this.f15608b).getUri();
        }

        public b h9() {
            U8();
            ((o) this.f15608b).da();
            return this;
        }

        public b i9() {
            U8();
            ((o) this.f15608b).ea();
            return this;
        }

        public b j9() {
            U8();
            ((o) this.f15608b).fa();
            return this;
        }

        public b k9() {
            U8();
            ((o) this.f15608b).ga();
            return this;
        }

        public b l9() {
            U8();
            ((o) this.f15608b).ha();
            return this;
        }

        public int m1() {
            return ((o) this.f15608b).m1();
        }

        public b m9() {
            U8();
            ((o) this.f15608b).ia();
            return this;
        }

        public b n9() {
            U8();
            ((o) this.f15608b).ja();
            return this;
        }

        public b o9() {
            U8();
            ((o) this.f15608b).ka();
            return this;
        }

        public b p9(c cVar) {
            U8();
            ((o) this.f15608b).pa(cVar);
            return this;
        }

        public b q9(int i10) {
            U8();
            ((o) this.f15608b).Fa(i10);
            return this;
        }

        public int r0() {
            return ((o) this.f15608b).r0();
        }

        public b r9(long j10) {
            U8();
            ((o) this.f15608b).Ga(j10);
            return this;
        }

        public b s9(c.a aVar) {
            U8();
            ((o) this.f15608b).Ha(aVar);
            return this;
        }

        public b t9(c cVar) {
            U8();
            ((o) this.f15608b).Ia(cVar);
            return this;
        }

        public b u9(String str) {
            U8();
            ((o) this.f15608b).Ja(str);
            return this;
        }

        public b v9(ByteString byteString) {
            U8();
            ((o) this.f15608b).Ka(byteString);
            return this;
        }

        public boolean w1() {
            return ((o) this.f15608b).w1();
        }

        public b w9(int i10, c1.b bVar) {
            U8();
            ((o) this.f15608b).La(i10, bVar);
            return this;
        }

        public boolean x1() {
            return ((o) this.f15608b).x1();
        }

        public b x9(int i10, c1 c1Var) {
            U8();
            ((o) this.f15608b).Ma(i10, c1Var);
            return this;
        }

        public b y9(String str) {
            U8();
            ((o) this.f15608b).Na(str);
            return this;
        }

        public b z9(ByteString byteString) {
            U8();
            ((o) this.f15608b).Oa(byteString);
            return this;
        }
    }

    public static final class c extends GeneratedMessageLite<c, a> implements d {
        /* access modifiers changed from: private */
        public static final c DEFAULT_INSTANCE;
        public static final int LENGTH_IN_TOKENS_FIELD_NUMBER = 1;
        private static volatile o2<c> PARSER;
        private int bitField0_;
        private int lengthInTokens_;

        public static final class a extends GeneratedMessageLite.b<c, a> implements d {
            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public a c9() {
                U8();
                ((c) this.f15608b).y9();
                return this;
            }

            public a d9(int i10) {
                U8();
                ((c) this.f15608b).P9(i10);
                return this;
            }

            public int t7() {
                return ((c) this.f15608b).t7();
            }

            public boolean x3() {
                return ((c) this.f15608b).x3();
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.t9(c.class, cVar);
        }

        private c() {
        }

        public static a A9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a B9(c cVar) {
            return (a) DEFAULT_INSTANCE.N7(cVar);
        }

        public static c C9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        public static c D9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c E9(ByteString byteString) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static c F9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static c G9(w wVar) throws IOException {
            return (c) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static c H9(w wVar, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static c I9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static c J9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c K9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static c L9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static c M9(byte[] bArr) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static c N9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<c> O9() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void P9(int i10) {
            this.bitField0_ |= 1;
            this.lengthInTokens_ = i10;
        }

        /* access modifiers changed from: private */
        public void y9() {
            this.bitField0_ &= -2;
            this.lengthInTokens_ = 0;
        }

        public static c z9() {
            return DEFAULT_INSTANCE;
        }

        public int t7() {
            return this.lengthInTokens_;
        }

        public boolean x3() {
            return (this.bitField0_ & 1) != 0;
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15544a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"bitField0_", "lengthInTokens_"});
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
        int t7();

        boolean x3();
    }

    static {
        o oVar = new o();
        DEFAULT_INSTANCE = oVar;
        GeneratedMessageLite.t9(o.class, oVar);
    }

    private o() {
    }

    public static o Aa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (o) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static o Ba(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (o) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static o Ca(byte[] bArr) throws InvalidProtocolBufferException {
        return (o) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static o Da(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (o) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<o> Ea() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Fa(int i10) {
        la();
        this.properties_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Ga(long j10) {
        this.bitField0_ |= 8;
        this.creationTimestampMs_ = j10;
    }

    /* access modifiers changed from: private */
    public void Ha(c.a aVar) {
        this.internalFields_ = (c) aVar.c();
        this.bitField0_ |= 64;
    }

    /* access modifiers changed from: private */
    public void Ia(c cVar) {
        cVar.getClass();
        this.internalFields_ = cVar;
        this.bitField0_ |= 64;
    }

    /* access modifiers changed from: private */
    public void Ja(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.namespace_ = str;
    }

    /* access modifiers changed from: private */
    public void Ka(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.namespace_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void La(int i10, c1.b bVar) {
        la();
        this.properties_.set(i10, (c1) bVar.c());
    }

    /* access modifiers changed from: private */
    public void Ma(int i10, c1 c1Var) {
        c1Var.getClass();
        la();
        this.properties_.set(i10, c1Var);
    }

    /* access modifiers changed from: private */
    public void Na(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.schema_ = str;
    }

    /* access modifiers changed from: private */
    public void Oa(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 4;
        this.schema_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Pa(int i10) {
        this.bitField0_ |= 16;
        this.score_ = i10;
    }

    /* access modifiers changed from: private */
    public void Qa(long j10) {
        this.bitField0_ |= 32;
        this.ttlMs_ = j10;
    }

    /* access modifiers changed from: private */
    public void Ra(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.uri_ = str;
    }

    /* access modifiers changed from: private */
    public void Sa(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 2;
        this.uri_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Y9(Iterable<? extends c1> iterable) {
        la();
        com.google.android.icing.protobuf.a.b0(iterable, this.properties_);
    }

    /* access modifiers changed from: private */
    public void Z9(int i10, c1.b bVar) {
        la();
        this.properties_.add(i10, (c1) bVar.c());
    }

    /* access modifiers changed from: private */
    public void aa(int i10, c1 c1Var) {
        c1Var.getClass();
        la();
        this.properties_.add(i10, c1Var);
    }

    /* access modifiers changed from: private */
    public void ba(c1.b bVar) {
        la();
        this.properties_.add((c1) bVar.c());
    }

    /* access modifiers changed from: private */
    public void ca(c1 c1Var) {
        c1Var.getClass();
        la();
        this.properties_.add(c1Var);
    }

    /* access modifiers changed from: private */
    public void da() {
        this.bitField0_ &= -9;
        this.creationTimestampMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void ea() {
        this.internalFields_ = null;
        this.bitField0_ &= -65;
    }

    /* access modifiers changed from: private */
    public void fa() {
        this.bitField0_ &= -2;
        this.namespace_ = ma().U();
    }

    /* access modifiers changed from: private */
    public void ga() {
        this.properties_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ha() {
        this.bitField0_ &= -5;
        this.schema_ = ma().getSchema();
    }

    /* access modifiers changed from: private */
    public void ia() {
        this.bitField0_ &= -17;
        this.score_ = 0;
    }

    /* access modifiers changed from: private */
    public void ja() {
        this.bitField0_ &= -33;
        this.ttlMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void ka() {
        this.bitField0_ &= -3;
        this.uri_ = ma().getUri();
    }

    private void la() {
        if (!this.properties_.F()) {
            this.properties_ = GeneratedMessageLite.V8(this.properties_);
        }
    }

    public static o ma() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void pa(c cVar) {
        cVar.getClass();
        c cVar2 = this.internalFields_;
        if (!(cVar2 == null || cVar2 == c.z9())) {
            cVar = (c) ((c.a) c.B9(this.internalFields_).Y8(cVar)).x0();
        }
        this.internalFields_ = cVar;
        this.bitField0_ |= 64;
    }

    public static b qa() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b ra(o oVar) {
        return (b) DEFAULT_INSTANCE.N7(oVar);
    }

    public static o sa(InputStream inputStream) throws IOException {
        return (o) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static o ta(InputStream inputStream, o0 o0Var) throws IOException {
        return (o) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static o ua(ByteString byteString) throws InvalidProtocolBufferException {
        return (o) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static o va(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (o) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static o wa(w wVar) throws IOException {
        return (o) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static o xa(w wVar, o0 o0Var) throws IOException {
        return (o) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static o ya(InputStream inputStream) throws IOException {
        return (o) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static o za(InputStream inputStream, o0 o0Var) throws IOException {
        return (o) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public ByteString D1() {
        return ByteString.copyFromUtf8(this.namespace_);
    }

    public c E6() {
        c cVar = this.internalFields_;
        return cVar == null ? c.z9() : cVar;
    }

    public boolean H5() {
        return (this.bitField0_ & 8) != 0;
    }

    public long L2() {
        return this.ttlMs_;
    }

    public c1 M0(int i10) {
        return this.properties_.get(i10);
    }

    public List<c1> R1() {
        return this.properties_;
    }

    public boolean S0() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean S2() {
        return (this.bitField0_ & 64) != 0;
    }

    public String U() {
        return this.namespace_;
    }

    public boolean W1() {
        return (this.bitField0_ & 2) != 0;
    }

    public long Z1() {
        return this.creationTimestampMs_;
    }

    public ByteString c7() {
        return ByteString.copyFromUtf8(this.uri_);
    }

    public ByteString d7() {
        return ByteString.copyFromUtf8(this.schema_);
    }

    public boolean e3() {
        return (this.bitField0_ & 32) != 0;
    }

    public String getSchema() {
        return this.schema_;
    }

    public String getUri() {
        return this.uri_;
    }

    public int m1() {
        return this.properties_.size();
    }

    public d1 na(int i10) {
        return this.properties_.get(i10);
    }

    public List<? extends d1> oa() {
        return this.properties_;
    }

    public int r0() {
        return this.score_;
    }

    public boolean w1() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean x1() {
        return (this.bitField0_ & 1) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15544a[methodToInvoke.ordinal()]) {
            case 1:
                return new o();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0000\u0001\u0000\u0001\b\u0000\u0002\b\u0001\u0003\b\u0002\u0004\u0002\u0003\u0005\u001b\u0007\u0004\u0004\b\u0002\u0005\t\t\u0006", new Object[]{"bitField0_", "namespace_", "uri_", "schema_", "creationTimestampMs_", "properties_", c1.class, "score_", "ttlMs_", "internalFields_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<o> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (o.class) {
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
