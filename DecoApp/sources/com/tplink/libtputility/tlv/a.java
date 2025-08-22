package com.tplink.libtputility.tlv;

import com.tplink.libtputility.tlv.adapter.CollectionAdapterFactory;
import com.tplink.libtputility.tlv.adapter.TLVAdapters;
import com.tplink.libtputility.tlv.adapter.TLVStructureAdapterFactory;
import com.tplink.libtputility.tlv.adapter.b;
import com.tplink.libtputility.tlv.adapter.d;
import com.tplink.libtputility.tlv.adapter.e;
import com.tplink.libtputility.tlv.adapter.f;
import com.tplink.libtputility.tlv.stream.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class a {

    /* renamed from: d  reason: collision with root package name */
    private static final String f57243d = "a";

    /* renamed from: a  reason: collision with root package name */
    private final Map<f<?>, d<?>> f57244a;

    /* renamed from: b  reason: collision with root package name */
    private final List<e> f57245b;

    /* renamed from: c  reason: collision with root package name */
    private short[] f57246c;

    /* renamed from: com.tplink.libtputility.tlv.a$a  reason: collision with other inner class name */
    public static class C0455a {

        /* renamed from: a  reason: collision with root package name */
        private final List<e> f57247a = new ArrayList();

        public a a() {
            return new a(this.f57247a);
        }

        public <T> C0455a b(Class<T> cls, d<T> dVar) {
            if (!(cls == null || dVar == null)) {
                this.f57247a.add(TLVAdapters.b(cls, dVar));
            }
            return this;
        }

        public C0455a c(e eVar) {
            if (eVar != null) {
                this.f57247a.add(eVar);
            }
            return this;
        }
    }

    public a() {
        this((List<e>) new ArrayList());
    }

    a(List<e> list) {
        this.f57244a = new ConcurrentHashMap();
        b bVar = new b();
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(TLVAdapters.f57253b);
        arrayList.add(TLVAdapters.f57255d);
        arrayList.add(TLVAdapters.f57265n);
        arrayList.add(TLVAdapters.f57267p);
        arrayList.add(TLVAdapters.f57261j);
        arrayList.add(TLVAdapters.f57263l);
        arrayList.add(TLVAdapters.f57257f);
        arrayList.add(TLVAdapters.f57259h);
        arrayList.add(TLVAdapters.f57269r);
        arrayList.add(TLVAdapters.f57271t);
        arrayList.add(new CollectionAdapterFactory(bVar));
        arrayList.add(new TLVStructureAdapterFactory(bVar));
        this.f57245b = Collections.unmodifiableList(arrayList);
    }

    public a(short... sArr) {
        this();
        this.f57246c = sArr;
    }

    public <T> T a(byte[] bArr, int i10, int i11, Class<T> cls) {
        if (!(bArr == null || bArr.length == 0 || bArr.length <= i10)) {
            com.tplink.libtputility.tlv.stream.a aVar = new com.tplink.libtputility.tlv.stream.a(bArr, i10, i11);
            d d10 = d(new f(cls));
            if (d10 != null) {
                return d10.read(aVar);
            }
        }
        return null;
    }

    public <T> T b(byte[] bArr, int i10, Class<T> cls) {
        if (!(bArr == null || bArr.length == 0 || bArr.length <= i10)) {
            com.tplink.libtputility.tlv.stream.a aVar = new com.tplink.libtputility.tlv.stream.a(bArr, i10);
            d d10 = d(new f(cls));
            if (d10 != null) {
                return d10.read(aVar);
            }
        }
        return null;
    }

    public <T> T c(byte[] bArr, Class<T> cls) {
        if (!(bArr == null || bArr.length == 0)) {
            com.tplink.libtputility.tlv.stream.a aVar = new com.tplink.libtputility.tlv.stream.a(bArr);
            d d10 = d(new f(cls));
            if (d10 != null) {
                return d10.read(aVar);
            }
        }
        return null;
    }

    public <T> d<T> d(f<T> fVar) {
        d<T> dVar = this.f57244a.get(fVar);
        if (dVar != null) {
            return dVar;
        }
        for (e a10 : this.f57245b) {
            d<T> a11 = a10.a(this, fVar);
            if (a11 != null) {
                this.f57244a.put(fVar, a11);
                return a11;
            }
        }
        return null;
    }

    public short[] e() {
        return this.f57246c;
    }

    public void f(short... sArr) {
        this.f57246c = sArr;
    }

    public byte[] g(Object obj) {
        c cVar = new c();
        d d10 = d(new f(obj.getClass()));
        if (d10 != null) {
            d10.write(cVar, obj);
        }
        return cVar.d();
    }
}
