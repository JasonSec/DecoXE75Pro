package com.google.gson.internal;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.a;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.b;
import com.google.gson.q;
import com.google.gson.stream.c;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xbill.DNS.WKSRecord;

public final class Excluder implements q, Cloneable {

    /* renamed from: g  reason: collision with root package name */
    private static final double f26044g = -1.0d;

    /* renamed from: h  reason: collision with root package name */
    public static final Excluder f26045h = new Excluder();

    /* renamed from: a  reason: collision with root package name */
    private double f26046a = f26044g;

    /* renamed from: b  reason: collision with root package name */
    private int f26047b = WKSRecord.Service.PROFILE;

    /* renamed from: c  reason: collision with root package name */
    private boolean f26048c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f26049d;

    /* renamed from: e  reason: collision with root package name */
    private List<a> f26050e = Collections.emptyList();

    /* renamed from: f  reason: collision with root package name */
    private List<a> f26051f = Collections.emptyList();

    private boolean f(Class<?> cls) {
        if (this.f26046a == f26044g || p((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return (!this.f26048c && k(cls)) || j(cls);
        }
        return true;
    }

    private boolean g(Class<?> cls, boolean z10) {
        for (a shouldSkipClass : z10 ? this.f26050e : this.f26051f) {
            if (shouldSkipClass.shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean j(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean k(Class<?> cls) {
        return cls.isMemberClass() && !l(cls);
    }

    private boolean l(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean n(Since since) {
        return since == null || since.value() <= this.f26046a;
    }

    private boolean o(Until until) {
        return until == null || until.value() > this.f26046a;
    }

    private boolean p(Since since, Until until) {
        return n(since) && o(until);
    }

    public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        boolean f10 = f(rawType);
        final boolean z10 = f10 || g(rawType, true);
        final boolean z11 = f10 || g(rawType, false);
        if (!z10 && !z11) {
            return null;
        }
        final Gson gson2 = gson;
        final com.google.gson.reflect.a<T> aVar2 = aVar;
        return new TypeAdapter<T>() {

            /* renamed from: a  reason: collision with root package name */
            private TypeAdapter<T> f26052a;

            private TypeAdapter<T> a() {
                TypeAdapter<T> typeAdapter = this.f26052a;
                if (typeAdapter != null) {
                    return typeAdapter;
                }
                TypeAdapter<T> r10 = gson2.r(Excluder.this, aVar2);
                this.f26052a = r10;
                return r10;
            }

            public T read(com.google.gson.stream.a aVar) throws IOException {
                if (!z11) {
                    return a().read(aVar);
                }
                aVar.a1();
                return null;
            }

            public void write(c cVar, T t10) throws IOException {
                if (z10) {
                    cVar.A();
                } else {
                    a().write(cVar, t10);
                }
            }
        };
    }

    /* access modifiers changed from: protected */
    /* renamed from: b */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public Excluder d() {
        Excluder b10 = clone();
        b10.f26048c = false;
        return b10;
    }

    public boolean e(Class<?> cls, boolean z10) {
        return f(cls) || g(cls, z10);
    }

    public boolean h(Field field, boolean z10) {
        Expose expose;
        if ((this.f26047b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f26046a != f26044g && !p((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f26049d && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z10 ? !expose.deserialize() : !expose.serialize()))) {
            return true;
        }
        if ((!this.f26048c && k(field.getType())) || j(field.getType())) {
            return true;
        }
        List<a> list = z10 ? this.f26050e : this.f26051f;
        if (list.isEmpty()) {
            return false;
        }
        b bVar = new b(field);
        for (a shouldSkipField : list) {
            if (shouldSkipField.shouldSkipField(bVar)) {
                return true;
            }
        }
        return false;
    }

    public Excluder i() {
        Excluder b10 = clone();
        b10.f26049d = true;
        return b10;
    }

    public Excluder q(a aVar, boolean z10, boolean z11) {
        Excluder b10 = clone();
        if (z10) {
            ArrayList arrayList = new ArrayList(this.f26050e);
            b10.f26050e = arrayList;
            arrayList.add(aVar);
        }
        if (z11) {
            ArrayList arrayList2 = new ArrayList(this.f26051f);
            b10.f26051f = arrayList2;
            arrayList2.add(aVar);
        }
        return b10;
    }

    public Excluder r(int... iArr) {
        Excluder b10 = clone();
        b10.f26047b = 0;
        for (int i10 : iArr) {
            b10.f26047b = i10 | b10.f26047b;
        }
        return b10;
    }

    public Excluder s(double d10) {
        Excluder b10 = clone();
        b10.f26046a = d10;
        return b10;
    }
}
