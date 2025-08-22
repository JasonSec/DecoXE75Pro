package androidx.camera.core;

import androidx.camera.core.VideoCapture;

public final /* synthetic */ class v3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.j f4928a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.i f4929b;

    public /* synthetic */ v3(VideoCapture.j jVar, VideoCapture.i iVar) {
        this.f4928a = jVar;
        this.f4929b = iVar;
    }

    public final void run() {
        this.f4928a.f(this.f4929b);
    }
}
