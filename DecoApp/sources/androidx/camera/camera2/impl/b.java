package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.w1;

@RequiresApi(21)
@OptIn(markerClass = {ExperimentalCamera2Interop.class})
public final class b extends m {
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String F = "camera2.captureRequest.option.";
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<Integer> G = Config.a.a("camera2.captureRequest.templateType", Integer.TYPE);
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<Long> H = Config.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<CameraDevice.StateCallback> I = Config.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<CameraCaptureSession.StateCallback> J = Config.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<CameraCaptureSession.CaptureCallback> K = Config.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<d> L = Config.a.a("camera2.cameraEvent.callback", d.class);
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<Object> M = Config.a.a("camera2.captureRequest.tag", Object.class);
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final Config.a<String> N = Config.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    public static final class a implements h0<b> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f2813a = r1.k0();

        @NonNull
        /* renamed from: d */
        public b c() {
            return new b(w1.i0(this.f2813a));
        }

        @NonNull
        public q1 e() {
            return this.f2813a;
        }

        @NonNull
        public a g(@NonNull Config config) {
            for (Config.a next : config.g()) {
                this.f2813a.t(next, config.c(next));
            }
            return this;
        }

        @NonNull
        public <ValueT> a h(@NonNull CaptureRequest.Key<ValueT> key, @NonNull ValueT valuet) {
            this.f2813a.t(b.i0(key), valuet);
            return this;
        }

        @NonNull
        public <ValueT> a i(@NonNull CaptureRequest.Key<ValueT> key, @NonNull ValueT valuet, @NonNull Config.OptionPriority optionPriority) {
            this.f2813a.q(b.i0(key), optionPriority, valuet);
            return this;
        }
    }

    /* renamed from: androidx.camera.camera2.impl.b$b  reason: collision with other inner class name */
    public static final class C0029b<T> {

        /* renamed from: a  reason: collision with root package name */
        h0<T> f2814a;

        public C0029b(@NonNull h0<T> h0Var) {
            this.f2814a = h0Var;
        }

        @NonNull
        public C0029b<T> a(@NonNull d dVar) {
            this.f2814a.e().t(b.L, dVar);
            return this;
        }
    }

    public b(@NonNull Config config) {
        super(config);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Config.a<Object> i0(@NonNull CaptureRequest.Key<?> key) {
        return Config.a.b(F + key.getName(), Object.class, key);
    }

    @Nullable
    public d j0(@Nullable d dVar) {
        return (d) b().i(L, dVar);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public m k0() {
        return m.a.i(b()).c();
    }

    @Nullable
    public Object l0(@Nullable Object obj) {
        return b().i(M, obj);
    }

    public int m0(int i10) {
        return ((Integer) b().i(G, Integer.valueOf(i10))).intValue();
    }

    @Nullable
    public CameraDevice.StateCallback n0(@Nullable CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) b().i(I, stateCallback);
    }

    @Nullable
    public String o0(@Nullable String str) {
        return (String) b().i(N, str);
    }

    @Nullable
    public CameraCaptureSession.CaptureCallback p0(@Nullable CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) b().i(K, captureCallback);
    }

    @Nullable
    public CameraCaptureSession.StateCallback q0(@Nullable CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) b().i(J, stateCallback);
    }

    public long r0(long j10) {
        return ((Long) b().i(H, Long.valueOf(j10))).longValue();
    }
}
