package androidx.camera.lifecycle;

import androidx.annotation.NonNull;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.lifecycle.x;

final class a extends LifecycleCameraRepository.a {

    /* renamed from: a  reason: collision with root package name */
    private final x f5136a;

    /* renamed from: b  reason: collision with root package name */
    private final CameraUseCaseAdapter.a f5137b;

    a(x xVar, CameraUseCaseAdapter.a aVar) {
        if (xVar != null) {
            this.f5136a = xVar;
            if (aVar != null) {
                this.f5137b = aVar;
                return;
            }
            throw new NullPointerException("Null cameraId");
        }
        throw new NullPointerException("Null lifecycleOwner");
    }

    @NonNull
    public CameraUseCaseAdapter.a b() {
        return this.f5137b;
    }

    @NonNull
    public x c() {
        return this.f5136a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifecycleCameraRepository.a)) {
            return false;
        }
        LifecycleCameraRepository.a aVar = (LifecycleCameraRepository.a) obj;
        return this.f5136a.equals(aVar.c()) && this.f5137b.equals(aVar.b());
    }

    public int hashCode() {
        return ((this.f5136a.hashCode() ^ 1000003) * 1000003) ^ this.f5137b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f5136a + ", cameraId=" + this.f5137b + "}";
    }
}
