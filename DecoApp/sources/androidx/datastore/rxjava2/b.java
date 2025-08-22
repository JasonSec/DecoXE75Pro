package androidx.datastore.rxjava2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.reactivex.a;
import io.reactivex.i0;

public interface b<T> {
    @NonNull
    a o();

    @NonNull
    i0<Boolean> p(@Nullable T t10);

    @NonNull
    i0<T> q(@Nullable T t10);
}
