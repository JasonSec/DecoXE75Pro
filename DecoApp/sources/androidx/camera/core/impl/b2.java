package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import java.util.Set;

@RequiresApi(21)
public interface b2 extends Config {
    @NonNull
    Config b();

    @Nullable
    <ValueT> ValueT c(@NonNull Config.a<ValueT> aVar) {
        return b().c(aVar);
    }

    boolean d(@NonNull Config.a<?> aVar) {
        return b().d(aVar);
    }

    void e(@NonNull String str, @NonNull Config.b bVar) {
        b().e(str, bVar);
    }

    @Nullable
    <ValueT> ValueT f(@NonNull Config.a<ValueT> aVar, @NonNull Config.OptionPriority optionPriority) {
        return b().f(aVar, optionPriority);
    }

    @NonNull
    Set<Config.a<?>> g() {
        return b().g();
    }

    @NonNull
    Set<Config.OptionPriority> h(@NonNull Config.a<?> aVar) {
        return b().h(aVar);
    }

    @Nullable
    <ValueT> ValueT i(@NonNull Config.a<ValueT> aVar, @Nullable ValueT valuet) {
        return b().i(aVar, valuet);
    }

    @NonNull
    Config.OptionPriority j(@NonNull Config.a<?> aVar) {
        return b().j(aVar);
    }
}
