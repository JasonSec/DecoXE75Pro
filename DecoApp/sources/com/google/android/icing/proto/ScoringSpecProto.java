package com.google.android.icing.proto;

import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.h1;
import com.google.android.icing.protobuf.o0;
import com.google.android.icing.protobuf.o2;
import com.google.android.icing.protobuf.w;
import com.google.android.icing.protobuf.z1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ScoringSpecProto extends GeneratedMessageLite<ScoringSpecProto, b> implements z1 {
    /* access modifiers changed from: private */
    public static final ScoringSpecProto DEFAULT_INSTANCE;
    public static final int ORDER_BY_FIELD_NUMBER = 2;
    private static volatile o2<ScoringSpecProto> PARSER = null;
    public static final int RANK_BY_FIELD_NUMBER = 1;
    private int bitField0_;
    private int orderBy_;
    private int rankBy_;

    public static final class Order extends GeneratedMessageLite<Order, a> implements c {
        /* access modifiers changed from: private */
        public static final Order DEFAULT_INSTANCE;
        private static volatile o2<Order> PARSER;

        public enum Code implements h1.c {
            DESC(0),
            ASC(1);
            
            public static final int ASC_VALUE = 1;
            public static final int DESC_VALUE = 0;
            private static final h1.d<Code> internalValueMap = null;
            private final int value;

            class a implements h1.d<Code> {
                a() {
                }

                /* renamed from: b */
                public Code a(int i10) {
                    return Code.forNumber(i10);
                }
            }

            private static final class b implements h1.e {

                /* renamed from: a  reason: collision with root package name */
                static final h1.e f15510a = null;

                static {
                    f15510a = new b();
                }

                private b() {
                }

                public boolean a(int i10) {
                    return Code.forNumber(i10) != null;
                }
            }

            static {
                internalValueMap = new a();
            }

            private Code(int i10) {
                this.value = i10;
            }

            public static Code forNumber(int i10) {
                if (i10 == 0) {
                    return DESC;
                }
                if (i10 != 1) {
                    return null;
                }
                return ASC;
            }

            public static h1.d<Code> internalGetValueMap() {
                return internalValueMap;
            }

            public static h1.e internalGetVerifier() {
                return b.f15510a;
            }

            @Deprecated
            public static Code valueOf(int i10) {
                return forNumber(i10);
            }

            public final int getNumber() {
                return this.value;
            }
        }

        public static final class a extends GeneratedMessageLite.b<Order, a> implements c {
            private a() {
                super(Order.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }
        }

        static {
            Order order = new Order();
            DEFAULT_INSTANCE = order;
            GeneratedMessageLite.t9(Order.class, order);
        }

        private Order() {
        }

        public static Order A9(InputStream inputStream, o0 o0Var) throws IOException {
            return (Order) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static Order B9(ByteString byteString) throws InvalidProtocolBufferException {
            return (Order) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static Order C9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (Order) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static Order D9(w wVar) throws IOException {
            return (Order) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static Order E9(w wVar, o0 o0Var) throws IOException {
            return (Order) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static Order F9(InputStream inputStream) throws IOException {
            return (Order) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static Order G9(InputStream inputStream, o0 o0Var) throws IOException {
            return (Order) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static Order H9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Order) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Order I9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (Order) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static Order J9(byte[] bArr) throws InvalidProtocolBufferException {
            return (Order) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static Order K9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (Order) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<Order> L9() {
            return DEFAULT_INSTANCE.O1();
        }

        public static Order w9() {
            return DEFAULT_INSTANCE;
        }

        public static a x9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a y9(Order order) {
            return (a) DEFAULT_INSTANCE.N7(order);
        }

        public static Order z9(InputStream inputStream) throws IOException {
            return (Order) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15512a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Order();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<Order> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (Order.class) {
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

    public static final class RankingStrategy extends GeneratedMessageLite<RankingStrategy, a> implements d {
        /* access modifiers changed from: private */
        public static final RankingStrategy DEFAULT_INSTANCE;
        private static volatile o2<RankingStrategy> PARSER;

        public enum Code implements h1.c {
            NONE(0),
            DOCUMENT_SCORE(1),
            CREATION_TIMESTAMP(2),
            USAGE_TYPE1_COUNT(3),
            USAGE_TYPE2_COUNT(4),
            USAGE_TYPE3_COUNT(5),
            USAGE_TYPE1_LAST_USED_TIMESTAMP(6),
            USAGE_TYPE2_LAST_USED_TIMESTAMP(7),
            USAGE_TYPE3_LAST_USED_TIMESTAMP(8),
            RELEVANCE_SCORE(9);
            
            public static final int CREATION_TIMESTAMP_VALUE = 2;
            public static final int DOCUMENT_SCORE_VALUE = 1;
            public static final int NONE_VALUE = 0;
            public static final int RELEVANCE_SCORE_VALUE = 9;
            public static final int USAGE_TYPE1_COUNT_VALUE = 3;
            public static final int USAGE_TYPE1_LAST_USED_TIMESTAMP_VALUE = 6;
            public static final int USAGE_TYPE2_COUNT_VALUE = 4;
            public static final int USAGE_TYPE2_LAST_USED_TIMESTAMP_VALUE = 7;
            public static final int USAGE_TYPE3_COUNT_VALUE = 5;
            public static final int USAGE_TYPE3_LAST_USED_TIMESTAMP_VALUE = 8;
            private static final h1.d<Code> internalValueMap = null;
            private final int value;

            class a implements h1.d<Code> {
                a() {
                }

                /* renamed from: b */
                public Code a(int i10) {
                    return Code.forNumber(i10);
                }
            }

            private static final class b implements h1.e {

                /* renamed from: a  reason: collision with root package name */
                static final h1.e f15511a = null;

                static {
                    f15511a = new b();
                }

                private b() {
                }

                public boolean a(int i10) {
                    return Code.forNumber(i10) != null;
                }
            }

            static {
                internalValueMap = new a();
            }

            private Code(int i10) {
                this.value = i10;
            }

            public static Code forNumber(int i10) {
                switch (i10) {
                    case 0:
                        return NONE;
                    case 1:
                        return DOCUMENT_SCORE;
                    case 2:
                        return CREATION_TIMESTAMP;
                    case 3:
                        return USAGE_TYPE1_COUNT;
                    case 4:
                        return USAGE_TYPE2_COUNT;
                    case 5:
                        return USAGE_TYPE3_COUNT;
                    case 6:
                        return USAGE_TYPE1_LAST_USED_TIMESTAMP;
                    case 7:
                        return USAGE_TYPE2_LAST_USED_TIMESTAMP;
                    case 8:
                        return USAGE_TYPE3_LAST_USED_TIMESTAMP;
                    case 9:
                        return RELEVANCE_SCORE;
                    default:
                        return null;
                }
            }

            public static h1.d<Code> internalGetValueMap() {
                return internalValueMap;
            }

            public static h1.e internalGetVerifier() {
                return b.f15511a;
            }

            @Deprecated
            public static Code valueOf(int i10) {
                return forNumber(i10);
            }

            public final int getNumber() {
                return this.value;
            }
        }

        public static final class a extends GeneratedMessageLite.b<RankingStrategy, a> implements d {
            private a() {
                super(RankingStrategy.DEFAULT_INSTANCE);
            }

            /* synthetic */ a(a aVar) {
                this();
            }
        }

        static {
            RankingStrategy rankingStrategy = new RankingStrategy();
            DEFAULT_INSTANCE = rankingStrategy;
            GeneratedMessageLite.t9(RankingStrategy.class, rankingStrategy);
        }

        private RankingStrategy() {
        }

        public static RankingStrategy A9(InputStream inputStream, o0 o0Var) throws IOException {
            return (RankingStrategy) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static RankingStrategy B9(ByteString byteString) throws InvalidProtocolBufferException {
            return (RankingStrategy) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
        }

        public static RankingStrategy C9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            return (RankingStrategy) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
        }

        public static RankingStrategy D9(w wVar) throws IOException {
            return (RankingStrategy) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
        }

        public static RankingStrategy E9(w wVar, o0 o0Var) throws IOException {
            return (RankingStrategy) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
        }

        public static RankingStrategy F9(InputStream inputStream) throws IOException {
            return (RankingStrategy) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
        }

        public static RankingStrategy G9(InputStream inputStream, o0 o0Var) throws IOException {
            return (RankingStrategy) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
        }

        public static RankingStrategy H9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RankingStrategy) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
        }

        public static RankingStrategy I9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
            return (RankingStrategy) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
        }

        public static RankingStrategy J9(byte[] bArr) throws InvalidProtocolBufferException {
            return (RankingStrategy) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
        }

        public static RankingStrategy K9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return (RankingStrategy) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
        }

        public static o2<RankingStrategy> L9() {
            return DEFAULT_INSTANCE.O1();
        }

        public static RankingStrategy w9() {
            return DEFAULT_INSTANCE;
        }

        public static a x9() {
            return (a) DEFAULT_INSTANCE.Q5();
        }

        public static a y9(RankingStrategy rankingStrategy) {
            return (a) DEFAULT_INSTANCE.N7(rankingStrategy);
        }

        public static RankingStrategy z9(InputStream inputStream) throws IOException {
            return (RankingStrategy) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
        }

        /* access modifiers changed from: protected */
        public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f15512a[methodToInvoke.ordinal()]) {
                case 1:
                    return new RankingStrategy();
                case 2:
                    return new a((a) null);
                case 3:
                    return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o2<RankingStrategy> o2Var = PARSER;
                    if (o2Var == null) {
                        synchronized (RankingStrategy.class) {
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

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15512a;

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
                f15512a = r0
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15512a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15512a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15512a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15512a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15512a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15512a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.android.icing.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.proto.ScoringSpecProto.a.<clinit>():void");
        }
    }

    public static final class b extends GeneratedMessageLite.b<ScoringSpecProto, b> implements z1 {
        private b() {
            super(ScoringSpecProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean A7() {
            return ((ScoringSpecProto) this.f15608b).A7();
        }

        public Order.Code D5() {
            return ((ScoringSpecProto) this.f15608b).D5();
        }

        public b c9() {
            U8();
            ((ScoringSpecProto) this.f15608b).A9();
            return this;
        }

        public b d9() {
            U8();
            ((ScoringSpecProto) this.f15608b).B9();
            return this;
        }

        public b e9(Order.Code code) {
            U8();
            ((ScoringSpecProto) this.f15608b).S9(code);
            return this;
        }

        public b f9(RankingStrategy.Code code) {
            U8();
            ((ScoringSpecProto) this.f15608b).T9(code);
            return this;
        }

        public RankingStrategy.Code g4() {
            return ((ScoringSpecProto) this.f15608b).g4();
        }

        public boolean y2() {
            return ((ScoringSpecProto) this.f15608b).y2();
        }
    }

    public interface c extends z1 {
    }

    public interface d extends z1 {
    }

    static {
        ScoringSpecProto scoringSpecProto = new ScoringSpecProto();
        DEFAULT_INSTANCE = scoringSpecProto;
        GeneratedMessageLite.t9(ScoringSpecProto.class, scoringSpecProto);
    }

    private ScoringSpecProto() {
    }

    /* access modifiers changed from: private */
    public void A9() {
        this.bitField0_ &= -3;
        this.orderBy_ = 0;
    }

    /* access modifiers changed from: private */
    public void B9() {
        this.bitField0_ &= -2;
        this.rankBy_ = 0;
    }

    public static ScoringSpecProto C9() {
        return DEFAULT_INSTANCE;
    }

    public static b D9() {
        return (b) DEFAULT_INSTANCE.Q5();
    }

    public static b E9(ScoringSpecProto scoringSpecProto) {
        return (b) DEFAULT_INSTANCE.N7(scoringSpecProto);
    }

    public static ScoringSpecProto F9(InputStream inputStream) throws IOException {
        return (ScoringSpecProto) GeneratedMessageLite.a9(DEFAULT_INSTANCE, inputStream);
    }

    public static ScoringSpecProto G9(InputStream inputStream, o0 o0Var) throws IOException {
        return (ScoringSpecProto) GeneratedMessageLite.b9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static ScoringSpecProto H9(ByteString byteString) throws InvalidProtocolBufferException {
        return (ScoringSpecProto) GeneratedMessageLite.c9(DEFAULT_INSTANCE, byteString);
    }

    public static ScoringSpecProto I9(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return (ScoringSpecProto) GeneratedMessageLite.d9(DEFAULT_INSTANCE, byteString, o0Var);
    }

    public static ScoringSpecProto J9(w wVar) throws IOException {
        return (ScoringSpecProto) GeneratedMessageLite.e9(DEFAULT_INSTANCE, wVar);
    }

    public static ScoringSpecProto K9(w wVar, o0 o0Var) throws IOException {
        return (ScoringSpecProto) GeneratedMessageLite.f9(DEFAULT_INSTANCE, wVar, o0Var);
    }

    public static ScoringSpecProto L9(InputStream inputStream) throws IOException {
        return (ScoringSpecProto) GeneratedMessageLite.g9(DEFAULT_INSTANCE, inputStream);
    }

    public static ScoringSpecProto M9(InputStream inputStream, o0 o0Var) throws IOException {
        return (ScoringSpecProto) GeneratedMessageLite.h9(DEFAULT_INSTANCE, inputStream, o0Var);
    }

    public static ScoringSpecProto N9(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ScoringSpecProto) GeneratedMessageLite.i9(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ScoringSpecProto O9(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        return (ScoringSpecProto) GeneratedMessageLite.j9(DEFAULT_INSTANCE, byteBuffer, o0Var);
    }

    public static ScoringSpecProto P9(byte[] bArr) throws InvalidProtocolBufferException {
        return (ScoringSpecProto) GeneratedMessageLite.k9(DEFAULT_INSTANCE, bArr);
    }

    public static ScoringSpecProto Q9(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return (ScoringSpecProto) GeneratedMessageLite.l9(DEFAULT_INSTANCE, bArr, o0Var);
    }

    public static o2<ScoringSpecProto> R9() {
        return DEFAULT_INSTANCE.O1();
    }

    /* access modifiers changed from: private */
    public void S9(Order.Code code) {
        code.getClass();
        this.bitField0_ |= 2;
        this.orderBy_ = code.getNumber();
    }

    /* access modifiers changed from: private */
    public void T9(RankingStrategy.Code code) {
        code.getClass();
        this.bitField0_ |= 1;
        this.rankBy_ = code.getNumber();
    }

    public boolean A7() {
        return (this.bitField0_ & 2) != 0;
    }

    public Order.Code D5() {
        Order.Code forNumber = Order.Code.forNumber(this.orderBy_);
        return forNumber == null ? Order.Code.DESC : forNumber;
    }

    public RankingStrategy.Code g4() {
        RankingStrategy.Code forNumber = RankingStrategy.Code.forNumber(this.rankBy_);
        return forNumber == null ? RankingStrategy.Code.NONE : forNumber;
    }

    public boolean y2() {
        return (this.bitField0_ & 1) != 0;
    }

    /* access modifiers changed from: protected */
    public final Object z8(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f15512a[methodToInvoke.ordinal()]) {
            case 1:
                return new ScoringSpecProto();
            case 2:
                return new b((a) null);
            case 3:
                return GeneratedMessageLite.X8(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001", new Object[]{"bitField0_", "rankBy_", RankingStrategy.Code.internalGetVerifier(), "orderBy_", Order.Code.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o2<ScoringSpecProto> o2Var = PARSER;
                if (o2Var == null) {
                    synchronized (ScoringSpecProto.class) {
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
