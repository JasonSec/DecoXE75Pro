package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public interface CameraConfig extends b2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Config.a<UseCaseConfigFactory> f4127a = Config.a.a("camerax.core.camera.useCaseConfigFactory", UseCaseConfigFactory.class);

    /* renamed from: b  reason: collision with root package name */
    public static final Config.a<y0> f4128b = Config.a.a("camerax.core.camera.compatibilityId", y0.class);

    /* renamed from: c  reason: collision with root package name */
    public static final Config.a<Integer> f4129c = Config.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* renamed from: d  reason: collision with root package name */
    public static final Config.a<d2> f4130d = Config.a.a("camerax.core.camera.SessionProcessor", d2.class);

    /* renamed from: e  reason: collision with root package name */
    public static final Config.a<Boolean> f4131e = Config.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* renamed from: f  reason: collision with root package name */
    public static final int f4132f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f4133g = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequiredRule {
    }

    public interface a<B> {
        @NonNull
        B a(boolean z10);

        @NonNull
        B b(@NonNull UseCaseConfigFactory useCaseConfigFactory);

        @NonNull
        B c(@NonNull y0 y0Var);

        @NonNull
        B d(@NonNull d2 d2Var);

        @NonNull
        B e(int i10);
    }

    @NonNull
    d2 B() {
        return (d2) c(f4130d);
    }

    @NonNull
    y0 Z();

    @Nullable
    d2 e0(@Nullable d2 d2Var) {
        return (d2) i(f4130d, d2Var);
    }

    @NonNull
    UseCaseConfigFactory l() {
        return (UseCaseConfigFactory) i(f4127a, UseCaseConfigFactory.f4178a);
    }

    int y() {
        return ((Integer) i(f4129c, 0)).intValue();
    }
}
