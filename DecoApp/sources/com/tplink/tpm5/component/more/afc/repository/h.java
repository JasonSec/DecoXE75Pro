package com.tplink.tpm5.component.more.afc.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.nbu.bean.routerserver.afc.AfcCountryBean;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.afc.repository.bo.params.AfcDevicesParams;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import zf.a;

public class h extends d {

    /* renamed from: g  reason: collision with root package name */
    private static final String f61094g = "AfcModel";

    /* renamed from: h  reason: collision with root package name */
    private static final String f61095h = "AFC_SETTING";

    /* renamed from: i  reason: collision with root package name */
    public static final int f61096i = -1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f61097j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static final int f61098k = 1;

    /* renamed from: a  reason: collision with root package name */
    private final f0<AfcSettingBean> f61099a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private AfcSettingBean f61100b = new AfcSettingBean();

    /* renamed from: c  reason: collision with root package name */
    private AfcCountryBean f61101c = null;

    /* renamed from: d  reason: collision with root package name */
    private int f61102d = 0;

    /* renamed from: e  reason: collision with root package name */
    private boolean f61103e = false;

    /* renamed from: f  reason: collision with root package name */
    private final a f61104f = new a();

    protected h(c cVar) {
        super(cVar);
        this.mNetworkDataStoreDAO.b0(((c) this.networkContext).z()).doOnNext(new a(this)).subscribeOn(b.d()).subscribe();
        loadFromDatabase(f61095h, AfcSettingBean.class).p1(new b(this));
    }

    private void D() {
        this.mNetworkDataStoreDAO.w1(((c) this.networkContext).z(), rd.b.a().z(this.f61104f));
    }

    private void G(AfcSettingBean afcSettingBean) {
        if (((c) this.networkContext).k9() && r() && afcSettingBean.isAfcAllEffect()) {
            this.f61104f.e(true);
            D();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(AfcSettingBean afcSettingBean) throws Exception {
        this.f61100b = afcSettingBean;
        G(afcSettingBean);
        this.f61099a.n(this.f61100b);
        saveToDatabase(f61095h, this.f61100b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AfcSettingBean u(Throwable th2) throws Exception {
        this.f61099a.n(this.f61100b);
        return this.f61100b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(String str) throws Exception {
        a aVar = (a) rd.b.a().n(str, a.class);
        if (aVar != null) {
            this.f61104f.d(aVar.a());
            this.f61104f.e(aVar.b());
            this.f61104f.f(aVar.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(AfcSettingBean afcSettingBean) throws Exception {
        this.f61100b = afcSettingBean;
        this.f61099a.n(afcSettingBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Boolean bool) throws Exception {
        saveToDatabase(f61095h, this.f61100b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(boolean z10, io.reactivex.disposables.b bVar) throws Exception {
        this.f61100b.setEnable(z10);
        if (Boolean.FALSE.equals(Boolean.valueOf(z10))) {
            this.f61099a.n(this.f61100b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(boolean z10, Throwable th2) throws Exception {
        this.f61100b.setEnable(!z10);
        this.f61099a.n(this.f61100b);
    }

    public void A() {
        AfcSettingBean afcSettingBean = this.f61100b;
        if (!(afcSettingBean == null || afcSettingBean.getAfcDevices() == null)) {
            this.f61100b.setEnable(true);
            for (AfcDeviceInfoBean afcState : this.f61100b.getAfcDevices()) {
                afcState.setAfcState(1001);
            }
        }
        this.f61099a.n(this.f61100b);
    }

    public io.reactivex.a B(boolean z10) {
        return postRequestForSet(r.H6, new AfcSettingBean(Boolean.valueOf(z10)), Boolean.class).V(new c(this)).U(new d(this, z10)).S(new e(this, z10)).t0();
    }

    public void C() {
        this.f61104f.f(true);
        D();
    }

    public io.reactivex.a E(List<String> list) {
        this.f61102d++;
        return postRequestForSet(r.I6, list != null ? new AfcDevicesParams(list) : null, Boolean.class).t0();
    }

    public void F(boolean z10) {
        a aVar;
        int i10 = 1;
        this.f61103e = true;
        if (z10) {
            aVar = this.f61104f;
            i10 = -1;
        } else {
            aVar = this.f61104f;
        }
        aVar.d(i10);
        D();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f61094g;
    }

    public z<AfcSettingBean> l() {
        return postRequestForGet(r.G6, null, AfcSettingBean.class).V(new f(this)).W0(new g(this)).N1();
    }

    public LiveData<AfcSettingBean> m() {
        return this.f61099a;
    }

    public int n() {
        if (this.f61104f.a() >= 0) {
            return this.f61104f.a();
        }
        if (this.f61103e || !this.f61104f.b()) {
            return -1;
        }
        this.f61104f.e(false);
        D();
        return 1;
    }

    public int o() {
        return this.f61102d;
    }

    public String p() {
        return this.f61100b.getSyncInfo() != null ? this.f61100b.getSyncInfo().getSyncStatus() : "";
    }

    public boolean q(Integer num) {
        return num == null ? this.f61102d > 0 : this.f61102d > num.intValue();
    }

    public boolean r() {
        if (this.f61101c == null) {
            this.f61101c = AppDataStoreDAO.A().h(Collections.singletonList(Locale.US.getCountry()));
        }
        if (this.f61101c == null || ((c) this.networkContext).g().d() == null) {
            return false;
        }
        return this.f61101c.getSupportCountries().contains(((c) this.networkContext).g().d().getCountryCode());
    }

    public boolean s() {
        return this.f61104f.c();
    }
}
