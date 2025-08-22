package androidx.camera.core;

import android.media.MediaCodec;

public final /* synthetic */ class s3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f4906a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaCodec f4907b;

    public /* synthetic */ s3(boolean z10, MediaCodec mediaCodec) {
        this.f4906a = z10;
        this.f4907b = mediaCodec;
    }

    public final void run() {
        VideoCapture.e0(this.f4906a, this.f4907b);
    }
}
