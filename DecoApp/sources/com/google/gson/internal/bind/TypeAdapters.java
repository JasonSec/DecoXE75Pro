package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.slf4j.Marker;

public final class TypeAdapters {
    public static final TypeAdapter<String> A;
    public static final TypeAdapter<BigDecimal> B = new TypeAdapter<BigDecimal>() {
        /* renamed from: a */
        public BigDecimal read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() == JsonToken.NULL) {
                aVar.I();
                return null;
            }
            try {
                return new BigDecimal(aVar.N());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException((Throwable) e10);
            }
        }

        /* renamed from: b */
        public void write(c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.d0(bigDecimal);
        }
    };
    public static final TypeAdapter<BigInteger> C = new TypeAdapter<BigInteger>() {
        /* renamed from: a */
        public BigInteger read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() == JsonToken.NULL) {
                aVar.I();
                return null;
            }
            try {
                return new BigInteger(aVar.N());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException((Throwable) e10);
            }
        }

        /* renamed from: b */
        public void write(c cVar, BigInteger bigInteger) throws IOException {
            cVar.d0(bigInteger);
        }
    };
    public static final q D;
    public static final TypeAdapter<StringBuilder> E;
    public static final q F;
    public static final TypeAdapter<StringBuffer> G;
    public static final q H;
    public static final TypeAdapter<URL> I;
    public static final q J;
    public static final TypeAdapter<URI> K;
    public static final q L;
    public static final TypeAdapter<InetAddress> M;
    public static final q N;
    public static final TypeAdapter<UUID> O;
    public static final q P;
    public static final TypeAdapter<Currency> Q;
    public static final q R;
    public static final q S = new q() {
        public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() != Timestamp.class) {
                return null;
            }
            final TypeAdapter<Date> q10 = gson.q(Date.class);
            return new TypeAdapter<Timestamp>() {
                /* renamed from: a */
                public Timestamp read(com.google.gson.stream.a aVar) throws IOException {
                    Date date = (Date) q10.read(aVar);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                /* renamed from: b */
                public void write(c cVar, Timestamp timestamp) throws IOException {
                    q10.write(cVar, timestamp);
                }
            };
        }
    };
    public static final TypeAdapter<Calendar> T;
    public static final q U;
    public static final TypeAdapter<Locale> V;
    public static final q W;
    public static final TypeAdapter<i> X;
    public static final q Y;
    public static final q Z = new q() {
        /* JADX WARNING: type inference failed for: r3v0, types: [com.google.gson.reflect.a, com.google.gson.reflect.a<T>] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public <T> com.google.gson.TypeAdapter<T> a(com.google.gson.Gson r2, com.google.gson.reflect.a<T> r3) {
            /*
                r1 = this;
                java.lang.Class r2 = r3.getRawType()
                java.lang.Class<java.lang.Enum> r3 = java.lang.Enum.class
                boolean r0 = r3.isAssignableFrom(r2)
                if (r0 == 0) goto L_0x001f
                if (r2 != r3) goto L_0x000f
                goto L_0x001f
            L_0x000f:
                boolean r3 = r2.isEnum()
                if (r3 != 0) goto L_0x0019
                java.lang.Class r2 = r2.getSuperclass()
            L_0x0019:
                com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter r3 = new com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter
                r3.<init>(r2)
                return r3
            L_0x001f:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters.AnonymousClass30.a(com.google.gson.Gson, com.google.gson.reflect.a):com.google.gson.TypeAdapter");
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public static final TypeAdapter<Class> f26176a;

    /* renamed from: b  reason: collision with root package name */
    public static final q f26177b;

    /* renamed from: c  reason: collision with root package name */
    public static final TypeAdapter<BitSet> f26178c;

    /* renamed from: d  reason: collision with root package name */
    public static final q f26179d;

    /* renamed from: e  reason: collision with root package name */
    public static final TypeAdapter<Boolean> f26180e;

    /* renamed from: f  reason: collision with root package name */
    public static final TypeAdapter<Boolean> f26181f = new TypeAdapter<Boolean>() {
        /* renamed from: a */
        public Boolean read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() != JsonToken.NULL) {
                return Boolean.valueOf(aVar.N());
            }
            aVar.I();
            return null;
        }

        /* renamed from: b */
        public void write(c cVar, Boolean bool) throws IOException {
            cVar.l0(bool == null ? "null" : bool.toString());
        }
    };

    /* renamed from: g  reason: collision with root package name */
    public static final q f26182g;

    /* renamed from: h  reason: collision with root package name */
    public static final TypeAdapter<Number> f26183h;

    /* renamed from: i  reason: collision with root package name */
    public static final q f26184i;

    /* renamed from: j  reason: collision with root package name */
    public static final TypeAdapter<Number> f26185j;

    /* renamed from: k  reason: collision with root package name */
    public static final q f26186k;

    /* renamed from: l  reason: collision with root package name */
    public static final TypeAdapter<Number> f26187l;

    /* renamed from: m  reason: collision with root package name */
    public static final q f26188m;

    /* renamed from: n  reason: collision with root package name */
    public static final TypeAdapter<AtomicInteger> f26189n;

    /* renamed from: o  reason: collision with root package name */
    public static final q f26190o;

    /* renamed from: p  reason: collision with root package name */
    public static final TypeAdapter<AtomicBoolean> f26191p;

    /* renamed from: q  reason: collision with root package name */
    public static final q f26192q;

    /* renamed from: r  reason: collision with root package name */
    public static final TypeAdapter<AtomicIntegerArray> f26193r;

    /* renamed from: s  reason: collision with root package name */
    public static final q f26194s;

    /* renamed from: t  reason: collision with root package name */
    public static final TypeAdapter<Number> f26195t = new TypeAdapter<Number>() {
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() == JsonToken.NULL) {
                aVar.I();
                return null;
            }
            try {
                return Long.valueOf(aVar.C());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException((Throwable) e10);
            }
        }

        /* renamed from: b */
        public void write(c cVar, Number number) throws IOException {
            cVar.d0(number);
        }
    };

    /* renamed from: u  reason: collision with root package name */
    public static final TypeAdapter<Number> f26196u = new TypeAdapter<Number>() {
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() != JsonToken.NULL) {
                return Float.valueOf((float) aVar.A());
            }
            aVar.I();
            return null;
        }

        /* renamed from: b */
        public void write(c cVar, Number number) throws IOException {
            cVar.d0(number);
        }
    };

    /* renamed from: v  reason: collision with root package name */
    public static final TypeAdapter<Number> f26197v = new TypeAdapter<Number>() {
        /* renamed from: a */
        public Number read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() != JsonToken.NULL) {
                return Double.valueOf(aVar.A());
            }
            aVar.I();
            return null;
        }

        /* renamed from: b */
        public void write(c cVar, Number number) throws IOException {
            cVar.d0(number);
        }
    };

    /* renamed from: w  reason: collision with root package name */
    public static final TypeAdapter<Number> f26198w;

    /* renamed from: x  reason: collision with root package name */
    public static final q f26199x;

    /* renamed from: y  reason: collision with root package name */
    public static final TypeAdapter<Character> f26200y;

    /* renamed from: z  reason: collision with root package name */
    public static final q f26201z;

    private static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f26224a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<T, String> f26225b = new HashMap();

        public EnumTypeAdapter(Class<T> cls) {
            try {
                for (Enum enumR : (Enum[]) cls.getEnumConstants()) {
                    String name = enumR.name();
                    SerializedName serializedName = (SerializedName) cls.getField(name).getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        name = serializedName.value();
                        for (String put : serializedName.alternate()) {
                            this.f26224a.put(put, enumR);
                        }
                    }
                    this.f26224a.put(name, enumR);
                    this.f26225b.put(enumR, name);
                }
            } catch (NoSuchFieldException e10) {
                throw new AssertionError(e10);
            }
        }

        /* renamed from: a */
        public T read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() != JsonToken.NULL) {
                return (Enum) this.f26224a.get(aVar.N());
            }
            aVar.I();
            return null;
        }

        /* renamed from: b */
        public void write(c cVar, T t10) throws IOException {
            cVar.l0(t10 == null ? null : this.f26225b.get(t10));
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f26226a;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.google.gson.stream.JsonToken[] r0 = com.google.gson.stream.JsonToken.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f26226a = r0
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NUMBER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.STRING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.BEGIN_ARRAY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.BEGIN_OBJECT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.END_DOCUMENT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NAME     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.END_OBJECT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f26226a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.END_ARRAY     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters.a.<clinit>():void");
        }
    }

    static {
        TypeAdapter<Class> nullSafe = new TypeAdapter<Class>() {
            /* renamed from: a */
            public Class read(com.google.gson.stream.a aVar) throws IOException {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }

            /* renamed from: b */
            public void write(c cVar, Class cls) throws IOException {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
            }
        }.nullSafe();
        f26176a = nullSafe;
        f26177b = b(Class.class, nullSafe);
        TypeAdapter<BitSet> nullSafe2 = new TypeAdapter<BitSet>() {
            /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
                if (java.lang.Integer.parseInt(r1) != 0) goto L_0x0069;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:21:0x0067, code lost:
                if (r8.B() != 0) goto L_0x0069;
             */
            /* JADX WARNING: Removed duplicated region for block: B:23:0x006b  */
            /* JADX WARNING: Removed duplicated region for block: B:30:0x006e A[SYNTHETIC] */
            /* renamed from: a */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.util.BitSet read(com.google.gson.stream.a r8) throws java.io.IOException {
                /*
                    r7 = this;
                    java.util.BitSet r0 = new java.util.BitSet
                    r0.<init>()
                    r8.a()
                    com.google.gson.stream.JsonToken r1 = r8.P()
                    r2 = 0
                    r3 = r2
                L_0x000e:
                    com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.END_ARRAY
                    if (r1 == r4) goto L_0x0075
                    int[] r4 = com.google.gson.internal.bind.TypeAdapters.a.f26226a
                    int r5 = r1.ordinal()
                    r4 = r4[r5]
                    r5 = 1
                    if (r4 == r5) goto L_0x0063
                    r6 = 2
                    if (r4 == r6) goto L_0x005e
                    r6 = 3
                    if (r4 != r6) goto L_0x0047
                    java.lang.String r1 = r8.N()
                    int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x0030 }
                    if (r1 == 0) goto L_0x002e
                    goto L_0x0069
                L_0x002e:
                    r5 = r2
                    goto L_0x0069
                L_0x0030:
                    com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
                    r0.append(r2)
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    r8.<init>((java.lang.String) r0)
                    throw r8
                L_0x0047:
                    com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r2 = "Invalid bitset value type: "
                    r0.append(r2)
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    r8.<init>((java.lang.String) r0)
                    throw r8
                L_0x005e:
                    boolean r5 = r8.z()
                    goto L_0x0069
                L_0x0063:
                    int r1 = r8.B()
                    if (r1 == 0) goto L_0x002e
                L_0x0069:
                    if (r5 == 0) goto L_0x006e
                    r0.set(r3)
                L_0x006e:
                    int r3 = r3 + 1
                    com.google.gson.stream.JsonToken r1 = r8.P()
                    goto L_0x000e
                L_0x0075:
                    r8.j()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters.AnonymousClass2.read(com.google.gson.stream.a):java.util.BitSet");
            }

            /* renamed from: b */
            public void write(c cVar, BitSet bitSet) throws IOException {
                cVar.e();
                int length = bitSet.length();
                for (int i10 = 0; i10 < length; i10++) {
                    cVar.U(bitSet.get(i10) ? 1 : 0);
                }
                cVar.j();
            }
        }.nullSafe();
        f26178c = nullSafe2;
        f26179d = b(BitSet.class, nullSafe2);
        AnonymousClass3 r02 = new TypeAdapter<Boolean>() {
            /* renamed from: a */
            public Boolean read(com.google.gson.stream.a aVar) throws IOException {
                JsonToken P = aVar.P();
                if (P != JsonToken.NULL) {
                    return P == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.N())) : Boolean.valueOf(aVar.z());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, Boolean bool) throws IOException {
                cVar.b0(bool);
            }
        };
        f26180e = r02;
        f26182g = c(Boolean.TYPE, Boolean.class, r02);
        AnonymousClass5 r03 = new TypeAdapter<Number>() {
            /* renamed from: a */
            public Number read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) aVar.B());
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException((Throwable) e10);
                }
            }

            /* renamed from: b */
            public void write(c cVar, Number number) throws IOException {
                cVar.d0(number);
            }
        };
        f26183h = r03;
        f26184i = c(Byte.TYPE, Byte.class, r03);
        AnonymousClass6 r04 = new TypeAdapter<Number>() {
            /* renamed from: a */
            public Number read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                try {
                    return Short.valueOf((short) aVar.B());
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException((Throwable) e10);
                }
            }

            /* renamed from: b */
            public void write(c cVar, Number number) throws IOException {
                cVar.d0(number);
            }
        };
        f26185j = r04;
        f26186k = c(Short.TYPE, Short.class, r04);
        AnonymousClass7 r05 = new TypeAdapter<Number>() {
            /* renamed from: a */
            public Number read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                try {
                    return Integer.valueOf(aVar.B());
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException((Throwable) e10);
                }
            }

            /* renamed from: b */
            public void write(c cVar, Number number) throws IOException {
                cVar.d0(number);
            }
        };
        f26187l = r05;
        f26188m = c(Integer.TYPE, Integer.class, r05);
        TypeAdapter<AtomicInteger> nullSafe3 = new TypeAdapter<AtomicInteger>() {
            /* renamed from: a */
            public AtomicInteger read(com.google.gson.stream.a aVar) throws IOException {
                try {
                    return new AtomicInteger(aVar.B());
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException((Throwable) e10);
                }
            }

            /* renamed from: b */
            public void write(c cVar, AtomicInteger atomicInteger) throws IOException {
                cVar.U((long) atomicInteger.get());
            }
        }.nullSafe();
        f26189n = nullSafe3;
        f26190o = b(AtomicInteger.class, nullSafe3);
        TypeAdapter<AtomicBoolean> nullSafe4 = new TypeAdapter<AtomicBoolean>() {
            /* renamed from: a */
            public AtomicBoolean read(com.google.gson.stream.a aVar) throws IOException {
                return new AtomicBoolean(aVar.z());
            }

            /* renamed from: b */
            public void write(c cVar, AtomicBoolean atomicBoolean) throws IOException {
                cVar.x0(atomicBoolean.get());
            }
        }.nullSafe();
        f26191p = nullSafe4;
        f26192q = b(AtomicBoolean.class, nullSafe4);
        TypeAdapter<AtomicIntegerArray> nullSafe5 = new TypeAdapter<AtomicIntegerArray>() {
            /* renamed from: a */
            public AtomicIntegerArray read(com.google.gson.stream.a aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.q()) {
                    try {
                        arrayList.add(Integer.valueOf(aVar.B()));
                    } catch (NumberFormatException e10) {
                        throw new JsonSyntaxException((Throwable) e10);
                    }
                }
                aVar.j();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i10 = 0; i10 < size; i10++) {
                    atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
                }
                return atomicIntegerArray;
            }

            /* renamed from: b */
            public void write(c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
                cVar.e();
                int length = atomicIntegerArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    cVar.U((long) atomicIntegerArray.get(i10));
                }
                cVar.j();
            }
        }.nullSafe();
        f26193r = nullSafe5;
        f26194s = b(AtomicIntegerArray.class, nullSafe5);
        AnonymousClass14 r06 = new TypeAdapter<Number>() {
            /* renamed from: a */
            public Number read(com.google.gson.stream.a aVar) throws IOException {
                JsonToken P = aVar.P();
                int i10 = a.f26226a[P.ordinal()];
                if (i10 == 1 || i10 == 3) {
                    return new LazilyParsedNumber(aVar.N());
                }
                if (i10 == 4) {
                    aVar.I();
                    return null;
                }
                throw new JsonSyntaxException("Expecting number, got: " + P);
            }

            /* renamed from: b */
            public void write(c cVar, Number number) throws IOException {
                cVar.d0(number);
            }
        };
        f26198w = r06;
        f26199x = b(Number.class, r06);
        AnonymousClass15 r07 = new TypeAdapter<Character>() {
            /* renamed from: a */
            public Character read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                String N = aVar.N();
                if (N.length() == 1) {
                    return Character.valueOf(N.charAt(0));
                }
                throw new JsonSyntaxException("Expecting character, got: " + N);
            }

            /* renamed from: b */
            public void write(c cVar, Character ch2) throws IOException {
                cVar.l0(ch2 == null ? null : String.valueOf(ch2));
            }
        };
        f26200y = r07;
        f26201z = c(Character.TYPE, Character.class, r07);
        AnonymousClass16 r08 = new TypeAdapter<String>() {
            public String read(com.google.gson.stream.a aVar) throws IOException {
                JsonToken P = aVar.P();
                if (P != JsonToken.NULL) {
                    return P == JsonToken.BOOLEAN ? Boolean.toString(aVar.z()) : aVar.N();
                }
                aVar.I();
                return null;
            }

            public void write(c cVar, String str) throws IOException {
                cVar.l0(str);
            }
        };
        A = r08;
        D = b(String.class, r08);
        AnonymousClass19 r09 = new TypeAdapter<StringBuilder>() {
            /* renamed from: a */
            public StringBuilder read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return new StringBuilder(aVar.N());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, StringBuilder sb2) throws IOException {
                cVar.l0(sb2 == null ? null : sb2.toString());
            }
        };
        E = r09;
        F = b(StringBuilder.class, r09);
        AnonymousClass20 r010 = new TypeAdapter<StringBuffer>() {
            /* renamed from: a */
            public StringBuffer read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return new StringBuffer(aVar.N());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, StringBuffer stringBuffer) throws IOException {
                cVar.l0(stringBuffer == null ? null : stringBuffer.toString());
            }
        };
        G = r010;
        H = b(StringBuffer.class, r010);
        AnonymousClass21 r011 = new TypeAdapter<URL>() {
            /* renamed from: a */
            public URL read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                String N = aVar.N();
                if ("null".equals(N)) {
                    return null;
                }
                return new URL(N);
            }

            /* renamed from: b */
            public void write(c cVar, URL url) throws IOException {
                cVar.l0(url == null ? null : url.toExternalForm());
            }
        };
        I = r011;
        J = b(URL.class, r011);
        AnonymousClass22 r012 = new TypeAdapter<URI>() {
            /* renamed from: a */
            public URI read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                try {
                    String N = aVar.N();
                    if ("null".equals(N)) {
                        return null;
                    }
                    return new URI(N);
                } catch (URISyntaxException e10) {
                    throw new JsonIOException((Throwable) e10);
                }
            }

            /* renamed from: b */
            public void write(c cVar, URI uri) throws IOException {
                cVar.l0(uri == null ? null : uri.toASCIIString());
            }
        };
        K = r012;
        L = b(URI.class, r012);
        AnonymousClass23 r013 = new TypeAdapter<InetAddress>() {
            /* renamed from: a */
            public InetAddress read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return InetAddress.getByName(aVar.N());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, InetAddress inetAddress) throws IOException {
                cVar.l0(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        M = r013;
        N = e(InetAddress.class, r013);
        AnonymousClass24 r014 = new TypeAdapter<UUID>() {
            /* renamed from: a */
            public UUID read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return UUID.fromString(aVar.N());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, UUID uuid) throws IOException {
                cVar.l0(uuid == null ? null : uuid.toString());
            }
        };
        O = r014;
        P = b(UUID.class, r014);
        TypeAdapter<Currency> nullSafe6 = new TypeAdapter<Currency>() {
            /* renamed from: a */
            public Currency read(com.google.gson.stream.a aVar) throws IOException {
                return Currency.getInstance(aVar.N());
            }

            /* renamed from: b */
            public void write(c cVar, Currency currency) throws IOException {
                cVar.l0(currency.getCurrencyCode());
            }
        }.nullSafe();
        Q = nullSafe6;
        R = b(Currency.class, nullSafe6);
        AnonymousClass27 r015 = new TypeAdapter<Calendar>() {

            /* renamed from: a  reason: collision with root package name */
            private static final String f26204a = "year";

            /* renamed from: b  reason: collision with root package name */
            private static final String f26205b = "month";

            /* renamed from: c  reason: collision with root package name */
            private static final String f26206c = "dayOfMonth";

            /* renamed from: d  reason: collision with root package name */
            private static final String f26207d = "hourOfDay";

            /* renamed from: e  reason: collision with root package name */
            private static final String f26208e = "minute";

            /* renamed from: f  reason: collision with root package name */
            private static final String f26209f = "second";

            /* renamed from: a */
            public Calendar read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                aVar.c();
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (aVar.P() != JsonToken.END_OBJECT) {
                    String D = aVar.D();
                    int B = aVar.B();
                    if (f26204a.equals(D)) {
                        i10 = B;
                    } else if (f26205b.equals(D)) {
                        i11 = B;
                    } else if (f26206c.equals(D)) {
                        i12 = B;
                    } else if (f26207d.equals(D)) {
                        i13 = B;
                    } else if (f26208e.equals(D)) {
                        i14 = B;
                    } else if (f26209f.equals(D)) {
                        i15 = B;
                    }
                }
                aVar.l();
                return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
            }

            /* renamed from: b */
            public void write(c cVar, Calendar calendar) throws IOException {
                if (calendar == null) {
                    cVar.A();
                    return;
                }
                cVar.g();
                cVar.y(f26204a);
                cVar.U((long) calendar.get(1));
                cVar.y(f26205b);
                cVar.U((long) calendar.get(2));
                cVar.y(f26206c);
                cVar.U((long) calendar.get(5));
                cVar.y(f26207d);
                cVar.U((long) calendar.get(11));
                cVar.y(f26208e);
                cVar.U((long) calendar.get(12));
                cVar.y(f26209f);
                cVar.U((long) calendar.get(13));
                cVar.l();
            }
        };
        T = r015;
        U = d(Calendar.class, GregorianCalendar.class, r015);
        AnonymousClass28 r016 = new TypeAdapter<Locale>() {
            /* renamed from: a */
            public Locale read(com.google.gson.stream.a aVar) throws IOException {
                Locale locale;
                String str = null;
                if (aVar.P() == JsonToken.NULL) {
                    aVar.I();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(aVar.N(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (stringTokenizer.hasMoreElements()) {
                    str = stringTokenizer.nextToken();
                }
                if (nextToken2 == null && str == null) {
                    return new Locale(nextToken);
                }
                if (str == null) {
                    return locale;
                }
                locale = new Locale(nextToken, nextToken2, str);
                return locale;
            }

            /* renamed from: b */
            public void write(c cVar, Locale locale) throws IOException {
                cVar.l0(locale == null ? null : locale.toString());
            }
        };
        V = r016;
        W = b(Locale.class, r016);
        AnonymousClass29 r017 = new TypeAdapter<i>() {
            /* renamed from: a */
            public i read(com.google.gson.stream.a aVar) throws IOException {
                switch (a.f26226a[aVar.P().ordinal()]) {
                    case 1:
                        return new m((Number) new LazilyParsedNumber(aVar.N()));
                    case 2:
                        return new m(Boolean.valueOf(aVar.z()));
                    case 3:
                        return new m(aVar.N());
                    case 4:
                        aVar.I();
                        return j.f26250a;
                    case 5:
                        f fVar = new f();
                        aVar.a();
                        while (aVar.q()) {
                            fVar.Q(read(aVar));
                        }
                        aVar.j();
                        return fVar;
                    case 6:
                        k kVar = new k();
                        aVar.c();
                        while (aVar.q()) {
                            kVar.Q(aVar.D(), read(aVar));
                        }
                        aVar.l();
                        return kVar;
                    default:
                        throw new IllegalArgumentException();
                }
            }

            /* renamed from: b */
            public void write(c cVar, i iVar) throws IOException {
                if (iVar == null || iVar.J()) {
                    cVar.A();
                } else if (iVar.L()) {
                    m u10 = iVar.u();
                    if (u10.V()) {
                        cVar.d0(u10.w());
                    } else if (u10.S()) {
                        cVar.x0(u10.f());
                    } else {
                        cVar.l0(u10.G());
                    }
                } else if (iVar.H()) {
                    cVar.e();
                    Iterator<i> it2 = iVar.p().iterator();
                    while (it2.hasNext()) {
                        write(cVar, it2.next());
                    }
                    cVar.j();
                } else if (iVar.K()) {
                    cVar.g();
                    for (Map.Entry next : iVar.t().Y()) {
                        cVar.y((String) next.getKey());
                        write(cVar, (i) next.getValue());
                    }
                    cVar.l();
                } else {
                    throw new IllegalArgumentException("Couldn't write " + iVar.getClass());
                }
            }
        };
        X = r017;
        Y = e(i.class, r017);
    }

    private TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    public static <TT> q a(final com.google.gson.reflect.a<TT> aVar, final TypeAdapter<TT> typeAdapter) {
        return new q() {
            public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
                if (aVar.equals(com.google.gson.reflect.a.this)) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    public static <TT> q b(final Class<TT> cls, final TypeAdapter<TT> typeAdapter) {
        return new q() {
            public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
                if (aVar.getRawType() == cls) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    public static <TT> q c(final Class<TT> cls, final Class<TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new q() {
            public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
                Class<? super T> rawType = aVar.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + Marker.ANY_NON_NULL_MARKER + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    public static <TT> q d(final Class<TT> cls, final Class<? extends TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new q() {
            public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
                Class<? super T> rawType = aVar.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + Marker.ANY_NON_NULL_MARKER + cls2.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    public static <T1> q e(final Class<T1> cls, final TypeAdapter<T1> typeAdapter) {
        return new q() {
            public <T2> TypeAdapter<T2> a(Gson gson, com.google.gson.reflect.a<T2> aVar) {
                final Class<? super T2> rawType = aVar.getRawType();
                if (!cls.isAssignableFrom(rawType)) {
                    return null;
                }
                return new TypeAdapter<T1>() {
                    public T1 read(com.google.gson.stream.a aVar) throws IOException {
                        T1 read = typeAdapter.read(aVar);
                        if (read == null || rawType.isInstance(read)) {
                            return read;
                        }
                        throw new JsonSyntaxException("Expected a " + rawType.getName() + " but was " + read.getClass().getName());
                    }

                    public void write(c cVar, T1 t12) throws IOException {
                        typeAdapter.write(cVar, t12);
                    }
                };
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }
}
