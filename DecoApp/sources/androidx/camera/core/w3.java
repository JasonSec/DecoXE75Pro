package androidx.camera.core;

import androidx.camera.core.VideoCapture;

public final /* synthetic */ class w3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.j f4936a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4937b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f4938c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable f4939d;

    public /* synthetic */ w3(VideoCapture.j jVar, int i10, String str, Throwable th2) {
        this.f4936a = jVar;
        this.f4937b = i10;
        this.f4938c = str;
        this.f4939d = th2;
    }

    public final void run() {
        this.f4936a.e(this.f4937b, this.f4938c, this.f4939d);
    }
}
