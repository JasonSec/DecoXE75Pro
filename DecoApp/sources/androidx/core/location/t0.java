package androidx.core.location;

import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class t0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.m f9106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9107b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f9108c;

    public /* synthetic */ t0(v.m mVar, Executor executor, int i10) {
        this.f9106a = mVar;
        this.f9107b = executor;
        this.f9108c = i10;
    }

    public final void run() {
        this.f9106a.e(this.f9107b, this.f9108c);
    }
}
