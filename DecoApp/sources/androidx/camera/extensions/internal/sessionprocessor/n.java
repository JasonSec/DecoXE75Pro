package androidx.camera.extensions.internal.sessionprocessor;

import android.media.ImageReader;

public final /* synthetic */ class n implements ImageReader.OnImageAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f5111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5112b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f5113c;

    public /* synthetic */ n(i iVar, int i10, String str) {
        this.f5111a = iVar;
        this.f5112b = i10;
        this.f5113c = str;
    }

    public final void onImageAvailable(ImageReader imageReader) {
        o.p(this.f5111a, this.f5112b, this.f5113c, imageReader);
    }
}
