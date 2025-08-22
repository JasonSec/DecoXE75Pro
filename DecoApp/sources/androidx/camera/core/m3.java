package androidx.camera.core;

import androidx.camera.core.VideoCapture;
import java.util.concurrent.Executor;

public final /* synthetic */ class m3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoCapture f4672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.h f4673b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f4674c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.g f4675d;

    public /* synthetic */ m3(VideoCapture videoCapture, VideoCapture.h hVar, Executor executor, VideoCapture.g gVar) {
        this.f4672a = videoCapture;
        this.f4673b = hVar;
        this.f4674c = executor;
        this.f4675d = gVar;
    }

    public final void run() {
        this.f4672a.f0(this.f4673b, this.f4674c, this.f4675d);
    }
}
