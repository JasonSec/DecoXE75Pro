package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.imagecapture.i;
import androidx.camera.core.imagecapture.o;
import androidx.camera.core.imagecapture.s;
import androidx.camera.core.processing.l;
import androidx.camera.core.processing.q;
import androidx.camera.core.processing.s;
import androidx.camera.core.processing.t;
import androidx.camera.core.q1;
import com.google.auto.value.AutoValue;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(api = 21)
public class b0 implements q<a, Void> {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Executor f4013a;

    /* renamed from: b  reason: collision with root package name */
    private s<b, t<q1>> f4014b;

    /* renamed from: c  reason: collision with root package name */
    private s<o.a, t<byte[]>> f4015c;

    /* renamed from: d  reason: collision with root package name */
    private s<i.a, t<byte[]>> f4016d;

    /* renamed from: e  reason: collision with root package name */
    private s<s.a, ImageCapture.p> f4017e;

    /* renamed from: f  reason: collision with root package name */
    private androidx.camera.core.processing.s<t<byte[]>, t<Bitmap>> f4018f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.camera.core.processing.s<t<q1>, q1> f4019g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.camera.core.processing.s<t<byte[]>, t<q1>> f4020h;

    @AutoValue
    static abstract class a {
        a() {
        }

        static a c(int i10) {
            return new f(new l(), i10);
        }

        /* access modifiers changed from: package-private */
        public abstract l<b> a();

        /* access modifiers changed from: package-private */
        public abstract int b();
    }

    @AutoValue
    static abstract class b {
        b() {
        }

        static b c(@NonNull c0 c0Var, @NonNull q1 q1Var) {
            return new g(c0Var, q1Var);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract q1 a();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract c0 b();
    }

    b0(@NonNull Executor executor) {
        this.f4013a = executor;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(b bVar) {
        if (!bVar.b().h()) {
            this.f4013a.execute(new y(this, bVar));
        }
    }

    private static void p(@NonNull c0 c0Var, @NonNull ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.executor.a.e().execute(new x(c0Var, imageCaptureException));
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void g(@NonNull androidx.camera.core.processing.s<t<byte[]>, t<Bitmap>> sVar) {
        this.f4018f = sVar;
    }

    /* access modifiers changed from: package-private */
    @WorkerThread
    @NonNull
    public q1 m(@NonNull b bVar) throws ImageCaptureException {
        c0 b10 = bVar.b();
        t apply = this.f4014b.apply(bVar);
        if (apply.e() == 35) {
            apply = this.f4020h.apply(this.f4015c.apply(o.a.c(apply, b10.b())));
        }
        return this.f4019g.apply(apply);
    }

    /* access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: n */
    public void k(@NonNull b bVar) {
        ScheduledExecutorService e10;
        Runnable a0Var;
        c0 b10 = bVar.b();
        try {
            if (bVar.b().i()) {
                q1 m10 = m(bVar);
                e10 = androidx.camera.core.impl.utils.executor.a.e();
                a0Var = new z(b10, m10);
            } else {
                ImageCapture.p o10 = o(bVar);
                e10 = androidx.camera.core.impl.utils.executor.a.e();
                a0Var = new a0(b10, o10);
            }
            e10.execute(a0Var);
        } catch (ImageCaptureException e11) {
            p(b10, e11);
        } catch (RuntimeException e12) {
            p(b10, new ImageCaptureException(0, "Processing failed.", e12));
        }
    }

    /* access modifiers changed from: package-private */
    @WorkerThread
    @NonNull
    public ImageCapture.p o(@NonNull b bVar) throws ImageCaptureException {
        c0 b10 = bVar.b();
        t apply = this.f4015c.apply(o.a.c(this.f4014b.apply(bVar), b10.b()));
        if (apply.i()) {
            apply = this.f4016d.apply(i.a.c(this.f4018f.apply(apply), b10.b()));
        }
        androidx.camera.core.processing.s<s.a, ImageCapture.p> sVar = this.f4017e;
        ImageCapture.o c10 = b10.c();
        Objects.requireNonNull(c10);
        return sVar.apply(s.a.c(apply, c10));
    }

    @NonNull
    /* renamed from: q */
    public Void a(@NonNull a aVar) {
        aVar.a().a(new w(this));
        this.f4014b = new v();
        this.f4015c = new o();
        this.f4018f = new r();
        this.f4016d = new i();
        this.f4017e = new s();
        this.f4019g = new u();
        if (aVar.b() != 35) {
            return null;
        }
        this.f4020h = new t();
        return null;
    }

    public void release() {
    }
}
