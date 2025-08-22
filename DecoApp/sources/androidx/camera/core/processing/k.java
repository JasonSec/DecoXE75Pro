package androidx.camera.core.processing;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.executor.a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi(21)
public class k implements f0, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    private final r f4798a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final HandlerThread f4799b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f4800c;
    @VisibleForTesting

    /* renamed from: d  reason: collision with root package name */
    final Handler f4801d;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f4802e;

    /* renamed from: f  reason: collision with root package name */
    private final float[] f4803f;

    /* renamed from: g  reason: collision with root package name */
    private final float[] f4804g;

    /* renamed from: h  reason: collision with root package name */
    final Map<SurfaceOutput, Surface> f4805h;

    /* renamed from: i  reason: collision with root package name */
    private int f4806i;

    public k() {
        this(a0.f4735a);
    }

    public k(@NonNull a0 a0Var) {
        this.f4802e = new AtomicBoolean(false);
        this.f4803f = new float[16];
        this.f4804g = new float[16];
        this.f4805h = new LinkedHashMap();
        this.f4806i = 0;
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f4799b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f4801d = handler;
        this.f4800c = a.g(handler);
        this.f4798a = new r();
        try {
            k(a0Var);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    /* access modifiers changed from: private */
    @WorkerThread
    public void j() {
        if (this.f4802e.get() && this.f4806i == 0) {
            for (SurfaceOutput close : this.f4805h.keySet()) {
                close.close();
            }
            this.f4805h.clear();
            this.f4798a.u();
            this.f4799b.quit();
        }
    }

    private void k(@NonNull a0 a0Var) {
        try {
            CallbackToFutureAdapter.a(new g(this, a0Var)).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(a0 a0Var, CallbackToFutureAdapter.a aVar) {
        try {
            this.f4798a.o(a0Var);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object m(a0 a0Var, CallbackToFutureAdapter.a aVar) throws Exception {
        this.f4800c.execute(new d(this, a0Var, aVar));
        return "Init GlRenderer";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(SurfaceTexture surfaceTexture, Surface surface, SurfaceRequest.Result result) {
        surfaceTexture.setOnFrameAvailableListener((SurfaceTexture.OnFrameAvailableListener) null);
        surfaceTexture.release();
        surface.release();
        this.f4806i--;
        j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(SurfaceRequest surfaceRequest) {
        this.f4806i++;
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f4798a.n());
        surfaceTexture.setDefaultBufferSize(surfaceRequest.n().getWidth(), surfaceRequest.n().getHeight());
        Surface surface = new Surface(surfaceTexture);
        surfaceRequest.x(surface, this.f4800c, new j(this, surfaceTexture, surface));
        surfaceTexture.setOnFrameAvailableListener(this, this.f4801d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(SurfaceOutput surfaceOutput, SurfaceOutput.Event event) {
        surfaceOutput.close();
        this.f4805h.remove(surfaceOutput);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(SurfaceOutput surfaceOutput) {
        this.f4805h.put(surfaceOutput, surfaceOutput.d(this.f4800c, new i(this, surfaceOutput)));
    }

    public void a(@NonNull SurfaceRequest surfaceRequest) {
        if (this.f4802e.get()) {
            surfaceRequest.A();
        } else {
            this.f4800c.execute(new f(this, surfaceRequest));
        }
    }

    public void b(@NonNull SurfaceOutput surfaceOutput) {
        if (this.f4802e.get()) {
            surfaceOutput.close();
        } else {
            this.f4800c.execute(new e(this, surfaceOutput));
        }
    }

    public void onFrameAvailable(@NonNull SurfaceTexture surfaceTexture) {
        if (!this.f4802e.get()) {
            surfaceTexture.updateTexImage();
            surfaceTexture.getTransformMatrix(this.f4803f);
            for (Map.Entry next : this.f4805h.entrySet()) {
                this.f4798a.x((Surface) next.getValue());
                ((SurfaceOutput) next.getKey()).b(this.f4804g, this.f4803f);
                this.f4798a.w(surfaceTexture.getTimestamp(), this.f4804g);
            }
        }
    }

    public void release() {
        if (!this.f4802e.getAndSet(true)) {
            this.f4800c.execute(new h(this));
        }
    }
}
