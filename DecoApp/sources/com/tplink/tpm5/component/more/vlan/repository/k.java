package com.tplink.tpm5.component.more.vlan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVMultiWanProfileBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.params.MultiWanInfoParam;
import com.tplink.tpm5.component.more.vlan.repository.bo.params.VlanParams;
import com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanInfoResult;
import com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanProfilesListResult;
import com.tplink.tpm5.component.more.vlan.repository.bo.results.VlanResult;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class k extends d {

    /* renamed from: i  reason: collision with root package name */
    public static final int f65805i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f65806j = 4094;

    /* renamed from: k  reason: collision with root package name */
    public static final int f65807k = 2;

    /* renamed from: l  reason: collision with root package name */
    public static final int f65808l = 4094;

    /* renamed from: m  reason: collision with root package name */
    public static final int f65809m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f65810n = 7;

    /* renamed from: o  reason: collision with root package name */
    public static final int f65811o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f65812p = 255;

    /* renamed from: q  reason: collision with root package name */
    public static final int f65813q = 1;

    /* renamed from: r  reason: collision with root package name */
    public static final int f65814r = 65535;

    /* renamed from: s  reason: collision with root package name */
    private static final String f65815s = "AdvancedV2Model";

    /* renamed from: t  reason: collision with root package name */
    private static final String f65816t = "mVlanBean";

    /* renamed from: a  reason: collision with root package name */
    private VlanBean f65817a;

    /* renamed from: b  reason: collision with root package name */
    private VlanBean f65818b;

    /* renamed from: c  reason: collision with root package name */
    private VlanBean f65819c;

    /* renamed from: d  reason: collision with root package name */
    private IPTVMultiWanInfoResult f65820d;

    /* renamed from: e  reason: collision with root package name */
    private IPTVMultiWanProfilesListResult f65821e = new IPTVMultiWanProfilesListResult();

    /* renamed from: f  reason: collision with root package name */
    private final f0<com.tplink.apps.extensions.resource.k<VlanBean>> f65822f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<IPTVMultiWanInfoResult> f65823g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<com.tplink.apps.extensions.resource.k<IPTVMultiWanProfilesListResult>> f65824h = new f0<>();

    protected k(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVMultiWanProfilesListResult E(IPTVMultiWanProfileBean iPTVMultiWanProfileBean, InternetProfileInfoBean internetProfileInfoBean) throws Exception {
        p(internetProfileInfoBean, iPTVMultiWanProfileBean);
        return this.f65821e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVMultiWanProfilesListResult F(Boolean bool) throws Exception {
        return this.f65821e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVMultiWanProfilesListResult G(List list, Throwable th2) throws Exception {
        this.f65821e.setProfileList(list);
        return this.f65821e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(IPTVMultiWanInfoResult iPTVMultiWanInfoResult) throws Exception {
        this.f65820d = iPTVMultiWanInfoResult;
        this.f65823g.n(iPTVMultiWanInfoResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVMultiWanProfilesListResult I(IPTVMultiWanProfilesListResult iPTVMultiWanProfilesListResult) throws Exception {
        this.f65821e = iPTVMultiWanProfilesListResult;
        return iPTVMultiWanProfilesListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VlanBean J(VlanResult vlanResult) throws Exception {
        this.f65817a = vlanResult.getVlan();
        this.f65818b = vlanResult.getDefaultISP();
        this.f65817a.sortPorts();
        this.f65819c = (VlanBean) a.a(this.f65817a);
        return this.f65817a.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVMultiWanProfilesListResult K(IPTVMultiWanProfileBean iPTVMultiWanProfileBean, Boolean bool) throws Exception {
        P(iPTVMultiWanProfileBean);
        return this.f65821e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VlanBean L(VlanBean vlanBean) throws Exception {
        q();
        Q(vlanBean);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VlanBean M(Boolean bool) throws Exception {
        return this.f65817a.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ VlanBean N(Throwable th2) throws Exception {
        S();
        return this.f65817a.clone();
    }

    private void P(IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        for (IPTVMultiWanProfileBean next : this.f65821e.getProfileList()) {
            if (Objects.equals(next.getProfileInfo().getProfileId(), iPTVMultiWanProfileBean.getProfileInfo().getProfileId())) {
                next.merge(iPTVMultiWanProfileBean);
                return;
            }
        }
    }

    private void Q(VlanBean vlanBean) {
        IPTVPortBean iPTVPortBean;
        IPTVPortBean.Port port;
        if (this.f65817a == null) {
            this.f65817a = new VlanBean();
        }
        if (vlanBean.getEnable() != null) {
            this.f65817a.setEnable(vlanBean.getEnable());
        }
        this.f65817a.setIspName(vlanBean.getIspName());
        this.f65817a.setId(vlanBean.getId());
        this.f65817a.setPriority(vlanBean.getPriority());
        this.f65817a.setEnableQTag(vlanBean.getEnableQTag());
        if (vlanBean.getIptvEnable() != null) {
            this.f65817a.setIptvEnable(vlanBean.getIptvEnable());
        }
        this.f65817a.setIptvMode(vlanBean.getIptvMode());
        this.f65817a.setIptvIspName(vlanBean.getIptvIspName());
        this.f65817a.setIptvVlanId(vlanBean.getIptvVlanId());
        this.f65817a.setIptvVlanPriority(vlanBean.getIptvVlanPriority());
        this.f65817a.setEnableIptvQTag(vlanBean.getEnableIptvQTag());
        if (vlanBean.getIptvWan() != null) {
            this.f65817a.setIptvWan(vlanBean.getIptvWan());
        }
        if (vlanBean.getIptvPort() != null) {
            iPTVPortBean = vlanBean.getIptvPort().clone();
            if (this.f65817a.getIptvPort() != null) {
                port = this.f65817a.getIptvPort().getUplinkPort();
                iPTVPortBean.setWanPort(this.f65817a.getIptvPort().getWanPort());
                iPTVPortBean.setMaxPort(this.f65817a.getIptvPort().getMaxPort());
            } else {
                port = null;
            }
        } else if (this.f65817a.getIptvPort() != null) {
            iPTVPortBean = new IPTVPortBean();
            iPTVPortBean.setWanPort(this.f65817a.getIptvPort().getWanPort());
            iPTVPortBean.setMaxPort(this.f65817a.getIptvPort().getMaxPort());
            iPTVPortBean.setPortMode(this.f65817a.getIptvPort().getPortMode());
            port = this.f65817a.getIptvPort().getUplinkPort();
        } else {
            return;
        }
        iPTVPortBean.setUplinkPort(port);
        this.f65817a.setIptvPort(iPTVPortBean);
    }

    private void R(InternetProfileInfoBean internetProfileInfoBean) {
        Iterator<IPTVMultiWanProfileBean> it2 = this.f65821e.getProfileList().iterator();
        while (it2.hasNext()) {
            if (Objects.equals(it2.next().getProfileInfo().getProfileId(), internetProfileInfoBean.getProfileId())) {
                it2.remove();
                return;
            }
        }
    }

    private void S() {
        VlanBean vlanBean = this.f65819c;
        if (vlanBean != null) {
            this.f65817a = vlanBean;
        }
    }

    private void p(InternetProfileInfoBean internetProfileInfoBean, IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        iPTVMultiWanProfileBean.setProfileInfo(new InternetProfileInfoBean(internetProfileInfoBean.getProfileId(), internetProfileInfoBean.getProfileName(), internetProfileInfoBean.getIspType()));
        this.f65821e.getProfileList().add(iPTVMultiWanProfileBean);
    }

    private void q() {
        VlanBean vlanBean = this.f65817a;
        if (vlanBean != null) {
            this.f65819c = vlanBean.clone();
        }
    }

    private List<IPTVMultiWanProfileBean> r() {
        ArrayList arrayList = new ArrayList();
        for (IPTVMultiWanProfileBean a10 : this.f65821e.getProfileList()) {
            arrayList.add((IPTVMultiWanProfileBean) a.a(a10));
        }
        return arrayList;
    }

    public z<VlanBean> A() {
        return postRequestForGet(r.J1, null, VlanResult.class, VlanBean.class, new g(this), (g<Throwable>) null, f65816t, this.f65822f).N1();
    }

    public VlanBean B() {
        return this.f65817a;
    }

    public LiveData<com.tplink.apps.extensions.resource.k<VlanBean>> C() {
        return this.f65822f;
    }

    public boolean D() {
        return this.mNetworkDataStoreDAO.m0(((c) this.networkContext).y());
    }

    public io.reactivex.a O(IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        return postRequestForSet(r.f56422r9, iPTVMultiWanProfileBean, Boolean.class, IPTVMultiWanProfilesListResult.class, null, (Callable) null, new a(this, iPTVMultiWanProfileBean), (o) null, (String) null, this.f65824h).t0();
    }

    public io.reactivex.a T(MultiWanInfoParam multiWanInfoParam) {
        return postRequestForSet(r.f56389o9, multiWanInfoParam, Boolean.class).t0();
    }

    public io.reactivex.a U(VlanBean vlanBean) {
        return postRequestForSet(r.K1, new VlanParams(vlanBean), Boolean.class, VlanBean.class, Boolean.TRUE, new b(this, vlanBean), new c(this), new d(this), f65816t, this.f65822f).t0();
    }

    public void V() {
        this.mNetworkDataStoreDAO.u1(((c) this.networkContext).y());
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f65815s;
    }

    public z<InternetProfileInfoBean> o(IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        return postRequestForSet(r.f56411q9, iPTVMultiWanProfileBean, InternetProfileInfoBean.class, IPTVMultiWanProfilesListResult.class, null, (Callable) null, new e(this, iPTVMultiWanProfileBean), (o) null, (String) null, this.f65824h).N1();
    }

    public io.reactivex.a s(InternetProfileInfoBean internetProfileInfoBean) {
        List<IPTVMultiWanProfileBean> r10 = r();
        R(internetProfileInfoBean);
        return postRequestForSet(r.f56433s9, internetProfileInfoBean, Boolean.class, IPTVMultiWanProfilesListResult.class, Boolean.TRUE, (Callable) null, new i(this), new j(this, r10), (String) null, this.f65824h).t0();
    }

    public void t() {
        VlanBean vlanBean = this.f65817a;
        if (!(vlanBean == null || vlanBean.getEnable() == null || !this.f65817a.getEnable().booleanValue())) {
            this.f65817a.setEnable(Boolean.FALSE);
            this.f65822f.n(com.tplink.apps.extensions.resource.k.m(this.f65817a.clone()));
        }
        A().subscribe();
    }

    public VlanBean u() {
        return this.f65818b;
    }

    public z<IPTVMultiWanInfoResult> v() {
        return postRequestForGet(r.f56378n9, null, IPTVMultiWanInfoResult.class).V(new f(this)).N1();
    }

    public LiveData<IPTVMultiWanInfoResult> w() {
        return this.f65823g;
    }

    public IPTVMultiWanInfoResult x() {
        return this.f65820d;
    }

    public z<IPTVMultiWanProfilesListResult> y() {
        return postRequestForGet(r.f56400p9, null, IPTVMultiWanProfilesListResult.class, new h(this), (g<Throwable>) null, (String) null, this.f65824h).N1();
    }

    public LiveData<com.tplink.apps.extensions.resource.k<IPTVMultiWanProfilesListResult>> z() {
        return this.f65824h;
    }
}
