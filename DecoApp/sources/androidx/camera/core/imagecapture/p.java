package androidx.camera.core.imagecapture;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j0;
import e3.a;
import java.util.List;

@RequiresApi(api = 21)
public interface p {
    @MainThread
    @NonNull
    a<Void> a(@NonNull List<j0> list);

    @MainThread
    void b();

    @MainThread
    void c();
}
