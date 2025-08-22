package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.q;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.f;
import com.bumptech.glide.util.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class q<Data, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<Data> f19062a;

    /* renamed from: b  reason: collision with root package name */
    private final q.a<List<Throwable>> f19063b;

    /* renamed from: c  reason: collision with root package name */
    private final List<? extends g<Data, ResourceType, Transcode>> f19064c;

    /* renamed from: d  reason: collision with root package name */
    private final String f19065d;

    public q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<g<Data, ResourceType, Transcode>> list, q.a<List<Throwable>> aVar) {
        this.f19062a = cls;
        this.f19063b = aVar;
        this.f19064c = (List) m.c(list);
        this.f19065d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private s<Transcode> c(e<Data> eVar, @NonNull f fVar, int i10, int i11, g.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        List<Throwable> list2 = list;
        int size = this.f19064c.size();
        s<Transcode> sVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                sVar = ((g) this.f19064c.get(i12)).a(eVar, i10, i11, fVar, aVar);
            } catch (GlideException e10) {
                list2.add(e10);
            }
            if (sVar != null) {
                break;
            }
        }
        if (sVar != null) {
            return sVar;
        }
        throw new GlideException(this.f19065d, (List<Throwable>) new ArrayList(list2));
    }

    public Class<Data> a() {
        return this.f19062a;
    }

    public s<Transcode> b(e<Data> eVar, @NonNull f fVar, int i10, int i11, g.a<ResourceType> aVar) throws GlideException {
        List list = (List) m.d(this.f19063b.acquire());
        try {
            return c(eVar, fVar, i10, i11, aVar, list);
        } finally {
            this.f19063b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f19064c.toArray()) + '}';
    }
}
