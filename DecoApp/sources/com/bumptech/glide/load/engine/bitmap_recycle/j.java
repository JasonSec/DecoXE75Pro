package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.m;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class j implements b {

    /* renamed from: h  reason: collision with root package name */
    private static final int f18783h = 4194304;
    @VisibleForTesting

    /* renamed from: i  reason: collision with root package name */
    static final int f18784i = 8;

    /* renamed from: j  reason: collision with root package name */
    private static final int f18785j = 2;

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Object> f18786b;

    /* renamed from: c  reason: collision with root package name */
    private final b f18787c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f18788d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<Class<?>, a<?>> f18789e;

    /* renamed from: f  reason: collision with root package name */
    private final int f18790f;

    /* renamed from: g  reason: collision with root package name */
    private int f18791g;

    private static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f18792a;

        /* renamed from: b  reason: collision with root package name */
        int f18793b;

        /* renamed from: c  reason: collision with root package name */
        private Class<?> f18794c;

        a(b bVar) {
            this.f18792a = bVar;
        }

        public void a() {
            this.f18792a.c(this);
        }

        /* access modifiers changed from: package-private */
        public void b(int i10, Class<?> cls) {
            this.f18793b = i10;
            this.f18794c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18793b == aVar.f18793b && this.f18794c == aVar.f18794c;
        }

        public int hashCode() {
            int i10 = this.f18793b * 31;
            Class<?> cls = this.f18794c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f18793b + "array=" + this.f18794c + '}';
        }
    }

    private static final class b extends d<a> {
        b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public a a() {
            return new a(this);
        }

        /* access modifiers changed from: package-private */
        public a e(int i10, Class<?> cls) {
            a aVar = (a) b();
            aVar.b(i10, cls);
            return aVar;
        }
    }

    @VisibleForTesting
    public j() {
        this.f18786b = new h<>();
        this.f18787c = new b();
        this.f18788d = new HashMap();
        this.f18789e = new HashMap();
        this.f18790f = 4194304;
    }

    public j(int i10) {
        this.f18786b = new h<>();
        this.f18787c = new b();
        this.f18788d = new HashMap();
        this.f18789e = new HashMap();
        this.f18790f = i10;
    }

    private void g(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> o10 = o(cls);
        Integer num = o10.get(Integer.valueOf(i10));
        if (num != null) {
            int intValue = num.intValue();
            Integer valueOf = Integer.valueOf(i10);
            if (intValue == 1) {
                o10.remove(valueOf);
            } else {
                o10.put(valueOf, Integer.valueOf(num.intValue() - 1));
            }
        } else {
            throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
        }
    }

    private void h() {
        i(this.f18790f);
    }

    private void i(int i10) {
        while (this.f18791g > i10) {
            Object f10 = this.f18786b.f();
            m.d(f10);
            a j10 = j(f10);
            this.f18791g -= j10.b(f10) * j10.a();
            g(j10.b(f10), f10.getClass());
            if (Log.isLoggable(j10.getTag(), 2)) {
                Log.v(j10.getTag(), "evicted: " + j10.b(f10));
            }
        }
    }

    private <T> a<T> j(T t10) {
        return k(t10.getClass());
    }

    private <T> a<T> k(Class<T> cls) {
        a<T> aVar = this.f18789e.get(cls);
        if (aVar == null) {
            if (cls.equals(int[].class)) {
                aVar = new i();
            } else if (cls.equals(byte[].class)) {
                aVar = new g();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f18789e.put(cls, aVar);
        }
        return aVar;
    }

    @Nullable
    private <T> T l(a aVar) {
        return this.f18786b.a(aVar);
    }

    private <T> T n(a aVar, Class<T> cls) {
        a<T> k10 = k(cls);
        T l10 = l(aVar);
        if (l10 != null) {
            this.f18791g -= k10.b(l10) * k10.a();
            g(k10.b(l10), cls);
        }
        if (l10 != null) {
            return l10;
        }
        if (Log.isLoggable(k10.getTag(), 2)) {
            Log.v(k10.getTag(), "Allocated " + aVar.f18793b + " bytes");
        }
        return k10.newArray(aVar.f18793b);
    }

    private NavigableMap<Integer, Integer> o(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f18788d.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f18788d.put(cls, treeMap);
        return treeMap;
    }

    private boolean p() {
        int i10 = this.f18791g;
        return i10 == 0 || this.f18790f / i10 >= 2;
    }

    private boolean q(int i10) {
        return i10 <= this.f18790f / 2;
    }

    private boolean r(int i10, Integer num) {
        return num != null && (p() || num.intValue() <= i10 * 8);
    }

    public synchronized void a(int i10) {
        if (i10 >= 40) {
            try {
                b();
            } catch (Throwable th2) {
                throw th2;
            }
        } else if (i10 >= 20 || i10 == 15) {
            i(this.f18790f / 2);
        }
    }

    public synchronized void b() {
        i(0);
    }

    public synchronized <T> T c(int i10, Class<T> cls) {
        Integer ceilingKey;
        ceilingKey = o(cls).ceilingKey(Integer.valueOf(i10));
        return n(r(i10, ceilingKey) ? this.f18787c.e(ceilingKey.intValue(), cls) : this.f18787c.e(i10, cls), cls);
    }

    public synchronized <T> T d(int i10, Class<T> cls) {
        return n(this.f18787c.e(i10, cls), cls);
    }

    public synchronized <T> void e(T t10) {
        Class<?> cls = t10.getClass();
        a<?> k10 = k(cls);
        int b10 = k10.b(t10);
        int a10 = k10.a() * b10;
        if (q(a10)) {
            a e10 = this.f18787c.e(b10, cls);
            this.f18786b.d(e10, t10);
            NavigableMap<Integer, Integer> o10 = o(cls);
            Integer num = o10.get(Integer.valueOf(e10.f18793b));
            Integer valueOf = Integer.valueOf(e10.f18793b);
            int i10 = 1;
            if (num != null) {
                i10 = 1 + num.intValue();
            }
            o10.put(valueOf, Integer.valueOf(i10));
            this.f18791g += a10;
            h();
        }
    }

    @Deprecated
    public <T> void f(T t10, Class<T> cls) {
        e(t10);
    }

    /* access modifiers changed from: package-private */
    public int m() {
        int i10 = 0;
        for (Class next : this.f18788d.keySet()) {
            for (Integer num : this.f18788d.get(next).keySet()) {
                i10 += num.intValue() * ((Integer) this.f18788d.get(next).get(num)).intValue() * k(next).a();
            }
        }
        return i10;
    }
}
