package com.google.android.icing.proto;

import com.google.android.icing.proto.PropertyConfigProto;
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

public final class w1 extends GeneratedMessageLite<w1, b> implements x1 {
    /* access modifiers changed from: private */
    public static final w1 DEFAULT_INSTANCE;
    private static volatile o2<w1> PARSER = null;
    public static final int PROPERTIES_FIELD_NUMBER = 4;
    public static final int SCHEMA_TYPE_FIELD_NUMBER = 1;
    public static final int VERSION_FIELD_NUMBER = 5;
    private int bitField0_;
    private h1.k<PropertyConfigProto> properties_ = GeneratedMessageLite.F8();
    private String schemaType_ = "";
    private int version_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15557a;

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
                f15557a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15557a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15557a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15557a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15557a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15557a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15557a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.w1.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<w1, b> implements x1 {
        private b() {
            super(w1.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public ByteString B() {
            return ((w1) this.f15608b).B();
        }

        public PropertyConfigProto M0(int i10) {
            return ((w1) this.f15608b).M0(i10);
        }

        public List<PropertyConfigProto> R1() {
            return Collections.unmodifiableList(((w1) this.f15608b).R1());
        }

        public b c9(Iterable<? extends PropertyConfigProto> iterable) {
            U8();
            ((w1) this.f15608b).K9(iterable);
            return this;
        }

        public b d9(int i10, PropertyConfigProto.b bVar) {
            U8();
            ((w1) this.f15608b).L9(i10, bVar);
            return this;
        }

        public b e9(int i10, PropertyConfigProto propertyConfigProto) {
            U8();
            ((w1) this.f15608b).M9(i10, propertyConfigProto);
            return this;
        }

        public b f9(PropertyConfigProto.b bVar) {
            U8();
            ((w1) this.f15608b).N9(bVar);
            return this;
        }

        public b g9(PropertyConfigProto propertyConfigProto) {
            U8();
            ((w1) this.f15608b).O9(propertyConfigProto);
            return this;
        }

        public String getSchemaType() {
            return ((w1) this.f15608b).getSchemaType();
        }

        public int getVersion() {
            return ((w1) this.f15608b).getVersion();
        }

        public b h9() {
            U8();
            ((w1) this.f15608b).P9();
            return this;
        }

        public b i9() {
            U8();
            ((w1) this.f15608b).Q9();
            return this;
        }

        public boolean j1() {
            return ((w1) this.f15608b).j1();
        }

        public b j9() {
            U8();
            ((w1) this.f15608b).R9();
            return this;
        }

        public b k9(int i10) {
            U8();
            ((w1) this.f15608b).la(i10);
            return this;
        }

        public b l9(int i10, PropertyConfigProto.b bVar) {
            U8();
            ((w1) this.f15608b).ma(i10, bVar);
            return this;
        }

        public int m1() {
            return ((w1) this.f15608b).m1();
        }

        public b m9(int i10, PropertyConfigProto propertyConfigProto) {
            U8();
            ((w1) this.f15608b).na(i10, propertyConfigProto);
            return this;
        }

        public b n9(String str) {
            U8();
            ((w1) this.f15608b).oa(str);
            return this;
        }

        public b o9(ByteString byteString) {
            U8();
            ((w1) this.f15608b).pa(byteString);
            return this;
        }

        public b p9(int i10) {
            U8();
            ((w1) this.f15608b).qa(i10);
            return this;
        }

        public boolean x() {
            return ((w1) this.f15608b).x();
        }
    }

    static {
        w1 w1Var = new w1();
        DEFAULT_INSTANCE = w1Var;
        GeneratedMessageLite.t9(w1.class, w1Var);
    }

    private w1() {
    }

    /* access modifiers changed from: private */
    public void K9(Iterable<? extends PropertyConfigProto> iterable) {
        S9();
        com.google.android.icing.protobuf.a.b0(iterable, this.properties_);
    }

    /* access modifiers changed from: private */
    public void L9(int i10, PropertyConfigProto.b bVar) {
        S9();
        this.properties_.add(i10, (PropertyConfigProto) bVar.c());
    }

    /* access modifiers changed from: private */
    public void M9(int i10, PropertyConfigProto propertyConfigProto) {
        propertyConfigProto.getClass();
        S9();
        this.properties_.add(i10, propertyConfigProto);
    }

    /* access modifiers changed from: private */
    public void N9(PropertyConfigProto.b bVar) {
        S9();
        this.properties_.add((PropertyConfigProto) bVar.c());
    }

    /* access modifiers changed from: private */
    public void O9(PropertyConfigProto propertyConfigProto) {
        propertyConfigProto.getClass();
        S9();
        this.properties_.add(propertyConfigProto);
    }

    /* access modifiers changed from: private */
    public void P9() {
        this.properties_ = GeneratedMessageLite.F8();
    }

    /* access modifiers changed from: private */
    public void Q9() {
        this.bitField0_ &= -2;
        this.schemaType_ = T9().getSchemaType();
    }

    /* access modifiers changed from: private */
    public void R9() {
        this.bitField0_ &= -3;
        this.version_ = 0;
    }

    private void S9() {
        if (!this.properties_.F()) {
            this.properties_ = GeneratedMessageLite.V8(this.properties_);
        }
    }

    public static w1 T9() {
        return DEFAULT_INSTANCE;
    }

    public static b W9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b X9(w1 w1Var) {
        return (b) DEFAULT_INSTANCE.N7(w1Var);
    }

    public static w1 Y9(InputStream inputStream) throws IOException {
        return (w1) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static w1 Z9(InputStream inputStream, o0 o0Var) throws IOException {
        return (w1) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static w1 aa(ByteString byteString) throws InvalidProtocolBufferException {
        return (w1) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static w1 ba(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (w1) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static w1 ca(w wVar) throws IOException {
        return (w1) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static w1 da(w wVar, o0 o0Var) throws IOException {
        return (w1) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static w1 ea(InputStream inputStream) throws IOException {
        return (w1) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static w1 fa(InputStream inputStream, o0 o0Var) throws IOException {
        return (w1) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static w1 ga(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (w1) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static w1 ha(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (w1) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static w1 ia(byte[] bArr) throws InvalidProtocolBufferException {
        return (w1) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static w1 ja(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (w1) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<w1> ka() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void la(int i10) {
        S9();
        this.properties_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void ma(int i10, PropertyConfigProto.b bVar) {
        S9();
        this.properties_.set(i10, (PropertyConfigProto) bVar.c());
    }

    /* access modifiers changed from: private */
    public void na(int i10, PropertyConfigProto propertyConfigProto) {
        propertyConfigProto.getClass();
        S9();
        this.properties_.set(i10, propertyConfigProto);
    }

    /* access modifiers changed from: private */
    public void oa(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.schemaType_ = str;
    }

    /* access modifiers changed from: private */
    public void pa(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 1;
        this.schemaType_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void qa(int i10) {
        this.bitField0_ |= 2;
        this.version_ = i10;
    }

    public ByteString B() {
        return ByteString.copyFromUtf8(this.schemaType_);
    }

    public PropertyConfigProto M0(int i10) {
        return this.properties_.get(i10);
    }

    public List<PropertyConfigProto> R1() {
        return this.properties_;
    }

    public b1 U9(int i10) {
        return this.properties_.get(i10);
    }

    public List<? extends b1> V9() {
        return this.properties_;
    }

    public String getSchemaType() {
        return this.schemaType_;
    }

    public int getVersion() {
        return this.version_;
    }

    public boolean j1() {
        return (this.bitField0_ & 2) != 0;
    }

    public int m1() {
        return this.properties_.size();
    }

    public boolean x() {
        return (this.bitField0_ & 1) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15557a[methodToInvoke.ordinal()]) {
            case 1:
                return new w1();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0005\u0003\u0000\u0001\u0000\u0001\b\u0000\u0004\u001b\u0005\u0004\u0001", new Object[]{"bitField0_", "schemaType_", "properties_", PropertyConfigProto.class, "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<w1> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (w1.class) {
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
