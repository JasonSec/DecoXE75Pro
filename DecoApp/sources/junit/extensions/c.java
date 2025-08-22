package junit.extensions;

import junit.framework.Assert;
import junit.framework.Test;
import junit.framework.g;

public class c extends Assert implements Test {

    /* renamed from: a  reason: collision with root package name */
    protected Test f92169a;

    public c(Test test) {
        this.f92169a = test;
    }

    public void a(g gVar) {
        this.f92169a.run(gVar);
    }

    public Test b() {
        return this.f92169a;
    }

    public int countTestCases() {
        return this.f92169a.countTestCases();
    }

    public void run(g gVar) {
        a(gVar);
    }

    public String toString() {
        return this.f92169a.toString();
    }
}
