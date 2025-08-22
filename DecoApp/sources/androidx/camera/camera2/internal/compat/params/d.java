package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@RequiresApi(24)
class d extends n {

    private static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f3047a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f3048b;

        /* renamed from: c  reason: collision with root package name */
        boolean f3049c;

        a(@NonNull OutputConfiguration outputConfiguration) {
            this.f3047a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f3047a, aVar.f3047a) && this.f3049c == aVar.f3049c && Objects.equals(this.f3048b, aVar.f3048b);
        }

        public int hashCode() {
            int hashCode = this.f3047a.hashCode() ^ 31;
            boolean z10 = this.f3049c ^ ((hashCode << 5) - hashCode);
            int i10 = ((z10 ? 1 : 0) << true) - z10;
            String str = this.f3048b;
            return (str == null ? 0 : str.hashCode()) ^ i10;
        }
    }

    d(int i10, @NonNull Surface surface) {
        this((Object) new a(new OutputConfiguration(i10, surface)));
    }

    d(@NonNull Surface surface) {
        this((Object) new a(new OutputConfiguration(surface)));
    }

    d(@NonNull Object obj) {
        super(obj);
    }

    @RequiresApi(24)
    static d n(@NonNull OutputConfiguration outputConfiguration) {
        return new d((Object) new a(outputConfiguration));
    }

    public int a() {
        return ((OutputConfiguration) l()).getSurfaceGroupId();
    }

    @Nullable
    public String b() {
        return ((a) this.f3055a).f3048b;
    }

    @Nullable
    public Surface c() {
        return ((OutputConfiguration) l()).getSurface();
    }

    public void g(@Nullable String str) {
        ((a) this.f3055a).f3048b = str;
    }

    @NonNull
    public List<Surface> i() {
        return Collections.singletonList(c());
    }

    public void j() {
        ((a) this.f3055a).f3049c = true;
    }

    @NonNull
    public Object l() {
        r.a(this.f3055a instanceof a);
        return ((a) this.f3055a).f3047a;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return ((a) this.f3055a).f3049c;
    }
}
