package androidx.camera.core.processing;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;

public interface q<I, O> {
    @MainThread
    @NonNull
    O a(@NonNull I i10);

    void release();
}
