package com.tplink.tpm5.component.account.security.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mb.d;

public class y0 extends u {

    /* renamed from: g  reason: collision with root package name */
    private final f0<List<TerminalInfo>> f59027g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Integer> f59028h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final List<TerminalInfo> f59029i = new ArrayList();

    public y0(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(String str) throws Exception {
        Iterator<TerminalInfo> it2 = this.f59029i.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().getTerminalUUID().equals(str)) {
                    it2.remove();
                    break;
                }
            } else {
                break;
            }
        }
        this.f59028h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Throwable th2) throws Exception {
        this.f59027g.n(this.f59029i);
        this.f59028h.n(-1);
    }

    /* access modifiers changed from: protected */
    public void i() {
        super.i();
        this.f59027g.n(new ArrayList());
    }

    /* access modifiers changed from: protected */
    public void o(List<TerminalInfo> list) {
        super.o(list);
        this.f59029i.addAll(list);
        this.f59027g.n(this.f59029i);
    }

    public LiveData<Integer> s() {
        return this.f59028h;
    }

    public LiveData<List<TerminalInfo>> t() {
        return this.f59027g;
    }

    public void w(String str, List<String> list) {
        this.f59004c.W0(list).N0(b.d()).L0(new w0(this, str), new x0(this));
    }
}
