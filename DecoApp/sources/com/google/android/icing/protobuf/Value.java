package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.f3;
import com.google.android.icing.protobuf.o1;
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
        static final /* synthetic */ int[] f15648a;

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
                f15648a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15648a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15648a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15648a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15648a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15648a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15648a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.Value.a.<clinit>():void");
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
            return ((Value) this.f15608b).B1();
        }

        public NullValue C1() {
            return ((Value) this.f15608b).C1();
        }

        public boolean J0() {
            return ((Value) this.f15608b).J0();
        }

        public o1 K0() {
            return ((Value) this.f15608b).K0();
        }

        public boolean K1() {
            return ((Value) this.f15608b).K1();
        }

        public ByteString O0() {
            return ((Value) this.f15608b).O0();
        }

        public f3 Q0() {
            return ((Value) this.f15608b).Q0();
        }

        public KindCase R0() {
            return ((Value) this.f15608b).R0();
        }

        public b c9() {
            U8();
            ((Value) this.f15608b).P9();
            return this;
        }

        public b d9() {
            U8();
            ((Value) this.f15608b).Q9();
            return this;
        }

        public b e9() {
            U8();
            ((Value) this.f15608b).R9();
            return this;
        }

        public b f9() {
            U8();
            ((Value) this.f15608b).S9();
            return this;
        }

        public b g9() {
            U8();
            ((Value) this.f15608b).T9();
            return this;
        }

        public b h9() {
            U8();
            ((Value) this.f15608b).U9();
            return this;
        }

        public b i9() {
            U8();
            ((Value) this.f15608b).V9();
            return this;
        }

        public b j9(o1 o1Var) {
            U8();
            ((Value) this.f15608b).X9(o1Var);
            return this;
        }

        public b k9(f3 f3Var) {
            U8();
            ((Value) this.f15608b).Y9(f3Var);
            return this;
        }

        public b l9(boolean z10) {
            U8();
            ((Value) this.f15608b).oa(z10);
            return this;
        }

        public b m9(o1.b bVar) {
            U8();
            ((Value) this.f15608b).pa(bVar);
            return this;
        }

        public b n9(o1 o1Var) {
            U8();
            ((Value) this.f15608b).qa(o1Var);
            return this;
        }

        public b o9(NullValue nullValue) {
            U8();
            ((Value) this.f15608b).ra(nullValue);
            return this;
        }

        public boolean p1() {
            return ((Value) this.f15608b).p1();
        }

        public b p9(int i10) {
            U8();
            ((Value) this.f15608b).sa(i10);
            return this;
        }

        public b q9(double d10) {
            U8();
            ((Value) this.f15608b).ta(d10);
            return this;
        }

        public b r9(String str) {
            U8();
            ((Value) this.f15608b).ua(str);
            return this;
        }

        public b s9(ByteString byteString) {
            U8();
            ((Value) this.f15608b).va(byteString);
            return this;
        }

        public b t9(f3.b bVar) {
            U8();
            ((Value) this.f15608b).wa(bVar);
            return this;
        }

        public double u1() {
            return ((Value) this.f15608b).u1();
        }

        public b u9(f3 f3Var) {
            U8();
            ((Value) this.f15608b).xa(f3Var);
            return this;
        }

        public String y1() {
            return ((Value) this.f15608b).y1();
        }
    }

    static {
        Value value = new Value();
        DEFAULT_INSTANCE = value;
        GeneratedMessageLite.t9(Value.class, value);
    }

    private Value() {
    }

    /* access modifiers changed from: private */
    public void P9() {
        if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    /* access modifiers changed from: private */
    public void R9() {
        if (this.kindCase_ == 6) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void S9() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void T9() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void U9() {
        if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void V9() {
        if (this.kindCase_ == 5) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    public static Value W9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void X9(o1 o1Var) {
        o1Var.getClass();
        GeneratedMessageLite generatedMessageLite = o1Var;
        if (this.kindCase_ == 6) {
            generatedMessageLite = o1Var;
            if (this.kind_ != o1.M9()) {
                generatedMessageLite = ((o1.b) o1.Q9((o1) this.kind_).Y8(o1Var)).x0();
            }
        }
        this.kind_ = generatedMessageLite;
        this.kindCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void Y9(f3 f3Var) {
        f3Var.getClass();
        GeneratedMessageLite generatedMessageLite = f3Var;
        if (this.kindCase_ == 5) {
            generatedMessageLite = f3Var;
            if (this.kind_ != f3.x9()) {
                generatedMessageLite = ((f3.b) f3.C9((f3) this.kind_).Y8(f3Var)).x0();
            }
        }
        this.kind_ = generatedMessageLite;
        this.kindCase_ = 5;
    }

    public static b Z9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b aa(Value value) {
        return (b) DEFAULT_INSTANCE.N7(value);
    }

    public static Value ba(InputStream inputStream) throws IOException {
        return (Value) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static Value ca(InputStream inputStream, o0 o0Var) throws IOException {
        return (Value) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static Value da(ByteString byteString) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static Value ea(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static Value fa(w wVar) throws IOException {
        return (Value) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static Value ga(w wVar, o0 o0Var) throws IOException {
        return (Value) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static Value ha(InputStream inputStream) throws IOException {
        return (Value) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static Value ia(InputStream inputStream, o0 o0Var) throws IOException {
        return (Value) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static Value ja(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Value ka(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static Value la(byte[] bArr) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static Value ma(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<Value> na() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void oa(boolean z10) {
        this.kindCase_ = 4;
        this.kind_ = Boolean.valueOf(z10);
    }

    /* access modifiers changed from: private */
    public void pa(o1.b bVar) {
        this.kind_ = bVar.c();
        this.kindCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void qa(o1 o1Var) {
        o1Var.getClass();
        this.kind_ = o1Var;
        this.kindCase_ = 6;
    }

    /* access modifiers changed from: private */
    public void ra(NullValue nullValue) {
        nullValue.getClass();
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(nullValue.getNumber());
    }

    /* access modifiers changed from: private */
    public void sa(int i10) {
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(i10);
    }

    /* access modifiers changed from: private */
    public void ta(double d10) {
        this.kindCase_ = 2;
        this.kind_ = Double.valueOf(d10);
    }

    /* access modifiers changed from: private */
    public void ua(String str) {
        str.getClass();
        this.kindCase_ = 3;
        this.kind_ = str;
    }

    /* access modifiers changed from: private */
    public void va(ByteString byteString) {
        byteString.getClass();
        a.v1(byteString);
        this.kindCase_ = 3;
        this.kind_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void wa(f3.b bVar) {
        this.kind_ = bVar.c();
        this.kindCase_ = 5;
    }

    /* access modifiers changed from: private */
    public void xa(f3 f3Var) {
        f3Var.getClass();
        this.kind_ = f3Var;
        this.kindCase_ = 5;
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
        return this.kindCase_ == 6 ? (o1) this.kind_ : o1.M9();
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
        return this.kindCase_ == 5 ? (f3) this.kind_ : f3.x9();
    }

    public KindCase R0() {
        return KindCase.forNumber(this.kindCase_);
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

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15648a[methodToInvoke.ordinal()]) {
            case 1:
                return new Value();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", f3.class, o1.class});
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
}
