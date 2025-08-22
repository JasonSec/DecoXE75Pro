package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

@RequiresApi(21)
public interface u1<T> {

    public interface a<T> {
        void a(@Nullable T t10);

        void onError(@NonNull Throwable th2);
    }

    @NonNull
    e3.a<T> a();

    void b(@NonNull Executor executor, @NonNull a<? super T> aVar);

    void c(@NonNull a<? super T> aVar);
}
