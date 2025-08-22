package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.VideoCapture;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class q3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoCapture f4871a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.g f4872b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f4873c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Size f4874d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ VideoCapture.h f4875e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4876f;

    public /* synthetic */ q3(VideoCapture videoCapture, VideoCapture.g gVar, String str, Size size, VideoCapture.h hVar, CallbackToFutureAdapter.a aVar) {
        this.f4871a = videoCapture;
        this.f4872b = gVar;
        this.f4873c = str;
        this.f4874d = size;
        this.f4875e = hVar;
        this.f4876f = aVar;
    }

    public final void run() {
        this.f4871a.j0(this.f4872b, this.f4873c, this.f4874d, this.f4875e, this.f4876f);
    }
}
