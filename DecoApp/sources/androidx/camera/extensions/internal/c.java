package androidx.camera.extensions.internal;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ExperimentalGetImage;
import androidx.camera.core.impl.e1;
import androidx.camera.core.impl.k0;
import androidx.camera.core.q1;
import androidx.camera.core.y1;
import androidx.camera.extensions.impl.PreviewImageProcessorImpl;
import androidx.core.util.r;
import e3.a;
import java.util.List;
import java.util.concurrent.ExecutionException;

@RequiresApi(21)
public final class c implements k0, n {

    /* renamed from: h  reason: collision with root package name */
    private static final String f5008h = "AdaptingPreviewProcesso";

    /* renamed from: a  reason: collision with root package name */
    private final PreviewImageProcessorImpl f5009a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Surface f5010b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f5011c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Size f5012d;

    /* renamed from: e  reason: collision with root package name */
    private final Object f5013e = new Object();
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    private boolean f5014f = false;

    /* renamed from: g  reason: collision with root package name */
    private h f5015g = new h();

    public c(@NonNull PreviewImageProcessorImpl previewImageProcessorImpl) {
        this.f5009a = previewImageProcessorImpl;
    }

    public void a(@NonNull Surface surface, int i10) {
        if (this.f5015g.c()) {
            try {
                this.f5010b = surface;
                this.f5011c = i10;
            } finally {
                this.f5015g.a();
            }
        }
    }

    public void c(@NonNull Size size) {
        if (this.f5015g.c()) {
            try {
                this.f5012d = size;
            } finally {
                this.f5015g.a();
            }
        }
    }

    public void close() {
        this.f5015g.b();
        this.f5010b = null;
        this.f5012d = null;
    }

    /* JADX INFO: finally extract failed */
    public void d() {
        if (this.f5015g.c()) {
            try {
                this.f5009a.onResolutionUpdate(this.f5012d);
                this.f5009a.onOutputSurface(this.f5010b, this.f5011c);
                this.f5009a.onImageFormatUpdate(35);
                this.f5015g.a();
                synchronized (this.f5013e) {
                    this.f5014f = true;
                }
            } catch (Throwable th2) {
                this.f5015g.a();
                throw th2;
            }
        }
    }

    @ExperimentalGetImage
    public void e(@NonNull e1 e1Var) {
        synchronized (this.f5013e) {
            if (this.f5014f) {
                List<Integer> a10 = e1Var.a();
                boolean z10 = true;
                if (a10.size() != 1) {
                    z10 = false;
                }
                r.b(z10, "Processing preview bundle must be 1, but found " + a10.size());
                a<q1> b10 = e1Var.b(a10.get(0).intValue());
                r.a(b10.isDone());
                try {
                    q1 q1Var = b10.get();
                    Image v32 = q1Var.v3();
                    CaptureResult b11 = androidx.camera.camera2.impl.a.b(androidx.camera.core.impl.r.a(q1Var.e3()));
                    TotalCaptureResult totalCaptureResult = b11 instanceof TotalCaptureResult ? (TotalCaptureResult) b11 : null;
                    if (v32 != null) {
                        if (this.f5015g.c()) {
                            try {
                                this.f5009a.process(v32, totalCaptureResult);
                            } finally {
                                this.f5015g.a();
                            }
                        }
                    }
                } catch (InterruptedException | ExecutionException unused) {
                    y1.c(f5008h, "Unable to retrieve ImageProxy from bundle");
                }
            }
        }
    }

    public void f() {
        synchronized (this.f5013e) {
            this.f5014f = false;
        }
    }
}
