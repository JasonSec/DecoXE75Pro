package com.tplink.tpm5.component.more.wireless.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessFFSBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.BackhaulBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.ChannelBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import io.reactivex.z;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class MeshWirelessRepository extends d {

    /* renamed from: f  reason: collision with root package name */
    private static final String f70959f = "wirelessModel";

    /* renamed from: g  reason: collision with root package name */
    private static final String f70960g = "mWirelessInfo";

    /* renamed from: h  reason: collision with root package name */
    private static final String f70961h = "mWirelessMloInfo";

    /* renamed from: i  reason: collision with root package name */
    public static final String f70962i = "band2_4";

    /* renamed from: j  reason: collision with root package name */
    public static final String f70963j = "band5_1";

    /* renamed from: k  reason: collision with root package name */
    public static final String f70964k = "band5_2";

    /* renamed from: l  reason: collision with root package name */
    public static final String f70965l = "band60";

    /* renamed from: m  reason: collision with root package name */
    public static final String f70966m = "band6";

    /* renamed from: n  reason: collision with root package name */
    public static final String f70967n = "band6_2";

    /* renamed from: a  reason: collision with root package name */
    private WirelessInfoBean f70968a;

    /* renamed from: b  reason: collision with root package name */
    private WirelessMloInfoBean f70969b;

    /* renamed from: c  reason: collision with root package name */
    private WirelessInfoBean f70970c;

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<WirelessInfoBean>> f70971d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<WirelessMloInfoBean>> f70972e = new f0<>();

    public enum EnumWirelessBand {
        BAND_2_4,
        BAND_5,
        BAND_60,
        BAND_6
    }

    protected MeshWirelessRepository(c cVar) {
        super(cVar);
        loadFromDatabase(f70960g, WirelessInfoBean.class).F(new WirelessInfoBean()).p1(new u(this));
    }

    private boolean A1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean == null || wirelessBandBean.getGuest() == null || wirelessBandBean2 == null || wirelessBandBean2.getGuest() == null || j10 < wirelessBandBean.getGuest().getTimestamp()) {
            return false;
        }
        wirelessBandBean.setTimestamp(Math.min(wirelessBandBean2.getTimestamp(), wirelessBandBean.getTimestamp()));
        wirelessBandBean.getGuest().setTimestamp(wirelessBandBean2.getGuest().getTimestamp());
        wirelessBandBean.getGuest().setEnable(wirelessBandBean2.getGuest().getEnable());
        wirelessBandBean.getGuest().setSsid(wirelessBandBean2.getGuest().getSsid());
        wirelessBandBean.getGuest().setPassword(wirelessBandBean2.getGuest().getPassword());
        wirelessBandBean.getGuest().setNeedSetVlan(wirelessBandBean2.getGuest().getNeedSetVlan());
        wirelessBandBean.getGuest().setVlanId(wirelessBandBean2.getGuest().getVlanId());
        wirelessBandBean.getGuest().setHostIsolation(wirelessBandBean2.getGuest().getHostIsolation());
        wirelessBandBean.getGuest().setEnableWPA3(wirelessBandBean2.getGuest().getEnableWPA3());
        wirelessBandBean.getGuest().setEncryptionMode(wirelessBandBean2.getGuest().getEncryptionMode());
        wirelessBandBean.getGuest().setAccessDuration(wirelessBandBean2.getGuest().getAccessDuration());
        wirelessBandBean.getGuest().setRemainTime(wirelessBandBean2.getGuest().getRemainTime());
        wirelessBandBean.getGuest().setBandwidthLimit(wirelessBandBean2.getGuest().getBandwidthLimit());
        return true;
    }

    private boolean B1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean == null || wirelessBandBean.getHost() == null || wirelessBandBean2 == null || wirelessBandBean2.getHost() == null || j10 < wirelessBandBean.getHost().getTimestamp()) {
            return false;
        }
        wirelessBandBean.setTimestamp(Math.min(wirelessBandBean2.getTimestamp(), wirelessBandBean.getTimestamp()));
        wirelessBandBean.getHost().setTimestamp(wirelessBandBean2.getHost().getTimestamp());
        wirelessBandBean.getHost().setEnable(wirelessBandBean2.getHost().getEnable());
        wirelessBandBean.getHost().setSsid(wirelessBandBean2.getHost().getSsid());
        wirelessBandBean.getHost().setPassword(wirelessBandBean2.getHost().getPassword());
        wirelessBandBean.getHost().setEnableHideSSID(wirelessBandBean2.getHost().getEnableHideSSID());
        wirelessBandBean.getHost().setEnableWPA3(wirelessBandBean2.getHost().getEnableWPA3());
        wirelessBandBean.getHost().setEncryptionMode(wirelessBandBean2.getHost().getEncryptionMode());
        return true;
    }

    private boolean C1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean == null || wirelessBandBean.getIot() == null || wirelessBandBean2 == null || wirelessBandBean2.getIot() == null || j10 < wirelessBandBean.getIot().getTimestamp()) {
            return false;
        }
        wirelessBandBean.setTimestamp(Math.min(wirelessBandBean2.getTimestamp(), wirelessBandBean.getTimestamp()));
        wirelessBandBean.getIot().setTimestamp(wirelessBandBean2.getIot().getTimestamp());
        wirelessBandBean.getIot().setEnable(wirelessBandBean2.getIot().getEnable());
        wirelessBandBean.getIot().setSsid(wirelessBandBean2.getIot().getSsid());
        wirelessBandBean.getIot().setPassword(wirelessBandBean2.getIot().getPassword());
        wirelessBandBean.getIot().setNeedSetVlan(wirelessBandBean2.getIot().getNeedSetVlan());
        wirelessBandBean.getIot().setVlanId(wirelessBandBean2.getIot().getVlanId());
        wirelessBandBean.getIot().setEnableWPA3(wirelessBandBean2.getIot().getEnableWPA3());
        wirelessBandBean.getIot().setEncryptionMode(wirelessBandBean2.getIot().getEncryptionMode());
        return true;
    }

    private WirelessInfoBean D1(long j10) {
        if (!z1(this.f70970c.getBandOn2G4(), this.f70968a.getBandOn2G4(), j10)) {
            return null;
        }
        WirelessInfoBean wirelessInfoBean = this.f70970c;
        wirelessInfoBean.setTimestamp(Math.min(j10, wirelessInfoBean.getTimestamp()));
        return this.f70970c;
    }

    private WirelessInfoBean E1(long j10) {
        boolean z10 = false;
        boolean z11 = A1(this.f70970c.getBandOn6G(), this.f70968a.getBandOn6G(), j10) || (A1(this.f70970c.getBandOn60G(), this.f70968a.getBandOn60G(), j10) || (A1(this.f70970c.getBandOn5G2(), this.f70968a.getBandOn5G2(), j10) || (A1(this.f70970c.getBandOn5G1(), this.f70968a.getBandOn5G1(), j10) || A1(this.f70970c.getBandOn2G4(), this.f70968a.getBandOn2G4(), j10))));
        if (A1(this.f70970c.getBandOn6G2(), this.f70968a.getBandOn6G2(), j10) || z11) {
            z10 = true;
        }
        if (!z10) {
            return null;
        }
        WirelessInfoBean wirelessInfoBean = this.f70970c;
        wirelessInfoBean.setTimestamp(Math.min(j10, wirelessInfoBean.getTimestamp()));
        return this.f70970c;
    }

    private WirelessInfoBean F1(long j10) {
        boolean z10 = false;
        boolean z11 = B1(this.f70970c.getBandOn6G(), this.f70968a.getBandOn6G(), j10) || (B1(this.f70970c.getBandOn60G(), this.f70968a.getBandOn60G(), j10) || (B1(this.f70970c.getBandOn5G2(), this.f70968a.getBandOn5G2(), j10) || (B1(this.f70970c.getBandOn5G1(), this.f70968a.getBandOn5G1(), j10) || B1(this.f70970c.getBandOn2G4(), this.f70968a.getBandOn2G4(), j10))));
        if (B1(this.f70970c.getBandOn6G2(), this.f70968a.getBandOn6G2(), j10) || z11) {
            z10 = true;
        }
        if (!z10) {
            return null;
        }
        WirelessInfoBean wirelessInfoBean = this.f70970c;
        wirelessInfoBean.setTimestamp(Math.min(j10, wirelessInfoBean.getTimestamp()));
        return this.f70970c;
    }

    private WirelessInfoBean G1(long j10) {
        if (!(C1(this.f70970c.getBandOn2G4(), this.f70968a.getBandOn2G4(), j10) | C1(this.f70970c.getBandOn5G1(), this.f70968a.getBandOn5G1(), j10) | C1(this.f70970c.getBandOn5G2(), this.f70968a.getBandOn5G2(), j10) | C1(this.f70970c.getBandOn60G(), this.f70968a.getBandOn60G(), j10) | C1(this.f70970c.getBandOn6G(), this.f70968a.getBandOn6G(), j10)) && !C1(this.f70970c.getBandOn6G2(), this.f70968a.getBandOn6G2(), j10)) {
            return null;
        }
        WirelessInfoBean wirelessInfoBean = this.f70970c;
        wirelessInfoBean.setTimestamp(Math.min(j10, wirelessInfoBean.getTimestamp()));
        return this.f70970c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean O0() throws Exception {
        return this.f70970c;
    }

    private WirelessInfoBean P(long j10, boolean z10, boolean z11) {
        e2(j10, z10, z11);
        WirelessGuestBean wirelessGuestBean = new WirelessGuestBean();
        wirelessGuestBean.setEnable(Boolean.valueOf(z10));
        WirelessBandBean wirelessBandBean = new WirelessBandBean();
        wirelessBandBean.setGuest(wirelessGuestBean);
        if (!z11) {
            return Y(wirelessBandBean, wirelessBandBean, wirelessBandBean);
        }
        Boolean wirelessHostBand6G1Enable = this.f70968a.getWirelessHostBand6G1Enable();
        Boolean wirelessHostBand6G2Enable = this.f70968a.getWirelessHostBand6G2Enable();
        WirelessBandBean wirelessBandBean2 = (WirelessBandBean) a.a(wirelessBandBean);
        WirelessBandBean wirelessBandBean3 = (WirelessBandBean) a.a(wirelessBandBean);
        if (this.f70968a != null) {
            Boolean bool = Boolean.FALSE;
            if (bool.equals(wirelessHostBand6G1Enable)) {
                wirelessBandBean2.getGuest().setEnable(bool);
            }
        }
        if (this.f70968a != null) {
            Boolean bool2 = Boolean.FALSE;
            if (bool2.equals(wirelessHostBand6G2Enable)) {
                wirelessBandBean3.getGuest().setEnable(bool2);
            }
        }
        return U(wirelessBandBean2, wirelessBandBean3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean P0(long j10, Boolean bool) throws Exception {
        return j2(j10);
    }

    private WirelessInfoBean Q(long j10, boolean z10) {
        f2(j10, z10);
        WirelessFFSBean wirelessFFSBean = new WirelessFFSBean();
        wirelessFFSBean.setEnable(Boolean.valueOf(z10));
        WirelessBandBean wirelessBandBean = new WirelessBandBean();
        wirelessBandBean.setAmazonFFS(wirelessFFSBean);
        WirelessInfoBean wirelessInfoBean = new WirelessInfoBean();
        if (this.f70968a.getBandOn2G4() != null) {
            wirelessInfoBean.setBandOn2G4(wirelessBandBean);
        }
        return wirelessInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean Q0(long j10, Throwable th2) throws Exception {
        return D1(j10);
    }

    private WirelessInfoBean R(long j10, boolean z10, boolean z11) {
        g2(j10, z10);
        WirelessGuestBean wirelessGuestBean = new WirelessGuestBean();
        wirelessGuestBean.setHostIsolation(Boolean.valueOf(z10));
        WirelessBandBean wirelessBandBean = new WirelessBandBean();
        wirelessBandBean.setGuest(wirelessGuestBean);
        return a0(z11, wirelessBandBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean R0() throws Exception {
        return this.f70970c;
    }

    private io.reactivex.a R1(WirelessInfoBean wirelessInfoBean, Callable<WirelessInfoBean> callable, o<Boolean, WirelessInfoBean> oVar, o<Throwable, WirelessInfoBean> oVar2) {
        return postRequestForSet(r.f56346l, wirelessInfoBean, Boolean.class, WirelessInfoBean.class, Boolean.TRUE, callable, new z(this, oVar), new a0(this, oVar2), f70960g, this.f70971d).t0();
    }

    /* access modifiers changed from: private */
    /* renamed from: S */
    public WirelessInfoBean l1(long j10, WirelessHostBean wirelessHostBean, Boolean bool, Boolean bool2) {
        WirelessHostBean wirelessHostBean2 = (WirelessHostBean) a.a(wirelessHostBean);
        WirelessHostBean wirelessHostBean3 = (WirelessHostBean) a.a(wirelessHostBean);
        wirelessHostBean2.setEnable(bool);
        wirelessHostBean3.setEnable(bool2);
        c2(j10, wirelessHostBean2, wirelessHostBean3);
        return V(wirelessHostBean2, wirelessHostBean3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean S0(long j10, Boolean bool) throws Exception {
        return k2(j10);
    }

    private WirelessInfoBean T(long j10, WirelessHostBean wirelessHostBean, WirelessHostBean wirelessHostBean2, WirelessHostBean wirelessHostBean3) {
        d2(j10, wirelessHostBean, wirelessHostBean2, wirelessHostBean3);
        return Z(wirelessHostBean, wirelessHostBean2, wirelessHostBean3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean T0(long j10, Throwable th2) throws Exception {
        return E1(j10);
    }

    private WirelessInfoBean U(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2) {
        WirelessInfoBean wirelessInfoBean = new WirelessInfoBean();
        if (this.f70968a.getBandOn6G() != null) {
            wirelessInfoBean.setBandOn6G(wirelessBandBean);
        }
        if (this.f70968a.getBandOn6G2() != null) {
            wirelessInfoBean.setBandOn6G2(wirelessBandBean2);
        }
        wirelessInfoBean.setBandOn2G4(j0());
        return wirelessInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean U0() throws Exception {
        return this.f70970c;
    }

    private void U1(WirelessBandBean wirelessBandBean, long j10, WirelessGuestBean wirelessGuestBean) {
        Integer num;
        WirelessGuestBean wirelessGuestBean2;
        if (wirelessBandBean != null && wirelessGuestBean != null && wirelessBandBean.getGuest() != null) {
            wirelessBandBean.setTimestamp(j10);
            wirelessBandBean.getGuest().setTimestamp(j10);
            if (wirelessGuestBean.getSsid() != null) {
                wirelessBandBean.getGuest().setSsid(wirelessGuestBean.getSsid());
            }
            if ((wirelessGuestBean.getEncryptionMode() != null && "none".equals(wirelessGuestBean.getEncryptionMode())) || "owe".equals(wirelessGuestBean.getEncryptionMode()) || wirelessGuestBean.getPassword() != null) {
                wirelessBandBean.getGuest().setPassword(wirelessGuestBean.getPassword());
            }
            if (wirelessGuestBean.getVlanId() != null) {
                wirelessBandBean.getGuest().setVlanId(wirelessGuestBean.getVlanId());
            }
            if (wirelessGuestBean.getHostIsolation() != null) {
                wirelessBandBean.getGuest().setHostIsolation(wirelessGuestBean.getHostIsolation());
            }
            if (wirelessGuestBean.getEnableWPA3() != null) {
                wirelessBandBean.getGuest().setEnableWPA3(wirelessGuestBean.getEnableWPA3());
            }
            if (wirelessGuestBean.getEncryptionMode() != null) {
                wirelessBandBean.getGuest().setEncryptionMode(wirelessGuestBean.getEncryptionMode());
            }
            Integer accessDuration = wirelessBandBean.getGuest().getAccessDuration();
            if (wirelessGuestBean.getAccessDuration() != null) {
                wirelessBandBean.getGuest().setAccessDuration(wirelessGuestBean.getAccessDuration());
                if (!Objects.equals(accessDuration, wirelessGuestBean.getAccessDuration())) {
                    if (wirelessGuestBean.getRemainTime() != null || wirelessGuestBean.getAccessDuration().intValue() <= 0) {
                        wirelessGuestBean2 = wirelessBandBean.getGuest();
                        num = wirelessGuestBean.getRemainTime();
                    } else {
                        wirelessGuestBean2 = wirelessBandBean.getGuest();
                        num = Integer.valueOf(wirelessGuestBean.getAccessDuration().intValue() - 1);
                    }
                    wirelessGuestBean2.setRemainTime(num);
                }
            }
            if (wirelessGuestBean.getRemainTime() != null) {
                wirelessBandBean.getGuest().setRemainTime(wirelessGuestBean.getRemainTime());
            }
            if (wirelessGuestBean.getBandwidthLimit() != null) {
                wirelessBandBean.getGuest().setBandwidthLimit(wirelessGuestBean.getBandwidthLimit());
            }
            if (wirelessGuestBean.getEnable() != null) {
                wirelessBandBean.getGuest().setEnable(wirelessGuestBean.getEnable());
            }
            if (wirelessGuestBean.getNeedSetVlan() != null) {
                wirelessBandBean.getGuest().setNeedSetVlan(wirelessGuestBean.getNeedSetVlan());
            }
        }
    }

    private WirelessInfoBean V(WirelessHostBean wirelessHostBean, WirelessHostBean wirelessHostBean2) {
        WirelessInfoBean wirelessInfoBean = new WirelessInfoBean();
        if (this.f70968a.getBandOn6G() != null) {
            WirelessBandBean wirelessBandBean = new WirelessBandBean();
            wirelessBandBean.setHost(wirelessHostBean);
            if (!wirelessHostBean.isEnable()) {
                WirelessGuestBean wirelessGuestBean = new WirelessGuestBean();
                wirelessGuestBean.setEnable(Boolean.FALSE);
                wirelessBandBean.setGuest(wirelessGuestBean);
            }
            wirelessInfoBean.setBandOn6G(wirelessBandBean);
        }
        if (this.f70968a.getBandOn6G2() != null) {
            WirelessBandBean wirelessBandBean2 = new WirelessBandBean();
            wirelessBandBean2.setHost(wirelessHostBean2);
            if (!wirelessHostBean2.isEnable()) {
                WirelessGuestBean wirelessGuestBean2 = new WirelessGuestBean();
                wirelessGuestBean2.setEnable(Boolean.FALSE);
                wirelessBandBean2.setGuest(wirelessGuestBean2);
            }
            wirelessInfoBean.setBandOn6G2(wirelessBandBean2);
        }
        if (!(wirelessInfoBean.getBandOn6G() == null || wirelessHostBean.isEnable() || wirelessInfoBean.getBandOn6G2() == null || wirelessInfoBean.getBandOn6G2().getGuest() != null || this.f70968a.getBandOn6G2().getGuest() == null)) {
            WirelessGuestBean wirelessGuestBean3 = new WirelessGuestBean();
            wirelessGuestBean3.setEnable(this.f70968a.getBandOn6G2().getGuest().getEnable());
            wirelessInfoBean.getBandOn6G2().setGuest(wirelessGuestBean3);
        }
        if (!(wirelessInfoBean.getBandOn6G2() == null || wirelessHostBean2.isEnable() || wirelessInfoBean.getBandOn6G() == null || wirelessInfoBean.getBandOn6G().getGuest() != null || this.f70968a.getBandOn6G().getGuest() == null)) {
            WirelessGuestBean wirelessGuestBean4 = new WirelessGuestBean();
            wirelessGuestBean4.setEnable(this.f70968a.getBandOn6G().getGuest().getEnable());
            wirelessInfoBean.getBandOn6G().setGuest(wirelessGuestBean4);
        }
        wirelessInfoBean.setBandOn2G4(j0());
        return wirelessInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean V0(long j10, Boolean bool) throws Exception {
        return k2(j10);
    }

    private void V1(WirelessBandBean wirelessBandBean, long j10, WirelessHostBean wirelessHostBean) {
        if (wirelessBandBean != null && wirelessBandBean.getHost() != null) {
            wirelessBandBean.setTimestamp(j10);
            wirelessBandBean.getHost().setTimestamp(j10);
            if (wirelessHostBean != null) {
                if (wirelessHostBean.getEnable() != null) {
                    wirelessBandBean.getHost().setEnable(wirelessHostBean.getEnable());
                }
                if (wirelessHostBean.getSsid() != null) {
                    wirelessBandBean.getHost().setSsid(wirelessHostBean.getSsid());
                }
                if (wirelessHostBean.getPassword() != null) {
                    wirelessBandBean.getHost().setPassword(wirelessHostBean.getPassword());
                }
                if (wirelessHostBean.getEnableHideSSID() != null) {
                    wirelessBandBean.getHost().setEnableHideSSID(wirelessHostBean.getEnableHideSSID());
                }
                if (wirelessHostBean.getEnableWPA3() != null) {
                    wirelessBandBean.getHost().setEnableWPA3(wirelessHostBean.getEnableWPA3());
                }
                if (wirelessHostBean.getEncryptionMode() != null) {
                    wirelessBandBean.getHost().setEncryptionMode(wirelessHostBean.getEncryptionMode());
                }
            }
        }
    }

    private WirelessInfoBean W(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, WirelessBandBean wirelessBandBean3, WirelessBandBean wirelessBandBean4, WirelessBandBean wirelessBandBean5) {
        WirelessInfoBean Y = Y(wirelessBandBean, wirelessBandBean2, wirelessBandBean3);
        if (this.f70968a.getBandOn6G() != null) {
            Y.setBandOn6G(wirelessBandBean4);
        }
        if (this.f70968a.getBandOn6G2() != null) {
            Y.setBandOn6G2(wirelessBandBean5);
        }
        return Y;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean W0(long j10, Throwable th2) throws Exception {
        return E1(j10);
    }

    private void W1(WirelessBandBean wirelessBandBean, long j10, Boolean bool, Boolean bool2) {
        if (wirelessBandBean != null && wirelessBandBean.getGuest() != null) {
            wirelessBandBean.setTimestamp(j10);
            wirelessBandBean.getGuest().setTimestamp(j10);
            if (bool2 != null) {
                wirelessBandBean.getGuest().setHostIsolation(bool2);
            }
            if (bool != null) {
                wirelessBandBean.getGuest().setEnable(bool);
            }
        }
    }

    private WirelessBandBean X(WirelessHostBean wirelessHostBean) {
        WirelessBandBean wirelessBandBean = new WirelessBandBean();
        wirelessBandBean.setHost(wirelessHostBean);
        return wirelessBandBean;
    }

    private void X1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean2 != null && wirelessBandBean2.getAmazonFFS() != null && j10 >= wirelessBandBean2.getAmazonFFS().getTimestamp() && wirelessBandBean2.getAmazonFFS().getEnable() != null) {
            wirelessBandBean.getAmazonFFS().setEnable(wirelessBandBean2.getAmazonFFS().getEnable());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean Y0(long j10, Boolean bool) throws Exception {
        return m2(j10);
    }

    private void Y1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean2 != null && wirelessBandBean2.getGuest() != null && j10 >= wirelessBandBean2.getGuest().getTimestamp()) {
            wirelessBandBean.setTimestamp(Math.max(j10, wirelessBandBean.getTimestamp()));
            wirelessBandBean.getGuest().setTimestamp(j10);
            if (wirelessBandBean2.getGuest().getEnable() != null) {
                wirelessBandBean.getGuest().setEnable(wirelessBandBean2.getGuest().getEnable());
            }
            if (wirelessBandBean2.getGuest().getSsid() != null) {
                wirelessBandBean.getGuest().setSsid(wirelessBandBean2.getGuest().getSsid());
            }
            if ((wirelessBandBean2.getGuest().getEncryptionMode() != null && "none".equals(wirelessBandBean2.getGuest().getEncryptionMode())) || "owe".equals(wirelessBandBean2.getGuest().getEncryptionMode()) || wirelessBandBean2.getGuest().getPassword() != null) {
                wirelessBandBean.getGuest().setPassword(wirelessBandBean2.getGuest().getPassword());
            }
            if (wirelessBandBean2.getGuest().getNeedSetVlan() != null) {
                wirelessBandBean.getGuest().setNeedSetVlan(wirelessBandBean2.getGuest().getNeedSetVlan());
            }
            if (wirelessBandBean2.getGuest().getVlanId() != null) {
                wirelessBandBean.getGuest().setVlanId(wirelessBandBean2.getGuest().getVlanId());
            }
            if (wirelessBandBean2.getGuest().getHostIsolation() != null) {
                wirelessBandBean.getGuest().setHostIsolation(wirelessBandBean2.getGuest().getHostIsolation());
            }
            if (wirelessBandBean2.getGuest().getEnableWPA3() != null) {
                wirelessBandBean.getGuest().setEnableWPA3(wirelessBandBean2.getGuest().getEnableWPA3());
            }
            if (wirelessBandBean2.getGuest().getEncryptionMode() != null) {
                wirelessBandBean.getGuest().setEncryptionMode(wirelessBandBean2.getGuest().getEncryptionMode());
            }
            Integer accessDuration = wirelessBandBean2.getGuest().getAccessDuration();
            Integer remainTime = wirelessBandBean2.getGuest().getRemainTime();
            if (accessDuration != null) {
                wirelessBandBean.getGuest().setAccessDuration(accessDuration);
            }
            if (remainTime != null || accessDuration == null || accessDuration.intValue() <= 0) {
                wirelessBandBean.getGuest().setRemainTime(remainTime);
            } else {
                wirelessBandBean.getGuest().setRemainTime(Integer.valueOf(accessDuration.intValue() - 1));
            }
            if (wirelessBandBean2.getGuest().getBandwidthLimit() != null) {
                wirelessBandBean.getGuest().setBandwidthLimit(wirelessBandBean2.getGuest().getBandwidthLimit());
            }
        }
    }

    private WirelessInfoBean Z(WirelessHostBean wirelessHostBean, WirelessHostBean wirelessHostBean2, WirelessHostBean wirelessHostBean3) {
        WirelessInfoBean wirelessInfoBean = new WirelessInfoBean();
        if (this.f70968a.getBandOn2G4() != null) {
            wirelessInfoBean.setBandOn2G4(X(wirelessHostBean));
        }
        if (this.f70968a.getBandOn5G1() != null) {
            wirelessInfoBean.setBandOn5G1(X(wirelessHostBean2));
        }
        if (this.f70968a.getBandOn5G2() != null) {
            wirelessInfoBean.setBandOn5G2(X(wirelessHostBean3));
        }
        if (this.f70968a.getBandOn60G() != null) {
            wirelessInfoBean.setBandOn60G(X(wirelessHostBean2));
        }
        return wirelessInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean Z0(long j10, Throwable th2) throws Exception {
        return G1(j10);
    }

    private void Z1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean2 != null && wirelessBandBean2.getHost() != null && j10 >= wirelessBandBean2.getHost().getTimestamp()) {
            wirelessBandBean.setTimestamp(Math.max(j10, wirelessBandBean.getTimestamp()));
            wirelessBandBean.getHost().setTimestamp(j10);
            if (wirelessBandBean2.getHost().getEnable() != null) {
                wirelessBandBean.getHost().setEnable(wirelessBandBean2.getHost().getEnable());
            }
            if (wirelessBandBean2.getHost().getSsid() != null) {
                wirelessBandBean.getHost().setSsid(wirelessBandBean2.getHost().getSsid());
            }
            if (wirelessBandBean2.getHost().getPassword() != null) {
                wirelessBandBean.getHost().setPassword(wirelessBandBean2.getHost().getPassword());
            }
            if (wirelessBandBean2.getHost().getEnableHideSSID() != null) {
                wirelessBandBean.getHost().setEnableHideSSID(wirelessBandBean2.getHost().getEnableHideSSID());
            }
            if (wirelessBandBean2.getHost().getEnableWPA3() != null) {
                wirelessBandBean.getHost().setEnableWPA3(wirelessBandBean2.getHost().getEnableWPA3());
            }
            if (wirelessBandBean2.getHost().getEncryptionMode() != null) {
                wirelessBandBean.getHost().setEncryptionMode(wirelessBandBean2.getHost().getEncryptionMode());
            }
        }
    }

    private WirelessInfoBean a0(boolean z10, WirelessBandBean wirelessBandBean) {
        WirelessInfoBean Y = Y(wirelessBandBean, wirelessBandBean, wirelessBandBean);
        if (z10) {
            if (this.f70968a.getBandOn6G() != null) {
                Y.setBandOn6G(wirelessBandBean);
            }
            if (this.f70968a.getBandOn6G2() != null) {
                Y.setBandOn6G2(wirelessBandBean);
            }
        }
        return Y;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a1(boolean z10) throws Exception {
        if (z10) {
            r0().subscribe();
        }
    }

    private void a2(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean2 != null && wirelessBandBean2.getIot() != null && j10 >= wirelessBandBean2.getIot().getTimestamp()) {
            wirelessBandBean.setTimestamp(Math.max(j10, wirelessBandBean.getTimestamp()));
            wirelessBandBean.getIot().setTimestamp(j10);
            if (wirelessBandBean2.getIot().getSsid() != null) {
                wirelessBandBean.getIot().setSsid(wirelessBandBean2.getIot().getSsid());
            }
            if (wirelessBandBean2.getIot().getPassword() != null) {
                wirelessBandBean.getIot().setPassword(wirelessBandBean2.getIot().getPassword());
            }
            if (wirelessBandBean2.getIot().getNeedSetVlan() != null) {
                wirelessBandBean.getIot().setNeedSetVlan(wirelessBandBean2.getIot().getNeedSetVlan());
            }
            if (wirelessBandBean2.getIot().getVlanId() != null) {
                wirelessBandBean.getIot().setVlanId(wirelessBandBean2.getIot().getVlanId());
            }
            if (wirelessBandBean2.getIot().getEnableWPA3() != null) {
                wirelessBandBean.getIot().setEnableWPA3(wirelessBandBean2.getIot().getEnableWPA3());
            }
            if (wirelessBandBean2.getIot().getEncryptionMode() != null) {
                wirelessBandBean.getIot().setEncryptionMode(wirelessBandBean2.getIot().getEncryptionMode());
            }
            if (wirelessBandBean2.getIot().getEnable() != null) {
                wirelessBandBean.getIot().setEnable(wirelessBandBean2.getIot().getEnable());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean b1(k kVar) {
        return (kVar == null || kVar.c() == null) ? this.f70968a : (WirelessInfoBean) kVar.c();
    }

    private void b2(WirelessBandBean wirelessBandBean, long j10, WirelessIoTBean wirelessIoTBean) {
        if (wirelessBandBean != null && wirelessIoTBean != null && wirelessBandBean.getIot() != null) {
            wirelessBandBean.setTimestamp(j10);
            wirelessBandBean.getIot().setTimestamp(j10);
            if (wirelessIoTBean.getSsid() != null) {
                wirelessBandBean.getIot().setSsid(wirelessIoTBean.getSsid());
            }
            if (wirelessIoTBean.getPassword() != null) {
                wirelessBandBean.getIot().setPassword(wirelessIoTBean.getPassword());
            }
            if (wirelessIoTBean.getEnable() != null) {
                wirelessBandBean.getIot().setEnable(wirelessIoTBean.getEnable());
            }
            if (wirelessIoTBean.getNeedSetVlan() != null) {
                wirelessBandBean.getIot().setNeedSetVlan(wirelessIoTBean.getNeedSetVlan());
            }
            if (wirelessIoTBean.getVlanId() != null) {
                wirelessBandBean.getIot().setVlanId(wirelessIoTBean.getVlanId());
            }
            if (wirelessIoTBean.getEnableWPA3() != null) {
                wirelessBandBean.getIot().setEnableWPA3(wirelessIoTBean.getEnableWPA3());
            }
            if (wirelessIoTBean.getEncryptionMode() != null) {
                wirelessBandBean.getIot().setEncryptionMode(wirelessIoTBean.getEncryptionMode());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessMloInfoBean c1(k kVar) {
        return (kVar == null || kVar.c() == null) ? this.f70969b : (WirelessMloInfoBean) kVar.c();
    }

    private void c2(long j10, WirelessHostBean wirelessHostBean, WirelessHostBean wirelessHostBean2) {
        V1(this.f70970c.getBandOn6G(), j10, wirelessHostBean);
        if (!(this.f70970c.getBandOn6G() == null || this.f70970c.getBandOn6G().getGuest() == null || wirelessHostBean.isEnable())) {
            this.f70970c.getBandOn6G().getGuest().setEnable(Boolean.FALSE);
        }
        V1(this.f70970c.getBandOn6G2(), j10, wirelessHostBean2);
        if (!(this.f70970c.getBandOn6G2() == null || this.f70970c.getBandOn6G2().getGuest() == null || wirelessHostBean2.isEnable())) {
            this.f70970c.getBandOn6G2().getGuest().setEnable(Boolean.FALSE);
        }
        this.f70970c.setTimestamp(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessMloInfoBean d1(WirelessMloInfoBean wirelessMloInfoBean) throws Exception {
        this.f70969b = wirelessMloInfoBean;
        return wirelessMloInfoBean;
    }

    private void d2(long j10, WirelessHostBean wirelessHostBean, WirelessHostBean wirelessHostBean2, WirelessHostBean wirelessHostBean3) {
        V1(this.f70970c.getBandOn2G4(), j10, wirelessHostBean);
        V1(this.f70970c.getBandOn5G1(), j10, wirelessHostBean2);
        V1(this.f70970c.getBandOn5G2(), j10, wirelessHostBean3);
        V1(this.f70970c.getBandOn60G(), j10, wirelessHostBean2);
        this.f70970c.setTimestamp(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean e1() throws Exception {
        return this.f70970c;
    }

    private void e2(long j10, boolean z10, boolean z11) {
        Boolean bool;
        Boolean bool2;
        long j11;
        WirelessBandBean wirelessBandBean;
        MeshWirelessRepository meshWirelessRepository;
        if (this.f70970c == null) {
            if (this.f70968a == null) {
                this.f70968a = new WirelessInfoBean();
            }
            u0();
        }
        if (z11) {
            Boolean wirelessHostBand6G1Enable = this.f70968a.getWirelessHostBand6G1Enable();
            Boolean wirelessHostBand6G2Enable = this.f70968a.getWirelessHostBand6G2Enable();
            boolean z12 = (this.f70968a == null || !Boolean.FALSE.equals(wirelessHostBand6G1Enable)) ? z10 : false;
            if (this.f70968a != null && Boolean.FALSE.equals(wirelessHostBand6G2Enable)) {
                z10 = false;
            }
            W1(this.f70970c.getBandOn6G(), j10, Boolean.valueOf(z12), (Boolean) null);
            wirelessBandBean = this.f70970c.getBandOn6G2();
            bool2 = Boolean.valueOf(z10);
            bool = null;
            meshWirelessRepository = this;
            j11 = j10;
        } else {
            bool = null;
            meshWirelessRepository = this;
            j11 = j10;
            meshWirelessRepository.W1(this.f70970c.getBandOn2G4(), j11, Boolean.valueOf(z10), (Boolean) null);
            meshWirelessRepository.W1(this.f70970c.getBandOn5G1(), j11, Boolean.valueOf(z10), (Boolean) null);
            meshWirelessRepository.W1(this.f70970c.getBandOn5G2(), j11, Boolean.valueOf(z10), (Boolean) null);
            wirelessBandBean = this.f70970c.getBandOn60G();
            bool2 = Boolean.valueOf(z10);
        }
        meshWirelessRepository.W1(wirelessBandBean, j11, bool2, bool);
        this.f70970c.setTimestamp(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean f1(long j10, Boolean bool) throws Exception {
        return k2(j10);
    }

    private void f2(long j10, boolean z10) {
        if (!(this.f70970c.getBandOn2G4() == null || this.f70970c.getBandOn2G4().getAmazonFFS() == null)) {
            this.f70970c.getBandOn2G4().setTimestamp(j10);
            this.f70970c.getBandOn2G4().getAmazonFFS().setEnable(Boolean.valueOf(z10));
            this.f70970c.getBandOn2G4().getAmazonFFS().setTimestamp(j10);
        }
        this.f70970c.setTimestamp(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean g1(long j10, Throwable th2) throws Exception {
        return E1(j10);
    }

    private void g2(long j10, boolean z10) {
        long j11 = j10;
        W1(this.f70970c.getBandOn2G4(), j11, (Boolean) null, Boolean.valueOf(z10));
        W1(this.f70970c.getBandOn5G1(), j11, (Boolean) null, Boolean.valueOf(z10));
        W1(this.f70970c.getBandOn5G2(), j11, (Boolean) null, Boolean.valueOf(z10));
        W1(this.f70970c.getBandOn60G(), j11, (Boolean) null, Boolean.valueOf(z10));
        W1(this.f70970c.getBandOn6G(), j11, (Boolean) null, Boolean.valueOf(z10));
        W1(this.f70970c.getBandOn6G2(), j11, (Boolean) null, Boolean.valueOf(z10));
        this.f70970c.setTimestamp(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h1(WirelessInfoBean wirelessInfoBean) throws Exception {
        this.f70968a = wirelessInfoBean;
        if (!((c) this.networkContext).i9()) {
            this.f70968a.setBandOn5G2((WirelessBandBean) null);
        }
        if (!((c) this.networkContext).j9()) {
            this.f70968a.setBandOn6G2((WirelessBandBean) null);
        }
        this.f70970c = (WirelessInfoBean) a.a(this.f70968a);
    }

    /* access modifiers changed from: private */
    /* renamed from: h2 */
    public WirelessInfoBean i1(long j10, WirelessInfoBean wirelessInfoBean) {
        if (wirelessInfoBean.getBandOn2G4() != null) {
            U1(this.f70970c.getBandOn2G4(), j10, wirelessInfoBean.getBandOn2G4().getGuest());
        }
        if (wirelessInfoBean.getBandOn5G1() != null) {
            U1(this.f70970c.getBandOn5G1(), j10, wirelessInfoBean.getBandOn5G1().getGuest());
        }
        if (wirelessInfoBean.getBandOn5G2() != null) {
            U1(this.f70970c.getBandOn5G2(), j10, wirelessInfoBean.getBandOn5G2().getGuest());
        }
        if (wirelessInfoBean.getBandOn60G() != null) {
            U1(this.f70970c.getBandOn60G(), j10, wirelessInfoBean.getBandOn60G().getGuest());
        }
        if (wirelessInfoBean.getBandOn6G() != null) {
            U1(this.f70970c.getBandOn6G(), j10, wirelessInfoBean.getBandOn6G().getGuest());
        }
        if (wirelessInfoBean.getBandOn6G2() != null) {
            U1(this.f70970c.getBandOn6G2(), j10, wirelessInfoBean.getBandOn6G2().getGuest());
        }
        this.f70970c.setTimestamp(j10);
        return this.f70970c;
    }

    /* access modifiers changed from: private */
    /* renamed from: i2 */
    public WirelessInfoBean t1(long j10, WirelessInfoBean wirelessInfoBean) {
        if (wirelessInfoBean.getBandOn2G4() != null) {
            b2(this.f70970c.getBandOn2G4(), j10, wirelessInfoBean.getBandOn2G4().getIot());
        }
        if (wirelessInfoBean.getBandOn5G1() != null) {
            b2(this.f70970c.getBandOn5G1(), j10, wirelessInfoBean.getBandOn5G1().getIot());
        }
        if (wirelessInfoBean.getBandOn5G2() != null) {
            b2(this.f70970c.getBandOn5G2(), j10, wirelessInfoBean.getBandOn5G2().getIot());
        }
        if (wirelessInfoBean.getBandOn60G() != null) {
            b2(this.f70970c.getBandOn60G(), j10, wirelessInfoBean.getBandOn60G().getIot());
        }
        if (wirelessInfoBean.getBandOn6G() != null) {
            b2(this.f70970c.getBandOn6G(), j10, wirelessInfoBean.getBandOn6G().getIot());
        }
        if (wirelessInfoBean.getBandOn6G2() != null) {
            b2(this.f70970c.getBandOn6G2(), j10, wirelessInfoBean.getBandOn6G2().getIot());
        }
        this.f70970c.setTimestamp(j10);
        return this.f70970c;
    }

    private WirelessBandBean j0() {
        WirelessBandBean wirelessBandBean = new WirelessBandBean();
        WirelessHostBean wirelessHostBean = new WirelessHostBean();
        wirelessHostBean.setEnable(Boolean.valueOf((this.f70968a.getBandOn2G4() == null || this.f70968a.getBandOn2G4().getHost() == null) ? true : this.f70968a.getBandOn2G4().getHost().isEnable()));
        wirelessBandBean.setHost(wirelessHostBean);
        return wirelessBandBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean j1(long j10, Boolean bool) throws Exception {
        return k2(j10);
    }

    private WirelessInfoBean j2(long j10) {
        X1(this.f70968a.getBandOn2G4(), this.f70970c.getBandOn2G4(), j10);
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        wirelessInfoBean.setTimestamp(Math.max(j10, wirelessInfoBean.getTimestamp()));
        return this.f70968a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean k1(long j10, Throwable th2) throws Exception {
        return E1(j10);
    }

    private WirelessInfoBean k2(long j10) {
        Y1(this.f70968a.getBandOn2G4(), this.f70970c.getBandOn2G4(), j10);
        Y1(this.f70968a.getBandOn5G1(), this.f70970c.getBandOn5G1(), j10);
        Y1(this.f70968a.getBandOn5G2(), this.f70970c.getBandOn5G2(), j10);
        Y1(this.f70968a.getBandOn60G(), this.f70970c.getBandOn60G(), j10);
        Y1(this.f70968a.getBandOn6G(), this.f70970c.getBandOn6G(), j10);
        Y1(this.f70968a.getBandOn6G2(), this.f70970c.getBandOn6G2(), j10);
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        wirelessInfoBean.setTimestamp(Math.max(j10, wirelessInfoBean.getTimestamp()));
        return this.f70968a;
    }

    private WirelessInfoBean l2(long j10) {
        Z1(this.f70968a.getBandOn2G4(), this.f70970c.getBandOn2G4(), j10);
        Z1(this.f70968a.getBandOn5G1(), this.f70970c.getBandOn5G1(), j10);
        Z1(this.f70968a.getBandOn5G2(), this.f70970c.getBandOn5G2(), j10);
        Z1(this.f70968a.getBandOn60G(), this.f70970c.getBandOn60G(), j10);
        Z1(this.f70968a.getBandOn6G(), this.f70970c.getBandOn6G(), j10);
        Z1(this.f70968a.getBandOn6G2(), this.f70970c.getBandOn6G2(), j10);
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        wirelessInfoBean.setTimestamp(Math.max(j10, wirelessInfoBean.getTimestamp()));
        return this.f70968a;
    }

    private WirelessInfoBean m2(long j10) {
        a2(this.f70968a.getBandOn2G4(), this.f70970c.getBandOn2G4(), j10);
        a2(this.f70968a.getBandOn5G1(), this.f70970c.getBandOn5G1(), j10);
        a2(this.f70968a.getBandOn5G2(), this.f70970c.getBandOn5G2(), j10);
        a2(this.f70968a.getBandOn60G(), this.f70970c.getBandOn60G(), j10);
        a2(this.f70968a.getBandOn6G(), this.f70970c.getBandOn6G(), j10);
        a2(this.f70968a.getBandOn6G2(), this.f70970c.getBandOn6G2(), j10);
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        wirelessInfoBean.setTimestamp(Math.max(j10, wirelessInfoBean.getTimestamp()));
        return this.f70968a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n1() throws Exception {
        n0().subscribe();
    }

    private void n2(WirelessMloInfoBean wirelessMloInfoBean) {
        if (this.f70969b == null) {
            this.f70969b = wirelessMloInfoBean;
            return;
        }
        WirelessMloBean mlo = wirelessMloInfoBean.getMlo();
        if (this.f70969b.getMlo() == null) {
            this.f70969b.setMlo(mlo);
            return;
        }
        if (mlo.getEnable() != null) {
            this.f70969b.getMlo().setEnable(mlo.getEnable());
        }
        if (mlo.getSsid() != null) {
            this.f70969b.getMlo().setSsid(mlo.getSsid());
        }
        if (mlo.getPassword() != null) {
            this.f70969b.getMlo().setPassword(mlo.getPassword());
        }
        if (mlo.getEncryptionMode() != null) {
            this.f70969b.getMlo().setEncryptionMode(mlo.getEncryptionMode());
        }
        this.f70969b.getMlo().setEnableHideSsid(mlo.isEnableHideSsid());
        if (mlo.getBand() != null) {
            this.f70969b.getMlo().setBand(mlo.getBand());
        }
        if (mlo.getBandList() != null) {
            this.f70969b.getMlo().setBandList(mlo.getBandList());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean o1(long j10, Boolean bool) throws Exception {
        return l2(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean p1(long j10, Throwable th2) throws Exception {
        return F1(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean q1() throws Exception {
        return this.f70970c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean r1(o oVar, Boolean bool) throws Exception {
        WirelessInfoBean wirelessInfoBean = (WirelessInfoBean) oVar.apply(bool);
        if (!(wirelessInfoBean == null || wirelessInfoBean.getBandOn2G4() == null || wirelessInfoBean.getBandOn2G4().getHost() == null || wirelessInfoBean.getBandOn2G4().getHost().getSsid() == null)) {
            ((c) this.networkContext).f0(wirelessInfoBean.getBandOn2G4().getHost().getSsid());
        }
        return wirelessInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean s1(o oVar, Throwable th2) throws Exception {
        WirelessInfoBean wirelessInfoBean = (WirelessInfoBean) oVar.apply(th2);
        if (wirelessInfoBean == null || wirelessInfoBean.getBandOn2G4() == null || wirelessInfoBean.getBandOn2G4().getHost() == null || wirelessInfoBean.getBandOn2G4().getHost().getSsid() == null) {
            return null;
        }
        ((c) this.networkContext).f0(wirelessInfoBean.getBandOn2G4().getHost().getSsid());
        return null;
    }

    /* access modifiers changed from: private */
    public WirelessInfoBean t0(WirelessInfoBean wirelessInfoBean) {
        if (wirelessInfoBean != null) {
            this.f70968a = wirelessInfoBean;
            if (!((c) this.networkContext).i9()) {
                this.f70968a.setBandOn5G2((WirelessBandBean) null);
            }
            if (!((c) this.networkContext).j9()) {
                this.f70968a.setBandOn6G2((WirelessBandBean) null);
            }
            u0();
        } else if (this.f70968a == null) {
            WirelessInfoBean wirelessInfoBean2 = new WirelessInfoBean();
            this.f70968a = wirelessInfoBean2;
            this.f70970c = (WirelessInfoBean) a.a(wirelessInfoBean2);
        }
        WirelessHostBean l02 = l0(f70962i);
        if (!(l02 == null || l02.getSsid() == null)) {
            ((c) this.networkContext).f0(l02.getSsid());
        }
        return this.f70968a;
    }

    private void u0() {
        this.f70970c = (WirelessInfoBean) a.a(this.f70968a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean u1(long j10, Boolean bool) throws Exception {
        return m2(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessInfoBean v1(long j10, Throwable th2) throws Exception {
        return G1(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessMloInfoBean w1(WirelessMloInfoBean wirelessMloInfoBean, Boolean bool) throws Exception {
        n2(wirelessMloInfoBean);
        return this.f70969b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessMloInfoBean x1(Throwable th2) throws Exception {
        return this.f70969b;
    }

    private boolean z1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, long j10) {
        if (wirelessBandBean == null || wirelessBandBean.getAmazonFFS() == null || j10 < wirelessBandBean.getAmazonFFS().getTimestamp()) {
            return false;
        }
        wirelessBandBean.setTimestamp(Math.min(wirelessBandBean2.getTimestamp(), wirelessBandBean.getTimestamp()));
        wirelessBandBean.getAmazonFFS().setTimestamp(wirelessBandBean2.getAmazonFFS().getTimestamp());
        wirelessBandBean.getAmazonFFS().setEnable(wirelessBandBean2.getAmazonFFS().getEnable());
        return true;
    }

    public boolean A0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessHostBand6GEnable();
    }

    public boolean B0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessGuestBand6GEnable();
    }

    public boolean C0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessGuestBand2G4Enable();
    }

    public boolean D0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessGuestBand5GEnable();
    }

    public boolean E0() {
        return F0() || B0();
    }

    public boolean F0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessGuestBandEnable();
    }

    public boolean G0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessHostBand2G4Enable();
    }

    public boolean H0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessHostBand5GEnable();
    }

    public io.reactivex.a H1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, WirelessBandBean wirelessBandBean3, WirelessBandBean wirelessBandBean4, WirelessBandBean wirelessBandBean5) {
        return M1(W(wirelessBandBean, wirelessBandBean2, wirelessBandBean3, wirelessBandBean4, wirelessBandBean5));
    }

    public boolean I0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessIoTBand2G4Enable();
    }

    public void I1() {
        this.mNetworkDataStoreDAO.O0((String) null, false);
    }

    public boolean J0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isWirelessIoTBand5GEnable();
    }

    public void J1() {
        this.mNetworkDataStoreDAO.P0((String) null);
    }

    public boolean K0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        return wirelessInfoBean != null && wirelessInfoBean.isIoTEnable();
    }

    public io.reactivex.a K1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2) {
        return M1(U(wirelessBandBean, wirelessBandBean2));
    }

    public boolean L0() {
        WirelessMloInfoBean wirelessMloInfoBean = this.f70969b;
        return wirelessMloInfoBean != null && wirelessMloInfoBean.is6GEnable();
    }

    public io.reactivex.a L1(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, WirelessBandBean wirelessBandBean3) {
        return M1(Y(wirelessBandBean, wirelessBandBean2, wirelessBandBean3));
    }

    public boolean M0() {
        WirelessMloInfoBean wirelessMloInfoBean = this.f70969b;
        return wirelessMloInfoBean != null && wirelessMloInfoBean.isEnable();
    }

    public io.reactivex.a M1(WirelessInfoBean wirelessInfoBean) {
        long currentTimeMillis = System.currentTimeMillis();
        return R1(wirelessInfoBean, new r0(this, currentTimeMillis, wirelessInfoBean), new s0(this, currentTimeMillis), new t0(this, currentTimeMillis));
    }

    public io.reactivex.a N0(boolean z10, boolean z11) {
        long currentTimeMillis = System.currentTimeMillis();
        return R1(R(currentTimeMillis, z10, z11), new x0(this), new o(this, currentTimeMillis), new p(this, currentTimeMillis));
    }

    public io.reactivex.a N1(Boolean bool, Boolean bool2, String str, String str2, boolean z10, Boolean bool3, String str3) {
        long currentTimeMillis = System.currentTimeMillis();
        return z.just(new WirelessHostBean(false, str, str2, Boolean.valueOf(z10), bool3, str3)).map(new l0(this, currentTimeMillis, bool, bool2)).flatMapCompletable(new m0(this, currentTimeMillis)).M(new n0(this));
    }

    public io.reactivex.a O1(WirelessHostBean wirelessHostBean) {
        long currentTimeMillis = System.currentTimeMillis();
        return m1(T(currentTimeMillis, wirelessHostBean, wirelessHostBean, wirelessHostBean), currentTimeMillis);
    }

    public io.reactivex.a P1(WirelessHostBean wirelessHostBean, WirelessHostBean wirelessHostBean2, WirelessHostBean wirelessHostBean3) {
        long currentTimeMillis = System.currentTimeMillis();
        return m1(T(currentTimeMillis, wirelessHostBean, wirelessHostBean2, wirelessHostBean3), currentTimeMillis);
    }

    /* renamed from: Q1 */
    public io.reactivex.a m1(WirelessInfoBean wirelessInfoBean, long j10) {
        return R1(wirelessInfoBean, new b0(this), new c0(this, j10), new d0(this, j10));
    }

    public io.reactivex.a S1(WirelessInfoBean wirelessInfoBean) {
        long currentTimeMillis = System.currentTimeMillis();
        return R1(wirelessInfoBean, new v(this, currentTimeMillis, wirelessInfoBean), new w(this, currentTimeMillis), new x(this, currentTimeMillis));
    }

    public io.reactivex.a T1(WirelessMloInfoBean wirelessMloInfoBean) {
        return postRequestForSet(r.f56365m7, wirelessMloInfoBean, Boolean.class, WirelessMloInfoBean.class, Boolean.TRUE, (Callable) null, new f0(this, wirelessMloInfoBean), new g0(this), f70961h, this.f70972e).t0();
    }

    public WirelessInfoBean Y(WirelessBandBean wirelessBandBean, WirelessBandBean wirelessBandBean2, WirelessBandBean wirelessBandBean3) {
        WirelessInfoBean wirelessInfoBean = new WirelessInfoBean();
        if (this.f70968a.getBandOn2G4() != null) {
            wirelessInfoBean.setBandOn2G4(wirelessBandBean);
        }
        if (this.f70968a.getBandOn5G1() != null) {
            wirelessInfoBean.setBandOn5G1(wirelessBandBean2);
        }
        if (this.f70968a.getBandOn5G2() != null) {
            wirelessInfoBean.setBandOn5G2(wirelessBandBean3);
        }
        if (this.f70968a.getBandOn60G() != null) {
            wirelessInfoBean.setBandOn60G(wirelessBandBean2);
        }
        return wirelessInfoBean;
    }

    public io.reactivex.a b0(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return R1(Q(currentTimeMillis, z10), new u0(this), new v0(this, currentTimeMillis), new w0(this, currentTimeMillis));
    }

    public io.reactivex.a c0(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return R1(P(currentTimeMillis, z10, false), new h0(this), new i0(this, currentTimeMillis), new k0(this, currentTimeMillis));
    }

    public io.reactivex.a d0(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return R1(P(currentTimeMillis, z10, true), new o0(this), new p0(this, currentTimeMillis), new q0(this, currentTimeMillis));
    }

    public io.reactivex.a e0(WirelessInfoBean wirelessInfoBean) {
        long currentTimeMillis = System.currentTimeMillis();
        return R1(wirelessInfoBean, new n(this, currentTimeMillis, wirelessInfoBean), new y(this, currentTimeMillis), new j0(this, currentTimeMillis));
    }

    public io.reactivex.a f0(boolean z10) {
        WirelessMloInfoBean wirelessMloInfoBean = new WirelessMloInfoBean();
        WirelessMloInfoBean wirelessMloInfoBean2 = this.f70969b;
        boolean z11 = wirelessMloInfoBean2 == null;
        WirelessMloBean wirelessMloBean = z11 ? new WirelessMloBean() : (WirelessMloBean) a.a(wirelessMloInfoBean2.getMlo());
        wirelessMloBean.setEnable(Boolean.valueOf(z10));
        wirelessMloInfoBean.setMlo(wirelessMloBean);
        return T1(wirelessMloInfoBean).L(new s(this, z11));
    }

    public BackhaulBean g0() {
        BackhaulBean backhaulBean = new BackhaulBean();
        if (!(this.f70968a.getBandOn2G4() == null || this.f70968a.getBandOn2G4().getBackhaul() == null)) {
            ChannelBean channelBean = new ChannelBean();
            channelBean.setChannel(this.f70968a.getBandOn2G4().getBackhaul().getChannel());
            backhaulBean.setBand2G4(channelBean);
        }
        if (!(this.f70968a.getBandOn5G1() == null || this.f70968a.getBandOn5G1().getBackhaul() == null)) {
            ChannelBean channelBean2 = new ChannelBean();
            channelBean2.setChannel(this.f70968a.getBandOn5G1().getBackhaul().getChannel());
            backhaulBean.setBand5G1(channelBean2);
        }
        if (!(this.f70968a.getBandOn5G2() == null || this.f70968a.getBandOn5G2().getBackhaul() == null)) {
            ChannelBean channelBean3 = new ChannelBean();
            channelBean3.setChannel(this.f70968a.getBandOn5G2().getBackhaul().getChannel());
            backhaulBean.setBand5G2(channelBean3);
        }
        if (!(this.f70968a.getBandOn60G() == null || this.f70968a.getBandOn60G().getBackhaul() == null)) {
            ChannelBean channelBean4 = new ChannelBean();
            channelBean4.setChannel(this.f70968a.getBandOn60G().getBackhaul().getChannel());
            backhaulBean.setBand60G(channelBean4);
        }
        if (!(this.f70968a.getBandOn6G() == null || this.f70968a.getBandOn6G().getBackhaul() == null)) {
            ChannelBean channelBean5 = new ChannelBean();
            channelBean5.setChannel(this.f70968a.getBandOn6G().getBackhaul().getChannel());
            backhaulBean.setBand6G(channelBean5);
        }
        if (!(this.f70968a.getBandOn6G2() == null || this.f70968a.getBandOn6G2().getBackhaul() == null)) {
            ChannelBean channelBean6 = new ChannelBean();
            channelBean6.setChannel(this.f70968a.getBandOn6G2().getBackhaul().getChannel());
            backhaulBean.setBand6G2(channelBean6);
        }
        return backhaulBean;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f70959f;
    }

    public MeshOnboardingAttachmentBean h0() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(OnboardingDeviceModel.fromCloudModelOrDefault(((c) this.networkContext).r()), ((c) this.networkContext).F0());
        QsMasterResult qsMasterResult = new QsMasterResult();
        qsMasterResult.setMasterDeviceId(((c) this.networkContext).B());
        qsMasterResult.setDeviceColor(((c) this.networkContext).z0());
        List<Integer> G0 = ((c) this.networkContext).G0();
        if (G0 != null && !G0.isEmpty()) {
            qsMasterResult.setSupportREModelVersion(G0.get(G0.size() - 1).intValue());
        }
        List<Integer> H0 = ((c) this.networkContext).H0();
        if (H0 != null && !H0.isEmpty()) {
            qsMasterResult.setOnBoardingVersion(H0.get(H0.size() - 1).intValue());
        }
        if (((c) this.networkContext).N() || ((c) this.networkContext).O()) {
            qsMasterResult.setGroupId(((c) this.networkContext).x());
        }
        WirelessHostBean k02 = k0();
        if (k02 != null) {
            qsMasterResult.setWireless(new QsWirelessBean(k02.getSsid(), k02.getPassword()));
        }
        meshOnboardingAttachmentBean.setQsMasterResult(qsMasterResult);
        meshOnboardingAttachmentBean.setReOnBoarding(true);
        meshOnboardingAttachmentBean.setFastSwitchSetup(true);
        return meshOnboardingAttachmentBean;
    }

    public WirelessMloBean i0() {
        WirelessMloInfoBean wirelessMloInfoBean = this.f70969b;
        if (wirelessMloInfoBean == null) {
            return null;
        }
        return wirelessMloInfoBean.getMlo();
    }

    public WirelessHostBean k0() {
        WirelessHostBean l02 = l0(f70962i);
        if (l02 == null) {
            l02 = l0(f70963j);
        }
        if (l02 == null) {
            l02 = l0(f70964k);
        }
        if (l02 == null) {
            l02 = l0("band6");
        }
        return l02 == null ? l0(f70967n) : l02;
    }

    public WirelessHostBean l0(String str) {
        WirelessBandBean bandOn60G;
        if (this.f70968a == null) {
            WirelessInfoBean wirelessInfoBean = new WirelessInfoBean();
            this.f70968a = wirelessInfoBean;
            this.f70970c = (WirelessInfoBean) a.a(wirelessInfoBean);
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1396354129:
                if (str.equals(f70965l)) {
                    c10 = 0;
                    break;
                }
                break;
            case -337307374:
                if (str.equals(f70962i)) {
                    c10 = 1;
                    break;
                }
                break;
            case -337304494:
                if (str.equals(f70963j)) {
                    c10 = 2;
                    break;
                }
                break;
            case -337304493:
                if (str.equals(f70964k)) {
                    c10 = 3;
                    break;
                }
                break;
            case -337303532:
                if (str.equals(f70967n)) {
                    c10 = 4;
                    break;
                }
                break;
            case 93503649:
                if (str.equals("band6")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (this.f70968a.getBandOn60G() != null) {
                    bandOn60G = this.f70968a.getBandOn60G();
                    break;
                } else {
                    return null;
                }
            case 1:
                if (this.f70968a.getBandOn2G4() != null) {
                    bandOn60G = this.f70968a.getBandOn2G4();
                    break;
                } else {
                    return null;
                }
            case 2:
                if (this.f70968a.getBandOn5G1() != null) {
                    bandOn60G = this.f70968a.getBandOn5G1();
                    break;
                } else {
                    return null;
                }
            case 3:
                if (this.f70968a.getBandOn5G2() != null) {
                    bandOn60G = this.f70968a.getBandOn5G2();
                    break;
                } else {
                    return null;
                }
            case 4:
                if (this.f70968a.getBandOn6G2() != null) {
                    bandOn60G = this.f70968a.getBandOn6G2();
                    break;
                } else {
                    return null;
                }
            case 5:
                if (this.f70968a.getBandOn6G() != null) {
                    bandOn60G = this.f70968a.getBandOn6G();
                    break;
                } else {
                    return null;
                }
            default:
                return null;
        }
        return bandOn60G.getHost();
    }

    public LiveData<WirelessInfoBean> m0() {
        return r0.b(this.f70971d, new e0(this));
    }

    public z<WirelessInfoBean> n0() {
        return o0(new t(this), f70960g, this.f70971d);
    }

    public z<WirelessInfoBean> o0(o<WirelessInfoBean, WirelessInfoBean> oVar, String str, f0<k<WirelessInfoBean>> f0Var) {
        return postRequestForGet(r.f56357m, null, WirelessInfoBean.class, WirelessInfoBean.class, oVar, (g<Throwable>) null, str, f0Var).N1();
    }

    public LiveData<k<WirelessInfoBean>> p0() {
        return this.f70971d;
    }

    public LiveData<WirelessMloInfoBean> q0() {
        return r0.b(this.f70972e, new r(this));
    }

    public z<WirelessMloInfoBean> r0() {
        return postRequestForGet(r.f56354l7, null, WirelessMloInfoBean.class, new q(this), (g<Throwable>) null, f70961h, this.f70972e).N1();
    }

    public LiveData<k<WirelessMloInfoBean>> s0() {
        return this.f70972e;
    }

    public Boolean v0() {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        if (wirelessInfoBean == null || wirelessInfoBean.getBandOn2G4() == null) {
            return null;
        }
        boolean z10 = true;
        if (((c) this.networkContext).I5()) {
            if (this.f70968a.isWirelessIoTBand2G4Enable() && this.f70968a.getBandOn2G4().getIot() != null) {
                return Boolean.TRUE;
            }
            if (this.f70968a.isWirelessHostBand2G4Enable() && this.f70968a.getBandOn2G4().getHost() != null) {
                return Boolean.TRUE;
            }
            if (!this.f70968a.isWirelessGuestBand2G4Enable() || this.f70968a.getBandOn2G4().getGuest() == null) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        } else if (this.f70968a.isWirelessIoTBand2G4Enable() && this.f70968a.getBandOn2G4().getIot() != null && WirelessBandBean.enableIoTOnboardingEncryptionMode(this.f70968a.getBandOn2G4().getIot().getEncryptionMode())) {
            return Boolean.TRUE;
        } else {
            if (this.f70968a.isWirelessHostBand2G4Enable() && this.f70968a.getBandOn2G4().getHost() != null && WirelessBandBean.enableIoTOnboardingEncryptionMode(this.f70968a.getBandOn2G4().getHost().getEncryptionMode())) {
                return Boolean.TRUE;
            }
            if (!this.f70968a.isWirelessGuestBand2G4Enable() || this.f70968a.getBandOn2G4().getGuest() == null || !WirelessBandBean.enableIoTOnboardingEncryptionMode(this.f70968a.getBandOn2G4().getGuest().getEncryptionMode())) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    public boolean w0() {
        if (k0() == null || ((c) this.networkContext).j() == null) {
            return false;
        }
        if (((c) this.networkContext).f7()) {
            return true;
        }
        List<Integer> H0 = ((c) this.networkContext).H0();
        int intValue = (H0 == null || H0.isEmpty()) ? 1 : H0.get(H0.size() - 1).intValue();
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(((c) this.networkContext).r());
        return fromModelOrDefault == null ? intValue > 2 : fromModelOrDefault.isPureReOnboardingEnable(false, intValue);
    }

    public boolean x0() {
        if (!((c) this.networkContext).X2() || ((c) this.networkContext).t3()) {
            return false;
        }
        return !((c) this.networkContext).h6();
    }

    public z<Boolean> y0() {
        return this.mNetworkDataStoreDAO.f0((String) null);
    }

    public void y1(boolean z10) {
        WirelessInfoBean wirelessInfoBean = this.f70968a;
        if (wirelessInfoBean != null && wirelessInfoBean.getBandOn6G() != null && this.f70968a.getBandOn6G().getHost() != null) {
            this.f70968a.getBandOn6G().getHost().setEnable(Boolean.valueOf(z10));
            this.f70971d.n(k.m(this.f70968a));
        }
    }

    public z<Boolean> z0() {
        return this.mNetworkDataStoreDAO.g0((String) null);
    }
}
