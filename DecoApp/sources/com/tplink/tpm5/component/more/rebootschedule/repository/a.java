package com.tplink.tpm5.component.more.rebootschedule.repository;

import com.tplink.tpm5.component.more.rebootschedule.repository.bo.RebootScheduleBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f64407a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RebootScheduleBean f64408b;

    public /* synthetic */ a(c cVar, RebootScheduleBean rebootScheduleBean) {
        this.f64407a = cVar;
        this.f64408b = rebootScheduleBean;
    }

    public final Object apply(Object obj) {
        return this.f64407a.k(this.f64408b, (Boolean) obj);
    }
}
