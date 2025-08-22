package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.UiThread;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.y1;
import androidx.camera.view.PreviewView;
import androidx.camera.view.s;
import androidx.core.content.ContextCompat;
import androidx.core.util.r;
import java.util.concurrent.Executor;

@RequiresApi(21)
final class a0 extends s {

    /* renamed from: h  reason: collision with root package name */
    private static final String f5234h = "SurfaceViewImpl";

    /* renamed from: e  reason: collision with root package name */
    SurfaceView f5235e;

    /* renamed from: f  reason: collision with root package name */
    final b f5236f = new b();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private s.a f5237g;

    @RequiresApi(24)
    private static class a {
        private a() {
        }

        @DoNotInline
        static void a(@NonNull SurfaceView surfaceView, @NonNull Bitmap bitmap, @NonNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @NonNull Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    @RequiresApi(21)
    class b implements SurfaceHolder.Callback {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Size f5238a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private SurfaceRequest f5239b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Size f5240c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f5241d = false;

        b() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0008, code lost:
            r0 = r2.f5238a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean b() {
            /*
                r2 = this;
                boolean r0 = r2.f5241d
                if (r0 != 0) goto L_0x0016
                androidx.camera.core.SurfaceRequest r0 = r2.f5239b
                if (r0 == 0) goto L_0x0016
                android.util.Size r0 = r2.f5238a
                if (r0 == 0) goto L_0x0016
                android.util.Size r1 = r2.f5240c
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x0016
                r0 = 1
                goto L_0x0017
            L_0x0016:
                r0 = 0
            L_0x0017:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.a0.b.b():boolean");
        }

        @UiThread
        private void c() {
            if (this.f5239b != null) {
                y1.a(a0.f5234h, "Request canceled: " + this.f5239b);
                this.f5239b.A();
            }
        }

        @UiThread
        private void d() {
            if (this.f5239b != null) {
                y1.a(a0.f5234h, "Surface invalidated " + this.f5239b);
                this.f5239b.l().c();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(SurfaceRequest.Result result) {
            y1.a(a0.f5234h, "Safe to release surface.");
            a0.this.p();
        }

        @UiThread
        private boolean g() {
            Surface surface = a0.this.f5235e.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            y1.a(a0.f5234h, "Surface set on Preview.");
            this.f5239b.x(surface, ContextCompat.getMainExecutor(a0.this.f5235e.getContext()), new b0(this));
            this.f5241d = true;
            a0.this.g();
            return true;
        }

        /* access modifiers changed from: package-private */
        @UiThread
        public void f(@NonNull SurfaceRequest surfaceRequest) {
            c();
            this.f5239b = surfaceRequest;
            Size n10 = surfaceRequest.n();
            this.f5238a = n10;
            this.f5241d = false;
            if (!g()) {
                y1.a(a0.f5234h, "Wait for new Surface creation.");
                a0.this.f5235e.getHolder().setFixedSize(n10.getWidth(), n10.getHeight());
            }
        }

        public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            y1.a(a0.f5234h, "Surface changed. Size: " + i11 + "x" + i12);
            this.f5240c = new Size(i11, i12);
            g();
        }

        public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
            y1.a(a0.f5234h, "Surface created.");
        }

        public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
            y1.a(a0.f5234h, "Surface destroyed.");
            if (this.f5241d) {
                d();
            } else {
                c();
            }
            this.f5241d = false;
            this.f5239b = null;
            this.f5240c = null;
            this.f5238a = null;
        }
    }

    a0(@NonNull FrameLayout frameLayout, @NonNull m mVar) {
        super(frameLayout, mVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n(int i10) {
        if (i10 == 0) {
            y1.a(f5234h, "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
            return;
        }
        y1.c(f5234h, "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(SurfaceRequest surfaceRequest) {
        this.f5236f.f(surfaceRequest);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public View b() {
        return this.f5235e;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(24)
    @Nullable
    public Bitmap c() {
        SurfaceView surfaceView = this.f5235e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f5235e.getHolder().getSurface().isValid()) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(this.f5235e.getWidth(), this.f5235e.getHeight(), Bitmap.Config.ARGB_8888);
        a.a(this.f5235e, createBitmap, new z(), this.f5235e.getHandler());
        return createBitmap;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        r.l(this.f5323b);
        r.l(this.f5322a);
        SurfaceView surfaceView = new SurfaceView(this.f5323b.getContext());
        this.f5235e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f5322a.getWidth(), this.f5322a.getHeight()));
        this.f5323b.removeAllViews();
        this.f5323b.addView(this.f5235e);
        this.f5235e.getHolder().addCallback(this.f5236f);
    }

    /* access modifiers changed from: package-private */
    public void e() {
    }

    /* access modifiers changed from: package-private */
    public void f() {
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull SurfaceRequest surfaceRequest, @Nullable s.a aVar) {
        this.f5322a = surfaceRequest.n();
        this.f5237g = aVar;
        d();
        surfaceRequest.i(ContextCompat.getMainExecutor(this.f5235e.getContext()), new x(this));
        this.f5235e.post(new y(this, surfaceRequest));
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull Executor executor, @NonNull PreviewView.d dVar) {
        throw new IllegalArgumentException("SurfaceView doesn't support frame update listener");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<Void> k() {
        return f.h(null);
    }

    /* access modifiers changed from: package-private */
    public void p() {
        s.a aVar = this.f5237g;
        if (aVar != null) {
            aVar.a();
            this.f5237g = null;
        }
    }
}
