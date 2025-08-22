package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
@FunctionalInterface
public interface a<I, O> {
    @NonNull
    e3.a<O> apply(@Nullable I i10) throws Exception;
}
