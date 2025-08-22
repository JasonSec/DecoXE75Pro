package com.tplink.tpm5.component.more.ipreservation.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationListBean;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.params.ReservationRemoveParams;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class h extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f63458c = "IpReservationModel";

    /* renamed from: d  reason: collision with root package name */
    private static final String f63459d = "mReservationList";

    /* renamed from: e  reason: collision with root package name */
    private static final int f63460e = 16;

    /* renamed from: a  reason: collision with root package name */
    private ReservationListBean f63461a = new ReservationListBean();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<ReservationListBean>> f63462b = new f0<>();

    protected h(c cVar) {
        super(cVar);
    }

    private void C(ReservationListBean reservationListBean) {
        this.f63461a = reservationListBean;
    }

    private void D(String str, String str2) {
        this.f63461a.modifyReservation(str, str2);
    }

    private void E(String str, String str2, String str3) {
        this.f63461a.modifyReservation(str, str2, str3);
    }

    private void F(List<ReservationBean> list) {
        this.f63461a.addReservationList(list);
    }

    private void G(List<String> list) {
        this.f63461a.removeReservationList(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ReservationListBean u(List list, Boolean bool) throws Exception {
        F(list);
        return this.f63461a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ReservationListBean v(ReservationListBean reservationListBean) throws Exception {
        C(reservationListBean);
        return this.f63461a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ReservationListBean w(String str, String str2, Boolean bool) throws Exception {
        D(str, str2);
        return this.f63461a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ReservationListBean x(String str, String str2, String str3, Boolean bool) throws Exception {
        E(str, str2, str3);
        return this.f63461a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ReservationListBean y(List list, Boolean bool) throws Exception {
        G(list);
        return this.f63461a;
    }

    public a A(String str, String str2, String str3, String str4) {
        return postRequestForSet(r.f56502z1, new ReservationBean(str, str2, str3, str4), Boolean.class, ReservationListBean.class, Boolean.TRUE, (Callable) null, new g(this, str2, str3, str4), (o) null, f63459d, this.f63462b).t0();
    }

    public a B(List<String> list) {
        return postRequestForSet(r.A1, new ReservationRemoveParams(list), Boolean.class, ReservationListBean.class, Boolean.TRUE, (Callable) null, new c(this, list), (o) null, f63459d, this.f63462b).t0();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f63458c;
    }

    public a j(List<ReservationBean> list) {
        return postRequestForSet(r.f56491y1, new ReservationListBean(list), Boolean.class, ReservationListBean.class, Boolean.TRUE, (Callable) null, new d(this, list), (o) null, f63459d, this.f63462b).t0();
    }

    public int k() {
        return o() - this.f63461a.getReservationList().size();
    }

    public z<ReservationListBean> l() {
        return postRequestForGet(r.f56480x1, null, ReservationListBean.class, new e(this), (g<Throwable>) null, f63459d, this.f63462b).N1();
    }

    public ReservationListBean m() {
        return this.f63461a;
    }

    public LiveData<k<ReservationListBean>> n() {
        return this.f63462b;
    }

    public int o() {
        ReservationListBean reservationListBean = this.f63461a;
        if (reservationListBean == null) {
            return 16;
        }
        return reservationListBean.getMaxCount().intValue();
    }

    public boolean p(String str) {
        for (ReservationBean ip2 : this.f63461a.getReservationList()) {
            if (ip2.getIp().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean q(String str, String str2) {
        if (TextUtils.equals(str, str2)) {
            return false;
        }
        for (ReservationBean ip2 : this.f63461a.getReservationList()) {
            if (ip2.getIp().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean r(String str) {
        for (ReservationBean mac : this.f63461a.getReservationList()) {
            if (mac.getMac().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean s(String str, String str2) {
        if (TextUtils.equals(str, str2)) {
            return false;
        }
        for (ReservationBean mac : this.f63461a.getReservationList()) {
            if (mac.getMac().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean t() {
        return this.f63461a.getReservationList().size() >= o();
    }

    public a z(String str, String str2) {
        return postRequestForSet(r.f56502z1, new ReservationBean(str, str2), Boolean.class, ReservationListBean.class, Boolean.TRUE, (Callable) null, new f(this, str, str2), (o) null, f63459d, this.f63462b).t0();
    }
}
