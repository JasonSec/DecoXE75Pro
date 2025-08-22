package dagger.hilt.android.internal.lifecycle;

import androidx.annotation.NonNull;
import dagger.hilt.android.a;
import dagger.hilt.android.e;
import dagger.hilt.android.lifecycle.a;
import java.util.HashSet;
import java.util.Set;
import zk.b;

public final class h implements a, e {

    /* renamed from: a  reason: collision with root package name */
    private final Set<a.C0535a> f80220a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private boolean f80221b = false;

    private void d() {
        if (this.f80221b) {
            throw new IllegalStateException("There was a race between the call to add/remove an OnClearedListener and onCleared(). This can happen when posting to the Main thread from a background thread, which is not supported.");
        }
    }

    public void a(@NonNull a.C0535a aVar) {
        b.a();
        d();
        this.f80220a.remove(aVar);
    }

    public void b(@NonNull a.C0535a aVar) {
        b.a();
        d();
        this.f80220a.add(aVar);
    }

    public void c() {
        b.a();
        this.f80221b = true;
        for (a.C0535a a10 : this.f80220a) {
            a10.a();
        }
    }
}
