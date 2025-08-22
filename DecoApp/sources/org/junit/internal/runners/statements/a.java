package org.junit.internal.runners.statements;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.model.h;

public class a extends h {

    /* renamed from: a  reason: collision with root package name */
    private final h f103336a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<? extends Throwable> f103337b;

    public a(h hVar, Class<? extends Throwable> cls) {
        this.f103336a = hVar;
        this.f103337b = cls;
    }

    public void a() throws Exception {
        boolean z10;
        try {
            this.f103336a.a();
            z10 = true;
        } catch (AssumptionViolatedException e10) {
            throw e10;
        } catch (Throwable th2) {
            if (this.f103337b.isAssignableFrom(th2.getClass())) {
                z10 = false;
            } else {
                throw new Exception("Unexpected exception, expected<" + this.f103337b.getName() + "> but was<" + th2.getClass().getName() + ">", th2);
            }
        }
        if (z10) {
            throw new AssertionError("Expected exception: " + this.f103337b.getName());
        }
    }
}
