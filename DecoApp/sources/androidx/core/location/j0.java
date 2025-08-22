package androidx.core.location;

import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class j0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.i f9077a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9078b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f9079c;

    public /* synthetic */ j0(v.i iVar, Executor executor, int i10) {
        this.f9077a = iVar;
        this.f9078b = executor;
        this.f9079c = i10;
    }

    public final void run() {
        this.f9077a.g(this.f9078b, this.f9079c);
    }
}
