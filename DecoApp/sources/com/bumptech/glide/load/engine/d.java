package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.f;
import java.io.File;

class d<DataType> implements a.b {

    /* renamed from: a  reason: collision with root package name */
    private final com.bumptech.glide.load.a<DataType> f18885a;

    /* renamed from: b  reason: collision with root package name */
    private final DataType f18886b;

    /* renamed from: c  reason: collision with root package name */
    private final f f18887c;

    d(com.bumptech.glide.load.a<DataType> aVar, DataType datatype, f fVar) {
        this.f18885a = aVar;
        this.f18886b = datatype;
        this.f18887c = fVar;
    }

    public boolean a(@NonNull File file) {
        return this.f18885a.a(this.f18886b, file, this.f18887c);
    }
}
