package junit.extensions;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.g;
import junit.framework.h;

public class a extends h {

    /* renamed from: c  reason: collision with root package name */
    private volatile int f92164c;

    /* renamed from: junit.extensions.a$a  reason: collision with other inner class name */
    class C0568a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Test f92165a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f92166b;

        C0568a(Test test, g gVar) {
            this.f92165a = test;
            this.f92166b = gVar;
        }

        public void run() {
            try {
                this.f92165a.run(this.f92166b);
            } finally {
                a.this.r();
            }
        }
    }

    public a() {
    }

    public a(Class<? extends TestCase> cls) {
        super((Class<?>) cls);
    }

    public a(Class<? extends TestCase> cls, String str) {
        super(cls, str);
    }

    public a(String str) {
        super(str);
    }

    public void k(Test test, g gVar) {
        new C0568a(test, gVar).start();
    }

    public synchronized void r() {
        this.f92164c++;
        notifyAll();
    }

    public void run(g gVar) {
        this.f92164c = 0;
        super.run(gVar);
        s();
    }

    /* access modifiers changed from: package-private */
    public synchronized void s() {
        while (this.f92164c < o()) {
            try {
                wait();
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
