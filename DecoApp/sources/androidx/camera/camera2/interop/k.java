package androidx.camera.camera2.interop;

import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.impl.b;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;

@RequiresApi(21)
@ExperimentalCamera2Interop
public final class k {

    @RequiresApi(21)
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        h0<T> f3584a;

        public a(@NonNull h0<T> h0Var) {
            this.f3584a = h0Var;
        }

        @NonNull
        public <ValueT> a<T> a(@NonNull CaptureRequest.Key<ValueT> key, @NonNull ValueT valuet) {
            this.f3584a.e().q(b.i0(key), Config.OptionPriority.ALWAYS_OVERRIDE, valuet);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public a<T> b(int i10) {
            this.f3584a.e().t(b.G, Integer.valueOf(i10));
            return this;
        }

        @SuppressLint({"ExecutorRegistration"})
        @NonNull
        public a<T> c(@NonNull CameraDevice.StateCallback stateCallback) {
            this.f3584a.e().t(b.I, stateCallback);
            return this;
        }

        @RequiresApi(28)
        @NonNull
        public a<T> d(@NonNull String str) {
            this.f3584a.e().t(b.N, str);
            return this;
        }

        @SuppressLint({"ExecutorRegistration"})
        @NonNull
        public a<T> e(@NonNull CameraCaptureSession.CaptureCallback captureCallback) {
            this.f3584a.e().t(b.K, captureCallback);
            return this;
        }

        @SuppressLint({"ExecutorRegistration"})
        @NonNull
        public a<T> f(@NonNull CameraCaptureSession.StateCallback stateCallback) {
            this.f3584a.e().t(b.J, stateCallback);
            return this;
        }

        @RequiresApi(33)
        @NonNull
        public a<T> g(long j10) {
            this.f3584a.e().t(b.H, Long.valueOf(j10));
            return this;
        }
    }

    private k() {
    }
}
