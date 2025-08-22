package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.camera.core.SurfaceOutput;

final class j extends SurfaceOutput.Event {

    /* renamed from: b  reason: collision with root package name */
    private final int f4603b;

    /* renamed from: c  reason: collision with root package name */
    private final SurfaceOutput f4604c;

    j(int i10, SurfaceOutput surfaceOutput) {
        this.f4603b = i10;
        if (surfaceOutput != null) {
            this.f4604c = surfaceOutput;
            return;
        }
        throw new NullPointerException("Null surfaceOutput");
    }

    public int a() {
        return this.f4603b;
    }

    @NonNull
    public SurfaceOutput b() {
        return this.f4604c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceOutput.Event)) {
            return false;
        }
        SurfaceOutput.Event event = (SurfaceOutput.Event) obj;
        return this.f4603b == event.a() && this.f4604c.equals(event.b());
    }

    public int hashCode() {
        return ((this.f4603b ^ 1000003) * 1000003) ^ this.f4604c.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f4603b + ", surfaceOutput=" + this.f4604c + "}";
    }
}
