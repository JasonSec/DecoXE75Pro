package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.y1;
import androidx.camera.view.PreviewView;
import androidx.camera.view.s;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.content.ContextCompat;
import androidx.core.util.r;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
final class i0 extends s {

    /* renamed from: o  reason: collision with root package name */
    private static final String f5263o = "TextureViewImpl";

    /* renamed from: e  reason: collision with root package name */
    TextureView f5264e;

    /* renamed from: f  reason: collision with root package name */
    SurfaceTexture f5265f;

    /* renamed from: g  reason: collision with root package name */
    e3.a<SurfaceRequest.Result> f5266g;

    /* renamed from: h  reason: collision with root package name */
    SurfaceRequest f5267h;

    /* renamed from: i  reason: collision with root package name */
    boolean f5268i = false;

    /* renamed from: j  reason: collision with root package name */
    SurfaceTexture f5269j;

    /* renamed from: k  reason: collision with root package name */
    AtomicReference<CallbackToFutureAdapter.a<Void>> f5270k = new AtomicReference<>();
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    s.a f5271l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    PreviewView.d f5272m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    Executor f5273n;

    class a implements TextureView.SurfaceTextureListener {

        /* renamed from: androidx.camera.view.i0$a$a  reason: collision with other inner class name */
        class C0038a implements c<SurfaceRequest.Result> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SurfaceTexture f5275a;

            C0038a(SurfaceTexture surfaceTexture) {
                this.f5275a = surfaceTexture;
            }

            public void a(@NonNull Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }

            /* renamed from: b */
            public void onSuccess(SurfaceRequest.Result result) {
                r.o(result.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                y1.a(i0.f5263o, "SurfaceTexture about to manually be destroyed");
                this.f5275a.release();
                i0 i0Var = i0.this;
                if (i0Var.f5269j != null) {
                    i0Var.f5269j = null;
                }
            }
        }

        a() {
        }

        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
            y1.a(i0.f5263o, "SurfaceTexture available. Size: " + i10 + "x" + i11);
            i0 i0Var = i0.this;
            i0Var.f5265f = surfaceTexture;
            if (i0Var.f5266g != null) {
                r.l(i0Var.f5267h);
                y1.a(i0.f5263o, "Surface invalidated " + i0.this.f5267h);
                i0.this.f5267h.l().c();
                return;
            }
            i0Var.v();
        }

        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            i0 i0Var = i0.this;
            i0Var.f5265f = null;
            e3.a<SurfaceRequest.Result> aVar = i0Var.f5266g;
            if (aVar != null) {
                f.b(aVar, new C0038a(surfaceTexture), ContextCompat.getMainExecutor(i0.this.f5264e.getContext()));
                i0.this.f5269j = surfaceTexture;
                return false;
            }
            y1.a(i0.f5263o, "SurfaceTexture about to be destroyed");
            return true;
        }

        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
            y1.a(i0.f5263o, "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
            CallbackToFutureAdapter.a andSet = i0.this.f5270k.getAndSet((Object) null);
            if (andSet != null) {
                andSet.c(null);
            }
            i0 i0Var = i0.this;
            PreviewView.d dVar = i0Var.f5272m;
            Executor executor = i0Var.f5273n;
            if (dVar != null && executor != null) {
                executor.execute(new h0(dVar, surfaceTexture));
            }
        }
    }

    i0(@NonNull FrameLayout frameLayout, @NonNull m mVar) {
        super(frameLayout, mVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(SurfaceRequest surfaceRequest) {
        SurfaceRequest surfaceRequest2 = this.f5267h;
        if (surfaceRequest2 != null && surfaceRequest2 == surfaceRequest) {
            this.f5267h = null;
            this.f5266g = null;
        }
        t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object q(Surface surface, CallbackToFutureAdapter.a aVar) throws Exception {
        y1.a(f5263o, "Surface set on Preview.");
        SurfaceRequest surfaceRequest = this.f5267h;
        Executor a10 = androidx.camera.core.impl.utils.executor.a.a();
        Objects.requireNonNull(aVar);
        surfaceRequest.x(surface, a10, new f0(aVar));
        return "provideSurface[request=" + this.f5267h + " surface=" + surface + "]";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Surface surface, e3.a aVar, SurfaceRequest surfaceRequest) {
        y1.a(f5263o, "Safe to release surface.");
        t();
        surface.release();
        if (this.f5266g == aVar) {
            this.f5266g = null;
        }
        if (this.f5267h == surfaceRequest) {
            this.f5267h = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object s(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f5270k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    private void t() {
        s.a aVar = this.f5271l;
        if (aVar != null) {
            aVar.a();
            this.f5271l = null;
        }
    }

    private void u() {
        SurfaceTexture surfaceTexture;
        if (this.f5268i && this.f5269j != null && this.f5264e.getSurfaceTexture() != (surfaceTexture = this.f5269j)) {
            this.f5264e.setSurfaceTexture(surfaceTexture);
            this.f5269j = null;
            this.f5268i = false;
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public View b() {
        return this.f5264e;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Bitmap c() {
        TextureView textureView = this.f5264e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f5264e.getBitmap();
    }

    public void d() {
        r.l(this.f5323b);
        r.l(this.f5322a);
        TextureView textureView = new TextureView(this.f5323b.getContext());
        this.f5264e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f5322a.getWidth(), this.f5322a.getHeight()));
        this.f5264e.setSurfaceTextureListener(new a());
        this.f5323b.removeAllViews();
        this.f5323b.addView(this.f5264e);
    }

    /* access modifiers changed from: package-private */
    public void e() {
        u();
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f5268i = true;
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull SurfaceRequest surfaceRequest, @Nullable s.a aVar) {
        this.f5322a = surfaceRequest.n();
        this.f5271l = aVar;
        d();
        SurfaceRequest surfaceRequest2 = this.f5267h;
        if (surfaceRequest2 != null) {
            surfaceRequest2.A();
        }
        this.f5267h = surfaceRequest;
        surfaceRequest.i(ContextCompat.getMainExecutor(this.f5264e.getContext()), new g0(this, surfaceRequest));
        v();
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull Executor executor, @NonNull PreviewView.d dVar) {
        this.f5272m = dVar;
        this.f5273n = executor;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<Void> k() {
        return CallbackToFutureAdapter.a(new e0(this));
    }

    /* access modifiers changed from: package-private */
    public void v() {
        SurfaceTexture surfaceTexture;
        Size size = this.f5322a;
        if (size != null && (surfaceTexture = this.f5265f) != null && this.f5267h != null) {
            surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f5322a.getHeight());
            Surface surface = new Surface(this.f5265f);
            SurfaceRequest surfaceRequest = this.f5267h;
            e3.a<SurfaceRequest.Result> a10 = CallbackToFutureAdapter.a(new c0(this, surface));
            this.f5266g = a10;
            a10.addListener(new d0(this, surface, a10, surfaceRequest), ContextCompat.getMainExecutor(this.f5264e.getContext()));
            g();
        }
    }
}
