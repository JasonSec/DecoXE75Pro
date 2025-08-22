package jh;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import com.tplink.tpm5.component.more.ipreservation.repository.b;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ClientLeaseBean;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationListBean;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import com.tplink.tpm5.component.more.lan.repository.i;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import q4.a;

public class f0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f67102e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final i f67103f;

    /* renamed from: g  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.ipreservation.repository.h f67104g;

    /* renamed from: h  reason: collision with root package name */
    private final b f67105h;

    /* renamed from: i  reason: collision with root package name */
    private final a f67106i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<Boolean> f67107j;

    /* renamed from: k  reason: collision with root package name */
    private final androidx.lifecycle.f0<Integer> f67108k = new androidx.lifecycle.f0<>();

    /* renamed from: l  reason: collision with root package name */
    private String f67109l = "";

    /* renamed from: m  reason: collision with root package name */
    private String f67110m = "";

    public f0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Boolean> d0Var = new d0<>();
        this.f67107j = d0Var;
        i iVar = (i) t.a(this.f60585c, i.class);
        this.f67103f = iVar;
        this.f67104g = (com.tplink.tpm5.component.more.ipreservation.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.ipreservation.repository.h.class);
        this.f67105h = (b) t.a(this.f60585c, b.class);
        this.f67106i = ClientModule.f72455a.a(this.f60585c);
        d0Var.r(iVar.m(), new c0(this));
        d0Var.n(Boolean.valueOf(this.f60585c.T5() && this.f60585c.b3()));
    }

    private void A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f67104g.l());
        if (this.f60585c.T5() && this.f60585c.b3()) {
            arrayList.add(this.f67102e.l0());
            arrayList.add(this.f67103f.o());
            arrayList.add(this.f67103f.n());
        }
        if (this.f60585c.d2()) {
            arrayList.add(this.f67105h.g());
        }
        z.mergeDelayError(arrayList, 1).doFinally(new d0(this)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List t(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            IpReservationItem ipReservationItem = (IpReservationItem) it2.next();
            arrayList.add((!this.f60585c.d2() || TextUtils.equals(ipReservationItem.u(), ipReservationItem.s())) ? new ReservationBean(ipReservationItem.t(), ipReservationItem.u()) : new ReservationBean(ipReservationItem.t(), ipReservationItem.u(), ipReservationItem.s()));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(io.reactivex.disposables.b bVar) throws Exception {
        this.f67108k.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() throws Exception {
        this.f67108k.n(0);
        p.t().O1(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            if (tMPException.getErrCode() == -2404) {
                A();
            } else {
                this.f67108k.n(Integer.valueOf(tMPException.getErrCode()));
            }
        } else {
            this.f67108k.n(1);
        }
        p.t().O1(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List x(k kVar) {
        boolean z10;
        ReservationBean reservationBean;
        if (kVar == null || kVar.c() == null) {
            return Collections.emptyList();
        }
        ArrayList<ClientBean> arrayList = new ArrayList<>(this.f67102e.u0());
        Map<String, ClientLeaseBean> f10 = this.f67105h.f();
        ArrayList arrayList2 = new ArrayList();
        for (ClientBean clientBean : arrayList) {
            if (!clientBean.isOnlyIPV6Client() && (this.f60585c.x9(3) || h0.f73000b.equals(clientBean.getInterfaceType()) || h0.f73003e.equals(clientBean.getInterfaceType()))) {
                Iterator<ReservationBean> it2 = ((ReservationListBean) kVar.c()).getReservationList().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = true;
                        break;
                    }
                    ReservationBean next = it2.next();
                    if (((!this.f60585c.d2() || xd.b.i(next.getSecondaryMac())) ? next.getMac() : next.getSecondaryMac()).equals(clientBean.getMac())) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    ClientLeaseBean clientLeaseBean = (f10 == null || !this.f60585c.d2()) ? null : f10.get(clientBean.getIp());
                    if (clientLeaseBean != null) {
                        String ip2 = clientBean.getIp();
                        String mac = clientLeaseBean.getMac();
                    } else {
                        reservationBean = new ReservationBean(clientBean.getIp(), clientBean.getMac());
                    }
                    IpReservationItem ipReservationItem = new IpReservationItem(reservationBean, clientBean);
                    ipReservationItem.w(this.f67106i.m(reservationBean.getMac()));
                    arrayList2.add(ipReservationItem);
                }
            }
        }
        Collections.sort(arrayList2);
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f67109l = ((DHCPServerBean) kVar.c()).getStartIP();
            this.f67110m = ((DHCPServerBean) kVar.c()).getEndIP();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f67108k.n(Integer.valueOf(s.a.f56552k0));
    }

    public void j(List<IpReservationItem> list) {
        z<R> map = z.just(list).map(new x(this));
        com.tplink.tpm5.component.more.ipreservation.repository.h hVar = this.f67104g;
        Objects.requireNonNull(hVar);
        map.flatMapCompletable(new y(hVar)).R(new z(this)).L0(new a0(this), new b0(this));
    }

    public String k() {
        return this.f67110m;
    }

    public String l() {
        return this.f67109l;
    }

    public LiveData<Boolean> m() {
        return this.f67107j;
    }

    public LiveData<Integer> n() {
        return this.f67108k;
    }

    public int o() {
        return this.f67104g.k();
    }

    public LiveData<List<IpReservationItem>> p() {
        return r0.b(this.f67104g.n(), new e0(this));
    }

    public boolean q(String str) {
        int a10 = vd.b.a(str);
        return a10 >= vd.b.a(this.f67109l) && a10 <= vd.b.a(this.f67110m);
    }

    public boolean r(String str) {
        return this.f67104g.p(str);
    }

    public boolean s(String str) {
        return this.f67104g.r(str);
    }
}
