package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.utils.r;
import java.util.concurrent.Executor;

@RequiresApi(21)
class d implements f1 {
    @GuardedBy("mLock")

    /* renamed from: a  reason: collision with root package name */
    private final ImageReader f3922a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3923b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private boolean f3924c = true;

    d(ImageReader imageReader) {
        this.f3922a = imageReader;
    }

    private boolean j(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(f1.a aVar) {
        aVar.a(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Executor executor, f1.a aVar, ImageReader imageReader) {
        synchronized (this.f3923b) {
            if (!this.f3924c) {
                executor.execute(new b(this, aVar));
            }
        }
    }

    @Nullable
    public q1 b() {
        Image image;
        synchronized (this.f3923b) {
            try {
                image = this.f3922a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (j(e10)) {
                    image = null;
                } else {
                    throw e10;
                }
            }
            if (image == null) {
                return null;
            }
            a aVar = new a(image);
            return aVar;
        }
    }

    @Nullable
    public Surface c() {
        Surface surface;
        synchronized (this.f3923b) {
            surface = this.f3922a.getSurface();
        }
        return surface;
    }

    public void close() {
        synchronized (this.f3923b) {
            this.f3922a.close();
        }
    }

    public int d() {
        int imageFormat;
        synchronized (this.f3923b) {
            imageFormat = this.f3922a.getImageFormat();
        }
        return imageFormat;
    }

    public void e() {
        synchronized (this.f3923b) {
            this.f3924c = true;
            this.f3922a.setOnImageAvailableListener((ImageReader.OnImageAvailableListener) null, (Handler) null);
        }
    }

    public int f() {
        int maxImages;
        synchronized (this.f3923b) {
            maxImages = this.f3922a.getMaxImages();
        }
        return maxImages;
    }

    public void g(@NonNull f1.a aVar, @NonNull Executor executor) {
        synchronized (this.f3923b) {
            this.f3924c = false;
            this.f3922a.setOnImageAvailableListener(new c(this, executor, aVar), r.a());
        }
    }

    public int getHeight() {
        int height;
        synchronized (this.f3923b) {
            height = this.f3922a.getHeight();
        }
        return height;
    }

    public int getWidth() {
        int width;
        synchronized (this.f3923b) {
            width = this.f3922a.getWidth();
        }
        return width;
    }

    @Nullable
    public q1 h() {
        Image image;
        synchronized (this.f3923b) {
            try {
                image = this.f3922a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (j(e10)) {
                    image = null;
                } else {
                    throw e10;
                }
            }
            if (image == null) {
                return null;
            }
            a aVar = new a(image);
            return aVar;
        }
    }
}
