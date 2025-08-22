package androidx.camera.core;

import java.io.File;

public final /* synthetic */ class w1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageSaver f4932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ File f4933b;

    public /* synthetic */ w1(ImageSaver imageSaver, File file) {
        this.f4932a = imageSaver;
        this.f4933b = file;
    }

    public final void run() {
        this.f4932a.m(this.f4933b);
    }
}
