package junit.extensions;

import junit.framework.Test;
import junit.framework.g;

public class d extends c {

    class a implements junit.framework.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f92170a;

        a(g gVar) throws Exception {
            this.f92170a = gVar;
        }

        public void a() throws Exception {
            d.this.setUp();
            d.this.a(this.f92170a);
            d.this.tearDown();
        }
    }

    public d(Test test) {
        super(test);
    }

    public void run(g gVar) {
        gVar.m(this, new a(gVar));
    }

    /* access modifiers changed from: protected */
    public void setUp() throws Exception {
    }

    /* access modifiers changed from: protected */
    public void tearDown() throws Exception {
    }
}
