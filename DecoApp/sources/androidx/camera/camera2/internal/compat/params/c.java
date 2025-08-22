package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.compat.a;
import java.util.List;

@RequiresApi(21)
public final class c {

    /* renamed from: b  reason: collision with root package name */
    public static final int f3044b = -1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3045c = -1;

    /* renamed from: a  reason: collision with root package name */
    private final a f3046a;

    interface a {
        int a();

        @Nullable
        String b();

        @Nullable
        Surface c();

        void d(long j10);

        void e(@NonNull Surface surface);

        void f(@NonNull Surface surface);

        void g(@Nullable String str);

        int h();

        List<Surface> i();

        void j();

        long k();

        @Nullable
        Object l();
    }

    public c(int i10, @NonNull Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        this.f3046a = i11 >= 33 ? new m(i10, surface) : i11 >= 28 ? new l(i10, surface) : i11 >= 26 ? new h(i10, surface) : new d(i10, surface);
    }

    @RequiresApi(26)
    public <T> c(@NonNull Size size, @NonNull Class<T> cls) {
        OutputConfiguration a10 = a.d.a(size, cls);
        int i10 = Build.VERSION.SDK_INT;
        this.f3046a = i10 >= 33 ? m.s(a10) : i10 >= 28 ? l.r(a10) : h.q(a10);
    }

    public c(@NonNull Surface surface) {
        this(-1, surface);
    }

    private c(@NonNull a aVar) {
        this.f3046a = aVar;
    }

    @Nullable
    public static c m(@Nullable Object obj) {
        a aVar;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            aVar = m.s((OutputConfiguration) obj);
        } else if (i10 >= 28) {
            aVar = l.r((OutputConfiguration) obj);
        } else {
            OutputConfiguration outputConfiguration = (OutputConfiguration) obj;
            aVar = i10 >= 26 ? h.q(outputConfiguration) : d.n(outputConfiguration);
        }
        if (aVar == null) {
            return null;
        }
        return new c(aVar);
    }

    public void a(@NonNull Surface surface) {
        this.f3046a.e(surface);
    }

    public void b() {
        this.f3046a.j();
    }

    public int c() {
        return this.f3046a.h();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String d() {
        return this.f3046a.b();
    }

    public long e() {
        return this.f3046a.k();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f3046a.equals(((c) obj).f3046a);
    }

    @Nullable
    public Surface f() {
        return this.f3046a.c();
    }

    public int g() {
        return this.f3046a.a();
    }

    @NonNull
    public List<Surface> h() {
        return this.f3046a.i();
    }

    public int hashCode() {
        return this.f3046a.hashCode();
    }

    public void i(@NonNull Surface surface) {
        this.f3046a.f(surface);
    }

    public void j(@Nullable String str) {
        this.f3046a.g(str);
    }

    public void k(long j10) {
        this.f3046a.d(j10);
    }

    @Nullable
    public Object l() {
        return this.f3046a.l();
    }
}
