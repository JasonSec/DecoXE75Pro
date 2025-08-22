package com.tplink.tpm5.component.more.rebootschedule.repository;

import com.tplink.tpm5.component.more.rebootschedule.repository.bo.RebootScheduleBean;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f64409a;

    public /* synthetic */ b(c cVar) {
        this.f64409a = cVar;
    }

    public final Object apply(Object obj) {
        return this.f64409a.j((RebootScheduleBean) obj);
    }
}
