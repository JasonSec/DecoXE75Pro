package androidx.core.location;

import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.m f9097a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9098b;

    public /* synthetic */ r0(v.m mVar, Executor executor) {
        this.f9097a = mVar;
        this.f9098b = executor;
    }

    public final void run() {
        this.f9097a.g(this.f9098b);
    }
}
