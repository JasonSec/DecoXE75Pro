package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraState;

final class e extends CameraState {

    /* renamed from: h  reason: collision with root package name */
    private final CameraState.Type f3933h;

    /* renamed from: i  reason: collision with root package name */
    private final CameraState.a f3934i;

    e(CameraState.Type type, @Nullable CameraState.a aVar) {
        if (type != null) {
            this.f3933h = type;
            this.f3934i = aVar;
            return;
        }
        throw new NullPointerException("Null type");
    }

    @Nullable
    public CameraState.a c() {
        return this.f3934i;
    }

    @NonNull
    public CameraState.Type d() {
        return this.f3933h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraState)) {
            return false;
        }
        CameraState cameraState = (CameraState) obj;
        if (this.f3933h.equals(cameraState.d())) {
            CameraState.a aVar = this.f3934i;
            CameraState.a c10 = cameraState.c();
            if (aVar == null) {
                if (c10 == null) {
                    return true;
                }
            } else if (aVar.equals(c10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f3933h.hashCode() ^ 1000003) * 1000003;
        CameraState.a aVar = this.f3934i;
        return hashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f3933h + ", error=" + this.f3934i + "}";
    }
}
