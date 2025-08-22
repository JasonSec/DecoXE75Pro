package androidx.camera.core.imagecapture;

import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.j0;
import androidx.camera.core.q1;
import androidx.core.util.n;
import androidx.core.util.r;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

@RequiresApi(api = 21)
public class n0 implements j0.a {

    /* renamed from: f  reason: collision with root package name */
    private static final String f4089f = "TakePictureManager";
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final Deque<r0> f4090a = new ArrayDeque();

    /* renamed from: b  reason: collision with root package name */
    final q f4091b;

    /* renamed from: c  reason: collision with root package name */
    final p f4092c;
    @VisibleForTesting
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    e0 f4093d;

    /* renamed from: e  reason: collision with root package name */
    boolean f4094e = false;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f4095a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f4096b;

        a(Runnable runnable, k kVar) {
            this.f4095a = runnable;
            this.f4096b = kVar;
        }

        public void a(@NonNull Throwable th2) {
            if (th2 instanceof ImageCaptureException) {
                this.f4096b.b((ImageCaptureException) th2);
            } else {
                this.f4096b.b(new ImageCaptureException(2, "Failed to submit capture request", th2));
            }
            n0.this.f4092c.c();
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
            this.f4095a.run();
            n0.this.f4092c.c();
        }
    }

    @MainThread
    public n0(@NonNull p pVar, @NonNull q qVar) {
        t.b();
        this.f4092c = pVar;
        this.f4091b = qVar;
        qVar.k(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(c0 c0Var) {
        this.f4091b.j(c0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f4093d = null;
        f();
    }

    @MainThread
    private void l(@NonNull k kVar, @NonNull Runnable runnable) {
        t.b();
        this.f4092c.b();
        f.b(this.f4092c.a(kVar.a()), new a(runnable, kVar), androidx.camera.core.impl.utils.executor.a.e());
    }

    private void m(@NonNull e0 e0Var) {
        r.n(!e());
        this.f4093d = e0Var;
        e0Var.j().addListener(new l0(this), androidx.camera.core.impl.utils.executor.a.a());
    }

    public void a(@NonNull q1 q1Var) {
        androidx.camera.core.impl.utils.executor.a.e().execute(new m0(this));
    }

    @MainThread
    public void d() {
        t.b();
        ImageCaptureException imageCaptureException = new ImageCaptureException(3, "Camera is closed.", (Throwable) null);
        for (r0 r10 : this.f4090a) {
            r10.r(imageCaptureException);
        }
        this.f4090a.clear();
        e0 e0Var = this.f4093d;
        if (e0Var != null) {
            e0Var.h(imageCaptureException);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean e() {
        return this.f4093d != null;
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void f() {
        t.b();
        Log.d(f4089f, "Issue the next TakePictureRequest.");
        if (e()) {
            Log.d(f4089f, "There is already a request in-flight.");
        } else if (this.f4094e) {
            Log.d(f4089f, "The class is paused.");
        } else if (this.f4091b.h() == 0) {
            Log.d(f4089f, "Too many acquire images. Close image to be able to process next.");
        } else {
            r0 poll = this.f4090a.poll();
            if (poll == null) {
                Log.d(f4089f, "No new request.");
                return;
            }
            e0 e0Var = new e0(poll);
            m(e0Var);
            n<k, c0> e10 = this.f4091b.e(poll, e0Var);
            k kVar = (k) e10.f9452a;
            Objects.requireNonNull(kVar);
            c0 c0Var = (c0) e10.f9453b;
            Objects.requireNonNull(c0Var);
            l(kVar, new k0(this, c0Var));
        }
    }

    @MainThread
    public void i(@NonNull r0 r0Var) {
        t.b();
        this.f4090a.offer(r0Var);
        f();
    }

    @MainThread
    public void j() {
        t.b();
        this.f4094e = true;
    }

    @MainThread
    public void k() {
        t.b();
        this.f4094e = false;
        f();
    }
}
