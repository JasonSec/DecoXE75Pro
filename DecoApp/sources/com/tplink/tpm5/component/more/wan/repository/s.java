package com.tplink.tpm5.component.more.wan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.CellularWanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv4Params;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv6Params;
import com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanInfoResult;
import com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanProfilesListResult;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanInternetStatusResult;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;
import rd.b;

public class s extends d {

    /* renamed from: p  reason: collision with root package name */
    private static final String f70474p = "WanModel";

    /* renamed from: q  reason: collision with root package name */
    private static final String f70475q = "mIPv4InfoBean";

    /* renamed from: r  reason: collision with root package name */
    private static final String f70476r = "mIPv6InfoBean";

    /* renamed from: s  reason: collision with root package name */
    private static final String f70477s = "mWanIspBean";

    /* renamed from: t  reason: collision with root package name */
    private static final String f70478t = "mCellularWanBean";

    /* renamed from: a  reason: collision with root package name */
    private IPv4InfoBean f70479a;

    /* renamed from: b  reason: collision with root package name */
    private IPv4InfoBean f70480b;

    /* renamed from: c  reason: collision with root package name */
    private IPv6InfoBean f70481c;

    /* renamed from: d  reason: collision with root package name */
    private IPv6InfoBean f70482d;

    /* renamed from: e  reason: collision with root package name */
    private WanIspResult f70483e;

    /* renamed from: f  reason: collision with root package name */
    private CellularWanBean f70484f;

    /* renamed from: g  reason: collision with root package name */
    private WanInternetStatusResult f70485g;

    /* renamed from: h  reason: collision with root package name */
    private MultiWanInfoResult f70486h = new MultiWanInfoResult();

    /* renamed from: i  reason: collision with root package name */
    private MultiWanProfilesListResult f70487i = new MultiWanProfilesListResult();

    /* renamed from: j  reason: collision with root package name */
    private final f0<k<WanIspResult>> f70488j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<k<CellularWanBean>> f70489k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<k<IPv4InfoBean>> f70490l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<k<IPv6InfoBean>> f70491m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<MultiWanInfoResult> f70492n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<k<MultiWanProfilesListResult>> f70493o = new f0<>();

    protected s(c cVar) {
        super(cVar);
    }

    private a A0(WanIPv4Params wanIPv4Params) {
        return postRequestForSet(r.f56311i, wanIPv4Params, Boolean.class, IPv4InfoBean.class, Boolean.TRUE, (Callable) null, new n(this), new o(this), f70475q, this.f70490l).t0();
    }

    private void H0(WanIspResult wanIspResult) {
        if (wanIspResult != null) {
            if (wanIspResult.getIsp() != null) {
                this.f70483e.setIsp(wanIspResult.getIsp());
            }
            if (wanIspResult.getVlan() != null) {
                R0(wanIspResult.getVlan());
            }
            if (wanIspResult.getIpv4() != null) {
                M0(wanIspResult.getIpv4());
            }
            if (wanIspResult.getIpv6() != null) {
                O0(wanIspResult.getIpv6());
            }
        }
    }

    private void J0(IPv4WanBean iPv4WanBean) {
        IPv4InfoBean iPv4InfoBean = this.f70479a;
        if (iPv4InfoBean != null) {
            iPv4InfoBean.setIPv4WanBean(iPv4WanBean);
        }
    }

    private void K0(boolean z10, IPv6WanBean iPv6WanBean, IPv6LanBean iPv6LanBean) {
        IPv6InfoBean iPv6InfoBean = this.f70481c;
        if (iPv6InfoBean != null) {
            iPv6InfoBean.setEnable(z10);
            if (z10 && iPv6WanBean != null) {
                this.f70481c.setIPv6WanBean(iPv6WanBean);
            }
            if (z10 && iPv6LanBean != null && ((c) this.networkContext).a9()) {
                this.f70481c.setIPv6LanBean(iPv6LanBean);
            }
        }
    }

    private void L0(InternetProfileInfoBean internetProfileInfoBean) {
        for (MultiWanProfileBean next : this.f70487i.getProfileList()) {
            if (Objects.equals(internetProfileInfoBean.getProfileId(), next.getProfileInfo().getProfileId())) {
                this.f70486h.setWanInfo(next);
                return;
            }
        }
    }

