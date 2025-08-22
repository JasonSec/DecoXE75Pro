package okhttp3.internal;

public abstract class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    protected final String f93481a;

    public b(String str, Object... objArr) {
        this.f93481a = c.s(str, objArr);
    }

    /* access modifiers changed from: protected */
    public abstract void l();

    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f93481a);
        try {
            l();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
