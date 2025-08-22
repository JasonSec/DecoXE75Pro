package androidx.lifecycle;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

public class q0 {

    /* renamed from: a  reason: collision with root package name */
    private final z f12029a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f12030b = new Handler();

    /* renamed from: c  reason: collision with root package name */
    private a f12031c;

    static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final z f12032a;

        /* renamed from: b  reason: collision with root package name */
        final Lifecycle.Event f12033b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f12034c = false;

        a(@NonNull z zVar, Lifecycle.Event event) {
            this.f12032a = zVar;
            this.f12033b = event;
        }

        public void run() {
            if (!this.f12034c) {
                this.f12032a.j(this.f12033b);
                this.f12034c = true;
            }
        }
    }

    public q0(@NonNull x xVar) {
        this.f12029a = new z(xVar);
    }

    private void f(Lifecycle.Event event) {
        a aVar = this.f12031c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f12029a, event);
        this.f12031c = aVar2;
        this.f12030b.postAtFrontOfQueue(aVar2);
    }

    @NonNull
    public Lifecycle a() {
        return this.f12029a;
    }

    public void b() {
        f(Lifecycle.Event.ON_START);
    }

    public void c() {
        f(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        f(Lifecycle.Event.ON_STOP);
        f(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        f(Lifecycle.Event.ON_START);
    }
}
