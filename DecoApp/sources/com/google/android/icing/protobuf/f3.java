package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

public final class f3 extends GeneratedMessageLite<f3, b> implements g3 {
    /* access modifiers changed from: private */
    public static final f3 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile o2<f3> PARSER;
    private MapFieldLite<String, Value> fields_ = MapFieldLite.emptyMapField();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15727a;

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
                f15727a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15727a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15727a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15727a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15727a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15727a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15727a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.f3.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<f3, b> implements g3 {
        private b() {
            super(f3.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public Value T1(String str) {
            str.getClass();
            Map<String, Value> o12 = ((f3) this.f15608b).o1();
            if (o12.containsKey(str)) {
                return o12.get(str);
            }
            throw new IllegalArgumentException();
        }

        public b c9() {
            U8();
            ((f3) this.f15608b).y9().clear();
            return this;
        }

        public b d9(Map<String, Value> map) {
            U8();
            ((f3) this.f15608b).y9().putAll(map);
            return this;
        }

        public b e9(String str, Value value) {
            str.getClass();
            value.getClass();
            U8();
            ((f3) this.f15608b).y9().put(str, value);
            return this;
        }

        public b f9(String str) {
            str.getClass();
            U8();
            ((f3) this.f15608b).y9().remove(str);
            return this;
        }

        public int o() {
            return ((f3) this.f15608b).o1().size();
        }

        public Map<String, Value> o1() {
            return Collections.unmodifiableMap(((f3) this.f15608b).o1());
        }

        public boolean r1(String str) {
            str.getClass();
            return ((f3) this.f15608b).o1().containsKey(str);
        }

        public Value r4(String str, Value value) {
            str.getClass();
            Map<String, Value> o12 = ((f3) this.f15608b).o1();
            return o12.containsKey(str) ? o12.get(str) : value;
        }

        @Deprecated
        public Map<String, Value> t0() {
            return o1();
        }
    }

    private static final class c {

        /* renamed from: a  reason: collision with root package name */
        static final s1<String, Value> f15728a = s1.f(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.W9());

        private c() {
        }
    }

    static {
        f3 f3Var = new f3();
        DEFAULT_INSTANCE = f3Var;
        GeneratedMessageLite.t9(f3.class, f3Var);
    }

    private f3() {
    }

    private MapFieldLite<String, Value> A9() {
        if (!this.fields_.isMutable()) {
            this.fields_ = this.fields_.mutableCopy();
        }
        return this.fields_;
    }

    public static b B9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b C9(f3 f3Var) {
        return (b) DEFAULT_INSTANCE.N7(f3Var);
    }

    public static f3 D9(InputStream inputStream) throws IOException {
        return (f3) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static f3 E9(InputStream inputStream, o0 o0Var) throws IOException {
        return (f3) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f3 F9(ByteString byteString) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static f3 G9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static f3 H9(w wVar) throws IOException {
        return (f3) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static f3 I9(w wVar, o0 o0Var) throws IOException {
        return (f3) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static f3 J9(InputStream inputStream) throws IOException {
        return (f3) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static f3 K9(InputStream inputStream, o0 o0Var) throws IOException {
        return (f3) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static f3 L9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f3 M9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static f3 N9(byte[] bArr) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static f3 O9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (f3) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<f3> P9() {
        return DEFAULT_INSTANCE.O1();
    }

    public static f3 x9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public Map<String, Value> y9() {
        return A9();
    }

    private MapFieldLite<String, Value> z9() {
        return this.fields_;
    }

    public Value T1(String str) {
        str.getClass();
        MapFieldLite<String, Value> z92 = z9();
        if (z92.containsKey(str)) {
            return z92.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int o() {
        return z9().size();
    }

    public Map<String, Value> o1() {
        return Collections.unmodifiableMap(z9());
    }

    public boolean r1(String str) {
        str.getClass();
        return z9().containsKey(str);
    }

    public Value r4(String str, Value value) {
        str.getClass();
        MapFieldLite<String, Value> z92 = z9();
        return z92.containsKey(str) ? z92.get(str) : value;
    }

    @Deprecated
    public Map<String, Value> t0() {
        return o1();
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15727a[methodToInvoke.ordinal()]) {
            case 1:
                return new f3();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.f15728a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<f3> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (f3.class) {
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
