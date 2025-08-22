package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;

@Deprecated
public class a {

    /* renamed from: a  reason: collision with root package name */
    private org.junit.runner.notification.a f103297a;

    /* renamed from: b  reason: collision with root package name */
    private h f103298b;

    /* renamed from: c  reason: collision with root package name */
    private Description f103299c;

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f103300d;

    public a(org.junit.runner.notification.a aVar, h hVar, Description description, Runnable runnable) {
        this.f103297a = aVar;
        this.f103298b = hVar;
        this.f103299c = description;
        this.f103300d = runnable;
    }

    private void b() {
        Throwable th2;
        for (Method invoke : this.f103298b.a()) {
            try {
                invoke.invoke((Object) null, new Object[0]);
            } catch (InvocationTargetException e10) {
                th2 = e10.getTargetException();
            } catch (Throwable th3) {
                th2 = th3;
            }
        }
        return;
        a(th2);
    }

    private void c() throws FailedBefore {
        try {
            for (Method invoke : this.f103298b.c()) {
                invoke.invoke((Object) null, new Object[0]);
            }
        } catch (InvocationTargetException e10) {
            throw e10.getTargetException();
        } catch (AssumptionViolatedException unused) {
            throw new FailedBefore();
        } catch (Throwable th2) {
            a(th2);
            throw new FailedBefore();
        }
    }

    /* access modifiers changed from: protected */
    public void a(Throwable th2) {
        this.f103297a.f(new Failure(this.f103299c, th2));
    }

    public void d() {
        try {
            c();
            e();
        } catch (FailedBefore unused) {
        } catch (Throwable th2) {
            b();
            throw th2;
        }
        b();
    }

    /* access modifiers changed from: protected */
    public void e() {
        this.f103300d.run();
    }
}
