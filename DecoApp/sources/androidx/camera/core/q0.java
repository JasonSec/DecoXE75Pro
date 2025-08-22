package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.f;

@RequiresApi(21)
final class q0 extends p0 {

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q1 f4868a;

        a(q1 q1Var) {
            this.f4868a = q1Var;
        }

        public void a(@NonNull Throwable th2) {
            this.f4868a.close();
        }

        /* renamed from: b */
        public void onSuccess(Void voidR) {
        }
    }

    q0() {
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public q1 d(@NonNull f1 f1Var) {
        return f1Var.h();
    }

    /* access modifiers changed from: package-private */
    public void g() {
    }

    /* access modifiers changed from: package-private */
    public void o(@NonNull q1 q1Var) {
        f.b(e(q1Var), new a(q1Var), androidx.camera.core.impl.utils.executor.a.a());
    }
}
