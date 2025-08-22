package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzlx;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.g;
import com.google.mlkit.vision.common.InputImage;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@KeepForSdk
public class MobileVisionBase<DetectionResultT> implements Closeable, w {

    /* renamed from: f  reason: collision with root package name */
    private static final GmsLogger f26683f = new GmsLogger("MobileVisionBase", "");

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f26684g = 0;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f26685a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final g f26686b;

    /* renamed from: c  reason: collision with root package name */
    private final CancellationTokenSource f26687c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f26688d;

    /* renamed from: e  reason: collision with root package name */
    private final Task f26689e;

    @KeepForSdk
    public MobileVisionBase(@NonNull g<DetectionResultT, InputImage> gVar, @NonNull Executor executor) {
        this.f26686b = gVar;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.f26687c = cancellationTokenSource;
        this.f26688d = executor;
        gVar.d();
        this.f26689e = gVar.a(executor, h.f26708a, cancellationTokenSource.getToken()).addOnFailureListener(i.f26709a);
    }

    @NonNull
    @KeepForSdk
    public Task<DetectionResultT> C0(@NonNull Image image, int i10) {
        return j(InputImage.e(image, i10));
    }

    @NonNull
    @KeepForSdk
    public Task<DetectionResultT> S0(@NonNull Bitmap bitmap, int i10) {
        return j(InputImage.a(bitmap, i10));
    }

    @NonNull
    @KeepForSdk
    public Task<DetectionResultT> Y2(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, int i13) {
        return j(InputImage.c(byteBuffer, i10, i11, i12, i13));
    }

    @NonNull
    @KeepForSdk
    public synchronized Task<Void> c() {
        if (!this.f26685a.getAndSet(true)) {
            this.f26687c.cancel();
            return this.f26686b.g(this.f26688d);
        }
        return Tasks.forResult(null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    @KeepForSdk
    public synchronized void close() {
        if (!this.f26685a.getAndSet(true)) {
            this.f26687c.cancel();
            this.f26686b.f(this.f26688d);
        }
    }

    @NonNull
    @KeepForSdk
    public Task<DetectionResultT> d2(@NonNull Image image, int i10, @NonNull Matrix matrix) {
        return j(InputImage.f(image, i10, matrix));
    }

    @NonNull
    @KeepForSdk
    public synchronized Task<Void> e() {
        return this.f26689e;
    }

    @NonNull
    @KeepForSdk
    public synchronized Task<DetectionResultT> g(@NonNull MlImage mlImage) {
        Preconditions.checkNotNull(mlImage, "MlImage can not be null");
        if (this.f26685a.get()) {
            return Tasks.forException(new MlKitException("This detector is already closed!", 14));
        } else if (mlImage.getWidth() < 32 || mlImage.getHeight() < 32) {
            return Tasks.forException(new MlKitException("MlImage width and height should be at least 32!", 3));
        } else {
            mlImage.c().a();
            return this.f26686b.a(this.f26688d, new j(this, mlImage), this.f26687c.getToken()).addOnCompleteListener(new k(mlImage));
        }
    }

    @NonNull
    @KeepForSdk
    public synchronized Task<DetectionResultT> j(@NonNull InputImage inputImage) {
        Preconditions.checkNotNull(inputImage, "InputImage can not be null");
        if (this.f26685a.get()) {
            return Tasks.forException(new MlKitException("This detector is already closed!", 14));
        } else if (inputImage.o() < 32 || inputImage.k() < 32) {
            return Tasks.forException(new MlKitException("InputImage width and height should be at least 32!", 3));
        } else {
            return this.f26686b.a(this.f26688d, new g(this, inputImage), this.f26687c.getToken());
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object l(InputImage inputImage) throws Exception {
        Class<Throwable> cls = Throwable.class;
        zzlx zze = zzlx.zze("detectorTaskWithResource#run");
        zze.zzb();
        try {
            Object j10 = this.f26686b.j(inputImage);
            zze.close();
            return j10;
        } catch (Throwable th2) {
            try {
                cls.getDeclaredMethod("addSuppressed", new Class[]{cls}).invoke(th, new Object[]{th2});
            } catch (Exception unused) {
            }
        }
        throw th;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object m(MlImage mlImage) throws Exception {
        InputImage a10 = c.a(mlImage);
        if (a10 != null) {
            return this.f26686b.j(a10);
        }
        throw new MlKitException("Current type of MlImage is not supported.", 13);
    }
}
