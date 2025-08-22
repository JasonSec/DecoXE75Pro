package com.google.android.icing.proto;

import com.google.android.icing.proto.o;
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

public final class c1 extends GeneratedMessageLite<c1, b> implements d1 {
    public static final int BOOLEAN_VALUES_FIELD_NUMBER = 5;
    public static final int BYTES_VALUES_FIELD_NUMBER = 6;
    /* access modifiers changed from: private */
    public static final c1 DEFAULT_INSTANCE;
    public static final int DOCUMENT_VALUES_FIELD_NUMBER = 7;
    public static final int DOUBLE_VALUES_FIELD_NUMBER = 4;
    public static final int INT64_VALUES_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o2<c1> PARSER = null;
    public static final int STRING_VALUES_FIELD_NUMBER = 2;
    private int bitField0_;
    private h1.a booleanValues_ = GeneratedMessageLite.A8();
    private h1.k<ByteString> bytesValues_ = GeneratedMessageLite.F8();
    private h1.k<o> documentValues_ = GeneratedMessageLite.F8();
    private h1.b doubleValues_ = GeneratedMessageLite.B8();
    private h1.i int64Values_ = GeneratedMessageLite.E8();
    private String name_ = "";
    private h1.k<String> stringValues_ = GeneratedMessageLite.F8();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15525a;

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
                f15525a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15525a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15525a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15525a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15525a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15525a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15525a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.c1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<c1, b> implements d1 {
        private b() {
            super(c1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(int i10, boolean z10) {
            U8();
            ((c1) this.f15608b).Za(i10, z10);
            return this;
        }

        public ByteString B3(int i10) {
            return ((c1) this.f15608b).B3(i10);
        }

        public boolean B7(int i10) {
            return ((c1) this.f15608b).B7(i10);
        }

        public b B9(int i10, ByteString byteString) {
            U8();
            ((c1) this.f15608b).ab(i10, byteString);
            return this;
        }

        public b C9(int i10, o.b bVar) {
            U8();
            ((c1) this.f15608b).bb(i10, bVar);
            return this;
        }

        public b D9(int i10, o oVar) {
            U8();
            ((c1) this.f15608b).cb(i10, oVar);
            return this;
        }

        public b E9(int i10, double d10) {
            U8();
            ((c1) this.f15608b).db(i10, d10);
            return this;
        }

        public b F9(int i10, long j10) {
            U8();
            ((c1) this.f15608b).eb(i10, j10);
            return this;
        }

        public b G9(String str) {
            U8();
            ((c1) this.f15608b).fb(str);
            return this;
        }

        public List<Boolean> H6() {
            return Collections.unmodifiableList(((c1) this.f15608b).H6());
        }

        public b H9(ByteString byteString) {
            U8();
            ((c1) this.f15608b).gb(byteString);
            return this;
        }

        public List<Double> I5() {
            return Collections.unmodifiableList(((c1) this.f15608b).I5());
        }

        public b I9(int i10, String str) {
            U8();
            ((c1) this.f15608b).hb(i10, str);
            return this;
        }

        public int P4() {
            return ((c1) this.f15608b).P4();
        }

        public o Q2(int i10) {
            return ((c1) this.f15608b).Q2(i10);
        }

        public int Y5() {
            return ((c1) this.f15608b).Y5();
        }

        public List<Long> Z5() {
            return Collections.unmodifiableList(((c1) this.f15608b).Z5());
        }

        public List<ByteString> a7() {
            return Collections.unmodifiableList(((c1) this.f15608b).a7());
        }

        public ByteString b() {
            return ((c1) this.f15608b).b();
        }

        public b c9(Iterable<? extends Boolean> iterable) {
            U8();
            ((c1) this.f15608b).da(iterable);
            return this;
        }

        public b d9(Iterable<? extends ByteString> iterable) {
            U8();
            ((c1) this.f15608b).ea(iterable);
            return this;
        }

        public b e9(Iterable<? extends o> iterable) {
            U8();
            ((c1) this.f15608b).fa(iterable);
            return this;
        }

        public List<String> f6() {
            return Collections.unmodifiableList(((c1) this.f15608b).f6());
        }

        public int f7() {
            return ((c1) this.f15608b).f7();
        }

        public ByteString f8(int i10) {
            return ((c1) this.f15608b).f8(i10);
        }

        public b f9(Iterable<? extends Double> iterable) {
            U8();
            ((c1) this.f15608b).ga(iterable);
            return this;
        }

        public b g9(Iterable<? extends Long> iterable) {
            U8();
            ((c1) this.f15608b).ha(iterable);
            return this;
        }

        public String getName() {
            return ((c1) this.f15608b).getName();
        }

        public b h9(Iterable<String> iterable) {
            U8();
            ((c1) this.f15608b).ia(iterable);
            return this;
        }

        public int i4() {
            return ((c1) this.f15608b).i4();
        }

        public b i9(boolean z10) {
            U8();
            ((c1) this.f15608b).ja(z10);
            return this;
        }

        public b j9(ByteString byteString) {
            U8();
            ((c1) this.f15608b).ka(byteString);
            return this;
        }

        public b k9(int i10, o.b bVar) {
            U8();
            ((c1) this.f15608b).la(i10, bVar);
            return this;
        }

        public String l2(int i10) {
            return ((c1) this.f15608b).l2(i10);
        }

        public b l9(int i10, o oVar) {
            U8();
            ((c1) this.f15608b).ma(i10, oVar);
            return this;
        }

        public long m6(int i10) {
            return ((c1) this.f15608b).m6(i10);
        }

        public b m9(o.b bVar) {
            U8();
            ((c1) this.f15608b).na(bVar);
            return this;
        }

        public int n5() {
            return ((c1) this.f15608b).n5();
        }

        public double n8(int i10) {
            return ((c1) this.f15608b).n8(i10);
        }

        public b n9(o oVar) {
            U8();
            ((c1) this.f15608b).oa(oVar);
            return this;
        }

        public b o9(double d10) {
            U8();
            ((c1) this.f15608b).pa(d10);
            return this;
        }

        public b p9(long j10) {
            U8();
            ((c1) this.f15608b).qa(j10);
            return this;
        }

        public b q9(String str) {
            U8();
            ((c1) this.f15608b).ra(str);
            return this;
        }

        public b r9(ByteString byteString) {
            U8();
            ((c1) this.f15608b).sa(byteString);
            return this;
        }

        public b s9() {
            U8();
            ((c1) this.f15608b).ta();
            return this;
        }

        public b t9() {
            U8();
            ((c1) this.f15608b).ua();
            return this;
        }

        public b u9() {
            U8();
            ((c1) this.f15608b).va();
            return this;
        }

        public boolean v2() {
            return ((c1) this.f15608b).v2();
        }

        public int v4() {
            return ((c1) this.f15608b).v4();
        }

        public b v9() {
            U8();
            ((c1) this.f15608b).wa();
            return this;
        }

        public b w9() {
            U8();
            ((c1) this.f15608b).xa();
            return this;
        }

        public b x9() {
            U8();
            ((c1) this.f15608b).ya();
            return this;
        }

        public List<o> y7() {
            return Collections.unmodifiableList(((c1) this.f15608b).y7());
        }

        public b y9() {
            U8();
            ((c1) this.f15608b).za();
            return this;
        }

        public b z9(int i10) {
            U8();
            ((c1) this.f15608b).Ya(i10);
            return this;
        }
    }

    static {
        c1 c1Var = new c1();
        DEFAULT_INSTANCE = c1Var;
        GeneratedMessageLite.t9(c1.class, c1Var);
    }

    private c1() {
    }

    private void Aa() {
        if (!this.booleanValues_.F()) {
            this.booleanValues_ = GeneratedMessageLite.Q8(this.booleanValues_);
        }
    }

    private void Ba() {
        if (!this.bytesValues_.F()) {
            this.bytesValues_ = GeneratedMessageLite.V8(this.bytesValues_);
        }
    }

    private void Ca() {
        if (!this.documentValues_.F()) {
            this.documentValues_ = GeneratedMessageLite.V8(this.documentValues_);
        }
    }

    private void Da() {
        if (!this.doubleValues_.F()) {
            this.doubleValues_ = GeneratedMessageLite.R8(this.doubleValues_);
        }
    }

    private void Ea() {
        if (!this.int64Values_.F()) {
            this.int64Values_ = GeneratedMessageLite.U8(this.int64Values_);
        }
    }

    private void Fa() {
        if (!this.stringValues_.F()) {
            this.stringValues_ = GeneratedMessageLite.V8(this.stringValues_);
        }
    }

    public static c1 Ga() {
        return DEFAULT_INSTANCE;
    }

    public static b Ja() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Ka(c1 c1Var) {
        return (b) DEFAULT_INSTANCE.N7(c1Var);
    }

    public static c1 La(InputStream inputStream) throws IOException {
        return (c1) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static c1 Ma(InputStream inputStream, o0 o0Var) throws IOException {
        return (c1) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static c1 Na(ByteString byteString) throws InvalidProtocolBufferException {
        return (c1) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static c1 Oa(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (c1) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static c1 Pa(w wVar) throws IOException {
        return (c1) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static c1 Qa(w wVar, o0 o0Var) throws IOException {
        return (c1) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static c1 Ra(InputStream inputStream) throws IOException {
        return (c1) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static c1 Sa(InputStream inputStream, o0 o0Var) throws IOException {
        return (c1) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static c1 Ta(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (c1) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static c1 Ua(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (c1) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static c1 Va(byte[] bArr) throws InvalidProtocolBufferException {
        return (c1) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static c1 Wa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (c1) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<c1> Xa() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Ya(int i10) {
        Ca();
        this.documentValues_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void Za(int i10, boolean z10) {
        Aa();
        this.booleanValues_.h(i10, z10);
    }

    /* access modifiers changed from: private */
    public void ab(int i10, ByteString byteString) {
        byteString.getClass();
        Ba();
        this.bytesValues_.set(i10, byteString);
    }

    /* access modifiers changed from: private */
    public void bb(int i10, o.b bVar) {
        Ca();
        this.documentValues_.set(i10, (o) bVar.c());
    }

    /* access modifiers changed from: private */
    public void cb(int i10, o oVar) {
        oVar.getClass();
        Ca();
        this.documentValues_.set(i10, oVar);
    }

    /* access modifiers changed from: private */
    public void da(Iterable<? extends Boolean> iterable) {
        Aa();
        com.google.android.icing.protobuf.a.b0(iterable, this.booleanValues_);
    }

    /* access modifiers changed from: private */
    public void db(int i10, double d10) {
        Da();
        this.doubleValues_.j(i10, d10);
    }

    /* access modifiers changed from: private */
    public void ea(Iterable<? extends ByteString> iterable) {
        Ba();
        com.google.android.icing.protobuf.a.b0(iterable, this.bytesValues_);
    }

    /* access modifiers changed from: private */
    public void eb(int i10, long j10) {
        Ea();
        this.int64Values_.l(i10, j10);
    }

    /* access modifiers changed from: private */
    public void fa(Iterable<? extends o> iterable) {
        Ca();
        com.google.android.icing.protobuf.a.b0(iterable, this.documentValues_);
    }

    /* access modifiers changed from: private */
    public void fb(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void ga(Iterable<? extends Double> iterable) {
        Da();
        com.google.android.icing.protobuf.a.b0(iterable, this.doubleValues_);
    }

    /* access modifiers changed from: private */
    public void gb(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void ha(Iterable<? extends Long> iterable) {
        Ea();
        com.google.android.icing.protobuf.a.b0(iterable, this.int64Values_);
    }

    /* access modifiers changed from: private */
    public void hb(int i10, String str) {
        str.getClass();
        Fa();
        this.stringValues_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void ia(Iterable<String> iterable) {
        Fa();
        com.google.android.icing.protobuf.a.b0(iterable, this.stringValues_);
    }

    /* access modifiers changed from: private */
    public void ja(boolean z10) {
        Aa();
        this.booleanValues_.z(z10);
    }

    /* access modifiers changed from: private */
    public void ka(ByteString byteString) {
        byteString.getClass();
        Ba();
        this.bytesValues_.add(byteString);
    }

    /* access modifiers changed from: private */
    public void la(int i10, o.b bVar) {
        Ca();
        this.documentValues_.add(i10, (o) bVar.c());
    }

    /* access modifiers changed from: private */
    public void ma(int i10, o oVar) {
        oVar.getClass();
        Ca();
        this.documentValues_.add(i10, oVar);
    }

    /* access modifiers changed from: private */
    public void na(o.b bVar) {
        Ca();
        this.documentValues_.add((o) bVar.c());
    }

    /* access modifiers changed from: private */
    public void oa(o oVar) {
        oVar.getClass();
        Ca();
        this.documentValues_.add(oVar);
    }

    /* access modifiers changed from: private */
    public void pa(double d10) {
        Da();
        this.doubleValues_.P(d10);
    }

    /* access modifiers changed from: private */
    public void qa(long j10) {
        Ea();
        this.int64Values_.M(j10);
    }

    /* access modifiers changed from: private */
    public void ra(String str) {
        str.getClass();
        Fa();
        this.stringValues_.add(str);
    }

    /* access modifiers changed from: private */
    public void sa(ByteString byteString) {
        byteString.getClass();
        Fa();
        this.stringValues_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void ta() {
        this.booleanValues_ = GeneratedMessageLite.A8();
    }

    /* access modifiers changed from: private */
    public void ua() {
        this.bytesValues_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void va() {
        this.documentValues_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void wa() {
        this.doubleValues_ = GeneratedMessageLite.B8();
    }

    /* access modifiers changed from: private */
    public void xa() {
        this.int64Values_ = GeneratedMessageLite.E8();
    }

    /* access modifiers changed from: private */
    public void ya() {
        this.bitField0_ &= -2;
        this.name_ = Ga().getName();
    }

    /* access modifiers changed from: private */
    public void za() {
        this.stringValues_ = GeneratedMessageLite.F8();
    }

    public ByteString B3(int i10) {
        return ByteString.copyFromUtf8(this.stringValues_.get(i10));
    }

    public boolean B7(int i10) {
        return this.booleanValues_.getBoolean(i10);
    }

    public List<Boolean> H6() {
        return this.booleanValues_;
    }

    public p Ha(int i10) {
        return this.documentValues_.get(i10);
    }

    public List<Double> I5() {
        return this.doubleValues_;
    }

    public List<? extends p> Ia() {
        return this.documentValues_;
    }

    public int P4() {
        return this.bytesValues_.size();
    }

    public o Q2(int i10) {
        return this.documentValues_.get(i10);
    }

    public int Y5() {
        return this.doubleValues_.size();
    }

    public List<Long> Z5() {
        return this.int64Values_;
    }

    public List<ByteString> a7() {
        return this.bytesValues_;
    }

    public ByteString b() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public List<String> f6() {
        return this.stringValues_;
    }

    public int f7() {
        return this.int64Values_.size();
    }

    public ByteString f8(int i10) {
        return this.bytesValues_.get(i10);
    }

    public String getName() {
        return this.name_;
    }

    public int i4() {
        return this.documentValues_.size();
    }

    public String l2(int i10) {
        return this.stringValues_.get(i10);
    }

    public long m6(int i10) {
        return this.int64Values_.getLong(i10);
    }

    public int n5() {
        return this.stringValues_.size();
    }

    public double n8(int i10) {
        return this.doubleValues_.getDouble(i10);
    }

    public boolean v2() {
        return (this.bitField0_ & 1) != 0;
    }

    public int v4() {
        return this.booleanValues_.size();
    }

    public List<o> y7() {
        return this.documentValues_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15525a[methodToInvoke.ordinal()]) {
            case 1:
                return new c1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0006\u0000\u0001\b\u0000\u0002\u001a\u0003\u0014\u0004\u0012\u0005\u0019\u0006\u001c\u0007\u001b", new Object[]{"bitField0_", "name_", "stringValues_", "int64Values_", "doubleValues_", "booleanValues_", "bytesValues_", "documentValues_", o.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<c1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (c1.class) {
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
