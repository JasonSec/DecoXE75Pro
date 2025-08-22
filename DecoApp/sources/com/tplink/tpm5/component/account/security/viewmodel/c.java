package com.tplink.tpm5.component.account.security.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.List;
import mb.d;

public class c extends u {

    /* renamed from: g  reason: collision with root package name */
    private final f0<List<TerminalInfo>> f58953g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Integer> f58954h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final List<TerminalInfo> f58955i = new ArrayList();

    public c(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() throws Exception {
        this.f58954h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Throwable th2) throws Exception {
        this.f58954h.n(-1);
    }

    /* access modifiers changed from: protected */
    public void i() {
        super.i();
        this.f58953g.n(new ArrayList());
    }

    /* access modifiers changed from: protected */
    public void o(List<TerminalInfo> list) {
        super.o(list);
        this.f58955i.addAll(list);
        this.f58953g.n(this.f58955i);
    }

    public LiveData<Integer> s() {
        return this.f58954h;
    }

    public LiveData<List<TerminalInfo>> t() {
        return this.f58953g;
    }

    public void w(List<String> list) {
        this.f59004c.W0(list).N0(b.d()).L0(new a(this), new b(this));
    }
}
