package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.SurfaceConfig;

final class k extends SurfaceConfig {

    /* renamed from: a  reason: collision with root package name */
    private final SurfaceConfig.ConfigType f4285a;

    /* renamed from: b  reason: collision with root package name */
    private final SurfaceConfig.ConfigSize f4286b;

    k(SurfaceConfig.ConfigType configType, SurfaceConfig.ConfigSize configSize) {
        if (configType != null) {
            this.f4285a = configType;
            if (configSize != null) {
                this.f4286b = configSize;
                return;
            }
            throw new NullPointerException("Null configSize");
        }
        throw new NullPointerException("Null configType");
    }

    @NonNull
    public SurfaceConfig.ConfigSize b() {
        return this.f4286b;
    }

    @NonNull
    public SurfaceConfig.ConfigType c() {
        return this.f4285a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceConfig)) {
            return false;
        }
        SurfaceConfig surfaceConfig = (SurfaceConfig) obj;
        return this.f4285a.equals(surfaceConfig.c()) && this.f4286b.equals(surfaceConfig.b());
    }

    public int hashCode() {
        return ((this.f4285a.hashCode() ^ 1000003) * 1000003) ^ this.f4286b.hashCode();
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f4285a + ", configSize=" + this.f4286b + "}";
    }
}
