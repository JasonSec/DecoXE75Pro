package org.junit;

import org.hamcrest.j;

public class AssumptionViolatedException extends org.junit.internal.AssumptionViolatedException {
    private static final long serialVersionUID = 1;

    public <T> AssumptionViolatedException(T t10, j<T> jVar) {
        super((Object) t10, (j<?>) jVar);
    }

    public AssumptionViolatedException(String str) {
        super(str);
    }

    public <T> AssumptionViolatedException(String str, T t10, j<T> jVar) {
        super(str, t10, jVar);
    }

    public AssumptionViolatedException(String str, Throwable th2) {
        super(str, th2);
    }
}
