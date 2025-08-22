package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.o2;

final class d extends Camera2CameraImpl.g {

    /* renamed from: a  reason: collision with root package name */
    private final String f3143a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f3144b;

    /* renamed from: c  reason: collision with root package name */
    private final SessionConfig f3145c;

    /* renamed from: d  reason: collision with root package name */
    private final o2<?> f3146d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f3147e;

    d(String str, Class<?> cls, SessionConfig sessionConfig, o2<?> o2Var, @Nullable Size size) {
        if (str != null) {
            this.f3143a = str;
            if (cls != null) {
                this.f3144b = cls;
                if (sessionConfig != null) {
                    this.f3145c = sessionConfig;
                    if (o2Var != null) {
                        this.f3146d = o2Var;
                        this.f3147e = size;
                        return;
                    }
                    throw new NullPointerException("Null useCaseConfig");
                }
                throw new NullPointerException("Null sessionConfig");
            }
            throw new NullPointerException("Null useCaseType");
        }
        throw new NullPointerException("Null useCaseId");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public SessionConfig c() {
        return this.f3145c;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Size d() {
        return this.f3147e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public o2<?> e() {
        return this.f3146d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Camera2CameraImpl.g)) {
            return false;
        }
        Camera2CameraImpl.g gVar = (Camera2CameraImpl.g) obj;
        if (this.f3143a.equals(gVar.f()) && this.f3144b.equals(gVar.g()) && this.f3145c.equals(gVar.c()) && this.f3146d.equals(gVar.e())) {
            Size size = this.f3147e;
            Size d10 = gVar.d();
            if (size == null) {
                if (d10 == null) {
                    return true;
                }
            } else if (size.equals(d10)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String f() {
        return this.f3143a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Class<?> g() {
        return this.f3144b;
    }

    public int hashCode() {
        int hashCode = (((((((this.f3143a.hashCode() ^ 1000003) * 1000003) ^ this.f3144b.hashCode()) * 1000003) ^ this.f3145c.hashCode()) * 1000003) ^ this.f3146d.hashCode()) * 1000003;
        Size size = this.f3147e;
        return hashCode ^ (size == null ? 0 : size.hashCode());
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f3143a + ", useCaseType=" + this.f3144b + ", sessionConfig=" + this.f3145c + ", useCaseConfig=" + this.f3146d + ", surfaceResolution=" + this.f3147e + "}";
    }
}
