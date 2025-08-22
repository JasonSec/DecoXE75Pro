package androidx.camera.core;

import androidx.camera.core.ImageSaver;

public final /* synthetic */ class v1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageSaver f4923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageSaver.SaveError f4924b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f4925c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable f4926d;

    public /* synthetic */ v1(ImageSaver imageSaver, ImageSaver.SaveError saveError, String str, Throwable th2) {
        this.f4923a = imageSaver;
        this.f4924b = saveError;
        this.f4925c = str;
        this.f4926d = th2;
    }

    public final void run() {
        this.f4923a.k(this.f4924b, this.f4925c, this.f4926d);
    }
}
