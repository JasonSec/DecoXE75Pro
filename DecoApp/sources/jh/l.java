package jh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import com.tplink.tpm5.component.more.lan.repository.i;
import com.tplink.tpm5.component.network.client.repository.k0;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

public class l extends h {

    /* renamed from: m  reason: collision with root package name */
    private static final int f67116m = 100;

    /* renamed from: n  reason: collision with root package name */
    private static final int f67117n = 199;

    /* renamed from: e  reason: collision with root package name */
    private final k0 f67118e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final i f67119f;

    /* renamed from: g  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.ipreservation.repository.h f67120g;

    /* renamed from: h  reason: collision with root package name */
    private final d0<Boolean> f67121h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f67122i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f67123j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private String f67124k = "";

    /* renamed from: l  reason: collision with root package name */
    private String f67125l = "";

    public l(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Boolean> d0Var = new d0<>();
        this.f67121h = d0Var;
        i iVar = (i) t.a(this.f60585c, i.class);
        this.f67119f = iVar;
        this.f67120g = (com.tplink.tpm5.component.more.ipreservation.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.ipreservation.repository.h.class);
        d0Var.r(iVar.m(), new i(this));
        d0Var.n(Boolean.valueOf(this.f60585c.T5() && this.f60585c.b3()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f67122i.n(0);
        p.t().O1(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            if (tMPException.getErrCode() == -2404) {
                M();
            } else {
                this.f67122i.n(Integer.valueOf(tMPException.getErrCode()));
            }
        } else {
            this.f67122i.n(-1);
        }
        p.t().O1(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f67122i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f67122i.n(0);
        p.t().O1(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            if (tMPException.getErrCode() == -2404) {
                M();
            } else {
                this.f67122i.n(Integer.valueOf(tMPException.getErrCode()));
            }
        } else {
            this.f67122i.n(-1);
        }
        p.t().O1(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f67124k = ((DHCPServerBean) kVar.c()).getStartIP();
            this.f67125l = ((DHCPServerBean) kVar.c()).getEndIP();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f67122i.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(b bVar) throws Exception {
        this.f67123j.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f67123j.n(Boolean.TRUE);
        p.t().O1(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f67123j.n(Boolean.FALSE);
        p.t().O1(false);
    }

    private void M() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(this.f67120g.l());
        arrayList.add(this.f67118e.l0());
        if (this.f60585c.T5()) {
            arrayList.add(this.f67119f.o());
        }
        if (this.f60585c.b3()) {
            arrayList.add(this.f67119f.n());
        }
        z.mergeDelayError(arrayList, 1).doFinally(new e(this)).subscribe();
    }

    private boolean t(String str) {
        if (this.f60585c.T5() && this.f60585c.b3()) {
            return this.f67119f.r(str);
        }
        try {
            int parseInt = Integer.parseInt(str.substring(str.lastIndexOf(46) + 1));
            return parseInt >= 100 && parseInt <= 199;
        } catch (Exception unused) {
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(b bVar) throws Exception {
        this.f67122i.q(null);
    }

    public void K(String str, String str2) {
        int i10;
        f0<Integer> f0Var;
        if (!vd.b.j(str) || t(str)) {
            f0Var = this.f67122i;
            i10 = s.a.f56548j0;
        } else if (this.f67120g.p(str)) {
            f0Var = this.f67122i;
            i10 = -2401;
        } else {
            this.f67120g.z(str, str2).R(new a(this)).L0(new c(this), new d(this));
            return;
        }
        f0Var.q(Integer.valueOf(i10));
    }

    public void L(String str, String str2, String str3, String str4) {
        int i10;
        f0<Integer> f0Var;
        if (!vd.b.j(str3) || t(str3)) {
            f0Var = this.f67122i;
            i10 = s.a.f56548j0;
        } else if (!w(str2)) {
            f0Var = this.f67122i;
            i10 = s.a.f56564n0;
        } else if (this.f67120g.q(str3, str)) {
            f0Var = this.f67122i;
            i10 = -2401;
        } else if (!vd.b.n(str4) || this.f67120g.s(str4, str2)) {
            f0Var = this.f67122i;
            i10 = 1;
        } else {
            this.f67120g.A(str, str2, str3, str4).R(new f(this)).L0(new g(this), new h(this));
            return;
        }
        f0Var.q(Integer.valueOf(i10));
    }

    public void N(IpReservationItem ipReservationItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ipReservationItem.u());
        this.f67120g.B(arrayList).R(new j(this)).L0(new k(this), new b(this));
    }

    public String n() {
        return this.f67125l;
    }

    public String o() {
        return this.f67124k;
    }

    public LiveData<Boolean> p() {
        return this.f67121h;
    }

    public LiveData<Boolean> q() {
        return this.f67123j;
    }

    public LiveData<Integer> r() {
        return this.f67122i;
    }

    public boolean s(String str) {
        int a10 = vd.b.a(str);
        return a10 >= vd.b.a(this.f67124k) && a10 <= vd.b.a(this.f67125l);
    }

    public boolean u(String str) {
        return this.f67120g.p(str);
    }

    public boolean v(String str, String str2) {
        return this.f67120g.q(str, str2);
    }

    public boolean w(String str) {
        return this.f67120g.r(str);
    }

    public boolean x(String str, String str2) {
        return this.f67120g.s(str, str2);
    }

    public boolean y() {
        return this.f60585c.N4();
    }
}
