package ol;

import io.reactivex.annotations.NonNull;

public interface c<T1, T2, R> {
    @NonNull
    R apply(@NonNull T1 t12, @NonNull T2 t22) throws Exception;
}
