package org.junit.rules;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.model.d;
import org.junit.runners.model.h;

@Deprecated
public class n implements f {

    class a extends h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f103384a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f103385b;

        a(d dVar, h hVar) throws Throwable {
            this.f103384a = dVar;
            this.f103385b = hVar;
        }

        public void a() throws Throwable {
            n.this.d(this.f103384a);
            try {
                this.f103385b.a();
                n.this.e(this.f103384a);
                n.this.c(this.f103384a);
            } catch (AssumptionViolatedException e10) {
                throw e10;
            } catch (Throwable th2) {
                n.this.c(this.f103384a);
                throw th2;
            }
        }
    }

    public h a(h hVar, d dVar, Object obj) {
        return new a(dVar, hVar);
    }

    public void b(Throwable th2, d dVar) {
    }

    public void c(d dVar) {
    }

    public void d(d dVar) {
    }

    public void e(d dVar) {
    }
}
