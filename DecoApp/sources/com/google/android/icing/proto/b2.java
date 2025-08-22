package com.google.android.icing.proto;

import com.google.android.icing.proto.StatusProto;
import com.google.android.icing.proto.i1;
import com.google.android.icing.proto.j2;
import com.google.android.icing.proto.o;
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

public final class b2 extends GeneratedMessageLite<b2, b> implements c2 {
    public static final int DEBUG_INFO_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final b2 DEFAULT_INSTANCE;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 4;
    private static volatile o2<b2> PARSER = null;
    public static final int QUERY_STATS_FIELD_NUMBER = 5;
    public static final int RESULTS_FIELD_NUMBER = 2;
    public static final int STATUS_FIELD_NUMBER = 1;
    private int bitField0_;
    private c debugInfo_;
    private long nextPageToken_;
    private i1 queryStats_;
    private h1.k<e> results_ = GeneratedMessageLite.F8();
    private StatusProto status_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15523a;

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
                f15523a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15523a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15523a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15523a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15523a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15523a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15523a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.b2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<b2, b> implements c2 {
        private b() {
            super(b2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public i1 A2() {
            return ((b2) this.f15608b).A2();
        }

        public e E5(int i10) {
            return ((b2) this.f15608b).E5(i10);
        }

        public boolean N5() {
            return ((b2) this.f15608b).N5();
        }

        public long N6() {
            return ((b2) this.f15608b).N6();
        }

        public int O2() {
            return ((b2) this.f15608b).O2();
        }

        public c Y0() {
            return ((b2) this.f15608b).Y0();
        }

        public boolean a() {
            return ((b2) this.f15608b).a();
        }

        public boolean a0() {
            return ((b2) this.f15608b).a0();
        }

        public List<e> a2() {
            return Collections.unmodifiableList(((b2) this.f15608b).a2());
        }

        public boolean a4() {
            return ((b2) this.f15608b).a4();
        }

        public b c9(Iterable<? extends e> iterable) {
            U8();
            ((b2) this.f15608b).T9(iterable);
            return this;
        }

        public b d9(int i10, e.a aVar) {
            U8();
            ((b2) this.f15608b).U9(i10, aVar);
            return this;
        }

        public b e9(int i10, e eVar) {
            U8();
            ((b2) this.f15608b).V9(i10, eVar);
            return this;
        }

        public b f9(e.a aVar) {
            U8();
            ((b2) this.f15608b).W9(aVar);
            return this;
        }

        public b g9(e eVar) {
            U8();
            ((b2) this.f15608b).X9(eVar);
            return this;
        }

        public StatusProto getStatus() {
            return ((b2) this.f15608b).getStatus();
        }

        public b h9() {
            U8();
            ((b2) this.f15608b).Y9();
            return this;
        }

        public b i9() {
            U8();
            ((b2) this.f15608b).Z9();
            return this;
        }

        public b j9() {
            U8();
            ((b2) this.f15608b).aa();
            return this;
        }

        public b k9() {
            U8();
            ((b2) this.f15608b).ba();
            return this;
        }

        public b l9() {
            U8();
            ((b2) this.f15608b).ca();
            return this;
        }

        public b m9(c cVar) {
            U8();
            ((b2) this.f15608b).ha(cVar);
            return this;
        }

        public b n9(i1 i1Var) {
            U8();
            ((b2) this.f15608b).ia(i1Var);
            return this;
        }

        public b o9(StatusProto statusProto) {
            U8();
            ((b2) this.f15608b).ja(statusProto);
            return this;
        }

        public b p9(int i10) {
            U8();
            ((b2) this.f15608b).za(i10);
            return this;
        }

        public b q9(c.a aVar) {
            U8();
            ((b2) this.f15608b).Aa(aVar);
            return this;
        }

        public b r9(c cVar) {
            U8();
            ((b2) this.f15608b).Ba(cVar);
            return this;
        }

        public b s9(long j10) {
            U8();
            ((b2) this.f15608b).Ca(j10);
            return this;
        }

        public b t9(i1.b bVar) {
            U8();
            ((b2) this.f15608b).Da(bVar);
            return this;
        }

        public b u9(i1 i1Var) {
            U8();
            ((b2) this.f15608b).Ea(i1Var);
            return this;
        }

        public b v9(int i10, e.a aVar) {
            U8();
            ((b2) this.f15608b).Fa(i10, aVar);
            return this;
        }

        public b w9(int i10, e eVar) {
            U8();
            ((b2) this.f15608b).Ga(i10, eVar);
            return this;
        }

        public b x9(StatusProto.b bVar) {
            U8();
            ((b2) this.f15608b).Ha(bVar);
            return this;
        }

        public b y9(StatusProto statusProto) {
            U8();
            ((b2) this.f15608b).Ia(statusProto);
            return this;
        }
    }

    public static final class c extends GeneratedMessageLite<c, a> implements d {
        /* access modifiers changed from: private */
        public static final c DEFAULT_INSTANCE;
        public static final int EXECUTED_QUERY_FIELD_NUMBER = 3;
        private static volatile o2<c> PARSER;
        private int bitField0_;
        private String executedQuery_ = "";

        public static final class a extends GeneratedMessageLite.b<c, a> implements d {
            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public boolean Z6() {
                return ((c) this.f15608b).Z6();
            }

            public a c9() {
                U8();
                ((c) this.f15608b).z9();
                return this;
            }

            public a d9(String str) {
                U8();
                ((c) this.f15608b).Q9(str);
                return this;
            }

            public a e9(ByteString byteString) {
                U8();
                ((c) this.f15608b).R9(byteString);
                return this;
            }

            public ByteString f4() {
                return ((c) this.f15608b).f4();
            }

            public String q6() {
                return ((c) this.f15608b).q6();
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.t9(c.class, cVar);
        }

        private c() {
        }

        public static c A9() {
            return DEFAULT_INSTANCE;
        }

        public static a B9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a C9(c cVar) {
            return (a) DEFAULT_INSTANCE.N7(cVar);
        }

        public static c D9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        public static c E9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c F9(ByteString byteString) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static c G9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static c H9(w wVar) throws IOException {
            return (c) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static c I9(w wVar, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static c J9(InputStream inputStream) throws IOException {
            return (c) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static c K9(InputStream inputStream, o0 o0Var) throws IOException {
            return (c) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static c L9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static c M9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static c N9(byte[] bArr) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static c O9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (c) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<c> P9() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void Q9(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.executedQuery_ = str;
        }

        /* access modifiers changed from: private */
        public void R9(ByteString byteString) {
            byteString.getClass();
            this.bitField0_ |= 1;
            this.executedQuery_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void z9() {
            this.bitField0_ &= -2;
            this.executedQuery_ = A9().q6();
        }

        public boolean Z6() {
            return (this.bitField0_ & 1) != 0;
        }

        public ByteString f4() {
            return ByteString.copyFromUtf8(this.executedQuery_);
        }

        public String q6() {
            return this.executedQuery_;
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15523a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003\b\u0000", new Object[]{"bitField0_", "executedQuery_"});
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
        boolean Z6();

        ByteString f4();

        String q6();
    }

    public static final class e extends GeneratedMessageLite<e, a> implements f {
        /* access modifiers changed from: private */
        public static final e DEFAULT_INSTANCE;
        public static final int DOCUMENT_FIELD_NUMBER = 1;
        private static volatile o2<e> PARSER = null;
        public static final int SCORE_FIELD_NUMBER = 3;
        public static final int SNIPPET_FIELD_NUMBER = 2;
        private int bitField0_;
        private o document_;
        private double score_;
        private j2 snippet_;

        public static final class a extends GeneratedMessageLite.b<e, a> implements f {
            private a() {
                super(e.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public o C() {
                return ((e) this.f15608b).C();
            }

            public boolean E() {
                return ((e) this.f15608b).E();
            }

            public boolean O5() {
                return ((e) this.f15608b).O5();
            }

            public boolean S0() {
                return ((e) this.f15608b).S0();
            }

            public a c9() {
                U8();
                ((e) this.f15608b).G9();
                return this;
            }

            public a d9() {
                U8();
                ((e) this.f15608b).H9();
                return this;
            }

            public a e9() {
                U8();
                ((e) this.f15608b).I9();
                return this;
            }

            public a f9(o oVar) {
                U8();
                ((e) this.f15608b).K9(oVar);
                return this;
            }

            public a g9(j2 j2Var) {
                U8();
                ((e) this.f15608b).L9(j2Var);
                return this;
            }

            public a h9(o.b bVar) {
                U8();
                ((e) this.f15608b).ba(bVar);
                return this;
            }

            public a i9(o oVar) {
                U8();
                ((e) this.f15608b).ca(oVar);
                return this;
            }

            public a j9(double d10) {
                U8();
                ((e) this.f15608b).da(d10);
                return this;
            }

            public a k9(j2.b bVar) {
                U8();
                ((e) this.f15608b).ea(bVar);
                return this;
            }

            public j2 l8() {
                return ((e) this.f15608b).l8();
            }

            public a l9(j2 j2Var) {
                U8();
                ((e) this.f15608b).fa(j2Var);
                return this;
            }

            public double r0() {
                return ((e) this.f15608b).r0();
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
        public void G9() {
            this.document_ = null;
            this.bitField0_ &= -2;
        }

        /* access modifiers changed from: private */
        public void H9() {
            this.bitField0_ &= -5;
            this.score_ = 0.0d;
        }

        /* access modifiers changed from: private */
        public void I9() {
            this.snippet_ = null;
            this.bitField0_ &= -3;
        }

        public static e J9() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void K9(o oVar) {
            oVar.getClass();
            o oVar2 = this.document_;
            if (!(oVar2 == null || oVar2 == o.ma())) {
                oVar = (o) ((o.b) o.ra(this.document_).Y8(oVar)).x0();
            }
            this.document_ = oVar;
            this.bitField0_ |= 1;
        }

        /* access modifiers changed from: private */
        public void L9(j2 j2Var) {
            j2Var.getClass();
            j2 j2Var2 = this.snippet_;
            if (!(j2Var2 == null || j2Var2 == j2.M9())) {
                j2Var = (j2) ((j2.b) j2.Q9(this.snippet_).Y8(j2Var)).x0();
            }
            this.snippet_ = j2Var;
            this.bitField0_ |= 2;
        }

        public static a M9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a N9(e eVar) {
            return (a) DEFAULT_INSTANCE.N7(eVar);
        }

        public static e O9(InputStream inputStream) throws IOException {
            return (e) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        public static e P9(InputStream inputStream, o0 o0Var) throws IOException {
            return (e) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static e Q9(ByteString byteString) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static e R9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static e S9(w wVar) throws IOException {
            return (e) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static e T9(w wVar, o0 o0Var) throws IOException {
            return (e) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static e U9(InputStream inputStream) throws IOException {
            return (e) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static e V9(InputStream inputStream, o0 o0Var) throws IOException {
            return (e) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static e W9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static e X9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static e Y9(byte[] bArr) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static e Z9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (e) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<e> aa() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void ba(o.b bVar) {
            this.document_ = (o) bVar.c();
            this.bitField0_ |= 1;
        }

        /* access modifiers changed from: private */
        public void ca(o oVar) {
            oVar.getClass();
            this.document_ = oVar;
            this.bitField0_ |= 1;
        }

        /* access modifiers changed from: private */
        public void da(double d10) {
            this.bitField0_ |= 4;
            this.score_ = d10;
        }

        /* access modifiers changed from: private */
        public void ea(j2.b bVar) {
            this.snippet_ = (j2) bVar.c();
            this.bitField0_ |= 2;
        }

        /* access modifiers changed from: private */
        public void fa(j2 j2Var) {
            j2Var.getClass();
            this.snippet_ = j2Var;
            this.bitField0_ |= 2;
        }

        public o C() {
            o oVar = this.document_;
            return oVar == null ? o.ma() : oVar;
        }

        public boolean E() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean O5() {
            return (this.bitField0_ & 2) != 0;
        }

        public boolean S0() {
            return (this.bitField0_ & 4) != 0;
        }

        public j2 l8() {
            j2 j2Var = this.snippet_;
            return j2Var == null ? j2.M9() : j2Var;
        }

        public double r0() {
            return this.score_;
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15523a[methodToInvoke.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001\u0003\u0000\u0002", new Object[]{"bitField0_", "document_", "snippet_", "score_"});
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
        o C();

        boolean E();

        boolean O5();

        boolean S0();

        j2 l8();

        double r0();
    }

    static {
        b2 b2Var = new b2();
        DEFAULT_INSTANCE = b2Var;
        GeneratedMessageLite.t9(b2.class, b2Var);
    }

    private b2() {
    }

    /* access modifiers changed from: private */
    public void Aa(c.a aVar) {
        this.debugInfo_ = (c) aVar.c();
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void Ba(c cVar) {
        cVar.getClass();
        this.debugInfo_ = cVar;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void Ca(long j10) {
        this.bitField0_ |= 4;
        this.nextPageToken_ = j10;
    }

    /* access modifiers changed from: private */
    public void Da(i1.b bVar) {
        this.queryStats_ = (i1) bVar.c();
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void Ea(i1 i1Var) {
        i1Var.getClass();
        this.queryStats_ = i1Var;
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void Fa(int i10, e.a aVar) {
        da();
        this.results_.set(i10, (e) aVar.c());
    }

    /* access modifiers changed from: private */
    public void Ga(int i10, e eVar) {
        eVar.getClass();
        da();
        this.results_.set(i10, eVar);
    }

    /* access modifiers changed from: private */
    public void Ha(StatusProto.b bVar) {
        this.status_ = (StatusProto) bVar.c();
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void Ia(StatusProto statusProto) {
        statusProto.getClass();
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void T9(Iterable<? extends e> iterable) {
        da();
        com.google.android.icing.protobuf.a.b0(iterable, this.results_);
    }

    /* access modifiers changed from: private */
    public void U9(int i10, e.a aVar) {
        da();
        this.results_.add(i10, (e) aVar.c());
    }

    /* access modifiers changed from: private */
    public void V9(int i10, e eVar) {
        eVar.getClass();
        da();
        this.results_.add(i10, eVar);
    }

    /* access modifiers changed from: private */
    public void W9(e.a aVar) {
        da();
        this.results_.add((e) aVar.c());
    }

    /* access modifiers changed from: private */
    public void X9(e eVar) {
        eVar.getClass();
        da();
        this.results_.add(eVar);
    }

    /* access modifiers changed from: private */
    public void Y9() {
        this.debugInfo_ = null;
        this.bitField0_ &= -3;
    }

    /* access modifiers changed from: private */
    public void Z9() {
        this.bitField0_ &= -5;
        this.nextPageToken_ = 0;
    }

    /* access modifiers changed from: private */
    public void aa() {
        this.queryStats_ = null;
        this.bitField0_ &= -9;
    }

    /* access modifiers changed from: private */
    public void ba() {
        this.results_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ca() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    private void da() {
        if (!this.results_.F()) {
            this.results_ = GeneratedMessageLite.V8(this.results_);
        }
    }

    public static b2 ea() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void ha(c cVar) {
        cVar.getClass();
        c cVar2 = this.debugInfo_;
        if (!(cVar2 == null || cVar2 == c.A9())) {
            cVar = (c) ((c.a) c.C9(this.debugInfo_).Y8(cVar)).x0();
        }
        this.debugInfo_ = cVar;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void ia(i1 i1Var) {
        i1Var.getClass();
        i1 i1Var2 = this.queryStats_;
        if (!(i1Var2 == null || i1Var2 == i1.pa())) {
            i1Var = (i1) ((i1.b) i1.ra(this.queryStats_).Y8(i1Var)).x0();
        }
        this.queryStats_ = i1Var;
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void ja(StatusProto statusProto) {
        statusProto.getClass();
        StatusProto statusProto2 = this.status_;
        if (!(statusProto2 == null || statusProto2 == StatusProto.D9())) {
            statusProto = (StatusProto) ((StatusProto.b) StatusProto.F9(this.status_).Y8(statusProto)).x0();
        }
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    public static b ka() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b la(b2 b2Var) {
        return (b) DEFAULT_INSTANCE.N7(b2Var);
    }

    public static b2 ma(InputStream inputStream) throws IOException {
        return (b2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static b2 na(InputStream inputStream, o0 o0Var) throws IOException {
        return (b2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static b2 oa(ByteString byteString) throws InvalidProtocolBufferException {
        return (b2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static b2 pa(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (b2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static b2 qa(w wVar) throws IOException {
        return (b2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static b2 ra(w wVar, o0 o0Var) throws IOException {
        return (b2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static b2 sa(InputStream inputStream) throws IOException {
        return (b2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static b2 ta(InputStream inputStream, o0 o0Var) throws IOException {
        return (b2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static b2 ua(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (b2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static b2 va(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (b2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static b2 wa(byte[] bArr) throws InvalidProtocolBufferException {
        return (b2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static b2 xa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (b2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<b2> ya() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void za(int i10) {
        da();
        this.results_.remove(i10);
    }

    public i1 A2() {
        i1 i1Var = this.queryStats_;
        return i1Var == null ? i1.pa() : i1Var;
    }

    public e E5(int i10) {
        return this.results_.get(i10);
    }

    public boolean N5() {
        return (this.bitField0_ & 4) != 0;
    }

    public long N6() {
        return this.nextPageToken_;
    }

    public int O2() {
        return this.results_.size();
    }

    public c Y0() {
        c cVar = this.debugInfo_;
        return cVar == null ? c.A9() : cVar;
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean a0() {
        return (this.bitField0_ & 2) != 0;
    }

    public List<e> a2() {
        return this.results_;
    }

    public boolean a4() {
        return (this.bitField0_ & 8) != 0;
    }

    public f fa(int i10) {
        return this.results_.get(i10);
    }

    public List<? extends f> ga() {
        return this.results_;
    }

    public StatusProto getStatus() {
        StatusProto statusProto = this.status_;
        return statusProto == null ? StatusProto.D9() : statusProto;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15523a[methodToInvoke.ordinal()]) {
            case 1:
                return new b2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\t\u0000\u0002\u001b\u0003\t\u0001\u0004\u0003\u0002\u0005\t\u0003", new Object[]{"bitField0_", "status_", "results_", e.class, "debugInfo_", "nextPageToken_", "queryStats_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<b2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (b2.class) {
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
