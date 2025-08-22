package androidx.core.location;

import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.i f9073a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9074b;

    public /* synthetic */ h0(v.i iVar, Executor executor) {
        this.f9073a = iVar;
        this.f9074b = executor;
    }

    public final void run() {
        this.f9073a.e(this.f9074b);
    }
}
