package com.tplink.base.module;

import androidx.lifecycle.f0;
import com.tplink.base.entity.operator.RNOperationModulePromiseData;
import com.tplink.base.entity.operator.SSHMessage;
import com.tplink.base.util.operator.b;
import com.tplink.base.util.q;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private b f45194a = b.w();

    /* renamed from: b  reason: collision with root package name */
    public f0<Boolean> f45195b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    public f0<Boolean> f45196c = new f0<>();

    public void a(String str) {
        f0<Boolean> f0Var;
        Boolean bool;
        SSHMessage sSHMessage = (SSHMessage) q.f(str, SSHMessage.class);
        if (sSHMessage != null) {
            this.f45194a.u(sSHMessage.ipAddr, sSHMessage.port, sSHMessage.userName, sSHMessage.password);
            f0Var = this.f45195b;
            bool = Boolean.TRUE;
        } else {
            f0Var = this.f45195b;
            bool = Boolean.FALSE;
        }
        f0Var.n(bool);
    }

    public void b() {
        this.f45194a.v();
    }

    public f0<RNOperationModulePromiseData> c() {
        return this.f45194a.x();
    }

    public void d(String str) {
        f0<Boolean> f0Var;
        Boolean bool;
        SSHMessage sSHMessage = (SSHMessage) q.f(str, SSHMessage.class);
        if (sSHMessage != null) {
            this.f45194a.A(sSHMessage.isTranslate.booleanValue(), sSHMessage.message);
            f0Var = this.f45196c;
            bool = Boolean.TRUE;
        } else {
            f0Var = this.f45196c;
            bool = Boolean.FALSE;
        }
        f0Var.n(bool);
    }
}
