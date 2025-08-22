package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.y1;
import java.nio.BufferUnderflowException;

@RequiresApi(21)
public class i implements q {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3226c = "C2CameraCaptureResult";

    /* renamed from: a  reason: collision with root package name */
    private final j2 f3227a;

    /* renamed from: b  reason: collision with root package name */
    private final CaptureResult f3228b;

    public i(@NonNull CaptureResult captureResult) {
        this(j2.b(), captureResult);
    }

    public i(@NonNull j2 j2Var, @NonNull CaptureResult captureResult) {
        this.f3227a = j2Var;
        this.f3228b = captureResult;
    }

    public void a(@NonNull ExifData.b bVar) {
        super.a(bVar);
        Rect rect = (Rect) this.f3228b.get(CaptureResult.SCALER_CROP_REGION);
        if (rect != null) {
            bVar.k(rect.width()).j(rect.height());
        }
        try {
            Integer num = (Integer) this.f3228b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.n(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            y1.p(f3226c, "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f3228b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.g(l10.longValue());
        }
        Float f10 = (Float) this.f3228b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.m(f10.floatValue());
        }
        Integer num2 = (Integer) this.f3228b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (num2 != null) {
            Integer num3 = (Integer) this.f3228b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num3 != null) {
                num2 = Integer.valueOf(num2.intValue() * ((int) (((float) num3.intValue()) / 100.0f)));
            }
            bVar.l(num2.intValue());
        }
        Float f11 = (Float) this.f3228b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.i(f11.floatValue());
        }
        Integer num4 = (Integer) this.f3228b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num4 != null) {
            ExifData.WhiteBalanceMode whiteBalanceMode = ExifData.WhiteBalanceMode.AUTO;
            if (num4.intValue() == 0) {
                whiteBalanceMode = ExifData.WhiteBalanceMode.MANUAL;
            }
            bVar.o(whiteBalanceMode);
        }
    }

    @NonNull
    public j2 b() {
        return this.f3227a;
    }

    @NonNull
    public CameraCaptureMetaData.FlashState c() {
        Integer num = (Integer) this.f3228b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return CameraCaptureMetaData.FlashState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue == 0 || intValue == 1) {
            return CameraCaptureMetaData.FlashState.NONE;
        }
        if (intValue == 2) {
            return CameraCaptureMetaData.FlashState.READY;
        }
        if (intValue == 3 || intValue == 4) {
            return CameraCaptureMetaData.FlashState.FIRED;
        }
        y1.c(f3226c, "Undefined flash state: " + num);
        return CameraCaptureMetaData.FlashState.UNKNOWN;
    }

    public long d() {
        Long l10 = (Long) this.f3228b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1;
        }
        return l10.longValue();
    }

    @NonNull
    public CaptureResult e() {
        return this.f3228b;
    }

    @NonNull
    public CameraCaptureMetaData.AfState f() {
        Integer num = (Integer) this.f3228b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return CameraCaptureMetaData.AfState.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return CameraCaptureMetaData.AfState.INACTIVE;
            case 1:
            case 3:
                return CameraCaptureMetaData.AfState.SCANNING;
            case 2:
                return CameraCaptureMetaData.AfState.PASSIVE_FOCUSED;
            case 4:
                return CameraCaptureMetaData.AfState.LOCKED_FOCUSED;
            case 5:
                return CameraCaptureMetaData.AfState.LOCKED_NOT_FOCUSED;
            case 6:
                return CameraCaptureMetaData.AfState.PASSIVE_NOT_FOCUSED;
            default:
                y1.c(f3226c, "Undefined af state: " + num);
                return CameraCaptureMetaData.AfState.UNKNOWN;
        }
    }

    @NonNull
    public CameraCaptureMetaData.AwbState g() {
        Integer num = (Integer) this.f3228b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return CameraCaptureMetaData.AwbState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return CameraCaptureMetaData.AwbState.INACTIVE;
        }
        if (intValue == 1) {
            return CameraCaptureMetaData.AwbState.METERING;
        }
        if (intValue == 2) {
            return CameraCaptureMetaData.AwbState.CONVERGED;
        }
        if (intValue == 3) {
            return CameraCaptureMetaData.AwbState.LOCKED;
        }
        y1.c(f3226c, "Undefined awb state: " + num);
        return CameraCaptureMetaData.AwbState.UNKNOWN;
    }

    @NonNull
    public CameraCaptureMetaData.AfMode h() {
        Integer num = (Integer) this.f3228b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return CameraCaptureMetaData.AfMode.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue == 1 || intValue == 2) {
                return CameraCaptureMetaData.AfMode.ON_MANUAL_AUTO;
            }
            if (intValue == 3 || intValue == 4) {
                return CameraCaptureMetaData.AfMode.ON_CONTINUOUS_AUTO;
            }
            if (intValue != 5) {
                y1.c(f3226c, "Undefined af mode: " + num);
                return CameraCaptureMetaData.AfMode.UNKNOWN;
            }
        }
        return CameraCaptureMetaData.AfMode.OFF;
    }

    @NonNull
    public CameraCaptureMetaData.AeState i() {
        Integer num = (Integer) this.f3228b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return CameraCaptureMetaData.AeState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return CameraCaptureMetaData.AeState.INACTIVE;
        }
        if (intValue != 1) {
            if (intValue == 2) {
                return CameraCaptureMetaData.AeState.CONVERGED;
            }
            if (intValue == 3) {
                return CameraCaptureMetaData.AeState.LOCKED;
            }
            if (intValue == 4) {
                return CameraCaptureMetaData.AeState.FLASH_REQUIRED;
            }
            if (intValue != 5) {
                y1.c(f3226c, "Undefined ae state: " + num);
                return CameraCaptureMetaData.AeState.UNKNOWN;
            }
        }
        return CameraCaptureMetaData.AeState.SEARCHING;
    }
}
