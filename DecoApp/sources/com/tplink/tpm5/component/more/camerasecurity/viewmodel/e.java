package com.tplink.tpm5.component.more.camerasecurity.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.BlockPeriodBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.LocalOnlyModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.params.BlockPeriodParams;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import io.reactivex.disposables.b;
import java.sql.Timestamp;
import java.util.List;
import jk.a;

public class e extends h {

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f61798e = new SingleLiveEvent2<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<Void> f61799f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final g f61800g = ((g) t.a(this.f60585c, g.class));

    /* renamed from: h  reason: collision with root package name */
    private final k0 f61801h = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: i  reason: collision with root package name */
    private b f61802i = null;

    public e(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private void g() {
        b bVar = this.f61802i;
        if (bVar != null) {
            bVar.dispose();
            this.f61802i = null;
        }
        this.f61802i = this.f61800g.k(10).J0();
    }

    private int q() {
        return (a.W(new Timestamp(System.currentTimeMillis())) * 60) + a.d0(new Timestamp(System.currentTimeMillis()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        this.f61798e.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(boolean z10) throws Exception {
        this.f61798e.n(0);
        g();
        p.t().Y1(z10, true);
        p.t().p("camera_security");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(boolean z10, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61798e.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61798e.n(1);
        }
        p.t().Y1(z10, false);
    }

    /* access modifiers changed from: private */
    public void w() {
        this.f61799f.n(null);
        if (r() && this.f61800g.r().f() != null && this.f61800g.r().f().c() != null) {
            p.t().b2((CameraSecurityBean) this.f61800g.r().f().c());
        }
    }

    public List<ClientBean> h() {
        return this.f61801h.d0();
    }

    public void i() {
        this.f61800g.o(new BlockPeriodParams(Integer.valueOf(q()))).subscribe();
    }

    public LiveData<k<BlockPeriodBean>> j() {
        return this.f61800g.n();
    }

    public void k() {
        this.f61800g.s().doFinally(new d(this)).subscribe();
    }

    public LiveData<k<CameraSecurityBean>> l() {
        return this.f61800g.r();
    }

    public LiveData<Integer> m() {
        return this.f61798e;
    }

    public GenericDevice n() {
        return this.f60585c.j();
    }

    public LiveData<Void> o() {
        return this.f61799f;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        b bVar = this.f61802i;
        if (bVar != null) {
            bVar.dispose();
            this.f61802i = null;
        }
    }

    public int p() {
        return a.Q(new Timestamp(System.currentTimeMillis()));
    }

    public boolean r() {
        return this.f61800g.B();
    }

    public void v(boolean z10) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        LocalOnlyModeBean localOnlyModeBean = new LocalOnlyModeBean();
        localOnlyModeBean.setEnable(Boolean.valueOf(z10));
        cameraSecurityBean.setLocalOnlyMode(localOnlyModeBean);
        this.f61800g.J(cameraSecurityBean).R(new a(this)).L0(new b(this, z10), new c(this, z10));
    }
}
