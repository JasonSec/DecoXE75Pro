package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import androidx.core.util.d;
import kotlin.jvm.internal.f0;

public class l<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    private d<T> f4809a;

    public void a(@NonNull d<T> dVar) {
        this.f4809a = dVar;
    }

    public void accept(@NonNull T t10) {
        f0.n(this.f4809a, "Listener is not set.");
        this.f4809a.accept(t10);
    }
}
