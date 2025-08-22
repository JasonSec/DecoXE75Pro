package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.m2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class d2 extends GeneratedMessageLite<d2, b> implements e2 {
    /* access modifiers changed from: private */
    public static final d2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    private static volatile o2<d2> PARSER = null;
    public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private String name_ = "";
    private h1.k<m2> options_ = GeneratedMessageLite.F8();
    private boolean requestStreaming_;
    private String requestTypeUrl_ = "";
    private boolean responseStreaming_;
    private String responseTypeUrl_ = "";
    private int syntax_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15719a;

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
                f15719a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15719a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15719a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15719a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15719a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15719a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15719a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.d2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<d2, b> implements e2 {
        private b() {
            super(d2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(int i10) {
            U8();
            ((d2) this.f15608b).Ma(i10);
            return this;
        }

        public String F0() {
            return ((d2) this.f15608b).F0();
        }

        public boolean G1() {
            return ((d2) this.f15608b).G1();
        }

        public ByteString N() {
            return ((d2) this.f15608b).N();
        }

        public ByteString S1() {
            return ((d2) this.f15608b).S1();
        }

        public String X0() {
            return ((d2) this.f15608b).X0();
        }

        public ByteString b() {
            return ((d2) this.f15608b).b();
        }

        public b c9(Iterable<? extends m2> iterable) {
            U8();
            ((d2) this.f15608b).V9(iterable);
            return this;
        }

        public List<m2> d() {
            return Collections.unmodifiableList(((d2) this.f15608b).d());
        }

        public b d9(int i10, m2.b bVar) {
            U8();
            ((d2) this.f15608b).W9(i10, bVar);
            return this;
        }

        public int e() {
            return ((d2) this.f15608b).e();
        }

        public b e9(int i10, m2 m2Var) {
            U8();
            ((d2) this.f15608b).X9(i10, m2Var);
            return this;
        }

        public m2 f(int i10) {
            return ((d2) this.f15608b).f(i10);
        }

        public b f9(m2.b bVar) {
            U8();
            ((d2) this.f15608b).Y9(bVar);
            return this;
        }

        public Syntax g() {
            return ((d2) this.f15608b).g();
        }

        public b g9(m2 m2Var) {
            U8();
            ((d2) this.f15608b).Z9(m2Var);
            return this;
        }

        public String getName() {
            return ((d2) this.f15608b).getName();
        }

        public int h() {
            return ((d2) this.f15608b).h();
        }

        public b h9() {
            U8();
            ((d2) this.f15608b).aa();
            return this;
        }

        public b i9() {
            U8();
            ((d2) this.f15608b).ba();
            return this;
        }

        public b j9() {
            U8();
            ((d2) this.f15608b).ca();
            return this;
        }

        public b k9() {
            U8();
            ((d2) this.f15608b).da();
            return this;
        }

        public b l9() {
            U8();
            ((d2) this.f15608b).ea();
            return this;
        }

        public b m9() {
            U8();
            ((d2) this.f15608b).fa();
            return this;
        }

        public b n9() {
            U8();
            ((d2) this.f15608b).ga();
            return this;
        }

        public b o9(int i10) {
            U8();
            ((d2) this.f15608b).Aa(i10);
            return this;
        }

        public boolean p0() {
            return ((d2) this.f15608b).p0();
        }

        public b p9(String str) {
            U8();
            ((d2) this.f15608b).Ba(str);
            return this;
        }

        public b q9(ByteString byteString) {
            U8();
            ((d2) this.f15608b).Ca(byteString);
            return this;
        }

        public b r9(int i10, m2.b bVar) {
            U8();
            ((d2) this.f15608b).Da(i10, bVar);
            return this;
        }

        public b s9(int i10, m2 m2Var) {
            U8();
            ((d2) this.f15608b).Ea(i10, m2Var);
            return this;
        }

        public b t9(boolean z10) {
            U8();
            ((d2) this.f15608b).Fa(z10);
            return this;
        }

        public b u9(String str) {
            U8();
            ((d2) this.f15608b).Ga(str);
            return this;
        }

        public b v9(ByteString byteString) {
            U8();
            ((d2) this.f15608b).Ha(byteString);
            return this;
        }

        public b w9(boolean z10) {
            U8();
            ((d2) this.f15608b).Ia(z10);
            return this;
        }

        public b x9(String str) {
            U8();
            ((d2) this.f15608b).Ja(str);
            return this;
        }

        public b y9(ByteString byteString) {
            U8();
            ((d2) this.f15608b).Ka(byteString);
            return this;
        }

        public b z9(Syntax syntax) {
            U8();
            ((d2) this.f15608b).La(syntax);
            return this;
        }
    }

    static {
        d2 d2Var = new d2();
        DEFAULT_INSTANCE = d2Var;
        GeneratedMessageLite.t9(d2.class, d2Var);
    }

    private d2() {
    }

    /* access modifiers changed from: private */
    public void Aa(int i10) {
        ha();
        this.options_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Ba(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void Ca(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Da(int i10, m2.b bVar) {
        ha();
        this.options_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void Ea(int i10, m2 m2Var) {
        m2Var.getClass();
        ha();
        this.options_.set(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void Fa(boolean z10) {
        this.requestStreaming_ = z10;
    }

    /* access modifiers changed from: private */
    public void Ga(String str) {
        str.getClass();
        this.requestTypeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void Ha(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.requestTypeUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void Ia(boolean z10) {
        this.responseStreaming_ = z10;
    }

    /* access modifiers changed from: private */
    public void Ja(String str) {
        str.getClass();
        this.responseTypeUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void Ka(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.responseTypeUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void La(Syntax syntax) {
        syntax.getClass();
        this.syntax_ = syntax.getNumber();
    }

    /* access modifiers changed from: private */
    public void Ma(int i10) {
        this.syntax_ = i10;
    }

    /* access modifiers changed from: private */
    public void V9(Iterable<? extends m2> iterable) {
        ha();
        a.b0(iterable, this.options_);
    }

    /* access modifiers changed from: private */
    public void W9(int i10, m2.b bVar) {
        ha();
        this.options_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void X9(int i10, m2 m2Var) {
        m2Var.getClass();
        ha();
        this.options_.add(i10, m2Var);
    }

    /* access modifiers changed from: private */
    public void Y9(m2.b bVar) {
        ha();
        this.options_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void Z9(m2 m2Var) {
        m2Var.getClass();
        ha();
        this.options_.add(m2Var);
    }

    /* access modifiers changed from: private */
    public void aa() {
        this.name_ = ia().getName();
    }

    /* access modifiers changed from: private */
    public void ba() {
        this.options_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ca() {
        this.requestStreaming_ = false;
    }

    /* access modifiers changed from: private */
    public void da() {
        this.requestTypeUrl_ = ia().F0();
    }

    /* access modifiers changed from: private */
    public void ea() {
        this.responseStreaming_ = false;
    }

    /* access modifiers changed from: private */
    public void fa() {
        this.responseTypeUrl_ = ia().X0();
    }

    /* access modifiers changed from: private */
    public void ga() {
        this.syntax_ = 0;
    }

    private void ha() {
        if (!this.options_.F()) {
            this.options_ = GeneratedMessageLite.V8(this.options_);
        }
    }

    public static d2 ia() {
        return DEFAULT_INSTANCE;
    }

    public static b la() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b ma(d2 d2Var) {
        return (b) DEFAULT_INSTANCE.N7(d2Var);
    }

    public static d2 na(InputStream inputStream) throws IOException {
        return (d2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static d2 oa(InputStream inputStream, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d2 pa(ByteString byteString) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static d2 qa(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static d2 ra(w wVar) throws IOException {
        return (d2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static d2 sa(w wVar, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static d2 ta(InputStream inputStream) throws IOException {
        return (d2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static d2 ua(InputStream inputStream, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d2 va(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static d2 wa(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static d2 xa(byte[] bArr) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static d2 ya(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<d2> za() {
        return DEFAULT_INSTANCE.O1();
    }

    public String F0() {
        return this.requestTypeUrl_;
    }

    public boolean G1() {
        return this.responseStreaming_;
    }

    public ByteString N() {
        return ByteString.copyFromUtf8(this.requestTypeUrl_);
    }

    public ByteString S1() {
        return ByteString.copyFromUtf8(this.responseTypeUrl_);
    }

    public String X0() {
        return this.responseTypeUrl_;
    }

    public ByteString b() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public List<m2> d() {
        return this.options_;
    }

    public int e() {
        return this.options_.size();
    }

    public m2 f(int i10) {
        return this.options_.get(i10);
    }

    public Syntax g() {
        Syntax forNumber = Syntax.forNumber(this.syntax_);
        return forNumber == null ? Syntax.UNRECOGNIZED : forNumber;
    }

    public String getName() {
        return this.name_;
    }

    public int h() {
        return this.syntax_;
    }

    public n2 ja(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends n2> ka() {
        return this.options_;
    }

    public boolean p0() {
        return this.requestStreaming_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15719a[methodToInvoke.ordinal()]) {
            case 1:
                return new d2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ȉ\u0005\u0007\u0006\u001b\u0007\f", new Object[]{"name_", "requestTypeUrl_", "requestStreaming_", "responseTypeUrl_", "responseStreaming_", "options_", m2.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<d2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (d2.class) {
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
