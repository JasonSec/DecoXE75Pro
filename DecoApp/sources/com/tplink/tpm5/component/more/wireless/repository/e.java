package com.tplink.tpm5.component.more.wireless.repository;

import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthSwitchGetResult;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthSwitchSettingResult;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ld.b;
import ol.g;
import td.a;

public class e extends d {

    /* renamed from: d  reason: collision with root package name */
    public static final String f70985d = "https://www.tp-link.com/ca/support/faq/4364/?app=deco";

    /* renamed from: a  reason: collision with root package name */
    private boolean f70986a;

    /* renamed from: b  reason: collision with root package name */
    private WirelessBandwidthSwitchBean f70987b = null;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<WirelessBandwidthSwitchBean>> f70988c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    private void D(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        if (r()) {
            E(wirelessBandwidthSwitchBean);
        } else if (wirelessBandwidthSwitchBean != null && this.f70987b != null) {
            if (wirelessBandwidthSwitchBean.getBandwidth() != null) {
                this.f70987b.setBandwidth(wirelessBandwidthSwitchBean.getBandwidth());
            }
            if (wirelessBandwidthSwitchBean.getAutoSwitch() != null) {
                this.f70987b.setAutoSwitch(wirelessBandwidthSwitchBean.getAutoSwitch());
            }
            if (wirelessBandwidthSwitchBean.getNotice() != null) {
                this.f70987b.setNotice(wirelessBandwidthSwitchBean.getNotice());
            }
        }
    }

    private void E(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        if (wirelessBandwidthSwitchBean != null) {
            if (wirelessBandwidthSwitchBean.getChannelWidth2G4() != null) {
                if (this.f70987b.getChannelWidth2G4() == null) {
                    this.f70987b.setChannelWidth2G4(wirelessBandwidthSwitchBean.getChannelWidth2G4());
                } else {
                    F(wirelessBandwidthSwitchBean.getChannelWidth2G4(), this.f70987b.getChannelWidth2G4());
                }
            }
            if (wirelessBandwidthSwitchBean.getChannelWidth5G() != null) {
                if (this.f70987b.getChannelWidth5G() == null) {
                    this.f70987b.setChannelWidth5G(wirelessBandwidthSwitchBean.getChannelWidth5G());
                } else {
                    F(wirelessBandwidthSwitchBean.getChannelWidth5G(), this.f70987b.getChannelWidth5G());
                }
            }
            if (wirelessBandwidthSwitchBean.getChannelWidth5G2() != null) {
                if (this.f70987b.getChannelWidth5G2() == null) {
                    this.f70987b.setChannelWidth5G2(wirelessBandwidthSwitchBean.getChannelWidth5G2());
                } else {
                    F(wirelessBandwidthSwitchBean.getChannelWidth5G2(), this.f70987b.getChannelWidth5G2());
                }
            }
            if (wirelessBandwidthSwitchBean.getChannelWidth6G() != null) {
                if (this.f70987b.getChannelWidth6G() == null) {
                    this.f70987b.setChannelWidth6G(wirelessBandwidthSwitchBean.getChannelWidth6G());
                } else {
                    F(wirelessBandwidthSwitchBean.getChannelWidth6G(), this.f70987b.getChannelWidth6G());
                }
            }
            if (wirelessBandwidthSwitchBean.getChannelWidth6G2() == null) {
                return;
            }
            if (this.f70987b.getChannelWidth6G2() == null) {
                this.f70987b.setChannelWidth6G2(wirelessBandwidthSwitchBean.getChannelWidth6G2());
            } else {
                F(wirelessBandwidthSwitchBean.getChannelWidth6G2(), this.f70987b.getChannelWidth6G2());
            }
        }
    }

