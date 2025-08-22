package androidx.camera.core.imagecapture;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.utils.t;
import java.util.List;

@RequiresApi(api = 21)
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final List<j0> f4072a;

    /* renamed from: b  reason: collision with root package name */
    private final j0 f4073b;

    public k(@NonNull List<j0> list, @NonNull j0 j0Var) {
        this.f4072a = list;
        this.f4073b = j0Var;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<j0> a() {
        return this.f4072a;
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void b(@NonNull ImageCaptureException imageCaptureException) {
        t.b();
        this.f4073b.e(imageCaptureException);
    }
}
