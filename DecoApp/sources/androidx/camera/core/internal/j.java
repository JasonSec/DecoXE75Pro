package androidx.camera.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.b2;

@RequiresApi(21)
public interface j extends b2 {
    public static final Config.a<UseCase.b> D = Config.a.a("camerax.core.useCaseEventCallback", UseCase.b.class);

    public interface a<B> {
        @NonNull
        B d(@NonNull UseCase.b bVar);
    }

    @NonNull
    UseCase.b J() {
        return (UseCase.b) c(D);
    }

    @Nullable
    UseCase.b c0(@Nullable UseCase.b bVar) {
        return (UseCase.b) i(D, bVar);
    }
}
