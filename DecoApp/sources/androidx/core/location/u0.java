package androidx.core.location;

import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class u0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.m f9110a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9111b;

    public /* synthetic */ u0(v.m mVar, Executor executor) {
        this.f9110a = mVar;
        this.f9111b = executor;
    }

    public final void run() {
        this.f9110a.h(this.f9111b);
    }
}
