package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

public interface d<T> {

    public interface a<T> {
        void c(@NonNull Exception exc);

        void d(@Nullable T t10);
    }

    @NonNull
    Class<T> a();

    void b();

    void cancel();

    @NonNull
    DataSource e();

    void f(@NonNull Priority priority, @NonNull a<? super T> aVar);
}
