package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.media.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class VolumeProviderCompat {

    /* renamed from: f  reason: collision with root package name */
    public static final int f12332f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f12333g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f12334h = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f12335a;

    /* renamed from: b  reason: collision with root package name */
    private final int f12336b;

    /* renamed from: c  reason: collision with root package name */
    private int f12337c;

    /* renamed from: d  reason: collision with root package name */
    private b f12338d;

    /* renamed from: e  reason: collision with root package name */
    private Object f12339e;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ControlType {
    }

    class a implements r.b {
        a() {
        }

        public void a(int i10) {
            VolumeProviderCompat.this.f(i10);
        }

        public void b(int i10) {
            VolumeProviderCompat.this.e(i10);
        }
    }

    public static abstract class b {
        public abstract void onVolumeChanged(VolumeProviderCompat volumeProviderCompat);
    }

    public VolumeProviderCompat(int i10, int i11, int i12) {
        this.f12335a = i10;
        this.f12336b = i11;
        this.f12337c = i12;
    }

    public final int a() {
        return this.f12337c;
    }

    public final int b() {
        return this.f12336b;
    }

    public final int c() {
        return this.f12335a;
    }

    public Object d() {
        if (this.f12339e == null) {
            this.f12339e = r.a(this.f12335a, this.f12336b, this.f12337c, new a());
        }
        return this.f12339e;
    }

    public void e(int i10) {
    }

    public void f(int i10) {
    }

    public void g(b bVar) {
        this.f12338d = bVar;
    }

    public final void h(int i10) {
        this.f12337c = i10;
        Object d10 = d();
        if (d10 != null) {
            r.b(d10, i10);
        }
        b bVar = this.f12338d;
        if (bVar != null) {
            bVar.onVolumeChanged(this);
        }
    }
}
