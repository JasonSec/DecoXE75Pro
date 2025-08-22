package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class z1 extends f3 {
    public static final String V1 = "setting_type_bands";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f71922i1 = "encryption_mode";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f71923v1 = "binds_mode";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f71924x1 = "setting_type";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f71925y1 = "setting_type_encryption";
    private WirelessIoTBean Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private WirelessInfoBean f71926b1 = null;

    public z1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        this.f71756h.r(this.f71753e.p0(), new y1(this));
    }

    private WirelessBandBean E0(WirelessBandBean wirelessBandBean, boolean z10) {
        WirelessBandBean wirelessBandBean2 = new WirelessBandBean();
        WirelessIoTBean wirelessIoTBean = new WirelessIoTBean();
        wirelessIoTBean.setEnable(Boolean.valueOf(z10));
        if (!(wirelessBandBean == null || wirelessBandBean.getIot() == null)) {
            wirelessIoTBean.setSsid(wirelessBandBean.getIot().getSsid());
            wirelessIoTBean.setPassword(wirelessBandBean.getIot().getPassword());
            wirelessIoTBean.setNeedSetVlan(wirelessBandBean.getIot().getNeedSetVlan());
            wirelessIoTBean.setVlanId(wirelessBandBean.getIot().getVlanId());
            wirelessIoTBean.setEnableWPA3(wirelessBandBean.getIot().getEnableWPA3());
            wirelessIoTBean.setEncryptionMode(wirelessBandBean.getIot().getEncryptionMode());
        }
        wirelessBandBean2.setIot(wirelessIoTBean);
        return wirelessBandBean2;
    }

    private WirelessInfoBean F0(boolean z10) {
        k f10 = this.f71753e.p0().f();
        WirelessInfoBean wirelessInfoBean = f10 != null ? (WirelessInfoBean) f10.c() : null;
        WirelessInfoBean wirelessInfoBean2 = new WirelessInfoBean();
        if (wirelessInfoBean == null) {
            WirelessBandBean wirelessBandBean = new WirelessBandBean();
            WirelessIoTBean wirelessIoTBean = new WirelessIoTBean();
            wirelessIoTBean.setEnable(Boolean.valueOf(z10));
            wirelessBandBean.setIot(wirelessIoTBean);
            wirelessInfoBean2.setBandOn2G4(wirelessBandBean);
            return wirelessInfoBean2;
        }
        if (wirelessInfoBean.getBandOn2G4() != null) {
            wirelessInfoBean2.setBandOn2G4(E0(wirelessInfoBean.getBandOn2G4(), z10));
        }
        if (!z10) {
            if (wirelessInfoBean.getBandOn5G1() != null) {
                wirelessInfoBean2.setBandOn5G1(E0(wirelessInfoBean.getBandOn5G1(), false));
            }
            if (wirelessInfoBean.getBandOn5G2() != null) {
                wirelessInfoBean2.setBandOn5G2(E0(wirelessInfoBean.getBandOn5G2(), false));
            }
        }
        return wirelessInfoBean2;
    }

    private WirelessBandBean G0(WirelessIoTBean wirelessIoTBean, Boolean bool) {
        WirelessBandBean wirelessBandBean = new WirelessBandBean();
        WirelessIoTBean wirelessIoTBean2 = new WirelessIoTBean();
        wirelessIoTBean2.setEnable(bool);
        if (wirelessIoTBean != null) {
            wirelessIoTBean2.setSsid(wirelessIoTBean.getSsid());
            wirelessIoTBean2.setPassword(wirelessIoTBean.getPassword());
            wirelessIoTBean2.setNeedSetVlan(wirelessIoTBean.getNeedSetVlan());
            wirelessIoTBean2.setVlanId(wirelessIoTBean.getVlanId());
            wirelessIoTBean2.setEnableWPA3(wirelessIoTBean.getEnableWPA3());
            wirelessIoTBean2.setEncryptionMode(wirelessIoTBean.getEncryptionMode());
        }
        wirelessBandBean.setIot(wirelessIoTBean2);
        return wirelessBandBean;
    }

    private WirelessInfoBean H0(String str, String str2, Boolean bool, String str3, WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        Boolean enable2G4 = wirelessSettingAdvancedBean.getEnable2G4();
        Boolean enable5G1 = wirelessSettingAdvancedBean.getEnable5G1();
        Boolean enable5G2 = wirelessSettingAdvancedBean.getEnable5G2();
        WirelessIoTBean wirelessIoTBean = new WirelessIoTBean(str, str2, bool, str3);
        return this.f71753e.Y(G0(wirelessIoTBean, enable2G4), G0(wirelessIoTBean, enable5G1), G0(wirelessIoTBean, enable5G2));
    }

    /* access modifiers changed from: private */
    public void O0(k<WirelessInfoBean> kVar) {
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
            if (this.f71926b1 == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.f71926b1 = c10;
            }
            if (this.Z == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.Z = c10.getAnyWirelessIoT();
            }
            this.f71756h.n(c10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T0(b bVar) throws Exception {
        this.f71757i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U0() throws Exception {
        this.f71757i.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W0(b bVar) throws Exception {
        this.f71757i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(String str) throws Exception {
        this.f71757i.n(0);
        p.t().S2(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
    }

    public void I0(boolean z10) {
        this.f71753e.e0(F0(z10)).R(new v1(this)).L0(new w1(this), new x1(this));
    }

    public Boolean J0() {
        WirelessInfoBean wirelessInfoBean = this.f71926b1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessIoTBand2G4Enable();
    }

    public Boolean K0() {
        WirelessInfoBean wirelessInfoBean = this.f71926b1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessIoTBand5G1Enable();
    }

    public Boolean L0() {
        WirelessInfoBean wirelessInfoBean = this.f71926b1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessIoTBand5G2Enable();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0037, code lost:
        if (r1 != false) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<java.lang.String> M0() {
        /*
            r5 = this;
            r0 = 0
            java.util.List r0 = r5.s(r0)
            boolean r1 = r5.H()
            if (r1 == 0) goto L_0x0039
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r1 = r5.Z
            if (r1 != 0) goto L_0x001e
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r1 = r5.f71753e
            androidx.lifecycle.LiveData r1 = r1.p0()
            java.lang.Object r1 = r1.f()
            com.tplink.apps.extensions.resource.k r1 = (com.tplink.apps.extensions.resource.k) r1
            r5.O0(r1)
        L_0x001e:
            java.lang.String r1 = r5.N0()
            java.lang.String r2 = "none"
            boolean r3 = r2.equals(r1)
            java.lang.String r4 = "owe"
            if (r3 == 0) goto L_0x0030
        L_0x002c:
            r0.remove(r4)
            goto L_0x0039
        L_0x0030:
            boolean r1 = r4.equals(r1)
            r0.remove(r2)
            if (r1 == 0) goto L_0x002c
        L_0x0039:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.z1.M0():java.util.List");
    }

    public String N0() {
        WirelessIoTBean wirelessIoTBean = this.Z;
        if (wirelessIoTBean != null) {
            return wirelessIoTBean.getEncryptionMode();
        }
        return null;
    }

    public Boolean P0(Boolean bool) {
        k f10;
        WirelessMloBean mlo;
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool) || bool == null) {
            return Boolean.FALSE;
        }
        Boolean bool3 = null;
        if (!(!g0() || (f10 = this.f71753e.s0().f()) == null || f10.c() == null || (mlo = ((WirelessMloInfoBean) f10.c()).getMlo()) == null || !mlo.isEnable() || mlo.getBand() == null)) {
            bool3 = Boolean.valueOf(mlo.getBand().contains("band5"));
        }
        return Boolean.valueOf(!bool2.equals(this.f71926b1.getWirelessHostBand5G1Enable()) && !bool2.equals(this.f71926b1.getWirelessGuestBand5G1Enable()) && bool2.equals(this.f71926b1.getWirelessIoTBand5G1Enable()) && !bool2.equals(bool3));
    }

    public Boolean Q0(Boolean bool) {
        if (bool == null) {
            return null;
        }
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!bool2.equals(this.f71926b1.getWirelessHostBand5G2Enable()) && !bool2.equals(this.f71926b1.getWirelessGuestBand5G2Enable()) && bool2.equals(this.f71926b1.getWirelessIoTBand5G2Enable()));
    }

    public boolean R0(boolean z10, String str, String str2, String str3, WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        if (this.Z != null) {
            Boolean wirelessIoTBand2G4Enable = this.f71926b1.getWirelessIoTBand2G4Enable();
            Boolean wirelessIoTBand5G1Enable = this.f71926b1.getWirelessIoTBand5G1Enable();
            Boolean wirelessIoTBand5G2Enable = this.f71926b1.getWirelessIoTBand5G2Enable();
            if (z10) {
                String encryptionMode = this.Z.getEncryptionMode();
                String password = this.Z.getPassword();
                if ("none".equals(encryptionMode) || "owe".equals(encryptionMode)) {
                    password = "";
                }
                this.f71765q = !TextUtils.equals(this.Z.getSsid(), str) || !TextUtils.equals(password, str2);
                if (!q0()) {
                    str3 = null;
                }
                if (!this.f71765q && Objects.equals(wirelessSettingAdvancedBean.getEnable2G4(), wirelessIoTBand2G4Enable) && Objects.equals(wirelessSettingAdvancedBean.getEnable5G1(), wirelessIoTBand5G1Enable) && Objects.equals(wirelessSettingAdvancedBean.getEnable5G2(), wirelessIoTBand5G2Enable) && Objects.equals(str3, encryptionMode)) {
                    return false;
                }
            } else {
                Boolean bool = Boolean.TRUE;
                if (!bool.equals(wirelessIoTBand2G4Enable) && !bool.equals(wirelessIoTBand5G1Enable) && !bool.equals(wirelessIoTBand5G2Enable)) {
                    return false;
                }
            }
            return true;
        }
        this.f71765q = false;
        return false;
    }

    public boolean S0() {
        return !Y() && !j0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Z0(java.lang.String r8, java.lang.String r9, boolean r10, java.lang.String r11, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r12) {
        /*
            r7 = this;
            r0 = 0
            boolean r10 = r7.g(r0, r9, r11, r10)
            if (r10 == 0) goto L_0x0053
            boolean r10 = r7.b0()
            r0 = 0
            if (r10 == 0) goto L_0x001a
            java.lang.String r10 = "owe"
            boolean r10 = r10.equals(r11)
        L_0x0014:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r4 = r10
            goto L_0x0026
        L_0x001a:
            boolean r10 = r7.t0()
            if (r10 == 0) goto L_0x0025
            boolean r10 = r7.s0(r11)
            goto L_0x0014
        L_0x0025:
            r4 = r0
        L_0x0026:
            boolean r10 = r7.q0()
            if (r10 != 0) goto L_0x002e
            r5 = r0
            goto L_0x002f
        L_0x002e:
            r5 = r11
        L_0x002f:
            r1 = r7
            r2 = r8
            r3 = r9
            r6 = r12
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r8 = r1.H0(r2, r3, r4, r5, r6)
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r10 = r7.f71753e
            io.reactivex.a r8 = r10.S1(r8)
            com.tplink.tpm5.component.more.wireless.viewmodel.s1 r10 = new com.tplink.tpm5.component.more.wireless.viewmodel.s1
            r10.<init>(r7)
            io.reactivex.a r8 = r8.R(r10)
            com.tplink.tpm5.component.more.wireless.viewmodel.t1 r10 = new com.tplink.tpm5.component.more.wireless.viewmodel.t1
            r10.<init>(r7, r9)
            com.tplink.tpm5.component.more.wireless.viewmodel.u1 r9 = new com.tplink.tpm5.component.more.wireless.viewmodel.u1
            r9.<init>(r7)
            r8.L0(r10, r9)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.z1.Z0(java.lang.String, java.lang.String, boolean, java.lang.String, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean):void");
    }

    public List<String> s(boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("wpa2");
        arrayList.add("wpa2+wpa");
        if (a0()) {
            arrayList.add("none");
        }
        return arrayList;
    }
}