    private void F(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean, WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean2) {
        if (wirelessBandwidthSwitchBean.getBandwidth() != null) {
            wirelessBandwidthSwitchBean2.setBandwidth(wirelessBandwidthSwitchBean.getBandwidth());
        }
        if (wirelessBandwidthSwitchBean.getAutoBandwidth() != null) {
            wirelessBandwidthSwitchBean2.setAutoBandwidth(wirelessBandwidthSwitchBean.getAutoBandwidth());
        }
        if (wirelessBandwidthSwitchBean.getAutoSwitch() != null) {
            wirelessBandwidthSwitchBean2.setAutoSwitch(wirelessBandwidthSwitchBean.getAutoSwitch());
        }
        if (wirelessBandwidthSwitchBean.getNotice() != null) {
            wirelessBandwidthSwitchBean2.setNotice(wirelessBandwidthSwitchBean.getNotice());
        }
        if (wirelessBandwidthSwitchBean.getChannel() != null) {
            wirelessBandwidthSwitchBean2.setChannel(wirelessBandwidthSwitchBean.getChannel());
        }
        if (wirelessBandwidthSwitchBean.getAutoChannel() != null) {
            wirelessBandwidthSwitchBean2.setAutoChannel(wirelessBandwidthSwitchBean.getAutoChannel());
        }
    }

