package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import java.util.List;

@AutoValue
public abstract class b0 {
    @NonNull
    public static b0 a(@NonNull List<z> list) {
        return new c(list);
    }

    @NonNull
    public abstract List<z> b();
}
