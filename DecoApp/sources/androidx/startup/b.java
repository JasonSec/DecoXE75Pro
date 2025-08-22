package androidx.startup;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

public interface b<T> {
    @NonNull
    T create(@NonNull Context context);

    @NonNull
    List<Class<? extends b<?>>> dependencies();
}
