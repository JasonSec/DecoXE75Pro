package jh;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import com.tplink.tpm5.component.more.ipreservation.repository.b;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationListBean;
import com.tplink.tpm5.component.more.lan.repository.i;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import q4.a;

public class w extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f67136e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final i f67137f = ((i) t.a(this.f60585c, i.class));

    /* renamed from: g  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.ipreservation.repository.h f67138g = ((com.tplink.tpm5.component.more.ipreservation.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.ipreservation.repository.h.class));

    /* renamed from: h  reason: collision with root package name */
    private final b f67139h = ((b) t.a(this.f60585c, b.class));

    /* renamed from: i  reason: collision with root package name */
    private final a f67140i = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: j  reason: collision with root package name */
    private final List<IpReservationItem> f67141j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final f0<Boolean> f67142k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f67143l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<Boolean> f67144m = new f0<>();

    public w(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f67142k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List B(k kVar) {
        boolean z10;
        if (kVar == null || kVar.c() == null) {
            return Collections.emptyList();
        }
        this.f67141j.clear();
        ArrayList arrayList = new ArrayList(this.f67136e.d0());
        for (ReservationBean next : ((ReservationListBean) kVar.c()).getReservationList()) {
            String mac = (!this.f60585c.d2() || xd.b.i(next.getSecondaryMac())) ? next.getMac() : next.getSecondaryMac();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                ClientBean clientBean = (ClientBean) it2.next();
                if (mac.equals(clientBean.getMac())) {
                    IpReservationItem ipReservationItem = new IpReservationItem(next, clientBean);
                    ipReservationItem.w(this.f67140i.m(ipReservationItem.u()));
                    this.f67141j.add(ipReservationItem);
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                this.f67141j.add(new IpReservationItem(next, (ClientBean) null));
            }
        }
        Collections.sort(this.f67141j);
        return this.f67141j;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() throws Exception {
        this.f67143l.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(io.reactivex.disposables.b bVar) throws Exception {
        this.f67144m.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() throws Exception {
        this.f67144m.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        this.f67144m.n(Boolean.FALSE);
    }

    private void G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f67138g.l());
        if (this.f60585c.T5() && this.f60585c.b3()) {
            arrayList.add(this.f67136e.l0());
            arrayList.add(this.f67137f.o());
            arrayList.add(this.f67137f.n());
        }
        if (this.f60585c.d2()) {
            arrayList.add(this.f67139h.g());
        }
        z.mergeDelayError(arrayList, 1).doFinally(new v(this)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(io.reactivex.disposables.b bVar) throws Exception {
        this.f67143l.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() throws Exception {
        this.f67143l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -2404) {
            this.f67143l.n(Boolean.FALSE);
        } else {
            G();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(io.reactivex.disposables.b bVar) throws Exception {
        this.f67142k.q(Boolean.valueOf(this.f67138g.m() == null || this.f67138g.m().getReservationList() == null || this.f67138g.m().getReservationList().isEmpty()));
    }

    public void H(IpReservationItem ipReservationItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ipReservationItem.u());
        this.f67138g.B(arrayList).R(new p(this)).L0(new q(this), new r(this));
    }

    public void m(IpReservationItem ipReservationItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((!this.f60585c.d2() || TextUtils.equals(ipReservationItem.u(), ipReservationItem.s())) ? new ReservationBean(ipReservationItem.t(), ipReservationItem.u()) : new ReservationBean(ipReservationItem.t(), ipReservationItem.u(), ipReservationItem.s()));
        this.f67138g.j(arrayList).R(new s(this)).L0(new t(this), new u(this));
    }

    public LiveData<Boolean> n() {
        return this.f67143l;
    }

    public LiveData<Boolean> o() {
        return this.f67144m;
    }

    public void p() {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.T5() && this.f60585c.b3()) {
            arrayList.add(this.f67136e.W());
            arrayList.add(this.f67137f.o());
            arrayList.add(this.f67137f.n());
        }
        if (this.f60585c.d2()) {
            arrayList.add(this.f67139h.g());
        }
        arrayList.add(this.f67138g.l());
        z.mergeDelayError(arrayList, 1).doOnSubscribe(new m(this)).doFinally(new n(this)).subscribe();
    }

    public LiveData<List<IpReservationItem>> q() {
        return r0.b(this.f67138g.n(), new o(this));
    }

    public LiveData<Boolean> r() {
        return this.f67142k;
    }

    public int s() {
        return this.f67138g.o();
    }

    public boolean t() {
        return this.f60585c.O4();
    }

    public boolean u() {
        return this.f60585c.N4();
    }

    public boolean v() {
        return this.f67138g.t();
    }
}
