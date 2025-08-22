package androidx.camera.view.video;

import android.location.Location;
import androidx.annotation.Nullable;
import androidx.camera.view.video.d;

final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private final Location f5353a;

    static final class b extends d.a {

        /* renamed from: a  reason: collision with root package name */
        private Location f5354a;

        b() {
        }

        public d a() {
            return new a(this.f5354a);
        }

        public d.a b(@Nullable Location location) {
            this.f5354a = location;
            return this;
        }
    }

    private a(@Nullable Location location) {
        this.f5353a = location;
    }

    @Nullable
    public Location b() {
        return this.f5353a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        Location location = this.f5353a;
        Location b10 = ((d) obj).b();
        return location == null ? b10 == null : location.equals(b10);
    }

    public int hashCode() {
        Location location = this.f5353a;
        return (location == null ? 0 : location.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "Metadata{location=" + this.f5353a + "}";
    }
}
