package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.MapFieldLite;
import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.o0;
import androidx.datastore.preferences.protobuf.o2;
import androidx.datastore.preferences.protobuf.s1;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.z1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class PreferencesProto {

    public static final class Value extends GeneratedMessageLite<Value, a> implements f {
        public static final int BOOLEAN_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final Value DEFAULT_INSTANCE;
        public static final int DOUBLE_FIELD_NUMBER = 7;
        public static final int FLOAT_FIELD_NUMBER = 2;
        public static final int INTEGER_FIELD_NUMBER = 3;
        public static final int LONG_FIELD_NUMBER = 4;
        private static volatile o2<Value> PARSER = null;
        public static final int STRING_FIELD_NUMBER = 5;
        public static final int STRING_SET_FIELD_NUMBER = 6;
        private int bitField0_;
        private int valueCase_ = 0;
        private Object value_;

        public enum ValueCase {
            BOOLEAN(1),
            FLOAT(2),
            INTEGER(3),
            LONG(4),
            STRING(5),
            STRING_SET(6),
            DOUBLE(7),
            VALUE_NOT_SET(0);
            
            private final int value;

            private ValueCase(int i10) {
                this.value = i10;
            }

            public static ValueCase forNumber(int i10) {
                switch (i10) {
                    case 0:
                        return VALUE_NOT_SET;
                    case 1:
                        return BOOLEAN;
                    case 2:
                        return FLOAT;
                    case 3:
                        return INTEGER;
                    case 4:
                        return LONG;
                    case 5:
                        return STRING;
                    case 6:
                        return STRING_SET;
                    case 7:
                        return DOUBLE;
                    default:
                        return null;
                }
            }

            @Deprecated
            public static ValueCase valueOf(int i10) {
                return forNumber(i10);
            }

            public int getNumber() {
                return this.value;
            }
        }

        public static final class a extends GeneratedMessageLite.b<Value, a> implements f {
            private a() {
                super(Value.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public ValueCase B() {
                return ((Value) this.f10481b).B();
            }

            public float C() {
                return ((Value) this.f10481b).C();
            }

            public boolean E() {
                return ((Value) this.f10481b).E();
            }

            public boolean F() {
                return ((Value) this.f10481b).F();
            }

            public boolean H() {
                return ((Value) this.f10481b).H();
            }

            public int L() {
                return ((Value) this.f10481b).L();
            }

            public d M() {
                return ((Value) this.f10481b).M();
            }

            public double P() {
                return ((Value) this.f10481b).P();
            }

            public boolean U() {
                return ((Value) this.f10481b).U();
            }

            public long V() {
                return ((Value) this.f10481b).V();
            }

            public a V1() {
                j1();
                ((Value) this.f10481b).X2();
                return this;
            }

            public a W1() {
                j1();
                ((Value) this.f10481b).Y2();
                return this;
            }

            public a Y1() {
                j1();
                ((Value) this.f10481b).Z2();
                return this;
            }

            public a Z1() {
                j1();
                ((Value) this.f10481b).a3();
                return this;
            }

            public ByteString a() {
                return ((Value) this.f10481b).a();
            }

            public boolean a0() {
                return ((Value) this.f10481b).a0();
            }

            public a a2() {
                j1();
                ((Value) this.f10481b).b3();
                return this;
            }

            public a b2() {
                j1();
                ((Value) this.f10481b).c3();
                return this;
            }

            public a c2() {
                j1();
                ((Value) this.f10481b).d3();
                return this;
            }

            public a d2() {
                j1();
                ((Value) this.f10481b).e3();
                return this;
            }

            public a e2(d dVar) {
                j1();
                ((Value) this.f10481b).g3(dVar);
                return this;
            }

            public a f2(boolean z10) {
                j1();
                ((Value) this.f10481b).w3(z10);
                return this;
            }

            public a g2(double d10) {
                j1();
                ((Value) this.f10481b).x3(d10);
                return this;
            }

            public String getString() {
                return ((Value) this.f10481b).getString();
            }

            public a h2(float f10) {
                j1();
                ((Value) this.f10481b).y3(f10);
                return this;
            }

            public a i2(int i10) {
                j1();
                ((Value) this.f10481b).z3(i10);
                return this;
            }

            public boolean j() {
                return ((Value) this.f10481b).j();
            }

            public a k2(long j10) {
                j1();
                ((Value) this.f10481b).A3(j10);
                return this;
            }

            public boolean l0() {
                return ((Value) this.f10481b).l0();
            }

            public a l2(String str) {
                j1();
                ((Value) this.f10481b).B3(str);
                return this;
            }

            public a m2(ByteString byteString) {
                j1();
                ((Value) this.f10481b).C3(byteString);
                return this;
            }

            public a n2(d.a aVar) {
                j1();
                ((Value) this.f10481b).D3(aVar);
                return this;
            }

            public a o2(d dVar) {
                j1();
                ((Value) this.f10481b).E3(dVar);
                return this;
            }

            public boolean r0() {
                return ((Value) this.f10481b).r0();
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
        public void A3(long j10) {
            this.valueCase_ = 4;
            this.value_ = Long.valueOf(j10);
        }

        /* access modifiers changed from: private */
        public void B3(String str) {
            str.getClass();
            this.valueCase_ = 5;
            this.value_ = str;
        }

        /* access modifiers changed from: private */
        public void C3(ByteString byteString) {
            byteString.getClass();
            this.valueCase_ = 5;
            this.value_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void D3(d.a aVar) {
            this.value_ = aVar.c();
            this.valueCase_ = 6;
        }

        /* access modifiers changed from: private */
        public void E3(d dVar) {
            dVar.getClass();
            this.value_ = dVar;
            this.valueCase_ = 6;
        }

        /* access modifiers changed from: private */
        public void X2() {
            if (this.valueCase_ == 1) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void Y2() {
            if (this.valueCase_ == 7) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void Z2() {
            if (this.valueCase_ == 2) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void a3() {
            if (this.valueCase_ == 3) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void b3() {
            if (this.valueCase_ == 4) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void c3() {
            if (this.valueCase_ == 5) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void d3() {
            if (this.valueCase_ == 6) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void e3() {
            this.valueCase_ = 0;
            this.value_ = null;
        }

        public static Value f3() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void g3(d dVar) {
            dVar.getClass();
            GeneratedMessageLite generatedMessageLite = dVar;
            if (this.valueCase_ == 6) {
                generatedMessageLite = dVar;
                if (this.value_ != d.P2()) {
                    generatedMessageLite = ((d.a) d.R2((d) this.value_).x1(dVar)).x0();
                }
            }
            this.value_ = generatedMessageLite;
            this.valueCase_ = 6;
        }

        public static a h3() {
            return (a) DEFAULT_INSTANCE.S0();
        }

        public static a i3(Value value) {
            return (a) DEFAULT_INSTANCE.T0(value);
        }

        public static Value j3(InputStream inputStream) throws IOException {
            return (Value) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
        }

        public static Value k3(InputStream inputStream, o0 o0Var) throws IOException {
            return (Value) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static Value l3(ByteString byteString) throws InvalidProtocolBufferException {
            return (Value) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
        }

        public static Value m3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (Value) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static Value n3(w wVar) throws IOException {
            return (Value) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
        }

        public static Value o3(w wVar, o0 o0Var) throws IOException {
            return (Value) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static Value p3(InputStream inputStream) throws IOException {
            return (Value) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
        }

        public static Value q3(InputStream inputStream, o0 o0Var) throws IOException {
            return (Value) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static Value r3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Value) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Value s3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (Value) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static Value t3(byte[] bArr) throws InvalidProtocolBufferException {
            return (Value) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
        }

        public static Value u3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (Value) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<Value> v3() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void w3(boolean z10) {
            this.valueCase_ = 1;
            this.value_ = Boolean.valueOf(z10);
        }

        /* access modifiers changed from: private */
        public void x3(double d10) {
            this.valueCase_ = 7;
            this.value_ = Double.valueOf(d10);
        }

        /* access modifiers changed from: private */
        public void y3(float f10) {
            this.valueCase_ = 2;
            this.value_ = Float.valueOf(f10);
        }

        /* access modifiers changed from: private */
        public void z3(int i10) {
            this.valueCase_ = 3;
            this.value_ = Integer.valueOf(i10);
        }

        public ValueCase B() {
            return ValueCase.forNumber(this.valueCase_);
        }

        public float C() {
            if (this.valueCase_ == 2) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        public boolean E() {
            return this.valueCase_ == 5;
        }

        public boolean F() {
            return this.valueCase_ == 3;
        }

        public boolean H() {
            return this.valueCase_ == 2;
        }

        public int L() {
            if (this.valueCase_ == 3) {
                return ((Integer) this.value_).intValue();
            }
            return 0;
        }

        public d M() {
            return this.valueCase_ == 6 ? (d) this.value_ : d.P2();
        }

        public double P() {
            if (this.valueCase_ == 7) {
                return ((Double) this.value_).doubleValue();
            }
            return 0.0d;
        }

        public boolean U() {
            return this.valueCase_ == 4;
        }

        public long V() {
            if (this.valueCase_ == 4) {
                return ((Long) this.value_).longValue();
            }
            return 0;
        }

        /* access modifiers changed from: protected */
        public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f10419a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Value();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000", new Object[]{"value_", "valueCase_", "bitField0_", d.class});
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

        public ByteString a() {
            return ByteString.copyFromUtf8(this.valueCase_ == 5 ? (String) this.value_ : "");
        }

        public boolean a0() {
            if (this.valueCase_ == 1) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        public String getString() {
            return this.valueCase_ == 5 ? (String) this.value_ : "";
        }

        public boolean j() {
            return this.valueCase_ == 1;
        }

        public boolean l0() {
            return this.valueCase_ == 7;
        }

        public boolean r0() {
            return this.valueCase_ == 6;
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10419a;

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
                f10419a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10419a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10419a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10419a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10419a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10419a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10419a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.PreferencesProto.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite<b, a> implements c {
        /* access modifiers changed from: private */
        public static final b DEFAULT_INSTANCE;
        private static volatile o2<b> PARSER = null;
        public static final int PREFERENCES_FIELD_NUMBER = 1;
        private MapFieldLite<String, Value> preferences_ = MapFieldLite.emptyMapField();

        public static final class a extends GeneratedMessageLite.b<b, a> implements c {
            private a() {
                super(b.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public a V1() {
                j1();
                ((b) this.f10481b).G2().clear();
                return this;
            }

            public a W1(Map<String, Value> map) {
                j1();
                ((b) this.f10481b).G2().putAll(map);
                return this;
            }

            public a Y1(String str, Value value) {
                str.getClass();
                value.getClass();
                j1();
                ((b) this.f10481b).G2().put(str, value);
                return this;
            }

            public a Z1(String str) {
                str.getClass();
                j1();
                ((b) this.f10481b).G2().remove(str);
                return this;
            }

            public Value g0(String str, Value value) {
                str.getClass();
                Map<String, Value> u02 = ((b) this.f10481b).u0();
                return u02.containsKey(str) ? u02.get(str) : value;
            }

            public int i() {
                return ((b) this.f10481b).u0().size();
            }

            @Deprecated
            public Map<String, Value> j0() {
                return u0();
            }

            public Value q0(String str) {
                str.getClass();
                Map<String, Value> u02 = ((b) this.f10481b).u0();
                if (u02.containsKey(str)) {
                    return u02.get(str);
                }
                throw new IllegalArgumentException();
            }

            public Map<String, Value> u0() {
                return Collections.unmodifiableMap(((b) this.f10481b).u0());
            }

            public boolean x(String str) {
                str.getClass();
                return ((b) this.f10481b).u0().containsKey(str);
            }
        }

        /* renamed from: androidx.datastore.preferences.PreferencesProto$b$b  reason: collision with other inner class name */
        private static final class C0088b {

            /* renamed from: a  reason: collision with root package name */
            static final s1<String, Value> f10420a = s1.f(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.f3());

            private C0088b() {
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            GeneratedMessageLite.B2(b.class, bVar);
        }

        private b() {
        }

        public static b F2() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public Map<String, Value> G2() {
            return H2();
        }

        private MapFieldLite<String, Value> H2() {
            if (!this.preferences_.isMutable()) {
                this.preferences_ = this.preferences_.mutableCopy();
            }
            return this.preferences_;
        }

        private MapFieldLite<String, Value> I2() {
            return this.preferences_;
        }

        public static a J2() {
            return (a) DEFAULT_INSTANCE.S0();
        }

        public static a K2(b bVar) {
            return (a) DEFAULT_INSTANCE.T0(bVar);
        }

        public static b L2(InputStream inputStream) throws IOException {
            return (b) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
        }

        public static b N2(InputStream inputStream, o0 o0Var) throws IOException {
            return (b) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static b O2(ByteString byteString) throws InvalidProtocolBufferException {
            return (b) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
        }

        public static b P2(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (b) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static b Q2(w wVar) throws IOException {
            return (b) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
        }

        public static b R2(w wVar, o0 o0Var) throws IOException {
            return (b) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static b S2(InputStream inputStream) throws IOException {
            return (b) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
        }

        public static b T2(InputStream inputStream, o0 o0Var) throws IOException {
            return (b) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static b U2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (b) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
        }

        public static b V2(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (b) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static b W2(byte[] bArr) throws InvalidProtocolBufferException {
            return (b) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
        }

        public static b X2(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (b) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<b> Y2() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: protected */
        public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f10419a[methodToInvoke.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", C0088b.f10420a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<b> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (b.class) {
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

        public Value g0(String str, Value value) {
            str.getClass();
            MapFieldLite<String, Value> I2 = I2();
            return I2.containsKey(str) ? I2.get(str) : value;
        }

        public int i() {
            return I2().size();
        }

        @Deprecated
        public Map<String, Value> j0() {
            return u0();
        }

        public Value q0(String str) {
            str.getClass();
            MapFieldLite<String, Value> I2 = I2();
            if (I2.containsKey(str)) {
                return I2.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Map<String, Value> u0() {
            return Collections.unmodifiableMap(I2());
        }

        public boolean x(String str) {
            str.getClass();
            return I2().containsKey(str);
        }
    }

    public interface c extends z1 {
        Value g0(String str, Value value);

        int i();

        @Deprecated
        Map<String, Value> j0();

        Value q0(String str);

        Map<String, Value> u0();

        boolean x(String str);
    }

    public static final class d extends GeneratedMessageLite<d, a> implements e {
        /* access modifiers changed from: private */
        public static final d DEFAULT_INSTANCE;
        private static volatile o2<d> PARSER = null;
        public static final int STRINGS_FIELD_NUMBER = 1;
        private h1.k<String> strings_ = GeneratedMessageLite.f1();

        public static final class a extends GeneratedMessageLite.b<d, a> implements e {
            private a() {
                super(d.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }

            public ByteString S(int i10) {
                return ((d) this.f10481b).S(i10);
            }

            public int T() {
                return ((d) this.f10481b).T();
            }

            public a V1(Iterable<String> iterable) {
                j1();
                ((d) this.f10481b).J2(iterable);
                return this;
            }

            public a W1(String str) {
                j1();
                ((d) this.f10481b).K2(str);
                return this;
            }

            public a Y1(ByteString byteString) {
                j1();
                ((d) this.f10481b).L2(byteString);
                return this;
            }

            public a Z1() {
                j1();
                ((d) this.f10481b).N2();
                return this;
            }

            public a a2(int i10, String str) {
                j1();
                ((d) this.f10481b).f3(i10, str);
                return this;
            }

            public String m0(int i10) {
                return ((d) this.f10481b).m0(i10);
            }

            public List<String> n0() {
                return Collections.unmodifiableList(((d) this.f10481b).n0());
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            GeneratedMessageLite.B2(d.class, dVar);
        }

        private d() {
        }

        /* access modifiers changed from: private */
        public void J2(Iterable<String> iterable) {
            O2();
            androidx.datastore.preferences.protobuf.a.b0(iterable, this.strings_);
        }

        /* access modifiers changed from: private */
        public void K2(String str) {
            str.getClass();
            O2();
            this.strings_.add(str);
        }

        /* access modifiers changed from: private */
        public void L2(ByteString byteString) {
            byteString.getClass();
            O2();
            this.strings_.add(byteString.toStringUtf8());
        }

        /* access modifiers changed from: private */
        public void N2() {
            this.strings_ = GeneratedMessageLite.f1();
        }

        private void O2() {
            if (!this.strings_.F()) {
                this.strings_ = GeneratedMessageLite.a2(this.strings_);
            }
        }

        public static d P2() {
            return DEFAULT_INSTANCE;
        }

        public static a Q2() {
            return (a) DEFAULT_INSTANCE.S0();
        }

        public static a R2(d dVar) {
            return (a) DEFAULT_INSTANCE.T0(dVar);
        }

        public static d S2(InputStream inputStream) throws IOException {
            return (d) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
        }

        public static d T2(InputStream inputStream, o0 o0Var) throws IOException {
            return (d) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static d U2(ByteString byteString) throws InvalidProtocolBufferException {
            return (d) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
        }

        public static d V2(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (d) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static d W2(w wVar) throws IOException {
            return (d) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
        }

        public static d X2(w wVar, o0 o0Var) throws IOException {
            return (d) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static d Y2(InputStream inputStream) throws IOException {
            return (d) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
        }

        public static d Z2(InputStream inputStream, o0 o0Var) throws IOException {
            return (d) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static d a3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (d) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
        }

        public static d b3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (d) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static d c3(byte[] bArr) throws InvalidProtocolBufferException {
            return (d) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
        }

        public static d d3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (d) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<d> e3() {
            return DEFAULT_INSTANCE.O1();
        }

        /* access modifiers changed from: private */
        public void f3(int i10, String str) {
            str.getClass();
            O2();
            this.strings_.set(i10, str);
        }

        public ByteString S(int i10) {
            return ByteString.copyFromUtf8(this.strings_.get(i10));
        }

        public int T() {
            return this.strings_.size();
        }

        /* access modifiers changed from: protected */
        public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f10419a[methodToInvoke.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<d> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (d.class) {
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

        public String m0(int i10) {
            return this.strings_.get(i10);
        }

        public List<String> n0() {
            return this.strings_;
        }
    }

    public interface e extends z1 {
        ByteString S(int i10);

        int T();

        String m0(int i10);

        List<String> n0();
    }

    public interface f extends z1 {
        Value.ValueCase B();

        float C();

        boolean E();

        boolean F();

        boolean H();

        int L();

        d M();

        double P();

        boolean U();

        long V();

        ByteString a();

        boolean a0();

        String getString();

        boolean j();

        boolean l0();

        boolean r0();
    }

    private PreferencesProto() {
    }

    public static void a(o0 o0Var) {
    }
}
