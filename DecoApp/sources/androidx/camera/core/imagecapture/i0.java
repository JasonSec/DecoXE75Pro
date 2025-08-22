package androidx.camera.core.imagecapture;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.imagecapture.b0;
import androidx.camera.core.imagecapture.n;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.q1;
import androidx.core.util.r;
import java.util.Objects;

@RequiresApi(api = 21)
class i0 implements j {

    /* renamed from: a  reason: collision with root package name */
    private c0 f4070a;

    /* renamed from: b  reason: collision with root package name */
    private b0.a f4071b;

    i0() {
    }

    /* access modifiers changed from: private */
    @MainThread
    public void d(@NonNull q1 q1Var) {
        t.b();
        boolean z10 = true;
        r.n(this.f4070a != null);
        Object d10 = q1Var.e3().b().d(this.f4070a.g());
        Objects.requireNonNull(d10);
        if (((Integer) d10).intValue() != this.f4070a.f().get(0).intValue()) {
            z10 = false;
        }
        r.n(z10);
        this.f4071b.a().accept(b0.b.c(this.f4070a, q1Var));
        this.f4070a = null;
    }

    /* access modifiers changed from: private */
    @MainThread
    public void e(@NonNull c0 c0Var) {
        t.b();
        boolean z10 = false;
        r.o(c0Var.f().size() == 1, "Cannot handle multi-image capture.");
        if (this.f4070a == null) {
            z10 = true;
        }
        r.o(z10, "Already has an existing request.");
        this.f4070a = c0Var;
    }

    @NonNull
    /* renamed from: f */
    public b0.a a(@NonNull n.b bVar) {
        bVar.b().a(new g0(this));
        bVar.c().a(new h0(this));
        b0.a c10 = b0.a.c(bVar.a());
        this.f4071b = c10;
        return c10;
    }

    public void release() {
    }
}
