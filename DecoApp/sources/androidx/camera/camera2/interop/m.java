package androidx.camera.camera2.interop;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.impl.b;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.b2;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.w1;

@RequiresApi(21)
@ExperimentalCamera2Interop
public class m implements b2 {
    private final Config E;

    @RequiresApi(21)
    public static final class a implements h0<m> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f3587a = r1.k0();

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static a i(@NonNull Config config) {
            a aVar = new a();
            config.e(b.F, new l(aVar, config));
            return aVar;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public q1 e() {
            return this.f3587a;
        }

        @NonNull
        /* renamed from: g */
        public m c() {
            return new m(w1.i0(this.f3587a));
        }

        @NonNull
        public <ValueT> a h(@NonNull CaptureRequest.Key<ValueT> key) {
            this.f3587a.C(b.i0(key));
            return this;
        }

        @NonNull
        public <ValueT> a l(@NonNull CaptureRequest.Key<ValueT> key, @NonNull ValueT valuet) {
            this.f3587a.t(b.i0(key), valuet);
            return this;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public m(@NonNull Config config) {
        this.E = config;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Config b() {
        return this.E;
    }

    @Nullable
    public <ValueT> ValueT g0(@NonNull CaptureRequest.Key<ValueT> key) {
        return this.E.i(b.i0(key), null);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public <ValueT> ValueT h0(@NonNull CaptureRequest.Key<ValueT> key, @Nullable ValueT valuet) {
        return this.E.i(b.i0(key), valuet);
    }
}
