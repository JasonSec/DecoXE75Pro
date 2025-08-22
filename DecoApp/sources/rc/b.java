package rc;

import android.os.Handler;
import com.tplink.libtpanalytics.utils.encrypt.g;
import com.tplink.libtpanalytics.utils.h;
import com.tplink.libtpanalytics.utils.k;
import qc.a;
import xc.c;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private Handler f67960a = new Handler(a.f67867a.getLooper());

    /* renamed from: b  reason: collision with root package name */
    private long f67961b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f67962c = false;

    /* renamed from: d  reason: collision with root package name */
    private xc.b f67963d;

    /* renamed from: e  reason: collision with root package name */
    private c f67964e;

    public b(xc.b bVar, c cVar) {
        this.f67963d = bVar;
        this.f67964e = cVar;
    }

    private vc.b l(vc.b bVar) {
        try {
            bVar.s(this.f67964e.a(bVar.e()));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(vc.b bVar) {
        k.d(bVar);
        this.f67963d.h(l(bVar));
    }

    private void o(vc.b bVar) {
        if (h.a()) {
            this.f67961b = System.currentTimeMillis();
            c cVar = this.f67964e;
            if (cVar != null && (cVar instanceof g)) {
                bVar.r(((g) cVar).f());
            }
            this.f67960a.post(new a(this, bVar));
        }
    }

    public void b(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void c(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void d(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void e(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void f(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void g(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void h(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void i(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void j(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public void k(vc.b bVar) {
        if (this.f67962c) {
            o(bVar);
        }
    }

    public long m() {
        return this.f67961b;
    }

    public void p(boolean z10) {
        this.f67961b = 0;
        this.f67962c = z10;
    }
}
