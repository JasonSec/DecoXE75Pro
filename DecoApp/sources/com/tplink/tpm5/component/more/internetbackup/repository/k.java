package com.tplink.tpm5.component.more.internetbackup.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotScanBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.params.HotspotRemoveParam;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.results.HotspotInternetTestResult;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.results.HotspotInternetTestStartResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ol.g;

public class k extends d {

    /* renamed from: d  reason: collision with root package name */
    private static final int f63217d = 4;

    /* renamed from: a  reason: collision with root package name */
    private final f0<com.tplink.apps.extensions.resource.k<InternetBackupBean>> f63218a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f63219b = new SingleLiveEvent<>();

    /* renamed from: c  reason: collision with root package name */
    private InternetBackupBean f63220c = new InternetBackupBean();

    protected k(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(HotspotRemoveParam hotspotRemoveParam, b bVar) throws Exception {
        Q(hotspotRemoveParam);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(InternetBackupBean internetBackupBean, Throwable th2) throws Exception {
        this.f63219b.n(Boolean.TRUE);
        z(internetBackupBean, th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ InternetBackupBean D(Boolean bool) throws Exception {
        return this.f63220c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ InternetBackupBean E(InternetBackupBean internetBackupBean, InternetBackupBean internetBackupBean2, Throwable th2) throws Exception {
        if (!(internetBackupBean.getSpeedLimit() == null && internetBackupBean.getClientAccess() == null)) {
            this.f63219b.n(Boolean.TRUE);
        }
        this.f63220c = internetBackupBean2;
        return internetBackupBean2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int F(String str, HotspotBean hotspotBean, HotspotBean hotspotBean2) {
        String id2 = hotspotBean.getId();
        String id3 = hotspotBean2.getId();
        if (id2.equals(str)) {
            return -1;
        }
        if (id3.equals(str)) {
            return 1;
        }
        return hotspotBean.getSsid().compareToIgnoreCase(hotspotBean2.getSsid());
    }

    /* access modifiers changed from: private */
    /* renamed from: I */
    public void z(InternetBackupBean internetBackupBean, Throwable th2) {
        this.f63220c = internetBackupBean;
        this.f63218a.n(com.tplink.apps.extensions.resource.k.a(internetBackupBean, th2));
    }

    private void K(List<HotspotBean> list, String str) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new j(str));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: M */
    public void w(HotspotBean hotspotBean, HotspotBean hotspotBean2) {
        HotspotBean hotspotBean3;
        if (this.f63220c == null) {
            this.f63220c = new InternetBackupBean();
        }
        List hotspotList = this.f63220c.getHotspotList();
        if (hotspotList == null) {
            hotspotList = new ArrayList();
        }
        Iterator it2 = hotspotList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                hotspotBean3 = null;
                break;
            }
            hotspotBean3 = (HotspotBean) it2.next();
            if (hotspotBean.getSsid().equals(hotspotBean3.getSsid())) {
                break;
            }
        }
        if (hotspotBean3 != null) {
            hotspotList.remove(hotspotBean3);
        }
        hotspotList.add(new HotspotBean(hotspotBean2.getId(), hotspotBean.getSsid(), hotspotBean.getPassword()));
        this.f63220c.setHotspotList(hotspotList);
        K(this.f63220c.getHotspotList(), this.f63220c.getConnectedHotspot());
        this.f63218a.n(com.tplink.apps.extensions.resource.k.m(this.f63220c));
    }

    private void N(ClientAccessBean clientAccessBean) {
        ClientAccessBean clientAccess = this.f63220c.getClientAccess();
        if (clientAccess == null) {
            clientAccess = new ClientAccessBean("all", (List<String>) null, (List<String>) null, (List<String>) null);
        }
        clientAccess.setType(clientAccessBean.getType());
        if (clientAccessBean.getClientList() != null) {
            clientAccess.setClientList(clientAccessBean.getClientList());
        }
        this.f63220c.setClientAccess(clientAccess);
    }

    /* access modifiers changed from: private */
    /* renamed from: O */
    public InternetBackupBean C(InternetBackupBean internetBackupBean) {
        if (this.f63220c == null) {
            this.f63220c = new InternetBackupBean();
        }
        if (internetBackupBean.isEnable() != null) {
            this.f63220c.setEnable(internetBackupBean.isEnable());
            this.f63220c.setConnectedHotspot("");
        }
        if (internetBackupBean.getConnectedHotspot() != null) {
            this.f63220c.setConnectedHotspot(internetBackupBean.getConnectedHotspot());
            K(this.f63220c.getHotspotList(), this.f63220c.getConnectedHotspot());
        }
        if (internetBackupBean.getSpeedLimit() != null) {
            R(internetBackupBean.getSpeedLimit());
        }
        if (internetBackupBean.getClientAccess() != null) {
            N(internetBackupBean.getClientAccess());
        }
        this.f63218a.n(com.tplink.apps.extensions.resource.k.m(this.f63220c));
        return this.f63220c;
    }

    private void P(HotspotBean hotspotBean) {
        if (this.f63220c == null) {
            this.f63220c = new InternetBackupBean();
        }
        List<HotspotBean> hotspotList = this.f63220c.getHotspotList();
        if (hotspotList == null) {
            hotspotList = new ArrayList<>();
        }
        HotspotBean hotspotBean2 = null;
        HotspotBean hotspotBean3 = null;
        for (HotspotBean hotspotBean4 : hotspotList) {
            if (hotspotBean4.getId().equals(hotspotBean.getId())) {
                hotspotBean3 = hotspotBean4;
            } else if (hotspotBean4.getSsid().equals(hotspotBean.getSsid())) {
                hotspotBean2 = hotspotBean4;
            }
        }
        if (hotspotBean2 != null) {
            hotspotList.remove(hotspotBean2);
            if (hotspotBean2.getId().equals(this.f63220c.getConnectedHotspot())) {
                this.f63220c.setConnectedHotspot("");
            }
        }
        if (hotspotBean3 != null) {
            hotspotBean3.setSsid(hotspotBean.getSsid());
            hotspotBean3.setPassword(hotspotBean.getPassword());
            if (hotspotBean3.getId().equals(this.f63220c.getConnectedHotspot())) {
                this.f63220c.setConnectedHotspot("");
            }
        }
        this.f63220c.setHotspotList(hotspotList);
        K(this.f63220c.getHotspotList(), this.f63220c.getConnectedHotspot());
        this.f63218a.n(com.tplink.apps.extensions.resource.k.m(this.f63220c));
    }

    private void Q(HotspotRemoveParam hotspotRemoveParam) {
        if (this.f63220c == null) {
            this.f63220c = new InternetBackupBean();
        }
        List hotspotList = this.f63220c.getHotspotList();
        if (hotspotList == null) {
            hotspotList = new ArrayList();
        }
        Iterator it2 = hotspotList.iterator();
        while (it2.hasNext()) {
            if (hotspotRemoveParam.getHotspotList().contains(((HotspotBean) it2.next()).getId())) {
                it2.remove();
            }
        }
        this.f63220c.setHotspotList(hotspotList);
        if (hotspotRemoveParam.getHotspotList().contains(this.f63220c.getConnectedHotspot())) {
            this.f63220c.setConnectedHotspot("");
        }
        this.f63218a.n(com.tplink.apps.extensions.resource.k.m(this.f63220c));
    }

    private void R(SpeedLimitInfoBean speedLimitInfoBean) {
        SpeedLimitInfoBean speedLimit = this.f63220c.getSpeedLimit();
        if (speedLimit == null) {
            speedLimit = new SpeedLimitInfoBean();
        }
        speedLimit.setEnable(speedLimitInfoBean.isEnable());
        if (speedLimitInfoBean.getDownload() != null) {
            speedLimit.setDownload(speedLimitInfoBean.getDownload());
        }
        if (speedLimitInfoBean.getUpload() != null) {
            speedLimit.setUpload(speedLimitInfoBean.getUpload());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ InternetBackupBean x(InternetBackupBean internetBackupBean) throws Exception {
        this.f63220c = internetBackupBean;
        K(internetBackupBean.getHotspotList(), this.f63220c.getConnectedHotspot());
        return this.f63220c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(HotspotBean hotspotBean, b bVar) throws Exception {
        P(hotspotBean);
    }

    public z<HotspotBean> G(HotspotBean hotspotBean) {
        return postRequestForSet(r.L8, hotspotBean, HotspotBean.class).U(new e(this, hotspotBean)).S(new f(this, (InternetBackupBean) a.a(this.f63220c))).N1();
    }

    public io.reactivex.a H(HotspotRemoveParam hotspotRemoveParam) {
        return postRequestForSet(r.M8, hotspotRemoveParam, Boolean.class).U(new g(this, hotspotRemoveParam)).S(new h(this, (InternetBackupBean) a.a(this.f63220c))).t0();
    }

    public io.reactivex.a J(InternetBackupBean internetBackupBean) {
        return postRequestForSet(r.G8, internetBackupBean, Boolean.class, InternetBackupBean.class, Boolean.TRUE, new a(this, internetBackupBean), new b(this), new c(this, internetBackupBean, (InternetBackupBean) a.a(this.f63220c)), (String) null, this.f63218a).t0();
    }

    public z<HotspotInternetTestStartResult> L(HotspotBean hotspotBean) {
        return postRequestForSet(r.J8, hotspotBean, HotspotInternetTestStartResult.class).N1();
    }

    public z<HotspotBean> o(HotspotBean hotspotBean) {
        return postRequestForSet(r.I8, hotspotBean, HotspotBean.class).V(new i(this, hotspotBean)).N1();
    }

    public z<HotspotInternetTestResult> p() {
        return postRequestForGet(r.K8, null, HotspotInternetTestResult.class).N1();
    }

    public z<HotspotScanBean> q() {
        return postRequestForGet(r.H8, null, HotspotScanBean.class).N1();
    }

    public LiveData<com.tplink.apps.extensions.resource.k<InternetBackupBean>> r() {
        return this.f63218a;
    }

    public z<InternetBackupBean> s() {
        return postRequestForGet(r.F8, null, InternetBackupBean.class, new d(this), (g<Throwable>) null, (String) null, this.f63218a).N1();
    }

    public int t() {
        InternetBackupBean internetBackupBean = this.f63220c;
        if (internetBackupBean == null || internetBackupBean.getHotspotCountMax() == null) {
            return 4;
        }
        return this.f63220c.getHotspotCountMax().intValue();
    }

    public LiveData<Boolean> u() {
        return this.f63219b;
    }

    public boolean v() {
        if (this.f63218a.f() == null || this.f63218a.f().c() == null) {
            return false;
        }
        return Boolean.TRUE.equals(((InternetBackupBean) this.f63218a.f().c()).isEnable());
    }
}
