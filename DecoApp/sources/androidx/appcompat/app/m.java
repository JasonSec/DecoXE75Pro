package androidx.appcompat.app;

import androidx.appcompat.app.n;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n.a f415a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f416b;

    public /* synthetic */ m(n.a aVar, Runnable runnable) {
        this.f415a = aVar;
        this.f416b = runnable;
    }

    public final void run() {
        this.f415a.b(this.f416b);
    }
}
