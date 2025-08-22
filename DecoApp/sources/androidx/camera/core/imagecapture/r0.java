package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.o;
import androidx.camera.core.q1;
import androidx.core.util.r;
import com.google.auto.value.AutoValue;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

@RequiresApi(api = 21)
@AutoValue
public abstract class r0 {
    /* access modifiers changed from: private */
    public /* synthetic */ void n(ImageCaptureException imageCaptureException) {
        boolean z10 = true;
        boolean z11 = g() != null;
        if (i() == null) {
            z10 = false;
        }
        if (z11 && !z10) {
            ImageCapture.m g10 = g();
            Objects.requireNonNull(g10);
            g10.b(imageCaptureException);
        } else if (!z10 || z11) {
            throw new IllegalStateException("One and only one callback is allowed.");
        } else {
            ImageCapture.n i10 = i();
            Objects.requireNonNull(i10);
            i10.b(imageCaptureException);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(ImageCapture.p pVar) {
        ImageCapture.n i10 = i();
        Objects.requireNonNull(i10);
        Objects.requireNonNull(pVar);
        i10.a(pVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(q1 q1Var) {
        ImageCapture.m g10 = g();
        Objects.requireNonNull(g10);
        Objects.requireNonNull(q1Var);
        g10.a(q1Var);
    }

    @NonNull
    public static r0 q(@NonNull Executor executor, @Nullable ImageCapture.m mVar, @Nullable ImageCapture.n nVar, @Nullable ImageCapture.o oVar, @NonNull Rect rect, @NonNull Matrix matrix, int i10, int i11, int i12, @NonNull List<o> list) {
        boolean z10 = true;
        r.b((nVar == null) == (oVar == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        boolean z11 = nVar == null;
        if (mVar != null) {
            z10 = false;
        }
        r.b(z10 ^ z11, "One and only one on-disk or in-memory callback should be present.");
        return new h(executor, mVar, nVar, oVar, rect, matrix, i10, i11, i12, list);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Executor d();

    /* access modifiers changed from: package-private */
    public abstract int e();

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Rect f();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract ImageCapture.m g();

    /* access modifiers changed from: package-private */
    @IntRange(from = 1, to = 100)
    public abstract int h();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract ImageCapture.n i();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract ImageCapture.o j();

    /* access modifiers changed from: package-private */
    public abstract int k();

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Matrix l();

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract List<o> m();

    /* access modifiers changed from: package-private */
    public void r(@NonNull ImageCaptureException imageCaptureException) {
        d().execute(new p0(this, imageCaptureException));
    }

    /* access modifiers changed from: package-private */
    public void s(@Nullable ImageCapture.p pVar) {
        d().execute(new o0(this, pVar));
    }

    /* access modifiers changed from: package-private */
    public void t(@Nullable q1 q1Var) {
        d().execute(new q0(this, q1Var));
    }
}
