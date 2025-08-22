package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.core.impl.z1;
import androidx.camera.core.y1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
public class e implements z1 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f3071b = "CamcorderProfileResolutionQuirk";

    /* renamed from: a  reason: collision with root package name */
    private final List<Size> f3072a;

    public e(@NonNull b0 b0Var) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) b0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            y1.c(f3071b, "StreamConfigurationMap is null");
        }
        Size[] outputSizes = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(34) : null;
        List<Size> asList = outputSizes != null ? Arrays.asList((Size[]) outputSizes.clone()) : Collections.emptyList();
        this.f3072a = asList;
        y1.a(f3071b, "mSupportedResolutions = " + asList);
    }

    static boolean b(@NonNull b0 b0Var) {
        Integer num = (Integer) b0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    @NonNull
    public List<Size> a() {
        return new ArrayList(this.f3072a);
    }
}