    private void M0(WanIPv4Result wanIPv4Result) {
        if (this.f70483e.getIpv4() == null) {
            this.f70483e.setIpv4(wanIPv4Result);
        } else if (wanIPv4Result.getIPv4WanBean() == null) {
        } else {
            if (this.f70483e.getIpv4().getIPv4WanBean() == null) {
                this.f70483e.getIpv4().setIPv4WanBean(wanIPv4Result.getIPv4WanBean());
            } else {
                N0(wanIPv4Result.getIPv4WanBean());
            }
        }
    }

    private void N0(IPv4WanBean iPv4WanBean) {
        if (iPv4WanBean.getEnablePing() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setEnablePing(iPv4WanBean.getEnablePing());
        }
        if (iPv4WanBean.getAftrType() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setAftrType(iPv4WanBean.getAftrType());
        }
        if (iPv4WanBean.getAftrName() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setAftrName(iPv4WanBean.getAftrName());
        }
        if (iPv4WanBean.getEnableAutoDNS() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setEnableAutoDNS(iPv4WanBean.getEnableAutoDNS());
        }
        if (iPv4WanBean.getMtuSize() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setMtuSize(iPv4WanBean.getMtuSize());
        }
        if (iPv4WanBean.getSupportMtuSize() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setSupportMtuSize(iPv4WanBean.getSupportMtuSize());
        }
        if (iPv4WanBean.getWanConnectType() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setWanConnectType(iPv4WanBean.getWanConnectType());
        }
        if (iPv4WanBean.getSecondaryConnection() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setSecondaryConnection(iPv4WanBean.getSecondaryConnection());
        }
        if (iPv4WanBean.getConnectionInfo() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setConnectionInfo(iPv4WanBean.getConnectionInfo());
        }
        if (iPv4WanBean.getUserInfoBean() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setUserInfoBean(iPv4WanBean.getUserInfoBean());
        }
        if (iPv4WanBean.getIpInfoBean() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setIpInfoBean(iPv4WanBean.getIpInfoBean());
        }
        if (iPv4WanBean.getIpInfoBean1() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setIpInfoBean1(iPv4WanBean.getIpInfoBean1());
        }
        if (iPv4WanBean.getIpInfoBean2() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setIpInfoBean2(iPv4WanBean.getIpInfoBean2());
        }
        if (iPv4WanBean.getServiceInfoBean() != null) {
            this.f70483e.getIpv4().getIPv4WanBean().setServiceInfoBean(iPv4WanBean.getServiceInfoBean());
        }
    }

    private void O0(WanIPv6Result wanIPv6Result) {
        if (this.f70483e.getIpv6() == null) {
            this.f70483e.setIpv6(wanIPv6Result);
            return;
        }
        this.f70483e.getIpv6().setEnableIPv6(wanIPv6Result.isEnableIPv6());
        if (wanIPv6Result.getIPv6WanBean() != null) {
            if (this.f70483e.getIpv6().getIPv6WanBean() == null) {
                this.f70483e.getIpv6().setIPv6WanBean(wanIPv6Result.getIPv6WanBean());
            } else {
                Q0(wanIPv6Result.getIPv6WanBean());
            }
        }
        if (wanIPv6Result.getIPv6LanBean() == null) {
            return;
        }
        if (this.f70483e.getIpv6().getIPv6LanBean() == null) {
            this.f70483e.getIpv6().setIPv6LanBean(wanIPv6Result.getIPv6LanBean());
        } else {
            P0(wanIPv6Result.getIPv6LanBean());
        }
    }

    private void P0(IPv6LanBean iPv6LanBean) {
        if (iPv6LanBean.getAssignedType() != null) {
            this.f70483e.getIpv6().getIPv6LanBean().setAssignedType(iPv6LanBean.getAssignedType());
        }
        if (iPv6LanBean.getIp() != null) {
            this.f70483e.getIpv6().getIPv6LanBean().setIp(iPv6LanBean.getIp());
        }
        if (iPv6LanBean.getPrefix() != null) {
            this.f70483e.getIpv6().getIPv6LanBean().setPrefix(iPv6LanBean.getPrefix());
        }
    }

