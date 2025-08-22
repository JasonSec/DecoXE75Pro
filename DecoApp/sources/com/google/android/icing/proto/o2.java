package com.google.android.icing.proto;

import com.google.android.icing.proto.j0;
import com.google.android.icing.proto.q;
import com.google.android.icing.proto.u1;
import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class o2 extends GeneratedMessageLite<o2, b> implements p2 {
    /* access modifiers changed from: private */
    public static final o2 DEFAULT_INSTANCE;
    public static final int DOCUMENT_STORAGE_INFO_FIELD_NUMBER = 2;
    public static final int INDEX_STORAGE_INFO_FIELD_NUMBER = 4;
    private static volatile com.google.android.icing.protobuf.o2<o2> PARSER = null;
    public static final int SCHEMA_STORE_STORAGE_INFO_FIELD_NUMBER = 3;
    public static final int TOTAL_STORAGE_SIZE_FIELD_NUMBER = 1;
    private int bitField0_;
    private q documentStorageInfo_;
    private j0 indexStorageInfo_;
    private u1 schemaStoreStorageInfo_;
    private long totalStorageSize_;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15545a;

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
                f15545a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15545a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15545a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15545a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15545a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15545a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15545a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.o2.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<o2, b> implements p2 {
        private b() {
            super(o2.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean C3() {
            return ((o2) this.f15608b).C3();
        }

        public u1 M6() {
            return ((o2) this.f15608b).M6();
        }

        public boolean S3() {
            return ((o2) this.f15608b).S3();
        }

        public boolean Z4() {
            return ((o2) this.f15608b).Z4();
        }

        public b c9() {
            U8();
            ((o2) this.f15608b).K9();
            return this;
        }

        public boolean d5() {
            return ((o2) this.f15608b).d5();
        }

        public b d9() {
            U8();
            ((o2) this.f15608b).L9();
            return this;
        }

        public b e9() {
            U8();
            ((o2) this.f15608b).M9();
            return this;
        }

        public b f9() {
            U8();
            ((o2) this.f15608b).N9();
            return this;
        }

        public j0 g6() {
            return ((o2) this.f15608b).g6();
        }

        public b g9(q qVar) {
            U8();
            ((o2) this.f15608b).P9(qVar);
            return this;
        }

        public b h9(j0 j0Var) {
            U8();
            ((o2) this.f15608b).Q9(j0Var);
            return this;
        }

        public b i9(u1 u1Var) {
            U8();
            ((o2) this.f15608b).R9(u1Var);
            return this;
        }

        public b j9(q.b bVar) {
            U8();
            ((o2) this.f15608b).ha(bVar);
            return this;
        }

        public b k9(q qVar) {
            U8();
            ((o2) this.f15608b).ia(qVar);
            return this;
        }

        public q l4() {
            return ((o2) this.f15608b).l4();
        }

        public b l9(j0.b bVar) {
            U8();
            ((o2) this.f15608b).ja(bVar);
            return this;
        }

        public b m9(j0 j0Var) {
            U8();
            ((o2) this.f15608b).ka(j0Var);
            return this;
        }

        public b n9(u1.b bVar) {
            U8();
            ((o2) this.f15608b).la(bVar);
            return this;
        }

        public b o9(u1 u1Var) {
            U8();
            ((o2) this.f15608b).ma(u1Var);
            return this;
        }

        public b p9(long j10) {
            U8();
            ((o2) this.f15608b).na(j10);
            return this;
        }

        public long x8() {
            return ((o2) this.f15608b).x8();
        }
    }

    static {
        o2 o2Var = new o2();
        DEFAULT_INSTANCE = o2Var;
        GeneratedMessageLite.t9(o2.class, o2Var);
    }

    private o2() {
    }

    /* access modifiers changed from: private */
    public void K9() {
        this.documentStorageInfo_ = null;
        this.bitField0_ &= -3;
    }

    /* access modifiers changed from: private */
    public void L9() {
        this.indexStorageInfo_ = null;
        this.bitField0_ &= -9;
    }

    /* access modifiers changed from: private */
    public void M9() {
        this.schemaStoreStorageInfo_ = null;
        this.bitField0_ &= -5;
    }

    /* access modifiers changed from: private */
    public void N9() {
        this.bitField0_ &= -2;
        this.totalStorageSize_ = 0;
    }

    public static o2 O9() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void P9(q qVar) {
        qVar.getClass();
        q qVar2 = this.documentStorageInfo_;
        if (!(qVar2 == null || qVar2 == q.za())) {
            qVar = (q) ((q.b) q.Da(this.documentStorageInfo_).Y8(qVar)).x0();
        }
        this.documentStorageInfo_ = qVar;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void Q9(j0 j0Var) {
        j0Var.getClass();
        j0 j0Var2 = this.indexStorageInfo_;
        if (!(j0Var2 == null || j0Var2 == j0.U9())) {
            j0Var = (j0) ((j0.b) j0.W9(this.indexStorageInfo_).Y8(j0Var)).x0();
        }
        this.indexStorageInfo_ = j0Var;
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void R9(u1 u1Var) {
        u1Var.getClass();
        u1 u1Var2 = this.schemaStoreStorageInfo_;
        if (!(u1Var2 == null || u1Var2 == u1.I9())) {
            u1Var = (u1) ((u1.b) u1.K9(this.schemaStoreStorageInfo_).Y8(u1Var)).x0();
        }
        this.schemaStoreStorageInfo_ = u1Var;
        this.bitField0_ |= 4;
    }

    public static b S9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b T9(o2 o2Var) {
        return (b) DEFAULT_INSTANCE.N7(o2Var);
    }

    public static o2 U9(InputStream inputStream) throws IOException {
        return (o2) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static o2 V9(InputStream inputStream, o0 o0Var) throws IOException {
        return (o2) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static o2 W9(ByteString byteString) throws InvalidProtocolBufferException {
        return (o2) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static o2 X9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (o2) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static o2 Y9(w wVar) throws IOException {
        return (o2) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static o2 Z9(w wVar, o0 o0Var) throws IOException {
        return (o2) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static o2 aa(InputStream inputStream) throws IOException {
        return (o2) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static o2 ba(InputStream inputStream, o0 o0Var) throws IOException {
        return (o2) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static o2 ca(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (o2) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static o2 da(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (o2) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static o2 ea(byte[] bArr) throws InvalidProtocolBufferException {
        return (o2) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static o2 fa(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (o2) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static com.google.android.icing.protobuf.o2<o2> ga() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void ha(q.b bVar) {
        this.documentStorageInfo_ = (q) bVar.c();
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void ia(q qVar) {
        qVar.getClass();
        this.documentStorageInfo_ = qVar;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void ja(j0.b bVar) {
        this.indexStorageInfo_ = (j0) bVar.c();
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void ka(j0 j0Var) {
        j0Var.getClass();
        this.indexStorageInfo_ = j0Var;
        this.bitField0_ |= 8;
    }

    /* access modifiers changed from: private */
    public void la(u1.b bVar) {
        this.schemaStoreStorageInfo_ = (u1) bVar.c();
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void ma(u1 u1Var) {
        u1Var.getClass();
        this.schemaStoreStorageInfo_ = u1Var;
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void na(long j10) {
        this.bitField0_ |= 1;
        this.totalStorageSize_ = j10;
    }

    public boolean C3() {
        return (this.bitField0_ & 4) != 0;
    }

    public u1 M6() {
        u1 u1Var = this.schemaStoreStorageInfo_;
        return u1Var == null ? u1.I9() : u1Var;
    }

    public boolean S3() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean Z4() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean d5() {
        return (this.bitField0_ & 2) != 0;
    }

    public j0 g6() {
        j0 j0Var = this.indexStorageInfo_;
        return j0Var == null ? j0.U9() : j0Var;
    }

    public q l4() {
        q qVar = this.documentStorageInfo_;
        return qVar == null ? q.za() : qVar;
    }

    public long x8() {
        return this.totalStorageSize_;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15545a[methodToInvoke.ordinal()]) {
            case 1:
                return new o2();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0000\u0002\t\u0001\u0003\t\u0002\u0004\t\u0003", new Object[]{"bitField0_", "totalStorageSize_", "documentStorageInfo_", "schemaStoreStorageInfo_", "indexStorageInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.android.icing.protobuf.o2<o2> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (o2.class) {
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
