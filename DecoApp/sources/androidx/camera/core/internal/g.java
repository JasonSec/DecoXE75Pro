package androidx.camera.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.b2;
import java.util.concurrent.Executor;

@RequiresApi(21)
public interface g extends b2 {

    /* renamed from: z  reason: collision with root package name */
    public static final Config.a<Executor> f4577z = Config.a.a("camerax.core.io.ioExecutor", Executor.class);

    public interface a<B> {
        @NonNull
        B h(@NonNull Executor executor);
    }

    @Nullable
    Executor N(@Nullable Executor executor) {
        return (Executor) i(f4577z, executor);
    }

    @NonNull
    Executor U() {
        return (Executor) c(f4577z);
    }
}
