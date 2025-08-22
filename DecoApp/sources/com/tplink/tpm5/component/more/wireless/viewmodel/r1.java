package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.SaveResultAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SaveResultType;
import com.tplink.tpm5.component.analysis.bean.WirelessModifyAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.vlan.repository.k;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessSpecBean;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class r1 extends f3 {
    private WirelessGuestBean V1 = null;
    private final SingleLiveEvent2<Boolean> Z = new SingleLiveEvent2<>();

    /* renamed from: b1  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f71870b1 = new SingleLiveEvent2<>();

    /* renamed from: b2  reason: collision with root package name */
    private final int f71871b2 = 3;

    /* renamed from: i1  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f71872i1 = new SingleLiveEvent2<>();

    /* renamed from: i2  reason: collision with root package name */
    private final int f71873i2 = 1024;

    /* renamed from: v1  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f71874v1 = new SingleLiveEvent2<>();

    /* renamed from: v2  reason: collision with root package name */
    private VlanBean f71875v2 = null;

    /* renamed from: x1  reason: collision with root package name */
    private WirelessInfoBean f71876x1 = null;

    /* renamed from: y1  reason: collision with root package name */
    private WirelessGuestBean f71877y1 = null;

    public r1(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        this.f71756h.r(this.f71753e.p0(), new o1(this));
        this.f71756h.r(((k) t.a(this.f60585c, k.class)).C(), new p1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(b bVar) throws Exception {
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, boolean z10, boolean z11, String str3) throws Exception {
        this.f71757i.n(0);
        K2();
        V2(str, str2, wirelessSettingAdvancedBean, z10, z11, str3, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, boolean z10, boolean z11, String str3, Throwable th2) throws Exception {
        Throwable th3 = th2;
        if (th3 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th3).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
        V2(str, str2, wirelessSettingAdvancedBean, z10, z11, str3, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(b bVar) throws Exception {
        this.f71757i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2() throws Exception {
        this.f71757i.n(0);
        K2();
    }

    /* access modifiers changed from: private */
    public void G1(com.tplink.apps.extensions.resource.k<WirelessInfoBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            WirelessInfoBean c10 = kVar.c();
            this.f71759k = c10.isRequireStrongPassword();
            boolean isIspStrongPsw = c10.isIspStrongPsw();
            this.f71760l = isIspStrongPsw;
            if (this.f71759k && isIspStrongPsw && c10.getSpec() != null) {
                this.f71761m = c10.getSpec().getPswValidRegx();
                this.f71763o = c10.getSpec().getPswRequisite().getMinDigits();
                this.f71764p = c10.getSpec().getPswRequisite().getMaxDigits();
                this.f71762n = c10.getSpec().getPasswordStrength();
            }
            if (this.f71876x1 == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.f71876x1 = c10;
            }
            if (this.f71877y1 == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.f71877y1 = c10.getAnyWirelessGuest();
            }
            if (this.V1 == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.V1 = c10.getWirelessGuest6G();
            }
            this.f71756h.n(c10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(b bVar) throws Exception {
        this.f71757i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2() throws Exception {
        this.f71757i.n(0);
        p.t().I2(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
        p.t().I2(false);
    }

    private boolean N1(WirelessGuestBean.BandwidthLimit bandwidthLimit, WirelessGuestBean.BandwidthLimit bandwidthLimit2) {
        if (bandwidthLimit2 == null || bandwidthLimit == null) {
            return false;
        }
        if (bandwidthLimit.isEnable() || bandwidthLimit2.isEnable()) {
            return !bandwidthLimit.equals(bandwidthLimit2);
        }
        return false;
    }

    private void N2(WirelessGuestBean.BandwidthLimit bandwidthLimit) {
        WirelessGuestBean.BandwidthLimit bandwidthLimit2 = bandwidthLimit;
        Boolean wirelessGuestBand2G4Enable = this.f71876x1.getWirelessGuestBand2G4Enable();
        Boolean wirelessGuestBand5G1Enable = this.f71876x1.getWirelessGuestBand5G1Enable();
        Boolean wirelessGuestBand5G2Enable = this.f71876x1.getWirelessGuestBand5G2Enable();
        Boolean wirelessGuestBand6G1Enable = this.f71876x1.getWirelessGuestBand6G1Enable();
        Boolean wirelessGuestBand6G2Enable = this.f71876x1.getWirelessGuestBand6G2Enable();
        WirelessGuestBean wirelessGuestBean = new WirelessGuestBean(this.f71877y1.getSsid(), this.f71877y1.getPassword(), this.f71877y1.getEnable(), this.f71877y1.getEnableWPA3(), this.f71877y1.getEncryptionMode(), this.f71877y1.getVlanId());
        wirelessGuestBean.setBandwidthLimit(bandwidthLimit2);
        WirelessGuestBean wirelessGuestBean2 = new WirelessGuestBean(this.V1.getSsid(), this.V1.getPassword(), this.V1.getEnable(), this.V1.getEnableWPA3(), this.V1.getEncryptionMode(), this.f71877y1.getVlanId());
        wirelessGuestBean2.setBandwidthLimit(bandwidthLimit2);
        MeshWirelessRepository meshWirelessRepository = this.f71753e;
        WirelessBandBean h12 = h1(wirelessGuestBean, wirelessGuestBand2G4Enable);
        WirelessBandBean h13 = h1(wirelessGuestBean, wirelessGuestBand5G1Enable);
        WirelessBandBean wirelessBandBean = null;
        WirelessBandBean h14 = wirelessGuestBand5G2Enable == null ? null : h1(wirelessGuestBean, wirelessGuestBand5G2Enable);
        WirelessBandBean h15 = wirelessGuestBand6G1Enable == null ? null : h1(wirelessGuestBean2, wirelessGuestBand6G1Enable);
        if (wirelessGuestBand6G2Enable != null) {
            wirelessBandBean = h1(wirelessGuestBean2, wirelessGuestBand6G2Enable);
        }
        meshWirelessRepository.H1(h12, h13, h14, h15, wirelessBandBean).R(new q0(this)).L0(new r0(this), new t0(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.f71877y1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean R1() {
        /*
            r1 = this;
            boolean r0 = r1.Z1()
            if (r0 == 0) goto L_0x0012
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r0 = r1.f71877y1
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.isNeedSetVlan()
            if (r0 == 0) goto L_0x0012
            r0 = 1
            goto L_0x0013
        L_0x0012:
            r0 = 0
        L_0x0013:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.r1.R1():boolean");
    }

    private void S2(int i10) {
        Boolean wirelessGuestBand2G4Enable = this.f71876x1.getWirelessGuestBand2G4Enable();
        Boolean wirelessGuestBand5G1Enable = this.f71876x1.getWirelessGuestBand5G1Enable();
        Boolean wirelessGuestBand5G2Enable = this.f71876x1.getWirelessGuestBand5G2Enable();
        Boolean wirelessGuestBand6G1Enable = this.f71876x1.getWirelessGuestBand6G1Enable();
        Boolean wirelessGuestBand6G2Enable = this.f71876x1.getWirelessGuestBand6G2Enable();
        WirelessGuestBean wirelessGuestBean = new WirelessGuestBean(this.f71877y1.getSsid(), this.f71877y1.getPassword(), (Boolean) null, this.f71877y1.getEnableWPA3(), this.f71877y1.getEncryptionMode(), Integer.valueOf(i10));
        WirelessGuestBean wirelessGuestBean2 = new WirelessGuestBean(this.V1.getSsid(), this.V1.getPassword(), (Boolean) null, this.V1.getEnableWPA3(), this.V1.getEncryptionMode(), Integer.valueOf(i10));
        MeshWirelessRepository meshWirelessRepository = this.f71753e;
        WirelessBandBean h12 = h1(wirelessGuestBean, wirelessGuestBand2G4Enable);
        WirelessBandBean h13 = h1(wirelessGuestBean, wirelessGuestBand5G1Enable);
        WirelessBandBean wirelessBandBean = null;
        WirelessBandBean h14 = wirelessGuestBand5G2Enable == null ? null : h1(wirelessGuestBean, wirelessGuestBand5G2Enable);
        WirelessBandBean h15 = wirelessGuestBand6G1Enable == null ? null : h1(wirelessGuestBean2, wirelessGuestBand6G1Enable);
        if (wirelessGuestBand6G2Enable != null) {
            wirelessBandBean = h1(wirelessGuestBean2, wirelessGuestBand6G2Enable);
        }
        meshWirelessRepository.H1(h12, h13, h14, h15, wirelessBandBean).R(new x0(this)).L0(new y0(this), new z0(this));
    }

    private void T2(String str, String str2) {
        if (("none".equals(str2) && a0()) || g(false, str, str2, false)) {
            WirelessGuestBean wirelessGuestBean = new WirelessGuestBean(this.f71877y1.getSsid(), str, Boolean.TRUE, (Boolean) null, str2);
            if (X1()) {
                wirelessGuestBean.setAccessDuration(-1);
            }
            WirelessBandBean wirelessBandBean = new WirelessBandBean();
            wirelessBandBean.setGuest(wirelessGuestBean);
            this.f71753e.L1(wirelessBandBean, wirelessBandBean, wirelessBandBean).R(new u0(this)).L0(new v0(this), new w0(this));
        }
    }

    private void U2(String str, String str2, String str3, boolean z10) {
        if (this.V1 != null) {
            WirelessModifyAnalysisBean wirelessModifyAnalysisBean = new WirelessModifyAnalysisBean();
            if (!TextUtils.equals(this.V1.getSsid(), str)) {
                wirelessModifyAnalysisBean.setSsid(true);
            }
            if (str2 != null) {
                wirelessModifyAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str2).name().toLowerCase());
            }
            if (!TextUtils.equals(this.V1.getPassword(), str2)) {
                wirelessModifyAnalysisBean.setPassword(true);
            }
            if (!Objects.equals(str3, this.V1.getEncryptionMode())) {
                wirelessModifyAnalysisBean.setMode(str3);
            }
            wirelessModifyAnalysisBean.setSaveResult(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
            sk.c.k().v(a.b.L, a.C0470a.f59167m2, wirelessModifyAnalysisBean.toString());
        }
    }

    private void V2(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, boolean z10, boolean z11, String str3, boolean z12) {
        if (this.f71877y1 != null) {
            WirelessModifyAnalysisBean wirelessModifyAnalysisBean = new WirelessModifyAnalysisBean();
            if (!TextUtils.equals(this.f71877y1.getSsid(), str)) {
                wirelessModifyAnalysisBean.setSsid(true);
            }
            if (str2 != null) {
                wirelessModifyAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str2).name().toLowerCase());
            }
            if (!TextUtils.equals(this.f71877y1.getPassword(), str2)) {
                wirelessModifyAnalysisBean.setPassword(true);
            }
            if (!Objects.equals(str3, this.f71877y1.getEncryptionMode())) {
                wirelessModifyAnalysisBean.setMode(str3);
            }
            ArrayList arrayList = new ArrayList();
            if (!Objects.equals(wirelessSettingAdvancedBean.getEnable2G4(), Boolean.valueOf(z10)) || !Objects.equals(wirelessSettingAdvancedBean.getEnable5G1(), Boolean.valueOf(z11))) {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(wirelessSettingAdvancedBean.getEnable2G4())) {
                    arrayList.add("band2");
                }
                if (bool.equals(wirelessSettingAdvancedBean.getEnable5G1())) {
                    arrayList.add("band5");
                }
                wirelessModifyAnalysisBean.setBand(arrayList);
            }
            wirelessModifyAnalysisBean.setSaveResult(z12 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
            sk.c.k().v(a.b.L, a.C0470a.f59132h2, wirelessModifyAnalysisBean.toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(b bVar) throws Exception {
        this.Z.q(null);
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2() throws Exception {
        this.Z.n(Boolean.TRUE);
        this.f71757i.n(0);
        K2();
        sk.c.k().v(a.b.L, "ActionTurnOn", new SaveResultAnalysisBean(SaveResultType.SUCCESS).toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(Throwable th2) throws Exception {
        this.Z.n(Boolean.FALSE);
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
        sk.c.k().v(a.b.L, "ActionTurnOn", new SaveResultAnalysisBean(SaveResultType.FAIL).toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(b bVar) throws Exception {
        this.Z.q(null);
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2() throws Exception {
        this.Z.n(Boolean.TRUE);
        this.f71757i.n(0);
        K2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(Throwable th2) throws Exception {
        this.Z.n(Boolean.FALSE);
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    private WirelessBandBean h1(WirelessGuestBean wirelessGuestBean, Boolean bool) {
        WirelessBandBean wirelessBandBean = new WirelessBandBean();
        wirelessBandBean.setGuest(wirelessGuestBean.merge(bool));
        return wirelessBandBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(Boolean bool) throws Exception {
        com.tplink.apps.extensions.resource.k f10 = this.f71753e.p0().f();
        boolean z10 = true;
        if (!(f10 == null || f10.c() == null)) {
            WirelessInfoBean wirelessInfoBean = (WirelessInfoBean) f10.c();
            bool = Boolean.valueOf(wirelessInfoBean.getAnyHasSetGuestNetwork() == null ? bool.booleanValue() : !wirelessInfoBean.getAnyHasSetGuestNetwork().booleanValue());
        }
        SingleLiveEvent2<Boolean> singleLiveEvent2 = this.f71874v1;
        if (!Boolean.TRUE.equals(bool) || this.f71753e.F0() || this.f71753e.B0()) {
            z10 = false;
        }
        singleLiveEvent2.n(Boolean.valueOf(z10));
    }

    private WirelessBandBean[] i1(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, String str3, Integer num) {
        Boolean enable6G1 = wirelessSettingAdvancedBean.getEnable6G1();
        Boolean enable6G2 = wirelessSettingAdvancedBean.getEnable6G2();
        WirelessGuestBean k12 = k1(str, str2, wirelessSettingAdvancedBean, str3, num);
        return new WirelessBandBean[]{h1(k12, enable6G1), h1(k12, enable6G2)};
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(b bVar) throws Exception {
        this.f71870b1.q(null);
    }

    private WirelessBandBean[] j1(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, String str3, Integer num) {
        Boolean enable2G4 = wirelessSettingAdvancedBean.getEnable2G4();
        Boolean enable5G1 = wirelessSettingAdvancedBean.getEnable5G1();
        Boolean enable5G2 = wirelessSettingAdvancedBean.getEnable5G2();
        WirelessGuestBean k12 = k1(str, str2, wirelessSettingAdvancedBean, str3, num);
        return new WirelessBandBean[]{h1(k12, enable2G4), h1(k12, enable5G1), h1(k12, enable5G2)};
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2() throws Exception {
        this.f71870b1.n(Boolean.TRUE);
        K2();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0059  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean k1(java.lang.String r10, java.lang.String r11, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r12, java.lang.String r13, java.lang.Integer r14) {
        /*
            r9 = this;
            boolean r0 = r9.b0()
            r1 = 0
            if (r0 == 0) goto L_0x0013
            java.lang.String r0 = "owe"
            boolean r0 = r0.equals(r13)
        L_0x000d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6 = r0
            goto L_0x001f
        L_0x0013:
            boolean r0 = r9.t0()
            if (r0 == 0) goto L_0x001e
            boolean r0 = r9.s0(r13)
            goto L_0x000d
        L_0x001e:
            r6 = r1
        L_0x001f:
            boolean r0 = r9.q0()
            if (r0 != 0) goto L_0x0027
            r7 = r1
            goto L_0x0028
        L_0x0027:
            r7 = r13
        L_0x0028:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r13 = new com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Integer r8 = r12.getVlanID()
            r2 = r13
            r3 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r13.setAccessDuration(r14)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean$BandwidthLimit r10 = r12.getBandwidthLimit()
            if (r10 == 0) goto L_0x0053
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean$BandwidthLimit r11 = new com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean$BandwidthLimit
            boolean r14 = r10.isEnable()
            int r0 = r10.getUpstreamBandwidth()
            int r10 = r10.getDownstreamBandwidth()
            r11.<init>(r14, r0, r10)
            r13.setBandwidthLimit(r11)
        L_0x0053:
            java.lang.Boolean r10 = r12.getIsolation()
            if (r10 == 0) goto L_0x0060
            java.lang.Boolean r10 = r12.getIsolation()
            r13.setHostIsolation(r10)
        L_0x0060:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.r1.k1(java.lang.String, java.lang.String, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean, java.lang.String, java.lang.Integer):com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(Throwable th2) throws Exception {
        this.f71870b1.n(Boolean.FALSE);
    }

    private boolean l1(Integer num) {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10;
        if (!R1()) {
            return true;
        }
        if (num == null || num.intValue() < 3 || num.intValue() > 1024) {
            singleLiveEvent2 = this.f71757i;
            i10 = -6;
        } else {
            VlanBean vlanBean = this.f71875v2;
            if (vlanBean == null || !vlanBean.getEnable().booleanValue() || this.f71875v2.getVlanId() != num.intValue()) {
                return true;
            }
            singleLiveEvent2 = this.f71757i;
            i10 = s.a.f56600w0;
        }
        singleLiveEvent2.q(Integer.valueOf(i10));
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar != null) {
            this.f71875v2 = (VlanBean) kVar.c();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(String str, String str2, String str3, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
        U2(str, str2, str3, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(b bVar) throws Exception {
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(String str, String str2, String str3) throws Exception {
        this.f71757i.n(0);
        K2();
        U2(str, str2, str3, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(b bVar) throws Exception {
        this.f71757i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2() throws Exception {
        this.f71757i.n(0);
        K2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(b bVar) throws Exception {
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(String str, String str2, WirelessInfoBean wirelessInfoBean) throws Exception {
        if (wirelessInfoBean == null || wirelessInfoBean.getAnyWirelessGuest() == null) {
            this.f71757i.n(1);
            return;
        }
        this.f71876x1 = wirelessInfoBean;
        this.f71877y1 = wirelessInfoBean.getAnyWirelessGuest();
        T2(str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(b bVar) throws Exception {
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(WirelessGuestBean.BandwidthLimit bandwidthLimit, WirelessInfoBean wirelessInfoBean) throws Exception {
        if (wirelessInfoBean == null || wirelessInfoBean.getAnyWirelessGuest() == null) {
            this.f71757i.n(1);
            return;
        }
        this.f71876x1 = wirelessInfoBean;
        this.f71877y1 = wirelessInfoBean.getAnyWirelessGuest();
        this.V1 = wirelessInfoBean.getWirelessGuest6G();
        N2(bandwidthLimit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(b bVar) throws Exception {
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(int i10, WirelessInfoBean wirelessInfoBean) throws Exception {
        if (wirelessInfoBean == null || wirelessInfoBean.getAnyWirelessGuest() == null) {
            this.f71757i.n(1);
            return;
        }
        this.f71876x1 = wirelessInfoBean;
        this.f71877y1 = wirelessInfoBean.getAnyWirelessGuest();
        this.V1 = wirelessInfoBean.getWirelessGuest6G();
        S2(i10);
    }

    public int A1() {
        return 3;
    }

    public int B1(int i10) {
        if (i10 < 3 || i10 > 1024) {
            return -6;
        }
        VlanBean vlanBean = this.f71875v2;
        if (vlanBean == null || !vlanBean.getEnable().booleanValue() || this.f71875v2.getVlanId() != i10) {
            return 0;
        }
        return s.a.f56600w0;
    }

    public WirelessGuestBean.BandwidthLimit C1() {
        WirelessGuestBean wirelessGuestBean = this.f71877y1;
        if (wirelessGuestBean == null) {
            return null;
        }
        return wirelessGuestBean.getBandwidthLimit();
    }

    public String D1(boolean z10) {
        if (z10) {
            WirelessGuestBean wirelessGuestBean = this.V1;
            if (wirelessGuestBean != null) {
                return wirelessGuestBean.getEncryptionMode();
            }
            return null;
        }
        WirelessGuestBean wirelessGuestBean2 = this.f71877y1;
        if (wirelessGuestBean2 != null) {
            return wirelessGuestBean2.getEncryptionMode();
        }
        return null;
    }

    public void E1() {
        if (!this.f60585c.y9()) {
            return;
        }
        if (this.f60585c.w9(1) || this.f60585c.w9(3)) {
            ((k) t.a(this.f60585c, k.class)).A().subscribe();
        }
    }

    public LiveData<Boolean> F1() {
        return this.Z;
    }

    public boolean H1(boolean z10, String str, String str2, String str3, Integer num, WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        boolean z11;
        if (this.f71877y1 != null) {
            Boolean wirelessGuestBand2G4Enable = this.f71876x1.getWirelessGuestBand2G4Enable();
            Boolean wirelessGuestBand5G1Enable = this.f71876x1.getWirelessGuestBand5G1Enable();
            Boolean wirelessGuestBand5G2Enable = this.f71876x1.getWirelessGuestBand5G2Enable();
            if (z10) {
                String encryptionMode = this.f71877y1.getEncryptionMode();
                String password = this.f71877y1.getPassword();
                if ("none".equals(encryptionMode) || "owe".equals(encryptionMode)) {
                    password = null;
                }
                this.f71765q = !TextUtils.equals(this.f71877y1.getSsid(), str) || !TextUtils.equals(password, str2);
                if (!q0()) {
                    z11 = t0() ? !Objects.equals(Boolean.valueOf(s0(str3)), this.f71877y1.getEnableWPA3()) : false;
                    str3 = null;
                } else {
                    z11 = false;
                }
                if (!this.f71765q && Objects.equals(wirelessSettingAdvancedBean.getEnable2G4(), wirelessGuestBand2G4Enable) && Objects.equals(wirelessSettingAdvancedBean.getEnable5G1(), wirelessGuestBand5G1Enable) && Objects.equals(wirelessSettingAdvancedBean.getEnable5G2(), wirelessGuestBand5G2Enable) && ((!R1() || Objects.equals(this.f71877y1.getVlanId(), wirelessSettingAdvancedBean.getVlanID())) && !z11 && Objects.equals(str3, encryptionMode) && !N1(wirelessSettingAdvancedBean.getBandwidthLimit(), this.f71877y1.getBandwidthLimit()) && ((!Y1() || n0() || Objects.equals(wirelessSettingAdvancedBean.getIsolation(), this.f71877y1.getHostIsolation())) && Objects.equals(num, this.f71877y1.getAccessDuration())))) {
                    return false;
                }
            } else if (!this.f71876x1.isWirelessGuestBand2G4Enable() && !this.f71876x1.isWirelessGuestBand5G1Enable() && !this.f71876x1.isWirelessGuestBand5G2Enable()) {
                return false;
            }
            return true;
        }
        this.f71765q = false;
        return false;
    }

    public boolean I1(boolean z10, String str, String str2, String str3, Integer num, WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        if (this.V1 != null) {
            Boolean wirelessGuestBand6G1Enable = this.f71876x1.getWirelessGuestBand6G1Enable();
            Boolean wirelessGuestBand6G2Enable = this.f71876x1.getWirelessGuestBand6G2Enable();
            if (z10) {
                String encryptionMode = this.V1.getEncryptionMode();
                String password = this.V1.getPassword();
                if ("none".equals(encryptionMode) || "owe".equals(encryptionMode)) {
                    password = null;
                }
                boolean z11 = !TextUtils.equals(this.V1.getSsid(), str) || !TextUtils.equals(password, str2);
                this.f71765q = z11;
                if (!z11 && Objects.equals(wirelessGuestBand6G1Enable, wirelessSettingAdvancedBean.getEnable6G1()) && Objects.equals(wirelessGuestBand6G2Enable, wirelessSettingAdvancedBean.getEnable6G2()) && Objects.equals(str3, encryptionMode) && Objects.equals(wirelessSettingAdvancedBean.getBandwidthLimit(), this.V1.getBandwidthLimit()) && Objects.equals(num, this.V1.getAccessDuration())) {
                    return false;
                }
            } else {
                Boolean bool = Boolean.TRUE;
                if (!bool.equals(wirelessGuestBand6G1Enable) && !bool.equals(wirelessGuestBand6G2Enable)) {
                    return false;
                }
            }
            return true;
        }
        this.f71765q = false;
        return false;
    }

    public Boolean J1(Boolean bool) {
        com.tplink.apps.extensions.resource.k f10;
        WirelessMloBean mlo;
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool) || bool == null) {
            return Boolean.FALSE;
        }
        Boolean bool3 = null;
        if (!(!g0() || (f10 = this.f71753e.s0().f()) == null || f10.c() == null || (mlo = ((WirelessMloInfoBean) f10.c()).getMlo()) == null || !mlo.isEnable() || mlo.getBand() == null)) {
            bool3 = Boolean.valueOf(mlo.getBand().contains("band5"));
        }
        return Boolean.valueOf(!bool2.equals(this.f71876x1.getWirelessHostBand5G1Enable()) && bool2.equals(this.f71876x1.getWirelessGuestBand5G1Enable()) && !bool2.equals(this.f71876x1.getWirelessIoTBand5G1Enable()) && !bool2.equals(bool3));
    }

    public Boolean K1(Boolean bool) {
        if (bool == null) {
            return null;
        }
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!bool2.equals(this.f71876x1.getWirelessHostBand5G2Enable()) && bool2.equals(this.f71876x1.getWirelessGuestBand5G2Enable()) && !bool2.equals(this.f71876x1.getWirelessIoTBand5G2Enable()));
    }

    public void K2() {
        this.f71753e.I1();
        L2(true);
    }

    public Boolean L1(Boolean bool) {
        com.tplink.apps.extensions.resource.k f10;
        WirelessMloBean mlo;
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool) || bool == null) {
            return Boolean.FALSE;
        }
        Boolean bool3 = null;
        if (!(!g0() || (f10 = this.f71753e.s0().f()) == null || f10.c() == null || (mlo = ((WirelessMloInfoBean) f10.c()).getMlo()) == null || !mlo.isEnable() || mlo.getBand() == null)) {
            bool3 = Boolean.valueOf(mlo.getBand().contains("band6"));
        }
        return Boolean.valueOf(!bool2.equals(this.f71876x1.getWirelessHostBand6G1Enable()) && bool2.equals(this.f71876x1.getWirelessGuestBand6G1Enable()) && !bool2.equals(bool3));
    }

    public void L2(boolean z10) {
        this.f71872i1.n(Boolean.valueOf(z10));
    }

    public Boolean M1(Boolean bool) {
        if (bool == null) {
            return null;
        }
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!bool2.equals(this.f71876x1.getWirelessHostBand6G2Enable()) && bool2.equals(this.f71876x1.getWirelessGuestBand6G2Enable()));
    }

    public void M2(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, String str3, Integer num, boolean z10) {
        if (g(true, str2, str3, z10)) {
            WirelessBandBean[] i12 = i1(str, str2, wirelessSettingAdvancedBean, str3, num);
            this.f71753e.K1(i12[0], i12[1]).R(new k0(this)).L0(new l0(this, str, str2, str3), new m0(this, str, str2, str3));
        }
    }

    public boolean O1() {
        WirelessGuestBean wirelessGuestBean = this.f71877y1;
        return (wirelessGuestBean == null || wirelessGuestBean.getBandwidthLimit() == null || this.f71877y1.getBandwidthLimit().isEnable()) ? false : true;
    }

    public void O2(String str, String str2) {
        if (this.f71877y1 == null) {
            this.f71753e.n0().doOnSubscribe(new l1(this)).subscribe(new m1(this, str, str2), new n1(this));
        } else {
            T2(str, str2);
        }
        p.t().K2(str);
    }

    public boolean P1() {
        WirelessGuestBean wirelessGuestBean = this.f71877y1;
        if (wirelessGuestBean == null) {
            return false;
        }
        return (!"none".equals(wirelessGuestBean.getEncryptionMode()) && !"owe".equals(this.f71877y1.getEncryptionMode()) && TextUtils.isEmpty(this.f71877y1.getPassword())) || WirelessSpecBean.EnumWirelessPswStrength.STRONG.equals(this.f71762n);
    }

    public void P2(WirelessGuestBean.BandwidthLimit bandwidthLimit) {
        if (this.f71877y1 == null) {
            this.f71753e.n0().doOnSubscribe(new q1(this)).subscribe(new i0(this, bandwidthLimit), new j0(this));
        } else {
            N2(bandwidthLimit);
        }
    }

    public boolean Q1() {
        WirelessGuestBean wirelessGuestBean = this.f71877y1;
        return wirelessGuestBean != null && !"none".equals(wirelessGuestBean.getEncryptionMode()) && !"owe".equals(this.f71877y1.getEncryptionMode()) && !TextUtils.isEmpty(this.f71877y1.getPassword());
    }

    public void Q2(int i10) {
        if (this.f71877y1 == null) {
            this.f71753e.n0().doOnSubscribe(new s0(this)).subscribe(new d1(this, i10), new k1(this));
        } else {
            S2(i10);
        }
    }

    public void R2(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, String str3, Integer num, boolean z10) {
        if (l1(wirelessSettingAdvancedBean.getVlanID()) && g(false, str2, str3, z10)) {
            boolean T1 = T1();
            boolean U1 = U1();
            WirelessBandBean[] j12 = j1(str, str2, wirelessSettingAdvancedBean, str3, num);
            io.reactivex.a R = this.f71753e.L1(j12[0], j12[1], j12[2]).R(new h1(this));
            String str4 = str;
            String str5 = str2;
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean2 = wirelessSettingAdvancedBean;
            boolean z11 = T1;
            boolean z12 = U1;
            String str6 = str3;
            R.L0(new i1(this, str4, str5, wirelessSettingAdvancedBean2, z11, z12, str6), new j1(this, str4, str5, wirelessSettingAdvancedBean2, z11, z12, str6));
        }
    }

    public boolean S1() {
        return this.f60585c.a8();
    }

    public boolean T1() {
        return this.f71753e.C0();
    }

    public boolean U1() {
        return this.f71753e.D0();
    }

    public boolean V1() {
        return this.f71753e.B0();
    }

    public boolean W1() {
        return !T() && !j0();
    }

    public boolean X1() {
        return this.f60585c.p9();
    }

    public boolean Y1() {
        return this.f60585c.r9();
    }

    public boolean Z1() {
        return this.f60585c.y9();
    }

    public boolean a0() {
        return !c0() || Z();
    }

    public void a2(boolean z10) {
        this.f71753e.N0(z10, true).R(new a1(this)).L0(new b1(this), new c1(this));
    }

    public void m1(boolean z10) {
        this.f71753e.c0(z10).R(new e1(this)).L0(new f1(this), new g1(this));
    }

    public void n1(boolean z10) {
        this.f71753e.d0(z10).R(new n0(this)).L0(new o0(this), new p0(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r1.f71877y1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String o1() {
        /*
            r1 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r1.f60585c
            boolean r0 = r0.h9()
            if (r0 == 0) goto L_0x0019
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r0 = r1.f71877y1
            if (r0 == 0) goto L_0x0019
            java.lang.String r0 = r0.getEncryptionMode()
            if (r0 == 0) goto L_0x0019
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r0 = r1.f71877y1
            java.lang.String r0 = r0.getEncryptionMode()
            return r0
        L_0x0019:
            java.lang.String r0 = r1.q()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.r1.o1():java.lang.String");
    }

    public Boolean p1() {
        WirelessInfoBean wirelessInfoBean = this.f71876x1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessGuestBand5G1Enable();
    }

    public Boolean q1() {
        WirelessInfoBean wirelessInfoBean = this.f71876x1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessGuestBand5G2Enable();
    }

    public Boolean r1() {
        WirelessInfoBean wirelessInfoBean = this.f71876x1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessGuestBand6G1Enable();
    }

    public Boolean s1() {
        WirelessInfoBean wirelessInfoBean = this.f71876x1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessGuestBand6G2Enable();
    }

    public Boolean t1() {
        WirelessInfoBean wirelessInfoBean = this.f71876x1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessHostBand6G1Enable();
    }

    public Boolean u1() {
        WirelessInfoBean wirelessInfoBean = this.f71876x1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessHostBand6G2Enable();
    }

    /* access modifiers changed from: protected */
    public String v() {
        return f3.f71748v;
    }

    public void v1() {
        this.f71753e.y0().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new h0(this)).subscribe();
    }

    public LiveData<Boolean> w1() {
        return this.f71874v1;
    }

    public LiveData<Boolean> x1() {
        return this.f71872i1;
    }

    public LiveData<Boolean> y1() {
        return this.f71870b1;
    }

    public int z1() {
        return 1024;
    }
}
