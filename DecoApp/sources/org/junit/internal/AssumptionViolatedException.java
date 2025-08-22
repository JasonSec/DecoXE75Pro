package org.junit.internal;

import kl.a;
import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.l;
import org.hamcrest.m;

public class AssumptionViolatedException extends RuntimeException implements l {
    private static final long serialVersionUID = 2;
    private final String fAssumption;
    private final j<?> fMatcher;
    private final Object fValue;
    private final boolean fValueMatcher;

    @Deprecated
    public AssumptionViolatedException(Object obj, j<?> jVar) {
        this((String) null, true, obj, jVar);
    }

    @Deprecated
    public AssumptionViolatedException(String str) {
        this(str, false, (Object) null, (j<?>) null);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Object obj, j<?> jVar) {
        this(str, true, obj, jVar);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Throwable th2) {
        this(str, false, (Object) null, (j<?>) null);
        initCause(th2);
    }

    @Deprecated
    public AssumptionViolatedException(String str, boolean z10, Object obj, j<?> jVar) {
        this.fAssumption = str;
        this.fValue = obj;
        this.fMatcher = jVar;
        this.fValueMatcher = z10;
        if (obj instanceof Throwable) {
            initCause((Throwable) obj);
        }
    }

    public void describeTo(g gVar) {
        String str = this.fAssumption;
        if (str != null) {
            gVar.c(str);
        }
        if (this.fValueMatcher) {
            if (this.fAssumption != null) {
                gVar.c(a.f87086c);
            }
            gVar.c("got: ");
            gVar.d(this.fValue);
            if (this.fMatcher != null) {
                gVar.c(", expected: ");
                gVar.b(this.fMatcher);
            }
        }
    }

    public String getMessage() {
        return m.n(this);
    }
}
