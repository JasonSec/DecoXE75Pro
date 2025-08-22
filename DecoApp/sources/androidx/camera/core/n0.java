package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageAnalysis;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

public final /* synthetic */ class n0 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p0 f4676a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f4677b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q1 f4678c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Matrix f4679d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q1 f4680e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Rect f4681f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ ImageAnalysis.a f4682g;

    public /* synthetic */ n0(p0 p0Var, Executor executor, q1 q1Var, Matrix matrix, q1 q1Var2, Rect rect, ImageAnalysis.a aVar) {
        this.f4676a = p0Var;
        this.f4677b = executor;
        this.f4678c = q1Var;
        this.f4679d = matrix;
        this.f4680e = q1Var2;
        this.f4681f = rect;
        this.f4682g = aVar;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f4676a.n(this.f4677b, this.f4678c, this.f4679d, this.f4680e, this.f4681f, this.f4682g, aVar);
    }
}
