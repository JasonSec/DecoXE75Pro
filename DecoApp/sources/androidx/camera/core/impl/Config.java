package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.Set;

@RequiresApi(21)
public interface Config {

    public enum OptionPriority {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    @AutoValue
    public static abstract class a<T> {
        a() {
        }

        @NonNull
        public static <T> a<T> a(@NonNull String str, @NonNull Class<?> cls) {
            return b(str, cls, (Object) null);
        }

        @NonNull
        public static <T> a<T> b(@NonNull String str, @NonNull Class<?> cls, @Nullable Object obj) {
            return new e(str, cls, obj);
        }

        @NonNull
        public abstract String c();

        @Nullable
        public abstract Object d();

        @NonNull
        public abstract Class<T> e();
    }

    public interface b {
        boolean a(@NonNull a<?> aVar);
    }

    static boolean E(@NonNull OptionPriority optionPriority, @NonNull OptionPriority optionPriority2) {
        OptionPriority optionPriority3 = OptionPriority.ALWAYS_OVERRIDE;
        if (optionPriority == optionPriority3 && optionPriority2 == optionPriority3) {
            return true;
        }
        OptionPriority optionPriority4 = OptionPriority.REQUIRED;
        return optionPriority == optionPriority4 && optionPriority2 == optionPriority4;
    }

    @NonNull
    static Config W(@Nullable Config config, @Nullable Config config2) {
        if (config == null && config2 == null) {
            return w1.h0();
        }
        r1 l02 = config2 != null ? r1.l0(config2) : r1.k0();
        if (config != null) {
            for (a next : config.g()) {
                l02.q(next, config.j(next), config.c(next));
            }
        }
        return w1.i0(l02);
    }

    @Nullable
    <ValueT> ValueT c(@NonNull a<ValueT> aVar);

    boolean d(@NonNull a<?> aVar);

    void e(@NonNull String str, @NonNull b bVar);

    @Nullable
    <ValueT> ValueT f(@NonNull a<ValueT> aVar, @NonNull OptionPriority optionPriority);

    @NonNull
    Set<a<?>> g();

    @NonNull
    Set<OptionPriority> h(@NonNull a<?> aVar);

    @Nullable
    <ValueT> ValueT i(@NonNull a<ValueT> aVar, @Nullable ValueT valuet);

    @NonNull
    OptionPriority j(@NonNull a<?> aVar);
}
