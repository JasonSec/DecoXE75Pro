package androidx.camera.extensions.internal.sessionprocessor;

import android.media.ImageReader;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageReader f5110a;

    public /* synthetic */ m(ImageReader imageReader) {
        this.f5110a = imageReader;
    }

    public final void run() {
        this.f5110a.close();
    }
}
