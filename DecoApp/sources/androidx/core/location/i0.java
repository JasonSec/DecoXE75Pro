package androidx.core.location;

import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.i f9075a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9076b;

    public /* synthetic */ i0(v.i iVar, Executor executor) {
        this.f9075a = iVar;
        this.f9076b = executor;
    }

    public final void run() {
        this.f9075a.f(this.f9076b);
    }
}
