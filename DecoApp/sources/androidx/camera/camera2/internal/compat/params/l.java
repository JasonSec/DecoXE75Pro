package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

@RequiresApi(28)
class l extends h {
    l(int i10, @NonNull Surface surface) {
        this((Object) new OutputConfiguration(i10, surface));
    }

    l(@NonNull Surface surface) {
        super((Object) new OutputConfiguration(surface));
    }

    l(@NonNull Object obj) {
        super(obj);
    }

    @RequiresApi(28)
    static l r(@NonNull OutputConfiguration outputConfiguration) {
        return new l((Object) outputConfiguration);
    }

    @Nullable
    public String b() {
        return null;
    }

    public void f(@NonNull Surface surface) {
        ((OutputConfiguration) l()).removeSurface(surface);
    }

    public void g(@Nullable String str) {
        ((OutputConfiguration) l()).setPhysicalCameraId(str);
    }

    public int h() {
        return ((OutputConfiguration) l()).getMaxSharedSurfaceCount();
    }

    @NonNull
    public Object l() {
        r.a(this.f3055a instanceof OutputConfiguration);
        return this.f3055a;
    }
}
