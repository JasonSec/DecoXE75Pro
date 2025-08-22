package com.google.android.icing.proto;

import com.google.android.icing.proto.TermMatchType;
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

public final class d2 extends GeneratedMessageLite<d2, b> implements e2 {
    /* access modifiers changed from: private */
    public static final d2 DEFAULT_INSTANCE;
    public static final int NAMESPACE_FILTERS_FIELD_NUMBER = 3;
    private static volatile o2<d2> PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 1;
    public static final int SCHEMA_TYPE_FILTERS_FIELD_NUMBER = 4;
    public static final int TERM_MATCH_TYPE_FIELD_NUMBER = 2;
    private int bitField0_;
    private h1.k<String> namespaceFilters_ = GeneratedMessageLite.F8();
    private String query_ = "";
    private h1.k<String> schemaTypeFilters_ = GeneratedMessageLite.F8();
    private int termMatchType_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15527a;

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
                f15527a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15527a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15527a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15527a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15527a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15527a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15527a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.d2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<d2, b> implements e2 {
        private b() {
            super(d2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean B0() {
            return ((d2) this.f15608b).B0();
        }

        public String D2() {
            return ((d2) this.f15608b).D2();
        }

        public List<String> L5() {
            return Collections.unmodifiableList(((d2) this.f15608b).L5());
        }

        public String T7(int i10) {
            return ((d2) this.f15608b).T7(i10);
        }

        public boolean V6() {
            return ((d2) this.f15608b).V6();
        }

        public ByteString V7(int i10) {
            return ((d2) this.f15608b).V7(i10);
        }

        public List<String> Y6() {
            return Collections.unmodifiableList(((d2) this.f15608b).Y6());
        }

        public b c9(Iterable<String> iterable) {
            U8();
            ((d2) this.f15608b).L9(iterable);
            return this;
        }

        public int d4() {
            return ((d2) this.f15608b).d4();
        }

        public b d9(Iterable<String> iterable) {
            U8();
            ((d2) this.f15608b).M9(iterable);
            return this;
        }

        public b e9(String str) {
            U8();
            ((d2) this.f15608b).N9(str);
            return this;
        }

        public TermMatchType.Code f1() {
            return ((d2) this.f15608b).f1();
        }

        public b f9(ByteString byteString) {
            U8();
            ((d2) this.f15608b).O9(byteString);
            return this;
        }

        public b g9(String str) {
            U8();
            ((d2) this.f15608b).P9(str);
            return this;
        }

        public b h9(ByteString byteString) {
            U8();
            ((d2) this.f15608b).Q9(byteString);
            return this;
        }

        public b i9() {
            U8();
            ((d2) this.f15608b).R9();
            return this;
        }

        public b j9() {
            U8();
            ((d2) this.f15608b).S9();
            return this;
        }

        public b k9() {
            U8();
            ((d2) this.f15608b).T9();
            return this;
        }

        public ByteString l7(int i10) {
            return ((d2) this.f15608b).l7(i10);
        }

        public b l9() {
            U8();
            ((d2) this.f15608b).U9();
            return this;
        }

        public b m9(int i10, String str) {
            U8();
            ((d2) this.f15608b).na(i10, str);
            return this;
        }

        public b n9(String str) {
            U8();
            ((d2) this.f15608b).oa(str);
            return this;
        }

        public b o9(ByteString byteString) {
            U8();
            ((d2) this.f15608b).pa(byteString);
            return this;
        }

        public b p9(int i10, String str) {
            U8();
            ((d2) this.f15608b).qa(i10, str);
            return this;
        }

        public String q3(int i10) {
            return ((d2) this.f15608b).q3(i10);
        }

        public b q9(TermMatchType.Code code) {
            U8();
            ((d2) this.f15608b).ra(code);
            return this;
        }

        public int v3() {
            return ((d2) this.f15608b).v3();
        }

        public ByteString z7() {
            return ((d2) this.f15608b).z7();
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
    public void L9(Iterable<String> iterable) {
        V9();
        com.google.android.icing.protobuf.a.b0(iterable, this.namespaceFilters_);
    }

    /* access modifiers changed from: private */
    public void M9(Iterable<String> iterable) {
        W9();
        com.google.android.icing.protobuf.a.b0(iterable, this.schemaTypeFilters_);
    }

    /* access modifiers changed from: private */
    public void N9(String str) {
        str.getClass();
        V9();
        this.namespaceFilters_.add(str);
    }

    /* access modifiers changed from: private */
    public void O9(ByteString byteString) {
        byteString.getClass();
        V9();
        this.namespaceFilters_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void P9(String str) {
        str.getClass();
        W9();
        this.schemaTypeFilters_.add(str);
    }

    /* access modifiers changed from: private */
    public void Q9(ByteString byteString) {
        byteString.getClass();
        W9();
        this.schemaTypeFilters_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.namespaceFilters_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void S9() {
        this.bitField0_ &= -2;
        this.query_ = X9().D2();
    }

    /* access modifiers changed from: private */
    public void T9() {
        this.schemaTypeFilters_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void U9() {
        this.bitField0_ &= -3;
        this.termMatchType_ = 0;
    }

    private void V9() {
        if (!this.namespaceFilters_.F()) {
            this.namespaceFilters_ = GeneratedMessageLite.V8(this.namespaceFilters_);
        }
    }

    private void W9() {
        if (!this.schemaTypeFilters_.F()) {
            this.schemaTypeFilters_ = GeneratedMessageLite.V8(this.schemaTypeFilters_);
        }
    }

    public static d2 X9() {
        return DEFAULT_INSTANCE;
    }

    public static b Y9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Z9(d2 d2Var) {
        return (b) DEFAULT_INSTANCE.N7(d2Var);
    }

    public static d2 aa(InputStream inputStream) throws IOException {
        return (d2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static d2 ba(InputStream inputStream, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d2 ca(ByteString byteString) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static d2 da(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static d2 ea(w wVar) throws IOException {
        return (d2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static d2 fa(w wVar, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static d2 ga(InputStream inputStream) throws IOException {
        return (d2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static d2 ha(InputStream inputStream, o0 o0Var) throws IOException {
        return (d2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static d2 ia(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static d2 ja(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static d2 ka(byte[] bArr) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static d2 la(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (d2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<d2> ma() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void na(int i10, String str) {
        str.getClass();
        V9();
        this.namespaceFilters_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void oa(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.query_ = str;
    }

    /* access modifiers changed from: private */
    public void pa(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.query_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void qa(int i10, String str) {
        str.getClass();
        W9();
        this.schemaTypeFilters_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void ra(TermMatchType.Code code) {
        code.getClass();
        this.bitField0_ |= 2;
        this.termMatchType_ = code.getNumber();
    }

    public boolean B0() {
        return (this.bitField0_ & 2) != 0;
    }

    public String D2() {
        return this.query_;
    }

    public List<String> L5() {
        return this.schemaTypeFilters_;
    }

    public String T7(int i10) {
        return this.namespaceFilters_.get(i10);
    }

    public boolean V6() {
        return (this.bitField0_ & 1) != 0;
    }

    public ByteString V7(int i10) {
        return ByteString.copyFromUtf8(this.namespaceFilters_.get(i10));
    }

    public List<String> Y6() {
        return this.namespaceFilters_;
    }

    public int d4() {
        return this.schemaTypeFilters_.size();
    }

    public TermMatchType.Code f1() {
        TermMatchType.Code forNumber = TermMatchType.Code.forNumber(this.termMatchType_);
        return forNumber == null ? TermMatchType.Code.UNKNOWN : forNumber;
    }

    public ByteString l7(int i10) {
        return ByteString.copyFromUtf8(this.schemaTypeFilters_.get(i10));
    }

    public String q3(int i10) {
        return this.schemaTypeFilters_.get(i10);
    }

    public int v3() {
        return this.namespaceFilters_.size();
    }

    public ByteString z7() {
        return ByteString.copyFromUtf8(this.query_);
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15527a[methodToInvoke.ordinal()]) {
            case 1:
                return new d2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\b\u0000\u0002\f\u0001\u0003\u001a\u0004\u001a", new Object[]{"bitField0_", "query_", "termMatchType_", TermMatchType.Code.internalGetVerifier(), "namespaceFilters_", "schemaTypeFilters_"});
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
