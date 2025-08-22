package com.tplink.base.module;

import androidx.lifecycle.f0;
import com.tplink.base.entity.operator.RNOperationModulePromiseData;
import com.tplink.base.entity.operator.TracertMessage;
import com.tplink.base.util.operator.d;
import com.tplink.base.util.q;

public class p {

    /* renamed from: a  reason: collision with root package name */
    d f45223a;

    /* renamed from: b  reason: collision with root package name */
    public f0<Boolean> f45224b = new f0<>();

    public f0<RNOperationModulePromiseData> a() {
        return this.f45223a.p();
    }

    public void b(String str) {
        f0<Boolean> f0Var;
        Boolean bool;
        TracertMessage tracertMessage = (TracertMessage) q.f(str, TracertMessage.class);
        if (tracertMessage != null) {
            d dVar = new d(tracertMessage.targetHost, tracertMessage.ttl);
            this.f45223a = dVar;
            dVar.u();
            f0Var = this.f45224b;
            bool = Boolean.TRUE;
        } else {
            f0Var = this.f45224b;
            bool = Boolean.FALSE;
        }
        f0Var.n(bool);
    }

    public void c() {
        d dVar = this.f45223a;
        if (dVar != null) {
            dVar.v();
        }
    }
}
