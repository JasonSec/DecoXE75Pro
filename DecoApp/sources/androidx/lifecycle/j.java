package androidx.lifecycle;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f12000a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f12001b;

    public /* synthetic */ j(k kVar, Runnable runnable) {
        this.f12000a = kVar;
        this.f12001b = runnable;
    }

    public final void run() {
        k.d(this.f12000a, this.f12001b);
    }
}
