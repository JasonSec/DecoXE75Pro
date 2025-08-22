package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.futures.f;
import e3.a;

@RequiresApi(21)
public interface k0 {
    void a(@NonNull Surface surface, int i10);

    @NonNull
    a<Void> b() {
        return f.h(null);
    }

    void c(@NonNull Size size);

    void close() {
    }

    void e(@NonNull e1 e1Var);
}
