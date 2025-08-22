package androidx.camera.core;

import androidx.camera.core.VideoCapture;

public final /* synthetic */ class p3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoCapture f4730a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.g f4731b;

    public /* synthetic */ p3(VideoCapture videoCapture, VideoCapture.g gVar) {
        this.f4730a = videoCapture;
        this.f4731b = gVar;
    }

    public final void run() {
        this.f4730a.i0(this.f4731b);
    }
}
