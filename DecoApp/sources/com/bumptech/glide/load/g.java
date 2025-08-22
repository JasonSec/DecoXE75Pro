package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import java.io.IOException;

public interface g<T, Z> {
    boolean a(@NonNull T t10, @NonNull f fVar) throws IOException;

    @Nullable
    s<Z> b(@NonNull T t10, int i10, int i11, @NonNull f fVar) throws IOException;
}
