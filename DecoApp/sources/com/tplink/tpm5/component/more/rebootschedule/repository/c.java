package com.tplink.tpm5.component.more.rebootschedule.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.rebootschedule.repository.bo.RebootScheduleBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class c extends d {

    /* renamed from: a  reason: collision with root package name */
    private RebootScheduleBean f64410a = null;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<RebootScheduleBean>> f64411b = new f0<>();

    protected c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ RebootScheduleBean j(RebootScheduleBean rebootScheduleBean) throws Exception {
        this.f64410a = rebootScheduleBean;
        return rebootScheduleBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ RebootScheduleBean k(RebootScheduleBean rebootScheduleBean, Boolean bool) throws Exception {
        this.f64410a = rebootScheduleBean;
        return rebootScheduleBean;
    }

    public RebootScheduleBean g() {
        return this.f64410a;
    }

    public LiveData<k<RebootScheduleBean>> h() {
        return this.f64411b;
    }

    public z<RebootScheduleBean> i() {
        return postRequestForGet(r.f56373n4, null, RebootScheduleBean.class, new b(this), (g<Throwable>) null, (String) null, this.f64411b).N1();
    }

    public a l(RebootScheduleBean rebootScheduleBean) {
        return postRequestForSet(r.f56384o4, rebootScheduleBean, Boolean.class, RebootScheduleBean.class, Boolean.TRUE, (Callable) null, new a(this, rebootScheduleBean), (o) null, (String) null, this.f64411b).t0();
    }
}
