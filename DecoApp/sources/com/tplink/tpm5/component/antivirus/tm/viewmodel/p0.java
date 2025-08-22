package com.tplink.tpm5.component.antivirus.tm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.HistoryInfoBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.HistoryListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.w;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class p0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final w f60074e = ((w) t.a(this.f60585c, w.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f60075f = new f0<>();

    public p0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private List<String> h(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(b bVar) throws Exception {
        this.f60075f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(String str) throws Exception {
        this.f60075f.n(0);
        p.t().S(str, l() ? "homecare_advanced" : "tm");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f60075f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f60075f.n(1);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List p(HistoryListResult historyListResult) {
        ArrayList arrayList = new ArrayList();
        for (HistoryInfoBean next : historyListResult.getHistoryList()) {
            if (next.getType() == EnumTMPSecurityHistoryItemType.BLOCK) {
                arrayList.add(next.getBlockedHost());
            }
        }
        return arrayList;
    }

    public void g(String str) {
        if (str.startsWith("http://")) {
            str = str.replaceFirst("http://", "");
        }
        if (str.startsWith("https://")) {
            str = str.replaceFirst("https://", "");
        }
        if (this.f60074e.C(str)) {
            this.f60075f.q(Integer.valueOf(s.a.J0));
        } else {
            this.f60074e.A(h(str)).R(new m0(this)).L0(new n0(this, str), new o0(this));
        }
    }

    public LiveData<List<String>> i() {
        return r0.b(this.f60074e.H(), new l0());
    }

    public int j() {
        return this.f60074e.T();
    }

    public LiveData<Integer> k() {
        return this.f60075f;
    }

    public boolean l() {
        return this.f60585c.s4();
    }
}
