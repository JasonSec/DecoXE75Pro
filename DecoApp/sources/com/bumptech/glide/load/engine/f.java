package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.e;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.resource.l;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class f<Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final List<o.a<?>> f18923a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f18924b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private e f18925c;

    /* renamed from: d  reason: collision with root package name */
    private Object f18926d;

    /* renamed from: e  reason: collision with root package name */
    private int f18927e;

    /* renamed from: f  reason: collision with root package name */
    private int f18928f;

    /* renamed from: g  reason: collision with root package name */
    private Class<?> f18929g;

    /* renamed from: h  reason: collision with root package name */
    private DecodeJob.e f18930h;

    /* renamed from: i  reason: collision with root package name */
    private com.bumptech.glide.load.f f18931i;

    /* renamed from: j  reason: collision with root package name */
    private Map<Class<?>, i<?>> f18932j;

    /* renamed from: k  reason: collision with root package name */
    private Class<Transcode> f18933k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f18934l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f18935m;

    /* renamed from: n  reason: collision with root package name */
    private c f18936n;

    /* renamed from: o  reason: collision with root package name */
    private Priority f18937o;

    /* renamed from: p  reason: collision with root package name */
    private h f18938p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f18939q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f18940r;

    f() {
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f18925c = null;
        this.f18926d = null;
        this.f18936n = null;
        this.f18929g = null;
        this.f18933k = null;
        this.f18931i = null;
        this.f18937o = null;
        this.f18932j = null;
        this.f18938p = null;
        this.f18923a.clear();
        this.f18934l = false;
        this.f18924b.clear();
        this.f18935m = false;
    }

    /* access modifiers changed from: package-private */
    public b b() {
        return this.f18925c.b();
    }

    /* access modifiers changed from: package-private */
    public List<c> c() {
        if (!this.f18935m) {
            this.f18935m = true;
            this.f18924b.clear();
            List<o.a<?>> g10 = g();
            int size = g10.size();
            for (int i10 = 0; i10 < size; i10++) {
                o.a aVar = g10.get(i10);
                if (!this.f18924b.contains(aVar.f19174a)) {
                    this.f18924b.add(aVar.f19174a);
                }
                for (int i11 = 0; i11 < aVar.f19175b.size(); i11++) {
                    if (!this.f18924b.contains(aVar.f19175b.get(i11))) {
                        this.f18924b.add(aVar.f19175b.get(i11));
                    }
                }
            }
        }
        return this.f18924b;
    }

    /* access modifiers changed from: package-private */
    public a d() {
        return this.f18930h.a();
    }

    /* access modifiers changed from: package-private */
    public h e() {
        return this.f18938p;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f18928f;
    }

    /* access modifiers changed from: package-private */
    public List<o.a<?>> g() {
        if (!this.f18934l) {
            this.f18934l = true;
            this.f18923a.clear();
            List i10 = this.f18925c.i().i(this.f18926d);
            int size = i10.size();
            for (int i11 = 0; i11 < size; i11++) {
                o.a b10 = ((o) i10.get(i11)).b(this.f18926d, this.f18927e, this.f18928f, this.f18931i);
                if (b10 != null) {
                    this.f18923a.add(b10);
                }
            }
        }
        return this.f18923a;
    }

    /* access modifiers changed from: package-private */
    public <Data> q<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f18925c.i().h(cls, this.f18929g, this.f18933k);
    }

    /* access modifiers changed from: package-private */
    public Class<?> i() {
        return this.f18926d.getClass();
    }

    /* access modifiers changed from: package-private */
    public List<o<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f18925c.i().i(file);
    }

    /* access modifiers changed from: package-private */
    public com.bumptech.glide.load.f k() {
        return this.f18931i;
    }

    /* access modifiers changed from: package-private */
    public Priority l() {
        return this.f18937o;
    }

    /* access modifiers changed from: package-private */
    public List<Class<?>> m() {
        return this.f18925c.i().j(this.f18926d.getClass(), this.f18929g, this.f18933k);
    }

    /* access modifiers changed from: package-private */
    public <Z> h<Z> n(s<Z> sVar) {
        return this.f18925c.i().k(sVar);
    }

    /* access modifiers changed from: package-private */
    public <T> com.bumptech.glide.load.data.e<T> o(T t10) {
        return this.f18925c.i().l(t10);
    }

    /* access modifiers changed from: package-private */
    public c p() {
        return this.f18936n;
    }

    /* access modifiers changed from: package-private */
    public <X> com.bumptech.glide.load.a<X> q(X x10) throws Registry.NoSourceEncoderAvailableException {
        return this.f18925c.i().m(x10);
    }

    /* access modifiers changed from: package-private */
    public Class<?> r() {
        return this.f18933k;
    }

    /* access modifiers changed from: package-private */
    public <Z> i<Z> s(Class<Z> cls) {
        i<Z> iVar = this.f18932j.get(cls);
        if (iVar == null) {
            Iterator<Map.Entry<Class<?>, i<?>>> it2 = this.f18932j.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry next = it2.next();
                if (((Class) next.getKey()).isAssignableFrom(cls)) {
                    iVar = (i) next.getValue();
                    break;
                }
            }
        }
        if (iVar != null) {
            return iVar;
        }
        if (!this.f18932j.isEmpty() || !this.f18939q) {
            return l.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* access modifiers changed from: package-private */
    public int t() {
        return this.f18927e;
    }

    /* access modifiers changed from: package-private */
    public boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* access modifiers changed from: package-private */
    public <R> void v(e eVar, Object obj, c cVar, int i10, int i11, h hVar, Class<?> cls, Class<R> cls2, Priority priority, com.bumptech.glide.load.f fVar, Map<Class<?>, i<?>> map, boolean z10, boolean z11, DecodeJob.e eVar2) {
        this.f18925c = eVar;
        this.f18926d = obj;
        this.f18936n = cVar;
        this.f18927e = i10;
        this.f18928f = i11;
        this.f18938p = hVar;
        this.f18929g = cls;
        this.f18930h = eVar2;
        this.f18933k = cls2;
        this.f18937o = priority;
        this.f18931i = fVar;
        this.f18932j = map;
        this.f18939q = z10;
        this.f18940r = z11;
    }

    /* access modifiers changed from: package-private */
    public boolean w(s<?> sVar) {
        return this.f18925c.i().n(sVar);
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f18940r;
    }

    /* access modifiers changed from: package-private */
    public boolean y(c cVar) {
        List<o.a<?>> g10 = g();
        int size = g10.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (g10.get(i10).f19174a.equals(cVar)) {
                return true;
            }
        }
        return false;
    }
}