    private void Q0(IPv6WanBean iPv6WanBean) {
        if (iPv6WanBean.getEnableAutoDNS() != null) {
            this.f70483e.getIpv6().getIPv6WanBean().setEnableAutoDNS(iPv6WanBean.getEnableAutoDNS());
        }
        if (iPv6WanBean.getEnablePrefixDelegation() != null) {
            this.f70483e.getIpv6().getIPv6WanBean().setEnablePrefixDelegation(iPv6WanBean.getEnablePrefixDelegation());
        }
        if (iPv6WanBean.getEnableShareIPv4UserInfo() != null) {
            this.f70483e.getIpv6().getIPv6WanBean().setEnableShareIPv4UserInfo(iPv6WanBean.getEnableShareIPv4UserInfo());
        }
        if (iPv6WanBean.getAddressType() != null) {
            this.f70483e.getIpv6().getIPv6WanBean().setAddressType(iPv6WanBean.getAddressType());
        }
        if (iPv6WanBean.getWanConnectType() != null) {
            this.f70483e.getIpv6().getIPv6WanBean().setWanConnectType(iPv6WanBean.getWanConnectType());
        }
        if (iPv6WanBean.getUserInfoBean() != null) {
            this.f70483e.getIpv6().getIPv6WanBean().setUserInfoBean(iPv6WanBean.getUserInfoBean());
        }
        if (iPv6WanBean.getIpInfoBean() != null) {
            this.f70483e.getIpv6().getIPv6WanBean().setIpInfoBean(iPv6WanBean.getIpInfoBean());
        }
    }

    private void R0(VlanBean vlanBean) {
        if (this.f70483e.getVlan() == null) {
            this.f70483e.setVlan(vlanBean);
            return;
        }
        if (vlanBean.getEnable() != null) {
            this.f70483e.getVlan().setEnable(vlanBean.getEnable());
        }
        if (vlanBean.getId() != null) {
            this.f70483e.getVlan().setId(vlanBean.getId());
        }
        if (vlanBean.getPriority() != null) {
            this.f70483e.getVlan().setPriority(vlanBean.getPriority());
        }
        if (vlanBean.getIspName() != null) {
            this.f70483e.getVlan().setIspName(vlanBean.getIspName());
        }
        if (vlanBean.getEnableQTag() != null) {
            this.f70483e.getVlan().setEnableQTag(vlanBean.getEnableQTag());
        }
        if (vlanBean.getIptvEnable() != null) {
            this.f70483e.getVlan().setIptvEnable(vlanBean.getIptvEnable());
        }
        if (vlanBean.getIptvIspName() != null) {
            this.f70483e.getVlan().setIptvIspName(vlanBean.getIptvIspName());
        }
        if (vlanBean.getIptvMode() != null) {
            this.f70483e.getVlan().setIptvMode(vlanBean.getIptvMode());
        }
        if (vlanBean.getIptvPort() != null) {
            this.f70483e.getVlan().setIptvPort(vlanBean.getIptvPort());
        }
        if (vlanBean.getIptvVlanId() != null) {
            this.f70483e.getVlan().setIptvVlanId(vlanBean.getIptvVlanId());
        }
        if (vlanBean.getIptvVlanPriority() != null) {
            this.f70483e.getVlan().setIptvVlanPriority(vlanBean.getIptvVlanPriority());
        }
        if (vlanBean.getEnableIptvQTag() != null) {
            this.f70483e.getVlan().setEnableIptvQTag(vlanBean.getEnableIptvQTag());
        }
        if (vlanBean.getSupportIptvQTag() != null) {
            this.f70483e.getVlan().setSupportIptvQTag(vlanBean.getSupportIptvQTag());
        }
    }

    private void Y(IPv4InfoBean iPv4InfoBean) {
        this.f70479a = iPv4InfoBean;
        this.f70480b = (IPv4InfoBean) com.tplink.libtputility.serialize.a.a(iPv4InfoBean);
    }

