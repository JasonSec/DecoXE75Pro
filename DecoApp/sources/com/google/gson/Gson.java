package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.b;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SqlDateTypeAdapter;
import com.google.gson.internal.bind.TimeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.h;
import com.google.gson.internal.i;
import com.google.gson.reflect.a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.google.gson.stream.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class Gson {
    static final boolean A = false;
    static final boolean B = false;
    private static final a<?> C = a.get(Object.class);
    private static final String D = ")]}'\n";

    /* renamed from: v  reason: collision with root package name */
    static final boolean f25993v = false;

    /* renamed from: w  reason: collision with root package name */
    static final boolean f25994w = false;

    /* renamed from: x  reason: collision with root package name */
    static final boolean f25995x = false;

    /* renamed from: y  reason: collision with root package name */
    static final boolean f25996y = true;

    /* renamed from: z  reason: collision with root package name */
    static final boolean f25997z = false;

    /* renamed from: a  reason: collision with root package name */
    private final ThreadLocal<Map<a<?>, FutureTypeAdapter<?>>> f25998a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<a<?>, TypeAdapter<?>> f25999b;

    /* renamed from: c  reason: collision with root package name */
    private final b f26000c;

    /* renamed from: d  reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f26001d;

    /* renamed from: e  reason: collision with root package name */
    final List<q> f26002e;

    /* renamed from: f  reason: collision with root package name */
    final Excluder f26003f;

    /* renamed from: g  reason: collision with root package name */
    final c f26004g;

    /* renamed from: h  reason: collision with root package name */
    final Map<Type, e<?>> f26005h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f26006i;

    /* renamed from: j  reason: collision with root package name */
    final boolean f26007j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f26008k;

    /* renamed from: l  reason: collision with root package name */
    final boolean f26009l;

    /* renamed from: m  reason: collision with root package name */
    final boolean f26010m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f26011n;

    /* renamed from: o  reason: collision with root package name */
    final boolean f26012o;

    /* renamed from: p  reason: collision with root package name */
    final String f26013p;

    /* renamed from: q  reason: collision with root package name */
    final int f26014q;

    /* renamed from: r  reason: collision with root package name */
    final int f26015r;

    /* renamed from: s  reason: collision with root package name */
    final LongSerializationPolicy f26016s;

    /* renamed from: t  reason: collision with root package name */
    final List<q> f26017t;

    /* renamed from: u  reason: collision with root package name */
    final List<q> f26018u;

    static class FutureTypeAdapter<T> extends TypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        private TypeAdapter<T> f26023a;

        FutureTypeAdapter() {
        }

        public void a(TypeAdapter<T> typeAdapter) {
            if (this.f26023a == null) {
                this.f26023a = typeAdapter;
                return;
            }
            throw new AssertionError();
        }

        public T read(com.google.gson.stream.a aVar) throws IOException {
            TypeAdapter<T> typeAdapter = this.f26023a;
            if (typeAdapter != null) {
                return typeAdapter.read(aVar);
            }
            throw new IllegalStateException();
        }

        public void write(c cVar, T t10) throws IOException {
            TypeAdapter<T> typeAdapter = this.f26023a;
            if (typeAdapter != null) {
                typeAdapter.write(cVar, t10);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public Gson() {
        this(Excluder.f26045h, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, (String) null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    Gson(Excluder excluder, c cVar, Map<Type, e<?>> map, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, LongSerializationPolicy longSerializationPolicy, String str, int i10, int i11, List<q> list, List<q> list2, List<q> list3) {
        boolean z17 = z11;
        boolean z18 = z16;
        this.f25998a = new ThreadLocal<>();
        this.f25999b = new ConcurrentHashMap();
        this.f26003f = excluder;
        this.f26004g = cVar;
        this.f26005h = map;
        b bVar = new b(map);
        this.f26000c = bVar;
        this.f26006i = z10;
        this.f26007j = z17;
        this.f26008k = z12;
        this.f26009l = z13;
        this.f26010m = z14;
        this.f26011n = z15;
        this.f26012o = z18;
        this.f26016s = longSerializationPolicy;
        this.f26013p = str;
        this.f26014q = i10;
        this.f26015r = i11;
        this.f26017t = list;
        this.f26018u = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.Y);
        arrayList.add(ObjectTypeAdapter.f26136b);
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.D);
        arrayList.add(TypeAdapters.f26188m);
        arrayList.add(TypeAdapters.f26182g);
        arrayList.add(TypeAdapters.f26184i);
        arrayList.add(TypeAdapters.f26186k);
        TypeAdapter<Number> t10 = t(longSerializationPolicy);
        arrayList.add(TypeAdapters.c(Long.TYPE, Long.class, t10));
        arrayList.add(TypeAdapters.c(Double.TYPE, Double.class, e(z18)));
        arrayList.add(TypeAdapters.c(Float.TYPE, Float.class, h(z18)));
        arrayList.add(TypeAdapters.f26199x);
        arrayList.add(TypeAdapters.f26190o);
        arrayList.add(TypeAdapters.f26192q);
        arrayList.add(TypeAdapters.b(AtomicLong.class, b(t10)));
        arrayList.add(TypeAdapters.b(AtomicLongArray.class, c(t10)));
        arrayList.add(TypeAdapters.f26194s);
        arrayList.add(TypeAdapters.f26201z);
        arrayList.add(TypeAdapters.F);
        arrayList.add(TypeAdapters.H);
        arrayList.add(TypeAdapters.b(BigDecimal.class, TypeAdapters.B));
        arrayList.add(TypeAdapters.b(BigInteger.class, TypeAdapters.C));
        arrayList.add(TypeAdapters.J);
        arrayList.add(TypeAdapters.L);
        arrayList.add(TypeAdapters.P);
        arrayList.add(TypeAdapters.R);
        arrayList.add(TypeAdapters.W);
        arrayList.add(TypeAdapters.N);
        arrayList.add(TypeAdapters.f26179d);
        arrayList.add(DateTypeAdapter.f26127b);
        arrayList.add(TypeAdapters.U);
        arrayList.add(TimeTypeAdapter.f26158b);
        arrayList.add(SqlDateTypeAdapter.f26156b);
        arrayList.add(TypeAdapters.S);
        arrayList.add(ArrayTypeAdapter.f26121c);
        arrayList.add(TypeAdapters.f26177b);
        arrayList.add(new CollectionTypeAdapterFactory(bVar));
        arrayList.add(new MapTypeAdapterFactory(bVar, z17));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(bVar);
        this.f26001d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.Z);
        arrayList.add(new ReflectiveTypeAdapterFactory(bVar, cVar, excluder, jsonAdapterAnnotationTypeAdapterFactory));
        this.f26002e = Collections.unmodifiableList(arrayList);
    }

    private static void a(Object obj, com.google.gson.stream.a aVar) {
        if (obj != null) {
            try {
                if (aVar.P() != JsonToken.END_DOCUMENT) {
                    throw new JsonIOException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e10) {
                throw new JsonSyntaxException((Throwable) e10);
            } catch (IOException e11) {
                throw new JsonIOException((Throwable) e11);
            }
        }
    }

    private static TypeAdapter<AtomicLong> b(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLong>() {
            /* renamed from: a */
            public AtomicLong read(com.google.gson.stream.a aVar) throws IOException {
                return new AtomicLong(((Number) TypeAdapter.this.read(aVar)).longValue());
            }

            /* renamed from: b */
            public void write(c cVar, AtomicLong atomicLong) throws IOException {
                TypeAdapter.this.write(cVar, Long.valueOf(atomicLong.get()));
            }
        }.nullSafe();
    }

    private static TypeAdapter<AtomicLongArray> c(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLongArray>() {
            /* renamed from: a */
            public AtomicLongArray read(com.google.gson.stream.a aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.q()) {
                    arrayList.add(Long.valueOf(((Number) TypeAdapter.this.read(aVar)).longValue()));
                }
                aVar.j();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i10 = 0; i10 < size; i10++) {
                    atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
                }
                return atomicLongArray;
            }

            /* renamed from: b */
            public void write(c cVar, AtomicLongArray atomicLongArray) throws IOException {
                cVar.e();
                int length = atomicLongArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    TypeAdapter.this.write(cVar, Long.valueOf(atomicLongArray.get(i10)));
                }
                cVar.j();
            }
        }.nullSafe();
    }

    static void d(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private TypeAdapter<Number> e(boolean z10) {
        return z10 ? TypeAdapters.f26197v : new TypeAdapter<Number>() {
            /* renamed from: a */
            public Double read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return Double.valueOf(aVar.A());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.A();
                    return;
                }
                Gson.d(number.doubleValue());
                cVar.d0(number);
            }
        };
    }

    private TypeAdapter<Number> h(boolean z10) {
        return z10 ? TypeAdapters.f26196u : new TypeAdapter<Number>() {
            /* renamed from: a */
            public Float read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return Float.valueOf((float) aVar.A());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.A();
                    return;
                }
                Gson.d((double) number.floatValue());
                cVar.d0(number);
            }
        };
    }

    private static TypeAdapter<Number> t(LongSerializationPolicy longSerializationPolicy) {
        return longSerializationPolicy == LongSerializationPolicy.DEFAULT ? TypeAdapters.f26195t : new TypeAdapter<Number>() {
            /* renamed from: a */
            public Number read(com.google.gson.stream.a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return Long.valueOf(aVar.C());
                }
                aVar.I();
                return null;
            }

            /* renamed from: b */
            public void write(c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.A();
                } else {
                    cVar.l0(number.toString());
                }
            }
        };
    }

    public String A(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        F(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void B(i iVar, c cVar) throws JsonIOException {
        boolean r10 = cVar.r();
        cVar.N(true);
        boolean q10 = cVar.q();
        cVar.I(this.f26009l);
        boolean m10 = cVar.m();
        cVar.O(this.f26006i);
        try {
            i.b(iVar, cVar);
            cVar.N(r10);
            cVar.I(q10);
            cVar.O(m10);
        } catch (IOException e10) {
            throw new JsonIOException((Throwable) e10);
        } catch (AssertionError e11) {
            AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e11.getMessage());
            assertionError.initCause(e11);
            throw assertionError;
        } catch (Throwable th2) {
            cVar.N(r10);
            cVar.I(q10);
            cVar.O(m10);
            throw th2;
        }
    }

    public void C(i iVar, Appendable appendable) throws JsonIOException {
        try {
            B(iVar, w(i.c(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException((Throwable) e10);
        }
    }

    public void D(Object obj, Appendable appendable) throws JsonIOException {
        if (obj != null) {
            F(obj, obj.getClass(), appendable);
        } else {
            C(j.f26250a, appendable);
        }
    }

    public void E(Object obj, Type type, c cVar) throws JsonIOException {
        TypeAdapter<?> p10 = p(a.get(type));
        boolean r10 = cVar.r();
        cVar.N(true);
        boolean q10 = cVar.q();
        cVar.I(this.f26009l);
        boolean m10 = cVar.m();
        cVar.O(this.f26006i);
        try {
            p10.write(cVar, obj);
            cVar.N(r10);
            cVar.I(q10);
            cVar.O(m10);
        } catch (IOException e10) {
            throw new JsonIOException((Throwable) e10);
        } catch (AssertionError e11) {
            AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e11.getMessage());
            assertionError.initCause(e11);
            throw assertionError;
        } catch (Throwable th2) {
            cVar.N(r10);
            cVar.I(q10);
            cVar.O(m10);
            throw th2;
        }
    }

    public void F(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            E(obj, type, w(i.c(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException((Throwable) e10);
        }
    }

    public i G(Object obj) {
        return obj == null ? j.f26250a : H(obj, obj.getClass());
    }

    public i H(Object obj, Type type) {
        com.google.gson.internal.bind.b bVar = new com.google.gson.internal.bind.b();
        E(obj, type, bVar);
        return bVar.E0();
    }

    public Excluder f() {
        return this.f26003f;
    }

    public c g() {
        return this.f26004g;
    }

    public <T> T i(i iVar, Class<T> cls) throws JsonSyntaxException {
        return h.d(cls).cast(j(iVar, cls));
    }

    public <T> T j(i iVar, Type type) throws JsonSyntaxException {
        if (iVar == null) {
            return null;
        }
        return k(new com.google.gson.internal.bind.a(iVar), type);
    }

    public <T> T k(com.google.gson.stream.a aVar, Type type) throws JsonIOException, JsonSyntaxException {
        boolean r10 = aVar.r();
        aVar.l0(true);
        try {
            aVar.P();
            T read = p(a.get(type)).read(aVar);
            aVar.l0(r10);
            return read;
        } catch (EOFException e10) {
            if (1 != 0) {
                aVar.l0(r10);
                return null;
            }
            throw new JsonSyntaxException((Throwable) e10);
        } catch (IllegalStateException e11) {
            throw new JsonSyntaxException((Throwable) e11);
        } catch (IOException e12) {
            throw new JsonSyntaxException((Throwable) e12);
        } catch (AssertionError e13) {
            AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e13.getMessage());
            assertionError.initCause(e13);
            throw assertionError;
        } catch (Throwable th2) {
            aVar.l0(r10);
            throw th2;
        }
    }

    public <T> T l(Reader reader, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        com.google.gson.stream.a v10 = v(reader);
        T k10 = k(v10, cls);
        a(k10, v10);
        return h.d(cls).cast(k10);
    }

    public <T> T m(Reader reader, Type type) throws JsonIOException, JsonSyntaxException {
        com.google.gson.stream.a v10 = v(reader);
        T k10 = k(v10, type);
        a(k10, v10);
        return k10;
    }

    public <T> T n(String str, Class<T> cls) throws JsonSyntaxException {
        return h.d(cls).cast(o(str, cls));
    }

    public <T> T o(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return m(new StringReader(str), type);
    }

    public <T> TypeAdapter<T> p(a<T> aVar) {
        boolean z10;
        TypeAdapter<T> typeAdapter = this.f25999b.get(aVar == null ? C : aVar);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        Map map = this.f25998a.get();
        if (map == null) {
            map = new HashMap();
            this.f25998a.set(map);
            z10 = true;
        } else {
            z10 = false;
        }
        FutureTypeAdapter futureTypeAdapter = (FutureTypeAdapter) map.get(aVar);
        if (futureTypeAdapter != null) {
            return futureTypeAdapter;
        }
        try {
            FutureTypeAdapter futureTypeAdapter2 = new FutureTypeAdapter();
            map.put(aVar, futureTypeAdapter2);
            for (q a10 : this.f26002e) {
                TypeAdapter<T> a11 = a10.a(this, aVar);
                if (a11 != null) {
                    futureTypeAdapter2.a(a11);
                    this.f25999b.put(aVar, a11);
                    return a11;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z10) {
                this.f25998a.remove();
            }
        }
    }

    public <T> TypeAdapter<T> q(Class<T> cls) {
        return p(a.get(cls));
    }

    public <T> TypeAdapter<T> r(q qVar, a<T> aVar) {
        if (!this.f26002e.contains(qVar)) {
            qVar = this.f26001d;
        }
        boolean z10 = false;
        for (q next : this.f26002e) {
            if (z10) {
                TypeAdapter<T> a10 = next.a(this, aVar);
                if (a10 != null) {
                    return a10;
                }
            } else if (next == qVar) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public boolean s() {
        return this.f26009l;
    }

    public String toString() {
        return "{serializeNulls:" + this.f26006i + ",factories:" + this.f26002e + ",instanceCreators:" + this.f26000c + "}";
    }

    public d u() {
        return new d(this);
    }

    public com.google.gson.stream.a v(Reader reader) {
        com.google.gson.stream.a aVar = new com.google.gson.stream.a(reader);
        aVar.l0(this.f26011n);
        return aVar;
    }

    public c w(Writer writer) throws IOException {
        if (this.f26008k) {
            writer.write(D);
        }
        c cVar = new c(writer);
        if (this.f26010m) {
            cVar.M("  ");
        }
        cVar.O(this.f26006i);
        return cVar;
    }

    public boolean x() {
        return this.f26006i;
    }

    public String y(i iVar) {
        StringWriter stringWriter = new StringWriter();
        C(iVar, stringWriter);
        return stringWriter.toString();
    }

    public String z(Object obj) {
        return obj == null ? y(j.f26250a) : A(obj, obj.getClass());
    }
}
