package androidx.camera.core.internal;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.m1;

@RequiresApi(21)
public final class c implements m1 {

    /* renamed from: a  reason: collision with root package name */
    private final q f4566a;

    public c(@NonNull q qVar) {
        this.f4566a = qVar;
    }

    public void a(@NonNull ExifData.b bVar) {
        this.f4566a.a(bVar);
    }

    @NonNull
    public j2 b() {
        return this.f4566a.b();
    }

    public int c() {
        return 0;
    }

    public long d() {
        return this.f4566a.d();
    }

    @NonNull
    public Matrix e() {
        return new Matrix();
    }

    @NonNull
    public q f() {
        return this.f4566a;
    }
}
