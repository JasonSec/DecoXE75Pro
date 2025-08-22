package org.junit.internal.runners.model;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runners.model.MultipleFailureException;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final org.junit.runner.notification.a f103324a;

    /* renamed from: b  reason: collision with root package name */
    private final Description f103325b;

    public a(org.junit.runner.notification.a aVar, Description description) {
        this.f103324a = aVar;
        this.f103325b = description;
    }

    private void c(MultipleFailureException multipleFailureException) {
        for (Throwable b10 : multipleFailureException.getFailures()) {
            b(b10);
        }
    }

    public void a(AssumptionViolatedException assumptionViolatedException) {
        this.f103324a.e(new Failure(this.f103325b, assumptionViolatedException));
    }

    public void b(Throwable th2) {
        if (th2 instanceof MultipleFailureException) {
            c((MultipleFailureException) th2);
        } else {
            this.f103324a.f(new Failure(this.f103325b, th2));
        }
    }

    public void d() {
        this.f103324a.h(this.f103325b);
    }

    public void e() {
        this.f103324a.i(this.f103325b);
    }

    public void f() {
        this.f103324a.l(this.f103325b);
    }
}
