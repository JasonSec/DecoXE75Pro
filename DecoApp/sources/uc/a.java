package uc;

import java.util.ArrayList;
import java.util.List;
import xc.d;
import xc.e;

public class a extends e implements d {

    /* renamed from: c  reason: collision with root package name */
    private final List<e> f68096c = new ArrayList();

    public a(long j10, long j11) {
        super(j10, j11);
    }

    public void a() {
        m();
    }

    public void b(e eVar) {
        if (eVar != null) {
            synchronized (this.f68096c) {
                this.f68096c.remove(eVar);
            }
        }
    }

    public void c() {
        h();
    }

    public void d() {
        h();
        m();
    }

    public void e(e eVar) {
        if (eVar != null) {
            synchronized (this.f68096c) {
                this.f68096c.add(eVar);
            }
        }
    }

    public void k() {
        for (e next : this.f68096c) {
            if (next != null) {
                next.a();
            }
        }
    }

    public void l(long j10) {
    }
}
