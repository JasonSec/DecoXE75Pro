package com.tplink.tpm5.component.more.speedtest.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.j;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class o extends d {

    /* renamed from: j  reason: collision with root package name */
    private static final String f65257j = "SpeedTestModel";

    /* renamed from: k  reason: collision with root package name */
    private static final String f65258k = "speedTestBeanList";

    /* renamed from: a  reason: collision with root package name */
    private final List<SpeedTestBean> f65259a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final SpeedTestServerResult f65260b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<SpeedTestBean>> f65261c;

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<SpeedTestServerResult>> f65262d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f65263e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f65264f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f65265g;

    /* renamed from: h  reason: collision with root package name */
    private b f65266h;

    /* renamed from: i  reason: collision with root package name */
    private SpeedTestBean f65267i;

    protected o(c cVar) {
        super(cVar);
        SpeedTestServerResult speedTestServerResult = new SpeedTestServerResult();
        this.f65260b = speedTestServerResult;
        this.f65261c = new f0<>();
        f0<k<SpeedTestServerResult>> f0Var = new f0<>();
        this.f65262d = f0Var;
        this.f65267i = new SpeedTestBean();
        this.f65264f = true;
        this.f65263e = false;
        this.f65265g = false;
        speedTestServerResult.setAutoSelect(Boolean.TRUE);
        t();
        V();
        f0Var.n(k.m(speedTestServerResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() throws Exception {
        deleteFromDatabase(f65258k);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ g K(SpeedTestBean speedTestBean) throws Exception {
        if (EnumTMPSpeedTestStatus.IDLE != speedTestBean.getStatus()) {
            return a.w();
        }
        td.a.e("continue_speed_test", "" + speedTestBean.getStatus());
        td.a.e("continue_speed_test", "" + speedTestBean.getUploadSpeed());
        td.a.e("continue_speed_test", "" + speedTestBean.getDownloadSpeed());
        td.a.e("continue_speed_test", "" + speedTestBean.getLastSpeedTestTime());
        return a.T(new Exception("finish status"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SpeedTestBean N(SpeedTestBean speedTestBean) throws Exception {
        if (EnumTMPSpeedTestStatus.IDLE == speedTestBean.getStatus()) {
            if (!this.f65265g || !this.f65263e) {
                Y(speedTestBean);
                if (!this.f65264f) {
                    u();
                }
            } else {
                c0(speedTestBean);
            }
            Z(false);
        } else if (!this.f65263e) {
            this.f65265g = true;
        }
        td.a.e("qos_bandwidth_info", "get speed test done");
        return speedTestBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        Z(false);
        this.f65261c.n(k.a(this.f65267i, th2));
        td.a.f(th2.toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SpeedTestServerResult P(SpeedTestServerResult speedTestServerResult) throws Exception {
        this.f65260b.getServerList().clear();
        this.f65260b.getServerList().addAll(speedTestServerResult.getServerList());
        this.f65260b.setAutoSelect(speedTestServerResult.getAutoSelect());
        this.f65260b.setServerId(speedTestServerResult.getServerId());
        return speedTestServerResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(b bVar) throws Exception {
        this.f65262d.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(List list) throws Exception {
        this.f65259a.clear();
        this.f65259a.addAll(list);
        if (!this.f65259a.isEmpty()) {
            this.f65267i = this.f65259a.get(0);
        }
        this.f65261c.n(k.m(this.f65267i));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(b bVar) throws Exception {
        Z(true);
        this.f65265g = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(SpeedTestServerParams speedTestServerParams) throws Exception {
        if (speedTestServerParams != null) {
            this.f65260b.setModeType(speedTestServerParams.getModeType());
            this.f65260b.setAutoSelect(speedTestServerParams.getAutoSelect());
            this.f65260b.setServerId(speedTestServerParams.getServerId());
            this.f65260b.setSelectServerIdList(speedTestServerParams.getSelectServerIdList() != null ? speedTestServerParams.getSelectServerIdList() : new ArrayList());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        Z(false);
    }

    private void V() {
        loadListFromDatabase(f65258k, SpeedTestBean.class).p1(new l(this));
    }

    private void c0(SpeedTestBean speedTestBean) {
        boolean z10;
        if (speedTestBean.getLastSpeedTestTime() <= 0) {
            return;
        }
        if (speedTestBean.getDownloadSpeed() <= 0 && speedTestBean.getUploadSpeed() <= 0) {
            return;
        }
        if (this.f65267i == null || speedTestBean.getLastSpeedTestTime() != this.f65267i.getLastSpeedTestTime()) {
            Iterator<SpeedTestBean> it2 = this.f65259a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getLastSpeedTestTime() == speedTestBean.getLastSpeedTestTime()) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                this.f65259a.add(speedTestBean);
            }
            Collections.sort(this.f65259a);
            saveToDatabase(f65258k, this.f65259a);
            p.t().v0(speedTestBean.getUploadSpeed(), speedTestBean.getDownloadSpeed(), this.f65260b.getAutoSelect().booleanValue(), this.f65260b.getServerId() == null ? this.f65260b.getSelectServerIdList() : new ArrayList(Collections.singleton(this.f65260b.getServerId())), this.f65260b.getModeType());
        }
    }

    private SpeedTestServerParams s(SpeedTestServerParams speedTestServerParams) {
        if (speedTestServerParams != null) {
            if (!Boolean.FALSE.equals(speedTestServerParams.getAutoSelect())) {
                return speedTestServerParams;
            }
            if ((!((c) this.networkContext).U7() || (speedTestServerParams.getSelectServerIdList() != null && !speedTestServerParams.getSelectServerIdList().isEmpty())) && (((c) this.networkContext).U7() || !TextUtils.isEmpty(speedTestServerParams.getServerId()))) {
                return speedTestServerParams;
            }
        } else if (((c) this.networkContext).U7()) {
            SpeedTestServerParams speedTestServerParams2 = new SpeedTestServerParams();
            speedTestServerParams2.setModeType(this.f65260b.getModeType());
            speedTestServerParams2.setSelectServerIdList(this.f65260b.getSelectServerIdList());
            speedTestServerParams2.setAutoSelect(this.f65260b.getAutoSelect());
            if (this.f65260b.isAutoSelect() || !this.f65260b.getSelectServerIdList().isEmpty()) {
                return speedTestServerParams2;
            }
        } else if (((c) this.networkContext).W7()) {
            SpeedTestServerParams speedTestServerParams3 = new SpeedTestServerParams();
            speedTestServerParams3.setServerId(this.f65260b.getServerId());
            speedTestServerParams3.setAutoSelect(this.f65260b.getAutoSelect());
            if (this.f65260b.isAutoSelect() || !xd.b.i(this.f65260b.getServerId())) {
                return speedTestServerParams3;
            }
        }
        return null;
    }

    public LiveData<k<SpeedTestBean>> A() {
        return this.f65261c;
    }

    public z<SpeedTestServerResult> B() {
        return postRequestForGet(r.f56371n2, null, SpeedTestServerResult.class, new d(this), (ol.g<Throwable>) null, (String) null, this.f65262d).U(new e(this)).N1();
    }

    public LiveData<k<SpeedTestServerResult>> C() {
        return this.f65262d;
    }

    public j<Integer> D() {
        return this.mAppDataStoreDAO.i();
    }

    public boolean E() {
        return this.f65264f;
    }

    public boolean F() {
        return this.mAppDataStoreDAO.i0();
    }

    public boolean G() {
        return this.f65263e;
    }

    public void W(int i10) {
        this.mAppDataStoreDAO.M0(i10);
    }

    public void X(boolean z10) {
        this.f65264f = z10;
    }

    public void Y(SpeedTestBean speedTestBean) {
        this.f65267i = speedTestBean;
        X(speedTestBean.isEverTested());
    }

    public void Z(boolean z10) {
        this.f65263e = z10;
    }

    public void a0() {
        this.mAppDataStoreDAO.N1();
    }

    public a b0(SpeedTestServerParams speedTestServerParams) {
        return postRequestForSet(r.f56445u, s(speedTestServerParams), Boolean.class).t0().R(new a(this)).M(new f(this, speedTestServerParams)).O(new g(this));
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f65257j;
    }

    public void t() {
        b bVar = this.f65266h;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65266h.dispose();
            this.f65266h = null;
        }
    }

    public void u() {
        this.f65259a.clear();
        a.V(new m(this)).N0(io.reactivex.schedulers.b.d()).r0(io.reactivex.android.schedulers.a.c()).J0();
    }

    public void v() {
        if (G()) {
            t();
            this.f65266h = z().flatMapCompletable(new h()).z0(new i()).N(new j()).S(new k()).N0(io.reactivex.schedulers.b.d()).J0();
        }
    }

    public SpeedTestBean w() {
        return this.f65267i;
    }

    public SpeedTestBean x() {
        SpeedTestBean speedTestBean = this.f65267i;
        if (speedTestBean != null) {
            return speedTestBean;
        }
        if (this.f65259a.isEmpty() || !this.f65264f) {
            return null;
        }
        return this.f65259a.get(0);
    }

    public List<SpeedTestBean> y() {
        return this.f65259a;
    }

    public z<SpeedTestBean> z() {
        return postRequestForGet(r.f56434t, null, SpeedTestBean.class, new n(this), new b(this), (String) null, this.f65261c).N1();
    }
}
