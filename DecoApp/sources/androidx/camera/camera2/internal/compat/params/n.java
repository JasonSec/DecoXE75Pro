package androidx.camera.camera2.internal.compat.params;

import android.annotation.SuppressLint;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.params.c;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@RequiresApi(21)
class n implements c.a {

    /* renamed from: b  reason: collision with root package name */
    static final String f3054b = "OutputConfigCompat";

    /* renamed from: a  reason: collision with root package name */
    final Object f3055a;

    @RequiresApi(21)
    private static final class a {

        /* renamed from: g  reason: collision with root package name */
        static final int f3056g = 1;

        /* renamed from: h  reason: collision with root package name */
        private static final String f3057h = "android.hardware.camera2.legacy.LegacyCameraDevice";

        /* renamed from: i  reason: collision with root package name */
        private static final String f3058i = "getSurfaceSize";

        /* renamed from: j  reason: collision with root package name */
        private static final String f3059j = "detectSurfaceType";

        /* renamed from: k  reason: collision with root package name */
        private static final String f3060k = "getGenerationId";

        /* renamed from: a  reason: collision with root package name */
        final List<Surface> f3061a;

        /* renamed from: b  reason: collision with root package name */
        final Size f3062b;

        /* renamed from: c  reason: collision with root package name */
        final int f3063c;

        /* renamed from: d  reason: collision with root package name */
        final int f3064d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        String f3065e;

        /* renamed from: f  reason: collision with root package name */
        boolean f3066f = false;

        a(@NonNull Surface surface) {
            r.m(surface, "Surface must not be null");
            this.f3061a = Collections.singletonList(surface);
            this.f3062b = c(surface);
            this.f3063c = a(surface);
            this.f3064d = b(surface);
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static int a(@NonNull Surface surface) {
            try {
                return ((Integer) Class.forName(f3057h).getDeclaredMethod(f3059j, new Class[]{Surface.class}).invoke((Object) null, new Object[]{surface})).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                y1.d(n.f3054b, "Unable to retrieve surface format.", e10);
                return 0;
            }
        }

        @SuppressLint({"SoonBlockedPrivateApi", "BlockedPrivateApi", "BanUncheckedReflection"})
        private static int b(@NonNull Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod(f3060k, new Class[0]).invoke(surface, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                y1.d(n.f3054b, "Unable to retrieve surface generation id.", e10);
                return -1;
            }
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static Size c(@NonNull Surface surface) {
            try {
                Method declaredMethod = Class.forName(f3057h).getDeclaredMethod(f3058i, new Class[]{Surface.class});
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke((Object) null, new Object[]{surface});
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                y1.d(n.f3054b, "Unable to retrieve surface size.", e10);
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f3062b.equals(aVar.f3062b) || this.f3063c != aVar.f3063c || this.f3064d != aVar.f3064d || this.f3066f != aVar.f3066f || !Objects.equals(this.f3065e, aVar.f3065e)) {
                return false;
            }
            int min = Math.min(this.f3061a.size(), aVar.f3061a.size());
            for (int i10 = 0; i10 < min; i10++) {
                if (this.f3061a.get(i10) != aVar.f3061a.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int hashCode = this.f3061a.hashCode() ^ 31;
            int i10 = this.f3064d ^ ((hashCode << 5) - hashCode);
            int hashCode2 = this.f3062b.hashCode() ^ ((i10 << 5) - i10);
            int i11 = this.f3063c ^ ((hashCode2 << 5) - hashCode2);
            boolean z10 = this.f3066f ^ ((i11 << 5) - i11);
            int i12 = ((z10 ? 1 : 0) << true) - z10;
            String str = this.f3065e;
            return (str == null ? 0 : str.hashCode()) ^ i12;
        }
    }

    n(@NonNull Surface surface) {
        this.f3055a = new a(surface);
    }

    n(@NonNull Object obj) {
        this.f3055a = obj;
    }

    public int a() {
        return -1;
    }

    @Nullable
    public String b() {
        return ((a) this.f3055a).f3065e;
    }

    @Nullable
    public Surface c() {
        List<Surface> list = ((a) this.f3055a).f3061a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    public void d(long j10) {
    }

    public void e(@NonNull Surface surface) {
        r.m(surface, "Surface must not be null");
        if (c() == surface) {
            throw new IllegalStateException("Surface is already added!");
        } else if (!m()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        } else {
            throw new IllegalArgumentException("Exceeds maximum number of surfaces");
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        return Objects.equals(this.f3055a, ((n) obj).f3055a);
    }

    public void f(@NonNull Surface surface) {
        if (c() == surface) {
            throw new IllegalArgumentException("Cannot remove surface associated with this output configuration");
        }
        throw new IllegalArgumentException("Surface is not part of this output configuration");
    }

    public void g(@Nullable String str) {
        ((a) this.f3055a).f3065e = str;
    }

    public int h() {
        return 1;
    }

    public int hashCode() {
        return this.f3055a.hashCode();
    }

    @NonNull
    public List<Surface> i() {
        return ((a) this.f3055a).f3061a;
    }

    public void j() {
        ((a) this.f3055a).f3066f = true;
    }

    public long k() {
        return -1;
    }

    @Nullable
    public Object l() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return ((a) this.f3055a).f3066f;
    }
}
