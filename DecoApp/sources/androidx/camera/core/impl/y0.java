package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class y0 {
    @NonNull
    public static y0 a(@NonNull Object obj) {
        return new g(obj);
    }

    @NonNull
    public abstract Object b();
}
