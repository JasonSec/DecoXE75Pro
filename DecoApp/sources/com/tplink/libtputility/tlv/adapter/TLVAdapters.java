package com.tplink.libtputility.tlv.adapter;

import com.tplink.libtputility.tlv.c;
import com.tplink.libtputility.tlv.stream.a;

public class TLVAdapters {

    /* renamed from: a  reason: collision with root package name */
    private static final d<String> f57252a;

    /* renamed from: b  reason: collision with root package name */
    public static final e f57253b;

    /* renamed from: c  reason: collision with root package name */
    private static final d<Integer> f57254c;

    /* renamed from: d  reason: collision with root package name */
    public static final e f57255d;

    /* renamed from: e  reason: collision with root package name */
    private static final d<Boolean> f57256e;

    /* renamed from: f  reason: collision with root package name */
    public static final e f57257f;

    /* renamed from: g  reason: collision with root package name */
    private static final d<Byte> f57258g;

    /* renamed from: h  reason: collision with root package name */
    public static final e f57259h;

    /* renamed from: i  reason: collision with root package name */
    private static final d<Double> f57260i;

    /* renamed from: j  reason: collision with root package name */
    public static final e f57261j;

    /* renamed from: k  reason: collision with root package name */
    private static final d<Float> f57262k;

    /* renamed from: l  reason: collision with root package name */
    public static final e f57263l;

    /* renamed from: m  reason: collision with root package name */
    private static final d<Long> f57264m;

    /* renamed from: n  reason: collision with root package name */
    public static final e f57265n;

    /* renamed from: o  reason: collision with root package name */
    private static final d<Short> f57266o;

    /* renamed from: p  reason: collision with root package name */
    public static final e f57267p;

    /* renamed from: q  reason: collision with root package name */
    private static final d<Character> f57268q;

    /* renamed from: r  reason: collision with root package name */
    public static final e f57269r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static final d<c> f57270s = new d<c>() {
        /* renamed from: a */
        public c read(a aVar) {
            aVar.q();
            return new c();
        }

        /* renamed from: b */
        public void write(com.tplink.libtputility.tlv.stream.c cVar, c cVar2) {
            cVar.j();
        }
    };

    /* renamed from: t  reason: collision with root package name */
    public static final e f57271t = new e() {
        public <T> d<T> a(com.tplink.libtputility.tlv.a aVar, f<T> fVar) {
            if (c.class.isAssignableFrom(fVar.a())) {
                return TLVAdapters.f57270s;
            }
            return null;
        }
    };

    static {
        AnonymousClass1 r02 = new d<String>() {
            public String read(a aVar) {
                return aVar.o();
            }

            public void write(com.tplink.libtputility.tlv.stream.c cVar, String str) {
                cVar.o(str);
            }
        };
        f57252a = r02;
        f57253b = b(String.class, r02);
        AnonymousClass2 r03 = new d<Integer>() {
            /* renamed from: a */
            public void write(com.tplink.libtputility.tlv.stream.c cVar, Integer num) {
                cVar.l(num);
            }

            public Integer read(a aVar) {
                return aVar.k();
            }
        };
        f57254c = r03;
        f57255d = c(Integer.TYPE, Integer.class, r03);
        AnonymousClass3 r04 = new d<Boolean>() {
            public Boolean read(a aVar) {
                return aVar.f();
            }

            public void write(com.tplink.libtputility.tlv.stream.c cVar, Boolean bool) {
                cVar.e(bool);
            }
        };
        f57256e = r04;
        f57257f = c(Boolean.TYPE, Boolean.class, r04);
        AnonymousClass4 r05 = new d<Byte>() {
            /* renamed from: a */
            public Byte read(a aVar) {
                return aVar.g();
            }

            /* renamed from: b */
            public void write(com.tplink.libtputility.tlv.stream.c cVar, Byte b10) {
                cVar.f(b10);
            }
        };
        f57258g = r05;
        f57259h = c(Byte.TYPE, Byte.class, r05);
        AnonymousClass5 r06 = new d<Double>() {
            /* renamed from: a */
            public Double read(a aVar) {
                return aVar.i();
            }

            /* renamed from: b */
            public void write(com.tplink.libtputility.tlv.stream.c cVar, Double d10) {
                cVar.i(d10);
            }
        };
        f57260i = r06;
        f57261j = c(Double.TYPE, Double.class, r06);
        AnonymousClass6 r07 = new d<Float>() {
            /* renamed from: a */
            public Float read(a aVar) {
                return aVar.j();
            }

            /* renamed from: b */
            public void write(com.tplink.libtputility.tlv.stream.c cVar, Float f10) {
                cVar.k(f10);
            }
        };
        f57262k = r07;
        f57263l = c(Float.TYPE, Float.class, r07);
        AnonymousClass7 r08 = new d<Long>() {
            /* renamed from: a */
            public Long read(a aVar) {
                return aVar.m();
            }

            /* renamed from: b */
            public void write(com.tplink.libtputility.tlv.stream.c cVar, Long l10) {
                cVar.m(l10);
            }
        };
        f57264m = r08;
        f57265n = c(Long.TYPE, Long.class, r08);
        AnonymousClass8 r09 = new d<Short>() {
            /* renamed from: a */
            public Short read(a aVar) {
                return aVar.n();
            }

            /* renamed from: b */
            public void write(com.tplink.libtputility.tlv.stream.c cVar, Short sh2) {
                cVar.n(sh2);
            }
        };
        f57266o = r09;
        f57267p = c(Short.TYPE, Short.class, r09);
        AnonymousClass9 r010 = new d<Character>() {
            /* renamed from: a */
            public Character read(a aVar) {
                return aVar.h();
            }

            /* renamed from: b */
            public void write(com.tplink.libtputility.tlv.stream.c cVar, Character ch2) {
                cVar.h(ch2);
            }
        };
        f57268q = r010;
        f57269r = c(Character.TYPE, Character.class, r010);
    }

    public static <TT> e b(final Class<TT> cls, final d<TT> dVar) {
        return new e() {
            public <T> d<T> a(com.tplink.libtputility.tlv.a aVar, f<T> fVar) {
                if (fVar.a() == cls) {
                    return dVar;
                }
                return null;
            }
        };
    }

    private static <TT> e c(final Class<TT> cls, final Class<TT> cls2, final d<TT> dVar) {
        return new e() {
            public <T> d<T> a(com.tplink.libtputility.tlv.a aVar, f<T> fVar) {
                Class<? super T> a10 = fVar.a();
                if (a10 == cls || a10 == cls2) {
                    return dVar;
                }
                return null;
            }
        };
    }
}
