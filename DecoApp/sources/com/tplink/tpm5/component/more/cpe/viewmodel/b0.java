package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CpeProfileListResult;
import io.reactivex.disposables.b;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class b0 extends p0 {

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f62203j = new f0<>();

    public b0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0() throws Exception {
        this.f62203j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f62203j.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public Integer D0(k<CpeInternetInfoBean> kVar) {
        if (kVar == null || kVar.c() == null || kVar.c().getCpeProfile() == null) {
            return null;
        }
        return kVar.c().getCpeProfile().getId();
    }

    /* access modifiers changed from: private */
    public Boolean E0(k<CpeInternetInfoBean> kVar) {
        return Boolean.valueOf((kVar == null || kVar.c() == null || !kVar.c().isHideIspProfileUpdate()) ? false : true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(CpeProfileListResult cpeProfileListResult) throws Exception {
        this.f62203j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(Throwable th2) throws Exception {
        this.f62203j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List y0(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((CpeProfileListResult) kVar.c()).getProfileList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(b bVar) throws Exception {
        c0();
    }

    public void C0(CpeProfileBean cpeProfileBean) {
        this.f62255e.R0(new CpeInternetInfoBean(cpeProfileBean)).R(new t(this)).L(new u(this)).L0(new v(this), new w(this));
    }

    public void n0() {
        this.f62255e.K().subscribe(new x(this), new y(this));
    }

    public void o0() {
        this.f62255e.K().subscribe();
    }

    public LiveData<List<CpeProfileBean>> p0() {
        return r0.b(this.f62255e.L(), new a0());
    }

    public LiveData<Integer> q0() {
        return r0.b(this.f62255e.G(), new s(this));
    }

    public LiveData<Boolean> r0() {
        return r0.b(this.f62255e.G(), new z(this));
    }

    public String s0() {
        return this.f62255e.P();
    }

    public String t0() {
        return this.f60585c.u().L();
    }

    public LiveData<Boolean> u() {
        return this.f62203j;
    }

    public int u0() {
        return this.f62255e.l0();
    }

    public void v0(boolean z10) {
        this.f60585c.F(Boolean.valueOf(z10));
    }
}
