package androidx.camera.core;

import android.net.Uri;

public final /* synthetic */ class u1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageSaver f4917a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f4918b;

    public /* synthetic */ u1(ImageSaver imageSaver, Uri uri) {
        this.f4917a = imageSaver;
        this.f4918b = uri;
    }

    public final void run() {
        this.f4917a.l(this.f4918b);
    }
}
