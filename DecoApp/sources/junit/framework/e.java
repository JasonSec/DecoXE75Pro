package junit.framework;

import java.io.PrintWriter;
import java.io.StringWriter;
import kl.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    protected Test f92186a;

    /* renamed from: b  reason: collision with root package name */
    protected Throwable f92187b;

    public e(Test test, Throwable th2) {
        this.f92186a = test;
        this.f92187b = th2;
    }

    public String a() {
        return d().getMessage();
    }

    public Test b() {
        return this.f92186a;
    }

    public boolean c() {
        return d() instanceof AssertionFailedError;
    }

    public Throwable d() {
        return this.f92187b;
    }

    public String e() {
        StringWriter stringWriter = new StringWriter();
        d().printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public String toString() {
        return this.f92186a + a.f87086c + this.f92187b.getMessage();
    }
}
