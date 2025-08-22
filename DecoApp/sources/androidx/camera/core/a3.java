package androidx.camera.core;

import androidx.annotation.RequiresApi;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi(21)
final class a3 extends j0 {

    /* renamed from: d  reason: collision with root package name */
    private final AtomicBoolean f3890d = new AtomicBoolean(false);

    a3(q1 q1Var) {
        super(q1Var);
    }

    public void close() {
        if (!this.f3890d.getAndSet(true)) {
            super.close();
        }
    }
}
