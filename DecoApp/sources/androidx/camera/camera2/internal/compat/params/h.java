package androidx.camera.camera2.internal.compat.params;

import android.annotation.SuppressLint;
import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;

@RequiresApi(26)
class h extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3050c = "MAX_SURFACES_COUNT";

    /* renamed from: d  reason: collision with root package name */
    private static final String f3051d = "mSurfaces";

    private static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f3052a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f3053b;

        a(@NonNull OutputConfiguration outputConfiguration) {
            this.f3052a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f3052a, aVar.f3052a) && Objects.equals(this.f3053b, aVar.f3053b);
        }

        public int hashCode() {
            int hashCode = this.f3052a.hashCode() ^ 31;
            int i10 = (hashCode << 5) - hashCode;
            String str = this.f3053b;
            return (str == null ? 0 : str.hashCode()) ^ i10;
        }
    }

    h(int i10, @NonNull Surface surface) {
        this((Object) new a(new OutputConfiguration(i10, surface)));
    }

    h(@NonNull Surface surface) {
        this((Object) new a(new OutputConfiguration(surface)));
    }

    h(@NonNull Object obj) {
        super(obj);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static int o() throws NoSuchFieldException, IllegalAccessException {
        Field declaredField = OutputConfiguration.class.getDeclaredField(f3050c);
        declaredField.setAccessible(true);
        return declaredField.getInt((Object) null);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static List<Surface> p(OutputConfiguration outputConfiguration) throws NoSuchFieldException, IllegalAccessException {
        Field declaredField = OutputConfiguration.class.getDeclaredField(f3051d);
        declaredField.setAccessible(true);
        return (List) declaredField.get(outputConfiguration);
    }

    @RequiresApi(26)
    static h q(@NonNull OutputConfiguration outputConfiguration) {
        return new h((Object) new a(outputConfiguration));
    }

    @Nullable
    public String b() {
        return ((a) this.f3055a).f3053b;
    }

    public void e(@NonNull Surface surface) {
        ((OutputConfiguration) l()).addSurface(surface);
    }

    public void f(@NonNull Surface surface) {
        if (c() != surface) {
            try {
                if (!p((OutputConfiguration) l()).remove(surface)) {
                    throw new IllegalArgumentException("Surface is not part of this output configuration");
                }
            } catch (IllegalAccessException | NoSuchFieldException e10) {
                y1.d("OutputConfigCompat", "Unable to remove surface from this output configuration.", e10);
            }
        } else {
            throw new IllegalArgumentException("Cannot remove surface associated with this output configuration");
        }
    }

    public void g(@Nullable String str) {
        ((a) this.f3055a).f3053b = str;
    }

    public int h() {
        try {
            return o();
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            y1.d("OutputConfigCompat", "Unable to retrieve max shared surface count.", e10);
            return super.h();
        }
    }

    @NonNull
    public List<Surface> i() {
        return ((OutputConfiguration) l()).getSurfaces();
    }

    public void j() {
        ((OutputConfiguration) l()).enableSurfaceSharing();
    }

    @NonNull
    public Object l() {
        r.a(this.f3055a instanceof a);
        return ((a) this.f3055a).f3052a;
    }

    /* access modifiers changed from: package-private */
    public final boolean m() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }
}
