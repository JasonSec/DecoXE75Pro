package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageAnalysis;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class o0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p0 f4696a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q1 f4697b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Matrix f4698c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q1 f4699d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Rect f4700e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ImageAnalysis.a f4701f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4702g;

    public /* synthetic */ o0(p0 p0Var, q1 q1Var, Matrix matrix, q1 q1Var2, Rect rect, ImageAnalysis.a aVar, CallbackToFutureAdapter.a aVar2) {
        this.f4696a = p0Var;
        this.f4697b = q1Var;
        this.f4698c = matrix;
        this.f4699d = q1Var2;
        this.f4700e = rect;
        this.f4701f = aVar;
        this.f4702g = aVar2;
    }

    public final void run() {
        this.f4696a.m(this.f4697b, this.f4698c, this.f4699d, this.f4700e, this.f4701f, this.f4702g);
    }
}
