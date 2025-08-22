package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.util.m;
import java.security.MessageDigest;
import java.util.Map;

class l implements c {

    /* renamed from: c  reason: collision with root package name */
    private final Object f19013c;

    /* renamed from: d  reason: collision with root package name */
    private final int f19014d;

    /* renamed from: e  reason: collision with root package name */
    private final int f19015e;

    /* renamed from: f  reason: collision with root package name */
    private final Class<?> f19016f;

    /* renamed from: g  reason: collision with root package name */
    private final Class<?> f19017g;

    /* renamed from: h  reason: collision with root package name */
    private final c f19018h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<Class<?>, i<?>> f19019i;

    /* renamed from: j  reason: collision with root package name */
    private final f f19020j;

    /* renamed from: k  reason: collision with root package name */
    private int f19021k;

    l(Object obj, c cVar, int i10, int i11, Map<Class<?>, i<?>> map, Class<?> cls, Class<?> cls2, f fVar) {
        this.f19013c = m.d(obj);
        this.f19018h = (c) m.e(cVar, "Signature must not be null");
        this.f19014d = i10;
        this.f19015e = i11;
        this.f19019i = (Map) m.d(map);
        this.f19016f = (Class) m.e(cls, "Resource class must not be null");
        this.f19017g = (Class) m.e(cls2, "Transcode class must not be null");
        this.f19020j = (f) m.d(fVar);
    }

    public void b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f19013c.equals(lVar.f19013c) && this.f19018h.equals(lVar.f19018h) && this.f19015e == lVar.f19015e && this.f19014d == lVar.f19014d && this.f19019i.equals(lVar.f19019i) && this.f19016f.equals(lVar.f19016f) && this.f19017g.equals(lVar.f19017g) && this.f19020j.equals(lVar.f19020j);
    }

    public int hashCode() {
        if (this.f19021k == 0) {
            int hashCode = this.f19013c.hashCode();
            this.f19021k = hashCode;
            int hashCode2 = (((((hashCode * 31) + this.f19018h.hashCode()) * 31) + this.f19014d) * 31) + this.f19015e;
            this.f19021k = hashCode2;
            int hashCode3 = (hashCode2 * 31) + this.f19019i.hashCode();
            this.f19021k = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f19016f.hashCode();
            this.f19021k = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f19017g.hashCode();
            this.f19021k = hashCode5;
            this.f19021k = (hashCode5 * 31) + this.f19020j.hashCode();
        }
        return this.f19021k;
    }

    public String toString() {
        return "EngineKey{model=" + this.f19013c + ", width=" + this.f19014d + ", height=" + this.f19015e + ", resourceClass=" + this.f19016f + ", transcodeClass=" + this.f19017g + ", signature=" + this.f19018h + ", hashCode=" + this.f19021k + ", transformations=" + this.f19019i + ", options=" + this.f19020j + '}';
    }
}
