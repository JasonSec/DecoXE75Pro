package com.tplink.tpm5.component.more.report.tm.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.google.gson.Gson;
import com.google.gson.f;
import com.google.gson.i;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.more.report.tm.repository.bo.MonthlyReportMgrBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import rd.b;

public class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: a  reason: collision with root package name */
    private final List<NewMonthlyReportBean> f64506a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<MonthlyReportMgrBean>> f64507b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    private final SingleLiveEvent<List<NewMonthlyReportBean>> f64508c = new SingleLiveEvent<>();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List m(f fVar) throws Exception {
        List<NewMonthlyReportBean> p10 = p(fVar);
        Collections.sort(p10);
        return p10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(List list) throws Exception {
        this.f64506a.clear();
        this.f64506a.addAll(list);
        this.f64508c.n(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(boolean z10, Throwable th2) throws Exception {
        MonthlyReportMgrBean monthlyReportMgrBean = new MonthlyReportMgrBean();
        monthlyReportMgrBean.setEnable(!z10);
        this.f64507b.n(k.m(monthlyReportMgrBean));
    }

    private List<NewMonthlyReportBean> p(f fVar) {
        ArrayList arrayList = new ArrayList();
        if (fVar != null) {
            Gson a10 = b.a();
            Iterator<i> it2 = fVar.iterator();
            while (it2.hasNext()) {
                arrayList.add((NewMonthlyReportBean) a10.i(it2.next(), NewMonthlyReportBean.class));
            }
        }
        return arrayList;
    }

    public z<List<NewMonthlyReportBean>> h() {
        return postRequestForGet(r.D1, null, f.class).x0(new a(this)).V(new b(this)).N1();
    }

    public synchronized NewMonthlyReportBean i(int i10, int i11) {
        NewMonthlyReportBean newMonthlyReportBean;
        newMonthlyReportBean = null;
        for (NewMonthlyReportBean next : this.f64506a) {
            if (next.getYear() == i10 && next.getMonth() == i11) {
                newMonthlyReportBean = next;
            }
        }
        return newMonthlyReportBean;
    }

    public a j() {
        return postRequestForGet((short) r.f56290g2, null, MonthlyReportMgrBean.class, this.f64507b).t0();
    }

    public LiveData<k<MonthlyReportMgrBean>> k() {
        return this.f64507b;
    }

    public LiveData<List<NewMonthlyReportBean>> l() {
        return this.f64508c;
    }

    public a q() {
        return postRequestForSet(r.f56278f2, null, Boolean.class).t0();
    }

    public void r() {
        this.f64508c.q(null);
    }

    public a s(boolean z10) {
        MonthlyReportMgrBean monthlyReportMgrBean = new MonthlyReportMgrBean();
        monthlyReportMgrBean.setEnable(z10);
        this.f64507b.n(k.m(monthlyReportMgrBean));
        return postRequestForSet(r.f56302h2, monthlyReportMgrBean, Boolean.class).S(new c(this, z10)).t0();
    }
}
