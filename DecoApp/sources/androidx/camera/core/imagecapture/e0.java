package androidx.camera.core.imagecapture;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.q1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import e3.a;

@RequiresApi(api = 21)
class e0 implements j0 {

    /* renamed from: a  reason: collision with root package name */
    private final r0 f4037a;

    /* renamed from: b  reason: collision with root package name */
    private final a<Void> f4038b;

    /* renamed from: c  reason: collision with root package name */
    private CallbackToFutureAdapter.a<Void> f4039c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4040d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4041e = false;

    e0(@NonNull r0 r0Var) {
        this.f4037a = r0Var;
        this.f4038b = CallbackToFutureAdapter.a(new d0(this));
    }

    private void i() {
        r.o(this.f4038b.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object k(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f4039c = aVar;
        return "CaptureCompleteFuture";
    }

    private void l() {
        r.o(!this.f4040d, "The callback can only complete once.");
        this.f4040d = true;
    }

    @MainThread
    private void m(@NonNull ImageCaptureException imageCaptureException) {
        t.b();
        this.f4037a.r(imageCaptureException);
    }

    @MainThread
    public void a(@NonNull ImageCapture.p pVar) {
        t.b();
        if (!this.f4041e) {
            i();
            l();
            this.f4037a.s(pVar);
        }
    }

    @MainThread
    public void b(@NonNull ImageCaptureException imageCaptureException) {
        t.b();
        if (!this.f4041e) {
            i();
            l();
            m(imageCaptureException);
        }
    }

    @MainThread
    public void c(@NonNull q1 q1Var) {
        t.b();
        if (!this.f4041e) {
            i();
            l();
            this.f4037a.t(q1Var);
        }
    }

    public boolean d() {
        return this.f4041e;
    }

    @MainThread
    public void e(@NonNull ImageCaptureException imageCaptureException) {
        t.b();
        if (!this.f4041e) {
            l();
            this.f4039c.c(null);
            m(imageCaptureException);
        }
    }

    @MainThread
    public void f() {
        t.b();
        if (!this.f4041e) {
            this.f4039c.c(null);
        }
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void h(@NonNull ImageCaptureException imageCaptureException) {
        t.b();
        this.f4041e = true;
        this.f4039c.c(null);
        m(imageCaptureException);
    }

    /* access modifiers changed from: package-private */
    @MainThread
    @NonNull
    public a<Void> j() {
        t.b();
        return this.f4038b;
    }
}
