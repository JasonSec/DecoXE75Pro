package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraEffect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.p1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

@RequiresApi(api = 21)
public class p {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Executor f4819a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final p1 f4820b;

    public p(@NonNull CameraEffect cameraEffect) {
        r.a(cameraEffect.d() == 4);
        this.f4819a = cameraEffect.b();
        p1 a10 = cameraEffect.a();
        Objects.requireNonNull(a10);
        this.f4820b = a10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(CallbackToFutureAdapter.a aVar, p1.a aVar2) {
        try {
            aVar.c(this.f4820b.a(aVar2));
        } catch (Exception e10) {
            aVar.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object d(p1.a aVar, CallbackToFutureAdapter.a aVar2) throws Exception {
        this.f4819a.execute(new n(this, aVar2, aVar));
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    @NonNull
    public p1.b e(@NonNull p1.a aVar) throws ImageCaptureException {
        try {
            return (p1.b) CallbackToFutureAdapter.a(new o(this, aVar)).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new ImageCaptureException(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
