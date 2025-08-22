package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.q;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.transcode.e;
import com.bumptech.glide.util.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class g<DataType, ResourceType, Transcode> {

    /* renamed from: f  reason: collision with root package name */
    private static final String f18941f = "DecodePath";

    /* renamed from: a  reason: collision with root package name */
    private final Class<DataType> f18942a;

    /* renamed from: b  reason: collision with root package name */
    private final List<? extends com.bumptech.glide.load.g<DataType, ResourceType>> f18943b;

    /* renamed from: c  reason: collision with root package name */
    private final e<ResourceType, Transcode> f18944c;

    /* renamed from: d  reason: collision with root package name */
    private final q.a<List<Throwable>> f18945d;

    /* renamed from: e  reason: collision with root package name */
    private final String f18946e;

    interface a<ResourceType> {
        @NonNull
        s<ResourceType> a(@NonNull s<ResourceType> sVar);
    }

    public g(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends com.bumptech.glide.load.g<DataType, ResourceType>> list, e<ResourceType, Transcode> eVar, q.a<List<Throwable>> aVar) {
        this.f18942a = cls;
        this.f18943b = list;
        this.f18944c = eVar;
        this.f18945d = aVar;
        this.f18946e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    @NonNull
    private s<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, @NonNull f fVar) throws GlideException {
        List list = (List) m.d(this.f18945d.acquire());
        try {
            return c(eVar, i10, i11, fVar, list);
        } finally {
            this.f18945d.a(list);
        }
    }

    @NonNull
    private s<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, @NonNull f fVar, List<Throwable> list) throws GlideException {
        int size = this.f18943b.size();
        s<ResourceType> sVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            com.bumptech.glide.load.g gVar = (com.bumptech.glide.load.g) this.f18943b.get(i12);
            try {
                if (gVar.a(eVar.a(), fVar)) {
                    sVar = gVar.b(eVar.a(), i10, i11, fVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable(f18941f, 2)) {
                    Log.v(f18941f, "Failed to decode data for " + gVar, e10);
                }
                list.add(e10);
            }
            if (sVar != null) {
                break;
            }
        }
        if (sVar != null) {
            return sVar;
        }
        throw new GlideException(this.f18946e, (List<Throwable>) new ArrayList(list));
    }

    public s<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, @NonNull f fVar, a<ResourceType> aVar) throws GlideException {
        return this.f18944c.a(aVar.a(b(eVar, i10, i11, fVar)), fVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f18942a + ", decoders=" + this.f18943b + ", transcoder=" + this.f18944c + '}';
    }
}
