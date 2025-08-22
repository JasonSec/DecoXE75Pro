package org.junit.runner.notification;

import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.RunListener;

@RunListener.ThreadSafe
final class b extends RunListener {

    /* renamed from: a  reason: collision with root package name */
    private final RunListener f103432a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f103433b;

    b(RunListener runListener, Object obj) {
        this.f103432a = runListener;
        this.f103433b = obj;
    }

    public void a(Failure failure) {
        synchronized (this.f103433b) {
            this.f103432a.a(failure);
        }
    }

    public void b(Failure failure) throws Exception {
        synchronized (this.f103433b) {
            this.f103432a.b(failure);
        }
    }

    public void c(Description description) throws Exception {
        synchronized (this.f103433b) {
            this.f103432a.c(description);
        }
    }

    public void d(Description description) throws Exception {
        synchronized (this.f103433b) {
            this.f103432a.d(description);
        }
    }

    public void e(Result result) throws Exception {
        synchronized (this.f103433b) {
            this.f103432a.e(result);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f103432a.equals(((b) obj).f103432a);
    }

    public void f(Description description) throws Exception {
        synchronized (this.f103433b) {
            this.f103432a.f(description);
        }
    }

    public void g(Description description) throws Exception {
        synchronized (this.f103433b) {
            this.f103432a.g(description);
        }
    }

    public int hashCode() {
        return this.f103432a.hashCode();
    }

    public String toString() {
        return this.f103432a.toString() + " (with synchronization wrapper)";
    }
}
