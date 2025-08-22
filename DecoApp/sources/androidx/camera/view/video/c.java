package androidx.camera.view.video;

import android.net.Uri;
import androidx.annotation.Nullable;

final class c extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f5367a;

    c(@Nullable Uri uri) {
        this.f5367a = uri;
    }

    @Nullable
    public Uri b() {
        return this.f5367a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        Uri uri = this.f5367a;
        Uri b10 = ((f) obj).b();
        return uri == null ? b10 == null : uri.equals(b10);
    }

    public int hashCode() {
        Uri uri = this.f5367a;
        return (uri == null ? 0 : uri.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "OutputFileResults{savedUri=" + this.f5367a + "}";
    }
}
