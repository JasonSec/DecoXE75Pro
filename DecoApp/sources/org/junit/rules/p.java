package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.h;

public abstract class p implements l {

    class a extends h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f103395a;

        a(h hVar) throws Throwable {
            this.f103395a = hVar;
        }

        public void a() throws Throwable {
            this.f103395a.a();
            p.this.b();
        }
    }

    public h a(h hVar, Description description) {
        return new a(hVar);
    }

    /* access modifiers changed from: protected */
    public void b() throws Throwable {
    }
}
