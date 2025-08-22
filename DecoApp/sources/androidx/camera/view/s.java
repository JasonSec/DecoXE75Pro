package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.view.PreviewView;
import java.util.concurrent.Executor;

@RequiresApi(21)
abstract class s {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    Size f5322a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    FrameLayout f5323b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final m f5324c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5325d = false;

    interface a {
        void a();
    }

    s(@NonNull FrameLayout frameLayout, @NonNull m mVar) {
        this.f5323b = frameLayout;
        this.f5324c = mVar;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Bitmap a() {
        Bitmap c10 = c();
        if (c10 == null) {
            return null;
        }
        return this.f5324c.a(c10, new Size(this.f5323b.getWidth(), this.f5323b.getHeight()), this.f5323b.getLayoutDirection());
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract View b();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract Bitmap c();

    /* access modifiers changed from: package-private */
    public abstract void d();

    /* access modifiers changed from: package-private */
    public abstract void e();

    /* access modifiers changed from: package-private */
    public abstract void f();

    /* access modifiers changed from: package-private */
    public void g() {
        this.f5325d = true;
        i();
    }

    /* access modifiers changed from: package-private */
    public abstract void h(@NonNull SurfaceRequest surfaceRequest, @Nullable a aVar);

    /* access modifiers changed from: package-private */
    public void i() {
        View b10 = b();
        if (b10 != null && this.f5325d) {
            this.f5324c.q(new Size(this.f5323b.getWidth(), this.f5323b.getHeight()), this.f5323b.getLayoutDirection(), b10);
        }
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull Executor executor, @NonNull PreviewView.d dVar) {
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract e3.a<Void> k();
}