    private boolean r() {
        return ((c) this.networkContext).D1(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessBandwidthSwitchBean s(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) throws Exception {
        this.f70987b = wirelessBandwidthSwitchBean;
        return wirelessBandwidthSwitchBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(BandwidthSwitchGetResult bandwidthSwitchGetResult) throws Exception {
        if ("success".equals(bandwidthSwitchGetResult.getStatus())) {
            this.f70988c.n(k.m(this.f70987b));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessBandwidthSwitchBean u(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean, BandwidthSwitchSettingResult bandwidthSwitchSettingResult) throws Exception {
        D(wirelessBandwidthSwitchBean);
        if (bandwidthSwitchSettingResult.getCountdown() == 0) {
            return this.f70987b;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessBandwidthSwitchBean v(Throwable th2) throws Exception {
        return this.f70987b;
    }

    public z<BandwidthSwitchSettingResult> A(boolean z10) {
        return y(new WirelessBandwidthSwitchBean(Boolean.valueOf(z10)));
    }

    public boolean B(Integer num, Integer num2) {
        StringBuilder sb2;
        String sb3;
        if (!((c) this.networkContext).C1()) {
            return false;
        }
        WlanCertInfoBean wlanCertInfoBean = null;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = true;
        boolean z13 = true;
        boolean z14 = true;
        for (GenericDevice next : ((c) this.networkContext).i()) {
            if (!next.isAgentDevice() && b.q0(next)) {
                if (!next.isMasterDevice() && z12) {
                    z12 = b.c(next).contains(EnumConnectionType.WIRED);
                }
                WlanCertInfoBean T = b.T(next);
                if (wlanCertInfoBean == null && T != null) {
                    wlanCertInfoBean = T;
                }
                if (z13) {
                    z13 = T != null && T.isTargetBandwidthLimited(WlanCertInfoBean.BAND_B1_B2_160);
                }
                if (z14) {
                    z14 = T != null && T.isTargetBandwidthSupport(WlanCertInfoBean.BAND_B4_B5_160);
                }
                if (!z11) {
                    z11 = T != null && T.isTargetBandwidthLimited(WlanCertInfoBean.BAND_B1_B2_160);
                }
                if (!z10) {
                    z10 = T != null && T.isTargetBandwidthLimited(WlanCertInfoBean.BAND_B1_B2_160) && T.isTargetBandwidthSupport(WlanCertInfoBean.BAND_B4_B5_160);
                }
            }
        }
        if (wlanCertInfoBean == null) {
            sb3 = "curWlanCertInfo = null";
        } else {
            if (z12 || (z13 && z14)) {
                sb2 = new StringBuilder();
                sb2.append("allReDeviceWiredConnected = ");
                sb2.append(z12);
            } else if (num.intValue() == 160 && z10) {
                a.e("ShouldNoticeCABandwidthSwitch", "hasDeviceLimitedB1B2In160AndSupportB4B5In160");
                return true;
            } else if (r()) {
                if (z14 && wlanCertInfoBean.isTargetChannelInRecommend(num2)) {
                    sb3 = "V2: allDeviceSupportB4B5In160";
                } else if (num.intValue() == 80 && wlanCertInfoBean.isTargetChannelInRecommend(num2)) {
                    sb2 = new StringBuilder();
                    sb2.append("V2: BANDWIDTH80 isTargetChannelInRecommend = ");
                    sb2.append(num2);
                } else if (num.intValue() == 80) {
                    a.e("ShouldNoticeCABandwidthSwitch", "V2: BANDWIDTH80 -> " + num2);
                    return wlanCertInfoBean.isTargetChannelInLimited80M(num2);
                } else if (num.intValue() != 160) {
                    return false;
                } else {
                    a.e("ShouldNoticeCABandwidthSwitch", "V2: BANDWIDTH160 -> " + num2);
                    return wlanCertInfoBean.isTargetChannelInLimited160M(num2);
                }
            } else if (num.intValue() == 80 || z14) {
                sb3 = "V1: BANDWIDTH80 -> " + num + ", allDeviceSupportB4B5In160 = " + z14;
            } else {
                a.e("ShouldNoticeCABandwidthSwitch", "V1: hasDeviceSupportB1B2And160 = " + z11);
                return z11;
            }
            sb3 = sb2.toString();
        }
        a.e("ShouldNoticeCABandwidthSwitch", sb3);
        return false;
    }

    public void C(boolean z10) {
        this.f70986a = z10;
    }

    public z<WirelessBandwidthSwitchBean> i() {
        return postRequestForGet(r.f56439t4, null, WirelessBandwidthSwitchBean.class, new d(this), (g<Throwable>) null, (String) null, this.f70988c).N1();
    }

    public z<BandwidthSwitchGetResult> j() {
        return postRequestForGet(r.f56461v4, null, BandwidthSwitchGetResult.class).V(new a(this)).N1();
    }

    public int k() {
        for (GenericDevice T : ((c) this.networkContext).i()) {
            WlanCertInfoBean T2 = b.T(T);
            if (T2 != null) {
                return T2.getRecommendChannel().intValue();
            }
        }
        return 0;
    }

    public z<Boolean> l() {
        return this.mNetworkDataStoreDAO.p(((c) this.networkContext).B() + ((c) this.networkContext).B0());
    }

    public n<Integer, Integer> m() {
        WirelessBandwidthSwitchBean o10 = o();
        if (o10 != null) {
            if (!r()) {
                return new n<>(o10.getBandwidth(), 0);
            }
            WirelessBandwidthSwitchBean channelWidth5G = o10.getChannelWidth5G();
            if (channelWidth5G != null) {
                return new n<>(channelWidth5G.getBandwidth(), Integer.valueOf(k()));
            }
        }
        return new n<>(0, 0);
    }

    public n<Integer, Integer> n() {
        WirelessBandwidthSwitchBean o10 = o();
        if (o10 != null) {
            if (!r()) {
                return new n<>(o10.getBandwidth(), o10.getChannel());
            }
            WirelessBandwidthSwitchBean channelWidth5G = o10.getChannelWidth5G();
            if (channelWidth5G != null) {
                return new n<>(channelWidth5G.getBandwidth(), channelWidth5G.getChannel());
            }
        }
        return new n<>(0, 0);
    }

    public WirelessBandwidthSwitchBean o() {
        return this.f70987b;
    }

    public LiveData<k<WirelessBandwidthSwitchBean>> p() {
        return this.f70988c;
    }

    public boolean q() {
        return this.f70986a;
    }

    public z<BandwidthSwitchSettingResult> w(boolean z10) {
        return y(new WirelessBandwidthSwitchBean(Boolean.valueOf(z10), 80));
    }

    public z<BandwidthSwitchSettingResult> x(int i10) {
        return y(new WirelessBandwidthSwitchBean(Integer.valueOf(i10)));
    }

    public z<BandwidthSwitchSettingResult> y(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        return postRequestForSet(r.f56450u4, wirelessBandwidthSwitchBean, BandwidthSwitchSettingResult.class, WirelessBandwidthSwitchBean.class, null, (Callable) null, new b(this, wirelessBandwidthSwitchBean), new c(this), (String) null, this.f70988c).N1();
    }

    public void z() {
        this.mNetworkDataStoreDAO.C0(((c) this.networkContext).B() + ((c) this.networkContext).B0());
    }
}
