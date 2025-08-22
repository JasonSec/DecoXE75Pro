package androidx.camera.core.impl;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.internal.utils.c;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class SurfaceConfig {

    public enum ConfigSize {
        VGA(0),
        PREVIEW(1),
        RECORD(2),
        MAXIMUM(3),
        NOT_SUPPORT(4);
        
        final int mId;

        private ConfigSize(int i10) {
            this.mId = i10;
        }

        /* access modifiers changed from: package-private */
        public int getId() {
            return this.mId;
        }
    }

    public enum ConfigType {
        PRIV,
        YUV,
        JPEG,
        RAW
    }

    SurfaceConfig() {
    }

    @NonNull
    public static SurfaceConfig a(@NonNull ConfigType configType, @NonNull ConfigSize configSize) {
        return new k(configType, configSize);
    }

    @NonNull
    public static ConfigType d(int i10) {
        return i10 == 35 ? ConfigType.YUV : i10 == 256 ? ConfigType.JPEG : i10 == 32 ? ConfigType.RAW : ConfigType.PRIV;
    }

    @NonNull
    public static SurfaceConfig f(int i10, @NonNull Size size, @NonNull i2 i2Var) {
        ConfigType d10 = d(i10);
        ConfigSize configSize = ConfigSize.NOT_SUPPORT;
        int a10 = c.a(size);
        return a(d10, a10 <= c.a(i2Var.b()) ? ConfigSize.VGA : a10 <= c.a(i2Var.c()) ? ConfigSize.PREVIEW : a10 <= c.a(i2Var.d()) ? ConfigSize.RECORD : ConfigSize.MAXIMUM);
    }

    @NonNull
    public abstract ConfigSize b();

    @NonNull
    public abstract ConfigType c();

    public final boolean e(@NonNull SurfaceConfig surfaceConfig) {
        return surfaceConfig.b().getId() <= b().getId() && surfaceConfig.c() == c();
    }
}
