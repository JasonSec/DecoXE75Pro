package androidx.camera.core;

import android.media.ImageReader;
import androidx.camera.core.impl.f1;
import java.util.concurrent.Executor;

public final /* synthetic */ class c implements ImageReader.OnImageAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f3912a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f3913b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f1.a f3914c;

    public /* synthetic */ c(d dVar, Executor executor, f1.a aVar) {
        this.f3912a = dVar;
        this.f3913b = executor;
        this.f3914c = aVar;
    }

    public final void onImageAvailable(ImageReader imageReader) {
        this.f3912a.l(this.f3913b, this.f3914c, imageReader);
    }
}
