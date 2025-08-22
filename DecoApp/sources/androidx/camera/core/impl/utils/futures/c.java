package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public interface c<V> {
    void a(@NonNull Throwable th2);

    void onSuccess(@Nullable V v10);
}
