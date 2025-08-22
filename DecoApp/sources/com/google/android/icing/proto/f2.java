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

public final class f2 extends GeneratedMessageLite<f2, b> implements g2 {
    /* access modifiers changed from: private */
    public static final f2 DEFAULT_INSTANCE;
    public static final int DELETED_SCHEMA_TYPES_FIELD_NUMBER = 2;
    public static final int FULLY_COMPATIBLE_CHANGED_SCHEMA_TYPES_FIELD_NUMBER = 5;
    public static final int INCOMPATIBLE_SCHEMA_TYPES_FIELD_NUMBER = 3;
    public static final int INDEX_INCOMPATIBLE_CHANGED_SCHEMA_TYPES_FIELD_NUMBER = 6;
    public static final int LATENCY_MS_FIELD_NUMBER = 7;
    public static final int NEW_SCHEMA_TYPES_FIELD_NUMBER = 4;
    private static volatile o2<f2> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 1;
    private int bitField0_;
    private h1.k<String> deletedSchemaTypes_ = GeneratedMessageLite.F8();
    private h1.k<String> fullyCompatibleChangedSchemaTypes_ = GeneratedMessageLite.F8();
    private h1.k<String> incompatibleSchemaTypes_ = GeneratedMessageLite.F8();
    private h1.k<String> indexIncompatibleChangedSchemaTypes_ = GeneratedMessageLite.F8();
    private int latencyMs_;
    private h1.k<String> newSchemaTypes_ = GeneratedMessageLite.F8();
    private StatusProto status_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15531a;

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
                f15531a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15531a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15531a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15531a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15531a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15531a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15531a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.f2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<f2, b> implements g2 {
        private b() {
            super(f2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(int i10, String str) {
            U8();
            ((f2) this.f15608b).Ua(i10, str);
            return this;
        }

        public List<String> B5() {
            return Collections.unmodifiableList(((f2) this.f15608b).B5());
        }

        public b B9(int i10, String str) {
            U8();
            ((f2) this.f15608b).Va(i10, str);
            return this;
        }

        public b C9(int i10, String str) {
            U8();
            ((f2) this.f15608b).Wa(i10, str);
            return this;
        }

        public b D9(int i10) {
            U8();
            ((f2) this.f15608b).Xa(i10);
            return this;
        }

        public b E9(int i10, String str) {
            U8();
            ((f2) this.f15608b).Ya(i10, str);
            return this;
        }

        public b F9(StatusProto.b bVar) {
            U8();
            ((f2) this.f15608b).Za(bVar);
            return this;
        }

        public String G4(int i10) {
            return ((f2) this.f15608b).G4(i10);
        }

        public b G9(StatusProto statusProto) {
            U8();
            ((f2) this.f15608b).ab(statusProto);
            return this;
        }

        public List<String> I2() {
            return Collections.unmodifiableList(((f2) this.f15608b).I2());
        }

        public String J2(int i10) {
            return ((f2) this.f15608b).J2(i10);
        }

        public List<String> J4() {
            return Collections.unmodifiableList(((f2) this.f15608b).J4());
        }

        public ByteString N3(int i10) {
            return ((f2) this.f15608b).N3(i10);
        }

        public ByteString R4(int i10) {
            return ((f2) this.f15608b).R4(i10);
        }

        public List<String> U5() {
            return Collections.unmodifiableList(((f2) this.f15608b).U5());
        }

        public ByteString V2(int i10) {
            return ((f2) this.f15608b).V2(i10);
        }

        public int X4() {
            return ((f2) this.f15608b).X4();
        }

        public boolean a() {
            return ((f2) this.f15608b).a();
        }

        public b c9(Iterable<String> iterable) {
            U8();
            ((f2) this.f15608b).ba(iterable);
            return this;
        }

        public b d9(Iterable<String> iterable) {
            U8();
            ((f2) this.f15608b).ca(iterable);
            return this;
        }

        public int e8() {
            return ((f2) this.f15608b).e8();
        }

        public b e9(Iterable<String> iterable) {
            U8();
            ((f2) this.f15608b).da(iterable);
            return this;
        }

        public int f3() {
            return ((f2) this.f15608b).f3();
        }

        public b f9(Iterable<String> iterable) {
            U8();
            ((f2) this.f15608b).ea(iterable);
            return this;
        }

        public b g9(Iterable<String> iterable) {
            U8();
            ((f2) this.f15608b).fa(iterable);
            return this;
        }

        public StatusProto getStatus() {
            return ((f2) this.f15608b).getStatus();
        }

        public ByteString h3(int i10) {
            return ((f2) this.f15608b).h3(i10);
        }

        public b h9(String str) {
            U8();
            ((f2) this.f15608b).ga(str);
            return this;
        }

        public boolean i() {
            return ((f2) this.f15608b).i();
        }

        public b i9(ByteString byteString) {
            U8();
            ((f2) this.f15608b).ha(byteString);
            return this;
        }

        public int j() {
            return ((f2) this.f15608b).j();
        }

        public List<String> j3() {
            return Collections.unmodifiableList(((f2) this.f15608b).j3());
        }

        public b j9(String str) {
            U8();
            ((f2) this.f15608b).ia(str);
            return this;
        }

        public b k9(ByteString byteString) {
            U8();
            ((f2) this.f15608b).ja(byteString);
            return this;
        }

        public b l9(String str) {
            U8();
            ((f2) this.f15608b).ka(str);
            return this;
        }

        public b m9(ByteString byteString) {
            U8();
            ((f2) this.f15608b).la(byteString);
            return this;
        }

        public String n7(int i10) {
            return ((f2) this.f15608b).n7(i10);
        }

        public b n9(String str) {
            U8();
            ((f2) this.f15608b).ma(str);
            return this;
        }

        public int o5() {
            return ((f2) this.f15608b).o5();
        }

        public b o9(ByteString byteString) {
            U8();
            ((f2) this.f15608b).na(byteString);
            return this;
        }

        public b p9(String str) {
            U8();
            ((f2) this.f15608b).oa(str);
            return this;
        }

        public b q9(ByteString byteString) {
            U8();
            ((f2) this.f15608b).pa(byteString);
            return this;
        }

        public int r2() {
            return ((f2) this.f15608b).r2();
        }

        public b r9() {
            U8();
            ((f2) this.f15608b).qa();
            return this;
        }

        public b s9() {
            U8();
            ((f2) this.f15608b).ra();
            return this;
        }

        public ByteString t3(int i10) {
            return ((f2) this.f15608b).t3(i10);
        }

        public b t9() {
            U8();
            ((f2) this.f15608b).sa();
            return this;
        }

        public b u9() {
            U8();
            ((f2) this.f15608b).ta();
            return this;
        }

        public b v9() {
            U8();
            ((f2) this.f15608b).ua();
            return this;
        }

        public b w9() {
            U8();
            ((f2) this.f15608b).va();
            return this;
        }

        public b x9() {
            U8();
            ((f2) this.f15608b).wa();
            return this;
        }

        public String y5(int i10) {
            return ((f2) this.f15608b).y5(i10);
        }

        public b y9(StatusProto statusProto) {
            U8();
            ((f2) this.f15608b).Da(statusProto);
            return this;
        }

        public String z3(int i10) {
            return ((f2) this.f15608b).z3(i10);
        }

        public b z9(int i10, String str) {
            U8();
            ((f2) this.f15608b).Ta(i10, str);
            return this;
        }
    }

    static {
        f2 f2Var = new f2();
        DEFAULT_INSTANCE = f2Var;
        GeneratedMessageLite.t9(f2.class, f2Var);
    }

    private f2() {
    }

    private void Aa() {
        if (!this.indexIncompatibleChangedSchemaTypes_.F()) {
            this.indexIncompatibleChangedSchemaTypes_ = GeneratedMessageLite.V8(this.indexIncompatibleChangedSchemaTypes_);
        }
    }

    private void Ba() {
        if (!this.newSchemaTypes_.F()) {
            this.newSchemaTypes_ = GeneratedMessageLite.V8(this.newSchemaTypes_);
        }
    }

    public static f2 Ca() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void Da(StatusProto statusProto) {
        statusProto.getClass();
        StatusProto statusProto2 = this.status_;
        if (!(statusProto2 == null || statusProto2 == StatusProto.D9())) {
            statusProto = (StatusProto) ((StatusProto.b) StatusProto.F9(this.status_).Y8(statusProto)).x0();
        }
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    public static b Ea() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b Fa(f2 f2Var) {
        return (b) DEFAULT_INSTANCE.N7(f2Var);
    }

    public static f2 Ga(InputStream inputStream) throws IOException {
        return (f2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static f2 Ha(InputStream inputStream, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f2 Ia(ByteString byteString) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static f2 Ja(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static f2 Ka(w wVar) throws IOException {
        return (f2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static f2 La(w wVar, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static f2 Ma(InputStream inputStream) throws IOException {
        return (f2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static f2 Na(InputStream inputStream, o0 o0Var) throws IOException {
        return (f2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f2 Oa(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f2 Pa(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static f2 Qa(byte[] bArr) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static f2 Ra(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (f2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<f2> Sa() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void Ta(int i10, String str) {
        str.getClass();
        xa();
        this.deletedSchemaTypes_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void Ua(int i10, String str) {
        str.getClass();
        ya();
        this.fullyCompatibleChangedSchemaTypes_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void Va(int i10, String str) {
        str.getClass();
        za();
        this.incompatibleSchemaTypes_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void Wa(int i10, String str) {
        str.getClass();
        Aa();
        this.indexIncompatibleChangedSchemaTypes_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void Xa(int i10) {
        this.bitField0_ |= 2;
        this.latencyMs_ = i10;
    }

    /* access modifiers changed from: private */
    public void Ya(int i10, String str) {
        str.getClass();
        Ba();
        this.newSchemaTypes_.set(i10, str);
    }

    /* access modifiers changed from: private */
    public void Za(StatusProto.b bVar) {
        this.status_ = (StatusProto) bVar.c();
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void ab(StatusProto statusProto) {
        statusProto.getClass();
        this.status_ = statusProto;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void ba(Iterable<String> iterable) {
        xa();
        com.google.android.icing.protobuf.a.b0(iterable, this.deletedSchemaTypes_);
    }

    /* access modifiers changed from: private */
    public void ca(Iterable<String> iterable) {
        ya();
        com.google.android.icing.protobuf.a.b0(iterable, this.fullyCompatibleChangedSchemaTypes_);
    }

    /* access modifiers changed from: private */
    public void da(Iterable<String> iterable) {
        za();
        com.google.android.icing.protobuf.a.b0(iterable, this.incompatibleSchemaTypes_);
    }

    /* access modifiers changed from: private */
    public void ea(Iterable<String> iterable) {
        Aa();
        com.google.android.icing.protobuf.a.b0(iterable, this.indexIncompatibleChangedSchemaTypes_);
    }

    /* access modifiers changed from: private */
    public void fa(Iterable<String> iterable) {
        Ba();
        com.google.android.icing.protobuf.a.b0(iterable, this.newSchemaTypes_);
    }

    /* access modifiers changed from: private */
    public void ga(String str) {
        str.getClass();
        xa();
        this.deletedSchemaTypes_.add(str);
    }

    /* access modifiers changed from: private */
    public void ha(ByteString byteString) {
        byteString.getClass();
        xa();
        this.deletedSchemaTypes_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void ia(String str) {
        str.getClass();
        ya();
        this.fullyCompatibleChangedSchemaTypes_.add(str);
    }

    /* access modifiers changed from: private */
    public void ja(ByteString byteString) {
        byteString.getClass();
        ya();
        this.fullyCompatibleChangedSchemaTypes_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void ka(String str) {
        str.getClass();
        za();
        this.incompatibleSchemaTypes_.add(str);
    }

    /* access modifiers changed from: private */
    public void la(ByteString byteString) {
        byteString.getClass();
        za();
        this.incompatibleSchemaTypes_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void ma(String str) {
        str.getClass();
        Aa();
        this.indexIncompatibleChangedSchemaTypes_.add(str);
    }

    /* access modifiers changed from: private */
    public void na(ByteString byteString) {
        byteString.getClass();
        Aa();
        this.indexIncompatibleChangedSchemaTypes_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void oa(String str) {
        str.getClass();
        Ba();
        this.newSchemaTypes_.add(str);
    }

    /* access modifiers changed from: private */
    public void pa(ByteString byteString) {
        byteString.getClass();
        Ba();
        this.newSchemaTypes_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void qa() {
        this.deletedSchemaTypes_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ra() {
        this.fullyCompatibleChangedSchemaTypes_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void sa() {
        this.incompatibleSchemaTypes_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ta() {
        this.indexIncompatibleChangedSchemaTypes_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void ua() {
        this.bitField0_ &= -3;
        this.latencyMs_ = 0;
    }

    /* access modifiers changed from: private */
    public void va() {
        this.newSchemaTypes_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void wa() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    private void xa() {
        if (!this.deletedSchemaTypes_.F()) {
            this.deletedSchemaTypes_ = GeneratedMessageLite.V8(this.deletedSchemaTypes_);
        }
    }

    private void ya() {
        if (!this.fullyCompatibleChangedSchemaTypes_.F()) {
            this.fullyCompatibleChangedSchemaTypes_ = GeneratedMessageLite.V8(this.fullyCompatibleChangedSchemaTypes_);
        }
    }

    private void za() {
        if (!this.incompatibleSchemaTypes_.F()) {
            this.incompatibleSchemaTypes_ = GeneratedMessageLite.V8(this.incompatibleSchemaTypes_);
        }
    }

    public List<String> B5() {
        return this.incompatibleSchemaTypes_;
    }

    public String G4(int i10) {
        return this.newSchemaTypes_.get(i10);
    }

    public List<String> I2() {
        return this.fullyCompatibleChangedSchemaTypes_;
    }

    public String J2(int i10) {
        return this.incompatibleSchemaTypes_.get(i10);
    }

    public List<String> J4() {
        return this.indexIncompatibleChangedSchemaTypes_;
    }

    public ByteString N3(int i10) {
        return ByteString.copyFromUtf8(this.fullyCompatibleChangedSchemaTypes_.get(i10));
    }

    public ByteString R4(int i10) {
        return ByteString.copyFromUtf8(this.incompatibleSchemaTypes_.get(i10));
    }

    public List<String> U5() {
        return this.newSchemaTypes_;
    }

    public ByteString V2(int i10) {
        return ByteString.copyFromUtf8(this.indexIncompatibleChangedSchemaTypes_.get(i10));
    }

    public int X4() {
        return this.deletedSchemaTypes_.size();
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    public int e8() {
        return this.fullyCompatibleChangedSchemaTypes_.size();
    }

    public int f3() {
        return this.incompatibleSchemaTypes_.size();
    }

    public StatusProto getStatus() {
        StatusProto statusProto = this.status_;
        return statusProto == null ? StatusProto.D9() : statusProto;
    }

    public ByteString h3(int i10) {
        return ByteString.copyFromUtf8(this.deletedSchemaTypes_.get(i10));
    }

    public boolean i() {
        return (this.bitField0_ & 2) != 0;
    }

    public int j() {
        return this.latencyMs_;
    }

    public List<String> j3() {
        return this.deletedSchemaTypes_;
    }

    public String n7(int i10) {
        return this.deletedSchemaTypes_.get(i10);
    }

    public int o5() {
        return this.newSchemaTypes_.size();
    }

    public int r2() {
        return this.indexIncompatibleChangedSchemaTypes_.size();
    }

    public ByteString t3(int i10) {
        return ByteString.copyFromUtf8(this.newSchemaTypes_.get(i10));
    }

    public String y5(int i10) {
        return this.indexIncompatibleChangedSchemaTypes_.get(i10);
    }

    public String z3(int i10) {
        return this.fullyCompatibleChangedSchemaTypes_.get(i10);
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15531a[methodToInvoke.ordinal()]) {
            case 1:
                return new f2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0005\u0000\u0001\t\u0000\u0002\u001a\u0003\u001a\u0004\u001a\u0005\u001a\u0006\u001a\u0007\u0004\u0001", new Object[]{"bitField0_", "status_", "deletedSchemaTypes_", "incompatibleSchemaTypes_", "newSchemaTypes_", "fullyCompatibleChangedSchemaTypes_", "indexIncompatibleChangedSchemaTypes_", "latencyMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<f2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (f2.class) {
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
