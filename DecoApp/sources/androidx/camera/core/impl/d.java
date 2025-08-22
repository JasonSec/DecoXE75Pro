package androidx.camera.core.impl;

import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

final class d extends h0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f4200a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f4201b;

    d(Executor executor, Handler handler) {
        if (executor != null) {
            this.f4200a = executor;
            if (handler != null) {
                this.f4201b = handler;
                return;
            }
            throw new NullPointerException("Null schedulerHandler");
        }
        throw new NullPointerException("Null cameraExecutor");
    }

    @NonNull
    public Executor b() {
        return this.f4200a;
    }

    @NonNull
    public Handler c() {
        return this.f4201b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f4200a.equals(h0Var.b()) && this.f4201b.equals(h0Var.c());
    }

    public int hashCode() {
        return ((this.f4200a.hashCode() ^ 1000003) * 1000003) ^ this.f4201b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f4200a + ", schedulerHandler=" + this.f4201b + "}";
    }
}
