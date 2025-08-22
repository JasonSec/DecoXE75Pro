package junit.framework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

public class g {

    /* renamed from: a  reason: collision with root package name */
    protected List<e> f92188a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    protected List<e> f92189b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    protected List<f> f92190c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    protected int f92191d = 0;

    /* renamed from: e  reason: collision with root package name */
    private boolean f92192e = false;

    class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TestCase f92193a;

        a(TestCase testCase) throws Throwable {
            this.f92193a = testCase;
        }

        public void a() throws Throwable {
            this.f92193a.runBare();
        }
    }

    private synchronized List<f> d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f92190c);
        return arrayList;
    }

    public synchronized void a(Test test, Throwable th2) {
        this.f92189b.add(new e(test, th2));
        for (f a10 : d()) {
            a10.a(test, th2);
        }
    }

    public synchronized void b(Test test, AssertionFailedError assertionFailedError) {
        this.f92188a.add(new e(test, assertionFailedError));
        for (f b10 : d()) {
            b10.b(test, assertionFailedError);
        }
    }

    public synchronized void c(f fVar) {
        this.f92190c.add(fVar);
    }

    public void e(Test test) {
        for (f c10 : d()) {
            c10.c(test);
        }
    }

    public synchronized int f() {
        return this.f92189b.size();
    }

    public synchronized Enumeration<e> g() {
        return Collections.enumeration(this.f92189b);
    }

    public synchronized int h() {
        return this.f92188a.size();
    }

    public synchronized Enumeration<e> i() {
        return Collections.enumeration(this.f92188a);
    }

    public synchronized void j(f fVar) {
        this.f92190c.remove(fVar);
    }

    /* access modifiers changed from: protected */
    public void k(TestCase testCase) {
        o(testCase);
        m(testCase, new a(testCase));
        e(testCase);
    }

    public synchronized int l() {
        return this.f92191d;
    }

    public void m(Test test, d dVar) {
        try {
            dVar.a();
        } catch (AssertionFailedError e10) {
            b(test, e10);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable th2) {
            a(test, th2);
        }
    }

    public synchronized boolean n() {
        return this.f92192e;
    }

    public void o(Test test) {
        int countTestCases = test.countTestCases();
        synchronized (this) {
            this.f92191d += countTestCases;
        }
        for (f d10 : d()) {
            d10.d(test);
        }
    }

    public synchronized void p() {
        this.f92192e = true;
    }

    public synchronized boolean q() {
        return h() == 0 && f() == 0;
    }
}