    private void Z(IPv6InfoBean iPv6InfoBean) {
        this.f70481c = iPv6InfoBean;
        this.f70482d = (IPv6InfoBean) com.tplink.libtputility.serialize.a.a(iPv6InfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MultiWanProfilesListResult b0(MultiWanProfileBean multiWanProfileBean, InternetProfileInfoBean internetProfileInfoBean) throws Exception {
        x(internetProfileInfoBean, multiWanProfileBean);
        return this.f70487i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MultiWanProfilesListResult c0(Boolean bool) throws Exception {
        return this.f70487i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MultiWanProfilesListResult d0(List list, Throwable th2) throws Exception {
        this.f70487i.setProfileList(list);
        return this.f70487i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CellularWanBean e0(CellularWanBean cellularWanBean) throws Exception {
        CellularWanBean cellularWanBean2 = (CellularWanBean) com.tplink.libtputility.serialize.a.a(cellularWanBean);
        this.f70484f = cellularWanBean2;
        return cellularWanBean2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPv4InfoBean f0(WanIPv4Result wanIPv4Result) throws Exception {
        IPv4InfoBean iPv4InfoBean = new IPv4InfoBean();
        iPv4InfoBean.setIPv4WanBean(wanIPv4Result.getIPv4WanBean());
        iPv4InfoBean.setIPv4LanBean(wanIPv4Result.getIPv4LanBean());
        Y(iPv4InfoBean);
        return (IPv4InfoBean) com.tplink.libtputility.serialize.a.a(iPv4InfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ InternetStatusBean g0(WanInternetStatusResult wanInternetStatusResult) throws Exception {
        this.f70485g = wanInternetStatusResult;
        return wanInternetStatusResult.getIPv4StatusBean();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPv6InfoBean h0(WanIPv6Result wanIPv6Result) throws Exception {
        IPv6InfoBean iPv6InfoBean = new IPv6InfoBean();
        iPv6InfoBean.setEnable(wanIPv6Result.isEnableIPv6());
        iPv6InfoBean.setIPv6WanBean(wanIPv6Result.getIPv6WanBean());
        iPv6InfoBean.setIPv6LanBean(wanIPv6Result.getIPv6LanBean());
        Z(iPv6InfoBean);
        return (IPv6InfoBean) com.tplink.libtputility.serialize.a.a(iPv6InfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ InternetStatusBean i0(WanInternetStatusResult wanInternetStatusResult) throws Exception {
        this.f70485g = wanInternetStatusResult;
        return wanInternetStatusResult.getIPv6StatusBean();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(MultiWanInfoResult multiWanInfoResult) throws Exception {
        this.f70486h = multiWanInfoResult;
        if (!(multiWanInfoResult == null || multiWanInfoResult.getWanInfo() == null)) {
            if (multiWanInfoResult.getWanInfo().getIpv4Info() != null) {
                this.f70490l.n(k.m(multiWanInfoResult.getWanInfo().getIpv4Info().asIPv4InfoBean()));
            }
            if (multiWanInfoResult.getWanInfo().getIpv6Info() != null) {
                this.f70491m.n(k.m(multiWanInfoResult.getWanInfo().getIpv6Info().asIPv6InfoBean()));
            }
        }
        this.f70492n.n(multiWanInfoResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MultiWanProfilesListResult k0(MultiWanProfilesListResult multiWanProfilesListResult) throws Exception {
        this.f70487i = multiWanProfilesListResult;
        return multiWanProfilesListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WanIspResult l0(WanIspResult wanIspResult) throws Exception {
        this.f70483e = (WanIspResult) com.tplink.libtputility.serialize.a.a(wanIspResult);
        if (wanIspResult != null) {
            if (wanIspResult.getIpv4() != null) {
                this.f70490l.n(k.m(wanIspResult.getIpv4().asIPv4InfoBean()));
            }
            if (wanIspResult.getIpv6() != null) {
                this.f70491m.n(k.m(wanIspResult.getIpv6().asIPv6InfoBean()));
            }
        }
        return this.f70483e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ MultiWanProfilesListResult m0(MultiWanProfileBean multiWanProfileBean, Boolean bool) throws Exception {
        u0(multiWanProfileBean);
        return this.f70487i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPv4InfoBean n0(Boolean bool) throws Exception {
        y0(this.f70480b);
        return this.f70479a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPv4InfoBean o0(Throwable th2) throws Exception {
        w0();
        return (IPv4InfoBean) com.tplink.libtputility.serialize.a.a(this.f70479a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPv6InfoBean p0(Boolean bool) throws Exception {
        z0(this.f70482d);
        return this.f70481c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPv6InfoBean q0(Throwable th2) throws Exception {
        x0();
        return (IPv6InfoBean) com.tplink.libtputility.serialize.a.a(this.f70481c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(InternetProfileInfoBean internetProfileInfoBean) throws Exception {
        L0(internetProfileInfoBean);
        MultiWanInfoResult multiWanInfoResult = this.f70486h;
        if (!(multiWanInfoResult == null || multiWanInfoResult.getWanInfo() == null)) {
            if (this.f70486h.getWanInfo().getIpv4Info() != null) {
                this.f70490l.n(k.m(this.f70486h.getWanInfo().getIpv4Info().asIPv4InfoBean()));
            }
            if (this.f70486h.getWanInfo().getIpv6Info() != null) {
                this.f70491m.n(k.m(this.f70486h.getWanInfo().getIpv6Info().asIPv6InfoBean()));
            }
        }
        this.f70492n.n(this.f70486h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WanIspResult s0(WanIspResult wanIspResult, Boolean bool) throws Exception {
        H0(wanIspResult);
        WanIspResult wanIspResult2 = this.f70483e;
        if (wanIspResult2 != null) {
            if (wanIspResult2.getIpv4() != null) {
                this.f70490l.n(k.m(this.f70483e.getIpv4().asIPv4InfoBean()));
            }
            if (this.f70483e.getIpv6() != null) {
                this.f70491m.n(k.m(this.f70483e.getIpv6().asIPv6InfoBean()));
            }
        }
        return this.f70483e;
    }

    private void u0(MultiWanProfileBean multiWanProfileBean) {
        for (MultiWanProfileBean next : this.f70487i.getProfileList()) {
            if (Objects.equals(next.getProfileInfo().getProfileId(), multiWanProfileBean.getProfileInfo().getProfileId())) {
                next.merge(multiWanProfileBean);
                return;
            }
        }
    }

    private void v0(InternetProfileInfoBean internetProfileInfoBean) {
        Iterator<MultiWanProfileBean> it2 = this.f70487i.getProfileList().iterator();
        while (it2.hasNext()) {
            if (Objects.equals(it2.next().getProfileInfo().getProfileId(), internetProfileInfoBean.getProfileId())) {
                it2.remove();
                return;
            }
        }
    }

    private void w0() {
        IPv4InfoBean iPv4InfoBean = this.f70480b;
        if (iPv4InfoBean != null) {
            this.f70479a = (IPv4InfoBean) com.tplink.libtputility.serialize.a.a(iPv4InfoBean);
        }
    }

    private void x(InternetProfileInfoBean internetProfileInfoBean, MultiWanProfileBean multiWanProfileBean) {
        multiWanProfileBean.setProfileInfo(new InternetProfileInfoBean(internetProfileInfoBean.getProfileId(), internetProfileInfoBean.getProfileName(), "custom"));
        this.f70487i.getProfileList().add(multiWanProfileBean);
    }

    private void x0() {
        IPv6InfoBean iPv6InfoBean = this.f70482d;
        if (iPv6InfoBean != null) {
            this.f70481c = (IPv6InfoBean) com.tplink.libtputility.serialize.a.a(iPv6InfoBean);
        }
    }

    private List<MultiWanProfileBean> y() {
        ArrayList arrayList = new ArrayList();
        for (MultiWanProfileBean a10 : this.f70487i.getProfileList()) {
            arrayList.add((MultiWanProfileBean) com.tplink.libtputility.serialize.a.a(a10));
        }
        return arrayList;
    }

    private void y0(IPv4InfoBean iPv4InfoBean) {
        if (iPv4InfoBean != null) {
            this.mNetworkDataStoreDAO.o0(((c) this.networkContext).z(), b.a().z(iPv4InfoBean));
        }
    }

    private void z0(IPv6InfoBean iPv6InfoBean) {
        if (iPv6InfoBean != null) {
            this.mNetworkDataStoreDAO.p0(((c) this.networkContext).z(), b.a().z(iPv6InfoBean));
        }
    }

    public z<CellularWanBean> A() {
        return postRequestForGet(r.f56297g9, null, CellularWanBean.class, CellularWanBean.class, new c(this), (g<Throwable>) null, f70478t, this.f70489k).N1();
    }

    public LiveData<k<CellularWanBean>> B() {
        return this.f70489k;
    }

    public a B0(IPv4WanBean iPv4WanBean) {
        WanIPv4Params wanIPv4Params = new WanIPv4Params();
        wanIPv4Params.setPv4WanBean(iPv4WanBean);
        J0(iPv4WanBean);
        return A0(wanIPv4Params);
    }

    public z<IPv4InfoBean> C() {
        return postRequestForGet(r.f56299h, null, WanIPv4Result.class, IPv4InfoBean.class, new p(this), (g<Throwable>) null, f70475q, this.f70490l).N1();
    }

    public a C0(IPv4WanBean iPv4WanBean) {
        WanIPv4Params wanIPv4Params = new WanIPv4Params();
        wanIPv4Params.setPv4WanBean(iPv4WanBean);
        IPv4InfoBean iPv4InfoBean = this.f70479a;
        if (!(iPv4InfoBean == null || iPv4InfoBean.getIPv4WanBean() == null)) {
            this.f70479a.getIPv4WanBean().setEnablePing(Boolean.valueOf(iPv4WanBean.isEnablePing()));
            this.f70490l.n(k.k((IPv4InfoBean) com.tplink.libtputility.serialize.a.a(this.f70479a)));
        }
        return A0(wanIPv4Params);
    }

    public IPv4InfoBean D() {
        WanIPv4Result ipv4;
        if (((c) this.networkContext).e5()) {
            MultiWanInfoResult multiWanInfoResult = this.f70486h;
            if (multiWanInfoResult == null || multiWanInfoResult.getWanInfo() == null || this.f70486h.getWanInfo().getIpv4Info() == null) {
                return null;
            }
            ipv4 = this.f70486h.getWanInfo().getIpv4Info();
        } else if (!a0()) {
            return this.f70479a;
        } else {
            WanIspResult wanIspResult = this.f70483e;
            if (wanIspResult == null || wanIspResult.getIpv4() == null) {
                return null;
            }
            ipv4 = this.f70483e.getIpv4();
        }
        return ipv4.asIPv4InfoBean();
    }

    public a D0(boolean z10, IPv6WanBean iPv6WanBean) {
        return E0(z10, iPv6WanBean, (IPv6LanBean) null);
    }

    public LiveData<k<IPv4InfoBean>> E() {
        return this.f70490l;
    }

    public a E0(boolean z10, IPv6WanBean iPv6WanBean, IPv6LanBean iPv6LanBean) {
        WanIPv6Params wanIPv6Params = new WanIPv6Params();
        wanIPv6Params.setEnableIPv6(z10);
        wanIPv6Params.setIPv6WanBean(iPv6WanBean);
        wanIPv6Params.setIPv6LanBean(iPv6LanBean);
        K0(z10, iPv6WanBean, iPv6LanBean);
        return postRequestForSet(r.f56335k, wanIPv6Params, Boolean.class, IPv6InfoBean.class, Boolean.TRUE, (Callable) null, new q(this), new r(this), f70476r, this.f70491m).t0();
    }

    public z<InternetStatusBean> F() {
        return postRequestForGet(r.f56390p, null, WanInternetStatusResult.class).x0(new i(this)).N1();
    }

    public a F0(InternetProfileInfoBean internetProfileInfoBean) {
        return postRequestForSet(r.f56321i9, internetProfileInfoBean, Boolean.class).t0().M(new e(this, internetProfileInfoBean));
    }

    public InternetStatusBean G() {
        WanInternetStatusResult wanInternetStatusResult = this.f70485g;
        if (wanInternetStatusResult == null) {
            return null;
        }
        return wanInternetStatusResult.getIPv4StatusBean();
    }

    public a G0(WanIspResult wanIspResult) {
        return postRequestForSet(r.f56249c9, wanIspResult, Boolean.class, WanIspResult.class, Boolean.TRUE, (Callable) null, new h(this, wanIspResult), (o) null, f70477s, this.f70488j).t0();
    }

    public z<IPv6InfoBean> H() {
        return postRequestForGet(r.f56323j, null, WanIPv6Result.class, IPv6InfoBean.class, new f(this), (g<Throwable>) null, f70476r, this.f70491m).N1();
    }

    public IPv6InfoBean I() {
        WanIPv6Result ipv6;
        if (((c) this.networkContext).e5()) {
            MultiWanInfoResult multiWanInfoResult = this.f70486h;
            if (multiWanInfoResult == null || multiWanInfoResult.getWanInfo() == null || this.f70486h.getWanInfo().getIpv6Info() == null) {
                return null;
            }
            ipv6 = this.f70486h.getWanInfo().getIpv6Info();
        } else if (!a0()) {
            return this.f70481c;
        } else {
            WanIspResult wanIspResult = this.f70483e;
            if (wanIspResult == null || wanIspResult.getIpv6() == null) {
                return null;
            }
            ipv6 = this.f70483e.getIpv6();
        }
        return ipv6.asIPv6InfoBean();
    }

    public void I0(CellularWanBean cellularWanBean) {
        this.f70484f = (CellularWanBean) com.tplink.libtputility.serialize.a.a(cellularWanBean);
        this.f70489k.n(k.m(cellularWanBean));
    }

    public LiveData<k<IPv6InfoBean>> J() {
        return this.f70491m;
    }

    public z<InternetStatusBean> K() {
        return postRequestForGet(r.f56390p, null, WanInternetStatusResult.class).x0(new d(this)).N1();
    }

    public InternetStatusBean L() {
        WanInternetStatusResult wanInternetStatusResult = this.f70485g;
        if (wanInternetStatusResult == null) {
            return null;
        }
        return wanInternetStatusResult.getIPv6StatusBean();
    }

    public z<MultiWanInfoResult> M() {
        return postRequestForGet(r.f56309h9, null, MultiWanInfoResult.class).N1().doOnNext(new a(this));
    }

    public LiveData<MultiWanInfoResult> N() {
        return this.f70492n;
    }

    public z<MultiWanProfilesListResult> O() {
        return postRequestForGet(r.f56333j9, null, MultiWanProfilesListResult.class, new g(this), (g<Throwable>) null, (String) null, this.f70493o).N1();
    }

    public LiveData<k<MultiWanProfilesListResult>> P() {
        return this.f70493o;
    }

    public IPv4InfoBean Q() {
        String J = this.mNetworkDataStoreDAO.J(((c) this.networkContext).z());
        if (xd.b.i(J)) {
            return null;
        }
        return (IPv4InfoBean) b.a().n(J, IPv4InfoBean.class);
    }

    public IPv6InfoBean R() {
        String K = this.mNetworkDataStoreDAO.K(((c) this.networkContext).z());
        if (xd.b.i(K)) {
            return null;
        }
        return (IPv6InfoBean) b.a().n(K, IPv6InfoBean.class);
    }

    public MultiWanInfoResult S() {
        return this.f70486h;
    }

    public z<?> T() {
        return ((c) this.networkContext).e5() ? M() : a0() ? W() : C();
    }

    public List<z<?>> U() {
        Object H;
        ArrayList arrayList = new ArrayList();
        if (((c) this.networkContext).e5()) {
            H = M();
        } else if (a0()) {
            H = W();
        } else {
            arrayList.add(C());
            H = H();
        }
        arrayList.add(H);
        return arrayList;
    }

    public WanIspResult V() {
        return this.f70483e;
    }

    public z<WanIspResult> W() {
        return postRequestForGet(r.f56237b9, null, WanIspResult.class, WanIspResult.class, new b(this), (g<Throwable>) null, f70477s, this.f70488j).N1();
    }

    public LiveData<k<WanIspResult>> X() {
        return this.f70488j;
    }

    public boolean a0() {
        return ((c) this.networkContext).Z8() && ExtensionsKt.E(((c) this.networkContext).p0());
    }

    public String getModuleTag() {
        return f70474p;
    }

    public a t0(MultiWanProfileBean multiWanProfileBean) {
        return postRequestForSet(r.f56356l9, multiWanProfileBean, Boolean.class, MultiWanProfilesListResult.class, null, (Callable) null, new j(this, multiWanProfileBean), (o) null, (String) null, this.f70493o).t0();
    }

    public z<InternetProfileInfoBean> w(MultiWanProfileBean multiWanProfileBean) {
        return postRequestForSet(r.f56345k9, multiWanProfileBean, InternetProfileInfoBean.class, MultiWanProfilesListResult.class, null, (Callable) null, new m(this, multiWanProfileBean), (o) null, (String) null, this.f70493o).N1();
    }

    public a z(InternetProfileInfoBean internetProfileInfoBean) {
        List<MultiWanProfileBean> y10 = y();
        v0(internetProfileInfoBean);
        return postRequestForSet(r.f56367m9, internetProfileInfoBean, Boolean.class, MultiWanProfilesListResult.class, null, (Callable) null, new k(this), new l(this, y10), (String) null, this.f70493o).t0();
    }
}
