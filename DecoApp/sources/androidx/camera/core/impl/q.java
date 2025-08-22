package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.impl.utils.ExifData;

@RequiresApi(21)
public interface q {

    public static final class a implements q {
        @NonNull
        public static q j() {
            return new a();
        }

        @NonNull
        public j2 b() {
            return j2.b();
        }

        @NonNull
        public CameraCaptureMetaData.FlashState c() {
            return CameraCaptureMetaData.FlashState.UNKNOWN;
        }

        public long d() {
            return -1;
        }

        @NonNull
        public CameraCaptureMetaData.AfState f() {
            return CameraCaptureMetaData.AfState.UNKNOWN;
        }

        @NonNull
        public CameraCaptureMetaData.AwbState g() {
            return CameraCaptureMetaData.AwbState.UNKNOWN;
        }

        @NonNull
        public CameraCaptureMetaData.AfMode h() {
            return CameraCaptureMetaData.AfMode.UNKNOWN;
        }

        @NonNull
        public CameraCaptureMetaData.AeState i() {
            return CameraCaptureMetaData.AeState.UNKNOWN;
        }
    }

    void a(@NonNull ExifData.b bVar) {
        bVar.h(c());
    }

    @NonNull
    j2 b();

    @NonNull
    CameraCaptureMetaData.FlashState c();

    long d();

    @NonNull
    CaptureResult e() {
        return a.j().e();
    }

    @NonNull
    CameraCaptureMetaData.AfState f();

    @NonNull
    CameraCaptureMetaData.AwbState g();

    @NonNull
    CameraCaptureMetaData.AfMode h();

    @NonNull
    CameraCaptureMetaData.AeState i();
}
