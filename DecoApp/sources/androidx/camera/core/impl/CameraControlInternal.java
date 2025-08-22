package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.i0;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.futures.f;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
public interface CameraControlInternal extends CameraControl {

    /* renamed from: a  reason: collision with root package name */
    public static final CameraControlInternal f4134a = new a();

    public static final class CameraControlException extends Exception {
        @NonNull
        private CameraCaptureFailure mCameraCaptureFailure;

        public CameraControlException(@NonNull CameraCaptureFailure cameraCaptureFailure) {
            this.mCameraCaptureFailure = cameraCaptureFailure;
        }

        public CameraControlException(@NonNull CameraCaptureFailure cameraCaptureFailure, @NonNull Throwable th2) {
            super(th2);
            this.mCameraCaptureFailure = cameraCaptureFailure;
        }

        @NonNull
        public CameraCaptureFailure getCameraCaptureFailure() {
            return this.mCameraCaptureFailure;
        }
    }

    class a implements CameraControlInternal {
        a() {
        }

        public void a(boolean z10) {
        }

        public void b(@NonNull SessionConfig.b bVar) {
        }

        @NonNull
        public SessionConfig c() {
            return SessionConfig.a();
        }

        @NonNull
        public e3.a<Void> d(float f10) {
            return f.h(null);
        }

        @NonNull
        public e3.a<List<Void>> e(@NonNull List<j0> list, int i10, int i11) {
            return f.h(Collections.emptyList());
        }

        @NonNull
        public e3.a<Void> f() {
            return f.h(null);
        }

        @NonNull
        public e3.a<Void> g(float f10) {
            return f.h(null);
        }

        @NonNull
        public Rect h() {
            return new Rect();
        }

        public void i(int i10) {
        }

        @NonNull
        public e3.a<Void> j(boolean z10) {
            return f.h(null);
        }

        @NonNull
        public Config k() {
            return null;
        }

        @NonNull
        public e3.a<i0> l(@NonNull FocusMeteringAction focusMeteringAction) {
            return f.h(i0.b());
        }

        public void m(@NonNull Config config) {
        }

        public boolean n() {
            return false;
        }

        @NonNull
        public e3.a<Integer> o(int i10) {
            return f.h(0);
        }

        public int p() {
            return 2;
        }

        public void q() {
        }
    }

    public interface b {
        void a();

        void b(@NonNull List<j0> list);
    }

    void a(boolean z10);

    void b(@NonNull SessionConfig.b bVar);

    @NonNull
    SessionConfig c();

    @NonNull
    e3.a<List<Void>> e(@NonNull List<j0> list, int i10, int i11);

    @NonNull
    Rect h();

    void i(int i10);

    @NonNull
    Config k();

    void m(@NonNull Config config);

    boolean n();

    int p();

    void q();
}
