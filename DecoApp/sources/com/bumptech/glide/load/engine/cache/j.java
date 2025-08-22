package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.s;

public interface j {

    public interface a {
        void a(@NonNull s<?> sVar);
    }

    void a(int i10);

    void b();

    void c(float f10);

    long d();

    @Nullable
    s<?> e(@NonNull c cVar, @Nullable s<?> sVar);

    @Nullable
    s<?> f(@NonNull c cVar);

    void g(@NonNull a aVar);

    long getMaxSize();
}
