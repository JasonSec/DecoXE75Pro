package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.a;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import java.lang.reflect.Type;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private Excluder f26026a;

    /* renamed from: b  reason: collision with root package name */
    private LongSerializationPolicy f26027b;

    /* renamed from: c  reason: collision with root package name */
    private c f26028c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Type, e<?>> f26029d;

    /* renamed from: e  reason: collision with root package name */
    private final List<q> f26030e;

    /* renamed from: f  reason: collision with root package name */
    private final List<q> f26031f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f26032g;

    /* renamed from: h  reason: collision with root package name */
    private String f26033h;

    /* renamed from: i  reason: collision with root package name */
    private int f26034i;

    /* renamed from: j  reason: collision with root package name */
    private int f26035j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f26036k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f26037l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f26038m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f26039n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f26040o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f26041p;

    public d() {
        this.f26026a = Excluder.f26045h;
        this.f26027b = LongSerializationPolicy.DEFAULT;
        this.f26028c = FieldNamingPolicy.IDENTITY;
        this.f26029d = new HashMap();
        this.f26030e = new ArrayList();
        this.f26031f = new ArrayList();
        this.f26032g = false;
        this.f26034i = 2;
        this.f26035j = 2;
        this.f26036k = false;
        this.f26037l = false;
        this.f26038m = true;
        this.f26039n = false;
        this.f26040o = false;
        this.f26041p = false;
    }

    d(Gson gson) {
        this.f26026a = Excluder.f26045h;
        this.f26027b = LongSerializationPolicy.DEFAULT;
        this.f26028c = FieldNamingPolicy.IDENTITY;
        HashMap hashMap = new HashMap();
        this.f26029d = hashMap;
        ArrayList arrayList = new ArrayList();
        this.f26030e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f26031f = arrayList2;
        this.f26032g = false;
        this.f26034i = 2;
        this.f26035j = 2;
        this.f26036k = false;
        this.f26037l = false;
        this.f26038m = true;
        this.f26039n = false;
        this.f26040o = false;
        this.f26041p = false;
        this.f26026a = gson.f26003f;
        this.f26028c = gson.f26004g;
        hashMap.putAll(gson.f26005h);
        this.f26032g = gson.f26006i;
        this.f26036k = gson.f26007j;
        this.f26040o = gson.f26008k;
        this.f26038m = gson.f26009l;
        this.f26039n = gson.f26010m;
        this.f26041p = gson.f26011n;
        this.f26037l = gson.f26012o;
        this.f26027b = gson.f26016s;
        this.f26033h = gson.f26013p;
        this.f26034i = gson.f26014q;
        this.f26035j = gson.f26015r;
        arrayList.addAll(gson.f26017t);
        arrayList2.addAll(gson.f26018u);
    }

    private void c(String str, int i10, int i11, List<q> list) {
        DefaultDateTypeAdapter defaultDateTypeAdapter;
        DefaultDateTypeAdapter defaultDateTypeAdapter2;
        DefaultDateTypeAdapter defaultDateTypeAdapter3;
        Class<Date> cls = Date.class;
        Class<Timestamp> cls2 = Timestamp.class;
        Class<java.util.Date> cls3 = java.util.Date.class;
        if (str != null && !"".equals(str.trim())) {
            defaultDateTypeAdapter2 = new DefaultDateTypeAdapter((Class<? extends java.util.Date>) cls3, str);
            defaultDateTypeAdapter = new DefaultDateTypeAdapter((Class<? extends java.util.Date>) cls2, str);
            defaultDateTypeAdapter3 = new DefaultDateTypeAdapter((Class<? extends java.util.Date>) cls, str);
        } else if (i10 != 2 && i11 != 2) {
            DefaultDateTypeAdapter defaultDateTypeAdapter4 = new DefaultDateTypeAdapter(cls3, i10, i11);
            DefaultDateTypeAdapter defaultDateTypeAdapter5 = new DefaultDateTypeAdapter(cls2, i10, i11);
            DefaultDateTypeAdapter defaultDateTypeAdapter6 = new DefaultDateTypeAdapter(cls, i10, i11);
            defaultDateTypeAdapter2 = defaultDateTypeAdapter4;
            defaultDateTypeAdapter = defaultDateTypeAdapter5;
            defaultDateTypeAdapter3 = defaultDateTypeAdapter6;
        } else {
            return;
        }
        list.add(TypeAdapters.b(cls3, defaultDateTypeAdapter2));
        list.add(TypeAdapters.b(cls2, defaultDateTypeAdapter));
        list.add(TypeAdapters.b(cls, defaultDateTypeAdapter3));
    }

    public d a(a aVar) {
        this.f26026a = this.f26026a.q(aVar, false, true);
        return this;
    }

    public d b(a aVar) {
        this.f26026a = this.f26026a.q(aVar, true, false);
        return this;
    }

    public Gson d() {
        ArrayList arrayList = r1;
        ArrayList arrayList2 = new ArrayList(this.f26030e.size() + this.f26031f.size() + 3);
        arrayList2.addAll(this.f26030e);
        Collections.reverse(arrayList2);
        ArrayList arrayList3 = new ArrayList(this.f26031f);
        Collections.reverse(arrayList3);
        arrayList2.addAll(arrayList3);
        c(this.f26033h, this.f26034i, this.f26035j, arrayList2);
        return new Gson(this.f26026a, this.f26028c, this.f26029d, this.f26032g, this.f26036k, this.f26040o, this.f26038m, this.f26039n, this.f26041p, this.f26037l, this.f26027b, this.f26033h, this.f26034i, this.f26035j, this.f26030e, this.f26031f, arrayList);
    }

    public d e() {
        this.f26038m = false;
        return this;
    }

    public d f() {
        this.f26026a = this.f26026a.d();
        return this;
    }

    public d g() {
        this.f26036k = true;
        return this;
    }

    public d h(int... iArr) {
        this.f26026a = this.f26026a.r(iArr);
        return this;
    }

    public d i() {
        this.f26026a = this.f26026a.i();
        return this;
    }

    public d j() {
        this.f26040o = true;
        return this;
    }

    public d k(Type type, Object obj) {
        boolean z10 = obj instanceof o;
        a.a(z10 || (obj instanceof h) || (obj instanceof e) || (obj instanceof TypeAdapter));
        if (obj instanceof e) {
            this.f26029d.put(type, (e) obj);
        }
        if (z10 || (obj instanceof h)) {
            this.f26030e.add(TreeTypeAdapter.c(com.google.gson.reflect.a.get(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f26030e.add(TypeAdapters.a(com.google.gson.reflect.a.get(type), (TypeAdapter) obj));
        }
        return this;
    }

    public d l(q qVar) {
        this.f26030e.add(qVar);
        return this;
    }

    public d m(Class<?> cls, Object obj) {
        boolean z10 = obj instanceof o;
        a.a(z10 || (obj instanceof h) || (obj instanceof TypeAdapter));
        if ((obj instanceof h) || z10) {
            this.f26031f.add(TreeTypeAdapter.d(cls, obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f26030e.add(TypeAdapters.e(cls, (TypeAdapter) obj));
        }
        return this;
    }

    public d n() {
        this.f26032g = true;
        return this;
    }

    public d o() {
        this.f26037l = true;
        return this;
    }

    public d p(int i10) {
        this.f26034i = i10;
        this.f26033h = null;
        return this;
    }

    public d q(int i10, int i11) {
        this.f26034i = i10;
        this.f26035j = i11;
        this.f26033h = null;
        return this;
    }

    public d r(String str) {
        this.f26033h = str;
        return this;
    }

    public d s(a... aVarArr) {
        for (a q10 : aVarArr) {
            this.f26026a = this.f26026a.q(q10, true, true);
        }
        return this;
    }

    public d t(FieldNamingPolicy fieldNamingPolicy) {
        this.f26028c = fieldNamingPolicy;
        return this;
    }

    public d u(c cVar) {
        this.f26028c = cVar;
        return this;
    }

    public d v() {
        this.f26041p = true;
        return this;
    }

    public d w(LongSerializationPolicy longSerializationPolicy) {
        this.f26027b = longSerializationPolicy;
        return this;
    }

    public d x() {
        this.f26039n = true;
        return this;
    }

    public d y(double d10) {
        this.f26026a = this.f26026a.s(d10);
        return this;
    }
}
