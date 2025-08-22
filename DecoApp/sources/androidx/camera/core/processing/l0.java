package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.c3;
import androidx.core.util.r;
import java.util.concurrent.Executor;

public class l0 implements f0 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final c3 f4810a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f4811b;

    public l0(@NonNull c3 c3Var, @NonNull Executor executor) {
        r.o(!(c3Var instanceof f0), "SurfaceProcessorInternal should always be thread safe. Do not wrap.");
        this.f4810a = c3Var;
        this.f4811b = executor;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(SurfaceRequest surfaceRequest) {
        this.f4810a.a(surfaceRequest);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(SurfaceOutput surfaceOutput) {
        this.f4810a.b(surfaceOutput);
    }

    public void a(@NonNull SurfaceRequest surfaceRequest) {
        this.f4811b.execute(new j0(this, surfaceRequest));
    }

    public void b(@NonNull SurfaceOutput surfaceOutput) {
        this.f4811b.execute(new k0(this, surfaceOutput));
    }

    @VisibleForTesting
    @NonNull
    public Executor e() {
        return this.f4811b;
    }

    @VisibleForTesting
    @NonNull
    public c3 f() {
        return this.f4810a;
    }

    public void release() {
    }
}
