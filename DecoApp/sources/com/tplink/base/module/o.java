package com.tplink.base.module;

import androidx.lifecycle.f0;
import com.tplink.base.entity.operator.RNOperationModulePromiseData;
import com.tplink.base.entity.operator.TelnetMessage;
import com.tplink.base.util.operator.c;
import com.tplink.base.util.q;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private c f45220a = c.s();

    /* renamed from: b  reason: collision with root package name */
    public f0<Boolean> f45221b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    public f0<Boolean> f45222c = new f0<>();

    public void a(String str) {
        f0<Boolean> f0Var;
        Boolean bool;
        TelnetMessage telnetMessage = (TelnetMessage) q.f(str, TelnetMessage.class);
        if (telnetMessage != null) {
            this.f45220a.q(telnetMessage.getIpAddr(), telnetMessage.getPort());
            f0Var = this.f45221b;
            bool = Boolean.TRUE;
        } else {
            f0Var = this.f45221b;
            bool = Boolean.FALSE;
        }
        f0Var.n(bool);
    }

    public void b() {
        this.f45220a.r();
    }

    public f0<RNOperationModulePromiseData> c() {
        return this.f45220a.t();
    }

    public void d(String str) {
        f0<Boolean> f0Var;
        Boolean bool;
        TelnetMessage telnetMessage = (TelnetMessage) q.f(str, TelnetMessage.class);
        if (telnetMessage != null) {
            this.f45220a.w(telnetMessage.getIsTranslate().booleanValue(), telnetMessage.getMessage());
            f0Var = this.f45222c;
            bool = Boolean.TRUE;
        } else {
            f0Var = this.f45222c;
            bool = Boolean.FALSE;
        }
        f0Var.n(bool);
    }
}
