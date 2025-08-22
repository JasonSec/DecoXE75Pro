package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.core.impl.z1;

@RequiresApi(21)
public class a implements z1 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Range<Integer> f3069a;

    public a(@NonNull b0 b0Var) {
        this.f3069a = d((Range[]) b0Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    @NonNull
    private Range<Integer> a(@NonNull Range<Integer> range) {
        int intValue = range.getUpper().intValue();
        int intValue2 = range.getLower().intValue();
        if (range.getUpper().intValue() >= 1000) {
            intValue = range.getUpper().intValue() / 1000;
        }
        if (range.getLower().intValue() >= 1000) {
            intValue2 = range.getLower().intValue() / 1000;
        }
        return new Range<>(Integer.valueOf(intValue2), Integer.valueOf(intValue));
    }

    static boolean c(@NonNull b0 b0Var) {
        Integer num = (Integer) b0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    @Nullable
    private Range<Integer> d(@Nullable Range<Integer>[] rangeArr) {
        Range<Integer> range = null;
        if (!(rangeArr == null || rangeArr.length == 0)) {
            for (Range<Integer> a10 : rangeArr) {
                Range<Integer> a11 = a(a10);
                if (a11.getUpper().intValue() == 30 && (range == null || a11.getLower().intValue() < range.getLower().intValue())) {
                    range = a11;
                }
            }
        }
        return range;
    }

    @Nullable
    public Range<Integer> b() {
        return this.f3069a;
    }
}
