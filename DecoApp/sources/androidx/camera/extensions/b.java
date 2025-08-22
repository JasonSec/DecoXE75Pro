package androidx.camera.extensions;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.y0;

@RequiresApi(21)
class b implements CameraConfig {
    public static final Config.a<Integer> F = Config.a.a("camerax.extensions.extensionMode", Integer.TYPE);
    private final Config E;

    static final class a implements CameraConfig.a<a> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f4990a = r1.k0();

        a() {
        }

        /* access modifiers changed from: package-private */
        public b f() {
            return new b(this.f4990a);
        }

        @NonNull
        /* renamed from: g */
        public a c(@NonNull y0 y0Var) {
            this.f4990a.t(CameraConfig.f4128b, y0Var);
            return this;
        }

        public a h(int i10) {
            this.f4990a.t(b.F, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        /* renamed from: i */
        public a d(@NonNull d2 d2Var) {
            this.f4990a.t(CameraConfig.f4130d, d2Var);
            return this;
        }

        @NonNull
        /* renamed from: j */
        public a e(int i10) {
            this.f4990a.t(CameraConfig.f4129c, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        /* renamed from: k */
        public a b(@NonNull UseCaseConfigFactory useCaseConfigFactory) {
            this.f4990a.t(CameraConfig.f4127a, useCaseConfigFactory);
            return this;
        }

        @NonNull
        /* renamed from: l */
        public a a(boolean z10) {
            this.f4990a.t(CameraConfig.f4131e, Boolean.valueOf(z10));
            return this;
        }
    }

    b(Config config) {
        this.E = config;
    }

    @NonNull
    public y0 Z() {
        return (y0) c(CameraConfig.f4128b);
    }

    @NonNull
    public Config b() {
        return this.E;
    }

    public int g0() {
        return ((Integer) c(F)).intValue();
    }
}
