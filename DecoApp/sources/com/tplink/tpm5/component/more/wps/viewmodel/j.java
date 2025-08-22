package com.tplink.tpm5.component.more.wps.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSBean;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoListBean;
import com.tplink.tpm5.component.more.wps.repository.k;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class j extends h {

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f72156e = new SingleLiveEvent<>();

    /* renamed from: f  reason: collision with root package name */
    private final d0<WirelessHostBean> f72157f;

    /* renamed from: g  reason: collision with root package name */
    private final k f72158g;

    /* renamed from: h  reason: collision with root package name */
    private final c0 f72159h;

    /* renamed from: i  reason: collision with root package name */
    private final MeshWirelessRepository f72160i;

    /* renamed from: j  reason: collision with root package name */
    private b f72161j;

    /* renamed from: k  reason: collision with root package name */
    private b f72162k;

    public j(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<WirelessHostBean> d0Var = new d0<>();
        this.f72157f = d0Var;
        this.f72158g = (k) t.a(this.f60585c, k.class);
        this.f72159h = (c0) t.a(this.f60585c, c0.class);
        MeshWirelessRepository meshWirelessRepository = (MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class);
        this.f72160i = meshWirelessRepository;
        I();
        d0Var.r(meshWirelessRepository.m0(), new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Long l10) throws Exception {
        this.f72156e.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        p.t().e2(false);
        this.f72162k = z.timer(500, TimeUnit.MILLISECONDS).subscribe(new a(this));
        J().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 C(List list) throws Exception {
        return u() ? z.just(1) : z.error((Throwable) new Exception("finish status"));
    }

    private z<Integer> J() {
        return this.f72158g.w().flatMap(new d(this)).repeatWhen(new e());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r2) {
        /*
            r1 = this;
            if (r2 != 0) goto L_0x0003
            return
        L_0x0003:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn2G4()
            if (r0 == 0) goto L_0x001c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x001c
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r2.getBandOn2G4()
        L_0x0017:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r2 = r2.getHost()
            goto L_0x005c
        L_0x001c:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn5G1()
            if (r0 == 0) goto L_0x0031
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x0031
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r2.getBandOn5G1()
            goto L_0x0017
        L_0x0031:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn5G2()
            if (r0 == 0) goto L_0x0046
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x0046
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r2.getBandOn5G2()
            goto L_0x0017
        L_0x0046:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn60G()
            if (r0 == 0) goto L_0x005b
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r2.getBandOn60G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r0.getHost()
            if (r0 == 0) goto L_0x005b
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r2.getBandOn60G()
            goto L_0x0017
        L_0x005b:
            r2 = 0
        L_0x005c:
            if (r2 == 0) goto L_0x0063
            androidx.lifecycle.d0<com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean> r0 = r1.f72157f
            r0.q(r2)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wps.viewmodel.j.o(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 x(List list) throws Exception {
        return J();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Long l10) throws Exception {
        this.f72156e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        p.t().e2(true);
        this.f72162k = z.timer(500, TimeUnit.MILLISECONDS).subscribe(new c(this));
        J().subscribe();
    }

    public void F() {
        this.f72158g.O();
    }

    public void G(boolean z10) {
        this.f72158g.R(z10).J0();
    }

    public void H(WPSBean wPSBean) {
        b bVar = this.f72161j;
        Boolean bool = null;
        if (bVar != null && !bVar.isDisposed()) {
            this.f72161j.dispose();
            this.f72161j = null;
        }
        if (v()) {
            bool = Boolean.TRUE;
        }
        this.f72161j = this.f72158g.S(wPSBean, bool).M(new g(this)).O(new h(this)).J0();
    }

    public void I() {
        this.f72158g.W();
    }

    public void l() {
        this.f72158g.q();
    }

    public LiveData<Boolean> m() {
        return this.f72156e;
    }

    public void n() {
        this.f72161j = this.f72159h.L().flatMap(new f(this)).subscribe();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f72161j;
        if (bVar != null && !bVar.isDisposed()) {
            this.f72161j.dispose();
            this.f72161j = null;
        }
        b bVar2 = this.f72162k;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f72162k.dispose();
            this.f72162k = null;
        }
    }

    public LiveData<WirelessHostBean> p() {
        return this.f72157f;
    }

    public void q() {
        this.f72160i.n0().subscribe();
    }

    public LiveData<WPSInfoListBean> r() {
        return this.f72158g.y();
    }

    public LiveData<com.tplink.apps.extensions.resource.k<Integer>> s() {
        return this.f72158g.z();
    }

    public boolean t() {
        if (this.f72158g.x() == null) {
            return false;
        }
        int size = this.f72158g.x().size();
        return size == 0 || size != ((c) this.f72158g.getNetworkContext()).v0();
    }

    public boolean u() {
        return this.f72158g.B();
    }

    public boolean v() {
        return this.f60585c.X8(2);
    }

    public boolean w() {
        return this.f60585c.V8();
    }
}
