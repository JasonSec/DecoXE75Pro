package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.f3;
import androidx.datastore.preferences.protobuf.o1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Value extends GeneratedMessageLite<Value, b> implements z3 {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    /* access modifiers changed from: private */
    public static final Value DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile o2<Value> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_ = 0;
    private Object kind_;

    public enum KindCase {
        NULL_VALUE(1),
        NUMBER_VALUE(2),
        STRING_VALUE(3),
        BOOL_VALUE(4),
        STRUCT_VALUE(5),
        LIST_VALUE(6),
        KIND_NOT_SET(0);
        
        private final int value;

        private KindCase(int i10) {
            this.value = i10;
        }

        public static KindCase forNumber(int i10) {
            switch (i10) {
                case 0:
                    return KIND_NOT_SET;
                case 1:
                    return NULL_VALUE;
                case 2:
                    return NUMBER_VALUE;
                case 3:
                    return STRING_VALUE;
                case 4:
                    return BOOL_VALUE;
                case 5:
                    return STRUCT_VALUE;
                case 6:
                    return LIST_VALUE;
                default:
                    return null;
            }
        }

        @Deprecated
        public static KindCase valueOf(int i10) {
            return forNumber(i10);
        }

        public int getNumber() {
            return this.value;
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10521a;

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
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke[] r0 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10521a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10521a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10521a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10521a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10521a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10521a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10521a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Value.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<Value, b> implements z3 {
        private b() {
            super(Value.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public int B1() {
            return ((Value) this.f10481b).B1();
        }

        public NullValue C1() {
            return ((Value) this.f10481b).C1();
        }

        public boolean J0() {
            return ((Value) this.f10481b).J0();
        }

        public o1 K0() {
            return ((Value) this.f10481b).K0();
        }

        public boolean K1() {
            return ((Value) this.f10481b).K1();
        }

        public ByteString O0() {
            return ((Value) this.f10481b).O0();
        }

        public f3 Q0() {
            return ((Value) this.f10481b).Q0();
        }

        public KindCase R0() {
            return ((Value) this.f10481b).R0();
        }

        public b V1() {
            j1();
            ((Value) this.f10481b).Y2();
            return this;
        }

        public b W1() {
            j1();
            ((Value) this.f10481b).Z2();
            return this;
        }

        public b Y1() {
            j1();
            ((Value) this.f10481b).a3();
            return this;
        }

        public b Z1() {
            j1();
            ((Value) this.f10481b).b3();
            return this;
        }

        public b a2() {
            j1();
            ((Value) this.f10481b).c3();
            return this;
        }

        public b b2() {
            j1();
            ((Value) this.f10481b).d3();
            return this;
        }

        public b c2() {
            j1();
            ((Value) this.f10481b).e3();
            return this;
        }

        public b d2(o1 o1Var) {
            j1();
            ((Value) this.f10481b).g3(o1Var);
            return this;
        }

        public b e2(f3 f3Var) {
            j1();
            ((Value) this.f10481b).h3(f3Var);
            return this;
        }

        public b f2(boolean z10) {
            j1();
            ((Value) this.f10481b).x3(z10);
            return this;
        }

        public b g2(o1.b bVar) {
            j1();
            ((Value) this.f10481b).y3(bVar);
            return this;
        }

        public b h2(o1 o1Var) {
            j1();
            ((Value) this.f10481b).z3(o1Var);
            return this;
        }

        public b i2(NullValue nullValue) {
            j1();
            ((Value) this.f10481b).A3(nullValue);
            return this;
        }

        public b k2(int i10) {
            j1();
            ((Value) this.f10481b).B3(i10);
            return this;
        }

        public b l2(double d10) {
            j1();
            ((Value) this.f10481b).C3(d10);
            return this;
        }

        public b m2(String str) {
            j1();
            ((Value) this.f10481b).D3(str);
            return this;
        }

        public b n2(ByteString byteString) {
            j1();
            ((Value) this.f10481b).E3(byteString);
            return this;
        }

        public b o2(f3.b bVar) {
            j1();
            ((Value) this.f10481b).F3(bVar);
            return this;
        }

        public boolean p1() {
            return ((Value) this.f10481b).p1();
        }

        public b p2(f3 f3Var) {
            j1();
            ((Value) this.f10481b).G3(f3Var);
            return this;
        }

        public double u1() {
            return ((Value) this.f10481b).u1();
        }

        public String y1() {
            return ((Value) this.f10481b).y1();
        }
    }

    static {
        Value value = new Value();
        DEFAULT_INSTANCE = value;
        GeneratedMessageLite.B2(Value.class, value);
    }

    private Value() {
    }

    /* access modifiers changed from: private */
    public void A3(NullValue nullValue) {
        nullValue.getClass();
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(nullValue.getNumber());
    }

    /* access modifiers changed from: private */
    public void B3(int i10) {
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(i10);
    }

    /* access modifiers changed from: private */
    public void C3(double d10) {
        this.kindCase_ = 2;
        this.kind_ = Double.valueOf(d10);
    }

    /* access modifiers changed from: private */
    public void D3(String str) {
        str.getClass();
        this.kindCase_ = 3;
        this.kind_ = str;
    }

    /* access modifiers changed from: private */
    public void E3(ByteString byteString) {
        byteString.getClass();
        a.v0(byteString);
        this.kindCase_ = 3;
        this.kind_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void F3(f3.b bVar) {
        this.kind_ = bVar.c();
        this.kindCase_ = 5;
    }

    /* access modifiers changed from: private */
    public void G3(f3 f3Var) {
        f3Var.getClass();
        this.kind_ = f3Var;
        this.kindCase_ = 5;
    }

    /* access modifiers changed from: private */
    public void Y2() {
        if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void Z2() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    /* access modifiers changed from: private */
    public void a3() {
        if (this.kindCase_ == 6) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void b3() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void c3() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void d3() {
        if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void e3() {
        if (this.kindCase_ == 5) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    public static Value f3() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void g3(o1 o1Var) {
        o1Var.getClass();
        GeneratedMessageLite generatedMessageLite = o1Var;
        if (this.kindCase_ == 6) {
            generatedMessageLite = o1Var;
            if (this.kind_ != o1.V2()) {
                generatedMessageLite = ((o1.b) o1.Z2((o1) this.kind_).x1(o1Var)).x0();
            }
        }
        this.kind_ = generatedMessageLite;
        this.kindCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void h3(f3 f3Var) {
        f3Var.getClass();
        GeneratedMessageLite generatedMessageLite = f3Var;
        if (this.kindCase_ == 5) {
            generatedMessageLite = f3Var;
            if (this.kind_ != f3.F2()) {
                generatedMessageLite = ((f3.b) f3.K2((f3) this.kind_).x1(f3Var)).x0();
            }
        }
        this.kind_ = generatedMessageLite;
        this.kindCase_ = 5;
    }

    public static b i3() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b j3(Value value) {
        return (b) DEFAULT_INSTANCE.T0(value);
    }

    public static Value k3(InputStream inputStream) throws IOException {
        return (Value) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static Value l3(InputStream inputStream, o0 o0Var) throws IOException {
        return (Value) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static Value m3(ByteString byteString) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static Value n3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static Value o3(w wVar) throws IOException {
        return (Value) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static Value p3(w wVar, o0 o0Var) throws IOException {
        return (Value) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static Value q3(InputStream inputStream) throws IOException {
        return (Value) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static Value r3(InputStream inputStream, o0 o0Var) throws IOException {
        return (Value) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static Value s3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Value t3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static Value u3(byte[] bArr) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static Value v3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<Value> w3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void x3(boolean z10) {
        this.kindCase_ = 4;
        this.kind_ = Boolean.valueOf(z10);
    }

    /* access modifiers changed from: private */
    public void y3(o1.b bVar) {
        this.kind_ = bVar.c();
        this.kindCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void z3(o1 o1Var) {
        o1Var.getClass();
        this.kind_ = o1Var;
        this.kindCase_ = 6;
    }

    public int B1() {
        if (this.kindCase_ == 1) {
            return ((Integer) this.kind_).intValue();
        }
        return 0;
    }

    public NullValue C1() {
        if (this.kindCase_ != 1) {
            return NullValue.NULL_VALUE;
        }
        NullValue forNumber = NullValue.forNumber(((Integer) this.kind_).intValue());
        return forNumber == null ? NullValue.UNRECOGNIZED : forNumber;
    }

    public boolean J0() {
        return this.kindCase_ == 5;
    }

    public o1 K0() {
        return this.kindCase_ == 6 ? (o1) this.kind_ : o1.V2();
    }

    public boolean K1() {
        if (this.kindCase_ == 4) {
            return ((Boolean) this.kind_).booleanValue();
        }
        return false;
    }

    public ByteString O0() {
        return ByteString.copyFromUtf8(this.kindCase_ == 3 ? (String) this.kind_ : "");
    }

    public f3 Q0() {
        return this.kindCase_ == 5 ? (f3) this.kind_ : f3.F2();
    }

    public KindCase R0() {
        return KindCase.forNumber(this.kindCase_);
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10521a[methodToInvoke.ordinal()]) {
            case 1:
                return new Value();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", f3.class, o1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<Value> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (Value.class) {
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

    public boolean p1() {
        return this.kindCase_ == 6;
    }

    public double u1() {
        if (this.kindCase_ == 2) {
            return ((Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    public String y1() {
        return this.kindCase_ == 3 ? (String) this.kind_ : "";
    }
}
