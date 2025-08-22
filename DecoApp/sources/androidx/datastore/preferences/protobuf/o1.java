package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.Value;
import androidx.datastore.preferences.protobuf.h1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class o1 extends GeneratedMessageLite<o1, b> implements p1 {
    /* access modifiers changed from: private */
    public static final o1 DEFAULT_INSTANCE;
    private static volatile o2<o1> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private h1.k<Value> values_ = GeneratedMessageLite.f1();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10729a;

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
                f10729a = r0
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10729a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10729a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10729a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10729a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10729a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10729a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r1 = androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.o1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<o1, b> implements p1 {
        private b() {
            super(o1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public List<Value> F1() {
            return Collections.unmodifiableList(((o1) this.f10481b).F1());
        }

        public Value M1(int i10) {
            return ((o1) this.f10481b).M1(i10);
        }

        public int P0() {
            return ((o1) this.f10481b).P0();
        }

        public b V1(Iterable<? extends Value> iterable) {
            j1();
            ((o1) this.f10481b).O2(iterable);
            return this;
        }

        public b W1(int i10, Value.b bVar) {
            j1();
            ((o1) this.f10481b).P2(i10, bVar);
            return this;
        }

        public b Y1(int i10, Value value) {
            j1();
            ((o1) this.f10481b).Q2(i10, value);
            return this;
        }

        public b Z1(Value.b bVar) {
            j1();
            ((o1) this.f10481b).R2(bVar);
            return this;
        }

        public b a2(Value value) {
            j1();
            ((o1) this.f10481b).S2(value);
            return this;
        }

        public b b2() {
            j1();
            ((o1) this.f10481b).T2();
            return this;
        }

        public b c2(int i10) {
            j1();
            ((o1) this.f10481b).n3(i10);
            return this;
        }

        public b d2(int i10, Value.b bVar) {
            j1();
            ((o1) this.f10481b).o3(i10, bVar);
            return this;
        }

        public b e2(int i10, Value value) {
            j1();
            ((o1) this.f10481b).p3(i10, value);
            return this;
        }
    }

    static {
        o1 o1Var = new o1();
        DEFAULT_INSTANCE = o1Var;
        GeneratedMessageLite.B2(o1.class, o1Var);
    }

    private o1() {
    }

    /* access modifiers changed from: private */
    public void O2(Iterable<? extends Value> iterable) {
        U2();
        a.b0(iterable, this.values_);
    }

    /* access modifiers changed from: private */
    public void P2(int i10, Value.b bVar) {
        U2();
        this.values_.add(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void Q2(int i10, Value value) {
        value.getClass();
        U2();
        this.values_.add(i10, value);
    }

    /* access modifiers changed from: private */
    public void R2(Value.b bVar) {
        U2();
        this.values_.add(bVar.c());
    }

    /* access modifiers changed from: private */
    public void S2(Value value) {
        value.getClass();
        U2();
        this.values_.add(value);
    }

    /* access modifiers changed from: private */
    public void T2() {
        this.values_ = GeneratedMessageLite.f1();
    }

    private void U2() {
        if (!this.values_.F()) {
            this.values_ = GeneratedMessageLite.a2(this.values_);
        }
    }

    public static o1 V2() {
        return DEFAULT_INSTANCE;
    }

    public static b Y2() {
        return (b) DEFAULT_INSTANCE.S0();
    }

    public static b Z2(o1 o1Var) {
        return (b) DEFAULT_INSTANCE.T0(o1Var);
    }

    public static o1 a3(InputStream inputStream) throws IOException {
        return (o1) GeneratedMessageLite.f2(DEFAULT_INSTANCE, inputStream);
    }

    public static o1 b3(InputStream inputStream, o0 o0Var) throws IOException {
        return (o1) GeneratedMessageLite.g2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static o1 c3(ByteString byteString) throws InvalidProtocolBufferException {
        return (o1) GeneratedMessageLite.h2(DEFAULT_INSTANCE, byteString);
    }

    public static o1 d3(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (o1) GeneratedMessageLite.i2(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static o1 e3(w wVar) throws IOException {
        return (o1) GeneratedMessageLite.k2(DEFAULT_INSTANCE, wVar);
    }

    public static o1 f3(w wVar, o0 o0Var) throws IOException {
        return (o1) GeneratedMessageLite.l2(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static o1 g3(InputStream inputStream) throws IOException {
        return (o1) GeneratedMessageLite.m2(DEFAULT_INSTANCE, inputStream);
    }

    public static o1 h3(InputStream inputStream, o0 o0Var) throws IOException {
        return (o1) GeneratedMessageLite.n2(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static o1 i3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (o1) GeneratedMessageLite.o2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static o1 j3(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (o1) GeneratedMessageLite.p2(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static o1 k3(byte[] bArr) throws InvalidProtocolBufferException {
        return (o1) GeneratedMessageLite.q2(DEFAULT_INSTANCE, bArr);
    }

    public static o1 l3(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (o1) GeneratedMessageLite.r2(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<o1> m3() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void n3(int i10) {
        U2();
        this.values_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void o3(int i10, Value.b bVar) {
        U2();
        this.values_.set(i10, bVar.c());
    }

    /* access modifiers changed from: private */
    public void p3(int i10, Value value) {
        value.getClass();
        U2();
        this.values_.set(i10, value);
    }

    public List<Value> F1() {
        return this.values_;
    }

    public Value M1(int i10) {
        return this.values_.get(i10);
    }

    public int P0() {
        return this.values_.size();
    }

    /* access modifiers changed from: protected */
    public final Object W0(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f10729a[methodToInvoke.ordinal()]) {
            case 1:
                return new o1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.c2(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", Value.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<o1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (o1.class) {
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

    public z3 W2(int i10) {
        return this.values_.get(i10);
    }

    public List<? extends z3> X2() {
        return this.values_;
    }
}
