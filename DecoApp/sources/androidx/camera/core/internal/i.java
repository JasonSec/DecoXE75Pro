package androidx.camera.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.b2;
import java.util.concurrent.Executor;

@RequiresApi(21)
public interface i extends b2 {
    public static final Config.a<Executor> C = Config.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    public interface a<B> {
        @NonNull
        B h(@NonNull Executor executor);
    }

    @Nullable
    Executor a0(@Nullable Executor executor) {
        return (Executor) i(C, executor);
    }

    @NonNull
    Executor f0() {
        return (Executor) c(C);
    }
}
