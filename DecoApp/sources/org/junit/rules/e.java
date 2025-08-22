package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.h;

public abstract class e implements l {

    class a extends h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f103369a;

        a(h hVar) throws Throwable {
            this.f103369a = hVar;
        }

        public void a() throws Throwable {
            e.this.c();
            try {
                this.f103369a.a();
            } finally {
                e.this.b();
            }
        }
    }

    private h d(h hVar) {
        return new a(hVar);
    }

    public h a(h hVar, Description description) {
        return d(hVar);
    }

    /* access modifiers changed from: protected */
    public void b() {
    }

    /* access modifiers changed from: protected */
    public void c() throws Throwable {
    }
}
