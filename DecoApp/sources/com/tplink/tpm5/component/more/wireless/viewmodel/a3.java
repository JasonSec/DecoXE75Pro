package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.SaveResultType;
import com.tplink.tpm5.component.analysis.bean.WirelessModifyAnalysisBean;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.afc.repository.h;
import com.tplink.tpm5.component.more.wireless.bean.WirelessBandCardBean;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class a3 extends f3 {

    /* renamed from: w2  reason: collision with root package name */
    private static final long f71702w2 = 5;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f71703x2 = 2;
    private final a V1 = new a();
    private WirelessHostBean Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private WirelessHostBean f71704b1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private final d0<Boolean> f71705b2;

    /* renamed from: i1  reason: collision with root package name */
    private WirelessInfoBean f71706i1 = null;

    /* renamed from: i2  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f71707i2;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f71708v1 = false;

    /* renamed from: v2  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f71709v2;

    /* renamed from: x1  reason: collision with root package name */
    private final h f71710x1;

    /* renamed from: y1  reason: collision with root package name */
    private final e f71711y1;

    public a3(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Boolean> d0Var = new d0<>();
        this.f71705b2 = d0Var;
        this.f71707i2 = new SingleLiveEvent<>();
        this.f71709v2 = new SingleLiveEvent2<>();
        h hVar = (h) t.a(this.f60585c, h.class);
        this.f71710x1 = hVar;
        this.f71711y1 = (e) t.a(this.f60585c, e.class);
        this.f71756h.r(this.f71753e.p0(), new y2(this));
        d0Var.r(hVar.m(), new z2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, boolean z10, boolean z11, String str3, Throwable th2) throws Exception {
        Throwable th3 = th2;
        if (th3 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th3).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
        N1(str, str2, wirelessSettingAdvancedBean, z10, z11, str3, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 B1(AfcSettingBean afcSettingBean) throws Exception {
        if (afcSettingBean.isAfcLoading()) {
            return z.empty();
        }
        this.f71708v1 = false;
        return z.never();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(b bVar) throws Exception {
        J1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g E1(Boolean bool) throws Exception {
        return bool.booleanValue() ? this.f71710x1.E((List<String>) null) : this.f71710x1.B(true);
    }

    private io.reactivex.a G1(WirelessHostBean wirelessHostBean, WirelessHostBean wirelessHostBean2, WirelessHostBean wirelessHostBean3) {
        boolean z10 = true;
        boolean z11 = l1() && !m1();
        boolean z12 = !l1() && m1();
        boolean z13 = wirelessHostBean.isEnable() && !wirelessHostBean2.isEnable() && !wirelessHostBean3.isEnable();
        if (wirelessHostBean.isEnable() || (!wirelessHostBean2.isEnable() && !wirelessHostBean3.isEnable())) {
            z10 = false;
        }
        if (!z11 || !z10) {
            return (!z13 || !z12) ? io.reactivex.a.w() : this.f71753e.O1(wirelessHostBean);
        }
        if (!wirelessHostBean2.isEnable()) {
            wirelessHostBean2 = wirelessHostBean3;
        }
        return this.f71753e.O1(wirelessHostBean2);
    }

    private void L0(List<WirelessBandCardBean> list, WirelessHostBean wirelessHostBean, int i10) {
        WirelessBandCardBean wirelessBandCardBean = new WirelessBandCardBean(wirelessHostBean);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i10));
        wirelessBandCardBean.setBands(arrayList);
        list.add(wirelessBandCardBean);
    }

    private void L1(List<WirelessBandCardBean> list, WirelessHostBean wirelessHostBean, int i10) {
        boolean z10;
        Iterator<WirelessBandCardBean> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            }
            WirelessBandCardBean next = it2.next();
            if (next.containsBandFrom(wirelessHostBean)) {
                List<Integer> bands = next.getBands();
                bands.add(Integer.valueOf(i10));
                next.setBands(bands);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            L0(list, wirelessHostBean, i10);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean M0(java.lang.String r10, java.lang.String r11, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r12, java.lang.String r13) {
        /*
            r9 = this;
            boolean r0 = r9.b0()
            r1 = 0
            if (r0 == 0) goto L_0x0013
            java.lang.String r0 = "owe"
            boolean r0 = r0.equals(r13)
        L_0x000d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7 = r0
            goto L_0x001f
        L_0x0013:
            boolean r0 = r9.t0()
            if (r0 == 0) goto L_0x001e
            boolean r0 = r9.s0(r13)
            goto L_0x000d
        L_0x001e:
            r7 = r1
        L_0x001f:
            boolean r0 = r9.q0()
            if (r0 != 0) goto L_0x0027
            r8 = r1
            goto L_0x0028
        L_0x0027:
            r8 = r13
        L_0x0028:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r13 = new com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean
            r3 = 0
            boolean r12 = r12.isHideSSID()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r12)
            r2 = r13
            r4 = r10
            r5 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.a3.M0(java.lang.String, java.lang.String, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean, java.lang.String):com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean");
    }

    private void M1(boolean z10, String str, String str2, Boolean bool, String str3, boolean z11) {
        if (this.f71704b1 != null) {
            WirelessModifyAnalysisBean wirelessModifyAnalysisBean = new WirelessModifyAnalysisBean();
            if (!Objects.equals(Boolean.valueOf(this.f71704b1.isEnable()), Boolean.valueOf(z10))) {
                GenericDevice j10 = this.f60585c.j();
                wirelessModifyAnalysisBean.setStatus(z10 ? "Dedicated_Backhaul" : "Wi-Fi&Backhaul");
                if (j10 != null) {
                    wirelessModifyAnalysisBean.setDeviceModel(j10.getDeviceModel());
                }
            }
            if (str2 != null) {
                wirelessModifyAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str2).name().toLowerCase());
            }
            if (!TextUtils.equals(this.f71704b1.getSsid(), str)) {
                wirelessModifyAnalysisBean.setSsid(true);
            }
            if (!TextUtils.equals(this.f71704b1.getPassword(), str2)) {
                wirelessModifyAnalysisBean.setPassword(true);
            }
            if (!Objects.equals(Boolean.valueOf(this.f71704b1.isEnableHideSSID()), bool)) {
                wirelessModifyAnalysisBean.setHideSSid(bool.booleanValue());
            }
            if (!TextUtils.equals(this.f71704b1.getEncryptionMode(), str3)) {
                wirelessModifyAnalysisBean.setMode(str3);
            }
            wirelessModifyAnalysisBean.setSaveResult(z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
            sk.c.k().v(a.b.K, a.C0470a.f59167m2, wirelessModifyAnalysisBean.toString());
        }
    }

    private void N1(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, boolean z10, boolean z11, String str3, boolean z12) {
        if (this.Z != null) {
            WirelessModifyAnalysisBean wirelessModifyAnalysisBean = new WirelessModifyAnalysisBean();
            boolean z13 = true;
            if (!TextUtils.equals(this.Z.getSsid(), str)) {
                wirelessModifyAnalysisBean.setSsid(true);
            }
            if (!TextUtils.equals(this.Z.getPassword(), str2)) {
                wirelessModifyAnalysisBean.setPassword(true);
            }
            if (str2 != null) {
                wirelessModifyAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str2).name().toLowerCase());
            }
            if (this.Z.isEnableHideSSID() == wirelessSettingAdvancedBean.isHideSSID() || !wirelessSettingAdvancedBean.isHideSSID()) {
                z13 = false;
            }
            wirelessModifyAnalysisBean.setHideSSid(z13);
            ArrayList arrayList = new ArrayList();
            if (!Objects.equals(wirelessSettingAdvancedBean.getEnable2G4(), Boolean.valueOf(z10)) || !Objects.equals(wirelessSettingAdvancedBean.getEnable5G1(), Boolean.valueOf(z11))) {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(wirelessSettingAdvancedBean.getEnable2G4())) {
                    arrayList.add("band2");
                }
                if (bool.equals(wirelessSettingAdvancedBean.getEnable5G1()) || bool.equals(wirelessSettingAdvancedBean.getEnable5G2())) {
                    arrayList.add("band5");
                }
                wirelessModifyAnalysisBean.setBand(arrayList);
            }
            if (!TextUtils.equals(this.Z.getEncryptionMode(), str3)) {
                wirelessModifyAnalysisBean.setMode(str3);
            }
            wirelessModifyAnalysisBean.setSaveResult(z12 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
            sk.c.k().v(a.b.K, a.C0470a.f59132h2, wirelessModifyAnalysisBean.toString());
        }
    }

    private String Q0(List<Integer> list) {
        Application application;
        int i10;
        if (list.size() == 1) {
            return W0(list.get(0));
        }
        if (list.contains(1)) {
            application = getApplication();
            i10 = R.string.wireless_band_2_4_band_5_title;
        } else {
            application = getApplication();
            i10 = R.string.wireless_band_5_network;
        }
        return application.getString(i10);
    }

    private String W0(Integer num) {
        Application application;
        int i10;
        if (num.intValue() == 4) {
            application = getApplication();
            i10 = R.string.wireless_band_6_network;
        } else if (num.intValue() == 5) {
            application = getApplication();
            i10 = R.string.wireless_band_62_network;
        } else if (num.intValue() == 1) {
            application = getApplication();
            i10 = R.string.wireless_band_2_4_network;
        } else if (num.intValue() == 2) {
            application = getApplication();
            i10 = R.string.wireless_band_5_1_network;
        } else if (num.intValue() != 3) {
            return null;
        } else {
            application = getApplication();
            i10 = R.string.wireless_band_5_2_network;
        }
        return application.getString(i10);
    }

    /* access modifiers changed from: private */
    public void Z0(k<WirelessInfoBean> kVar) {
        WirelessHostBean wirelessHostBean;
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
            if (this.f71706i1 == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.f71706i1 = c10;
            }
            if (this.Z == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.Z = c10.getAnyWirelessHost();
            }
            if (this.f71704b1 == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.f71704b1 = c10.getWirelessHost6G();
            }
            if (p1() && c10.getBandOn6G() != null) {
                boolean z10 = P0().f() != null && !P0().f().isEnable();
                if (z10 && (wirelessHostBean = this.f71704b1) != null) {
                    wirelessHostBean.setEnable(Boolean.FALSE);
                }
                if (z10 && c10.getBandOn6G().getHost() != null) {
                    c10.getBandOn6G().getHost().setEnable(Boolean.FALSE);
                }
            }
            this.f71756h.n(c10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(AfcSettingBean afcSettingBean) {
        if (afcSettingBean != null) {
            this.f71705b2.n(Boolean.valueOf(afcSettingBean.isEnable() && afcSettingBean.isAfcLoading()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(boolean z10, b bVar) throws Exception {
        this.f71757i.n(null);
        this.f71709v2.n(null);
        if (z10 && !n1()) {
            K1(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 u1(Long l10) throws Exception {
        return this.f71753e.r0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(boolean z10, String str, String str2, boolean z11, String str3) throws Exception {
        z.timer(1000, TimeUnit.MILLISECONDS).flatMap(new q2(this)).subscribe();
        this.f71757i.n(0);
        this.f71709v2.n(0);
        M1(z10, str, str2, Boolean.valueOf(z11), str3, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(boolean z10, String str, String str2, boolean z11, String str3, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f71757i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f71757i.n(1);
        }
        this.f71709v2.n(1);
        M1(z10, str, str2, Boolean.valueOf(z11), str3, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g x1(WirelessSettingAdvancedBean wirelessSettingAdvancedBean, WirelessHostBean wirelessHostBean) throws Exception {
        Boolean bool = Boolean.TRUE;
        WirelessHostBean merge = wirelessHostBean.merge(bool.equals(wirelessSettingAdvancedBean.getEnable2G4()));
        WirelessHostBean merge2 = wirelessHostBean.merge(bool.equals(wirelessSettingAdvancedBean.getEnable5G1()));
        WirelessHostBean merge3 = wirelessHostBean.merge(bool.equals(wirelessSettingAdvancedBean.getEnable5G2()));
        return G1(merge, merge2, merge3).l(this.f71753e.P1(merge, merge2, merge3));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(b bVar) throws Exception {
        this.f71757i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, boolean z10, boolean z11, String str3) throws Exception {
        this.f71757i.n(0);
        N1(str, str2, wirelessSettingAdvancedBean, z10, z11, str3, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0076  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F1(boolean r21, boolean r22, java.lang.String r23, java.lang.String r24, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r25, java.lang.String r26) {
        /*
            r20 = this;
            r7 = r20
            r8 = r22
            boolean r0 = r25.isHideSSID()
            r1 = 1
            r2 = 0
            if (r8 != 0) goto L_0x003d
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r7.f71704b1
            if (r0 != 0) goto L_0x0012
            r0 = r2
            goto L_0x0016
        L_0x0012:
            java.lang.String r0 = r0.getSsid()
        L_0x0016:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r3 = r7.f71704b1
            if (r3 != 0) goto L_0x001c
            r3 = r2
            goto L_0x0020
        L_0x001c:
            java.lang.String r3 = r3.getPassword()
        L_0x0020:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r4 = r7.f71704b1
            if (r4 != 0) goto L_0x0026
            r4 = r2
            goto L_0x002a
        L_0x0026:
            java.lang.String r4 = r4.getEncryptionMode()
        L_0x002a:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r5 = r7.f71704b1
            if (r5 == 0) goto L_0x0036
            boolean r5 = r5.isEnableHideSSID()
            if (r5 == 0) goto L_0x0036
            r5 = r1
            goto L_0x0037
        L_0x0036:
            r5 = 0
        L_0x0037:
            r17 = r0
            r6 = r3
            r18 = r5
            goto L_0x0045
        L_0x003d:
            r17 = r23
            r6 = r24
            r4 = r26
            r18 = r0
        L_0x0045:
            if (r8 == 0) goto L_0x004f
            r0 = r21
            boolean r0 = r7.g(r1, r6, r4, r0)
            if (r0 == 0) goto L_0x00b2
        L_0x004f:
            boolean r0 = r20.b0()
            if (r0 == 0) goto L_0x0061
            java.lang.String r0 = "owe"
            boolean r0 = r0.equals(r4)
        L_0x005b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r15 = r0
            goto L_0x006d
        L_0x0061:
            boolean r0 = r20.t0()
            if (r0 == 0) goto L_0x006c
            boolean r0 = r7.s0(r4)
            goto L_0x005b
        L_0x006c:
            r15 = r2
        L_0x006d:
            boolean r0 = r20.q0()
            if (r0 != 0) goto L_0x0076
            r19 = r2
            goto L_0x0078
        L_0x0076:
            r19 = r4
        L_0x0078:
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r9 = r7.f71753e
            java.lang.Boolean r10 = r25.getEnable6G1()
            java.lang.Boolean r11 = r25.getEnable6G2()
            r12 = r17
            r13 = r6
            r14 = r18
            r16 = r19
            io.reactivex.a r0 = r9.N1(r10, r11, r12, r13, r14, r15, r16)
            com.tplink.tpm5.component.more.wireless.viewmodel.v2 r1 = new com.tplink.tpm5.component.more.wireless.viewmodel.v2
            r1.<init>(r7, r8)
            io.reactivex.a r9 = r0.R(r1)
            com.tplink.tpm5.component.more.wireless.viewmodel.w2 r10 = new com.tplink.tpm5.component.more.wireless.viewmodel.w2
            r0 = r10
            r1 = r20
            r2 = r22
            r3 = r17
            r4 = r6
            r5 = r18
            r11 = r6
            r6 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.tplink.tpm5.component.more.wireless.viewmodel.x2 r12 = new com.tplink.tpm5.component.more.wireless.viewmodel.x2
            r0 = r12
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.L0(r10, r12)
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.a3.F1(boolean, boolean, java.lang.String, java.lang.String, com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean, java.lang.String):void");
    }

    public void H1(boolean z10, String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, String str3) {
        String str4 = str2;
        String str5 = str3;
        if (g(false, str4, str5, z10)) {
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean2 = (WirelessSettingAdvancedBean) com.tplink.libtputility.serialize.a.a(wirelessSettingAdvancedBean);
            boolean G0 = this.f71753e.G0();
            boolean H0 = this.f71753e.H0();
            io.reactivex.a R = z.just(M0(str, str4, wirelessSettingAdvancedBean, str5)).flatMapCompletable(new m2(this, wirelessSettingAdvancedBean2)).R(new n2(this));
            String str6 = str;
            String str7 = str2;
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean3 = wirelessSettingAdvancedBean2;
            boolean z11 = G0;
            boolean z12 = H0;
            o2 o2Var = r0;
            o2 o2Var2 = new o2(this, str6, str7, wirelessSettingAdvancedBean3, z11, z12, str3);
            p2 p2Var = r0;
            p2 p2Var2 = new p2(this, str6, str7, wirelessSettingAdvancedBean3, z11, z12, str3);
            R.L0(o2Var, p2Var);
        }
    }

    public void I1() {
        J1();
        if (this.f60585c.k9() && this.f71710x1.r()) {
            this.V1.b(this.f71710x1.l().flatMap(new t2(this)).repeatWhen(new u2()).subscribe());
        }
    }

    public void J1() {
        this.V1.e();
    }

    public void K1(boolean z10) {
        if (this.f60585c.k9() && this.f71710x1.r()) {
            this.f71708v1 = z10;
            this.f71710x1.A();
            z.just(Boolean.valueOf(z10)).flatMapCompletable(new l2(this)).R(new r2(this)).L(new s2(this)).N0(io.reactivex.schedulers.b.d()).J0();
        }
    }

    public void N0(boolean z10) {
        this.f71753e.b0(z10).J0();
    }

    @NonNull
    public n<Integer, String> O0(@NonNull List<String> list) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.i()) {
            if (list.contains(next.getDeviceId()) && OnboardingDeviceModel.fromModelOrDefault(next.getDeviceModel()).isOutdoor()) {
                arrayList.add(next);
            }
        }
        int min = Math.min(2, arrayList.size());
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < min; i10++) {
            if (i10 == min - 1) {
                str = ((GenericDevice) arrayList.get(i10)).getDeviceNickname();
            } else {
                sb2.append(((GenericDevice) arrayList.get(i10)).getDeviceNickname());
                str = ", ";
            }
            sb2.append(str);
        }
        if (arrayList.size() > 2) {
            sb2.append(getApplication().getString(R.string.mp_ad_afc_device_name_etc));
        }
        return new n<>(Integer.valueOf(arrayList.size()), sb2.toString());
    }

    public LiveData<AfcSettingBean> P0() {
        return this.f71710x1.m();
    }

    public Boolean R0() {
        WirelessInfoBean wirelessInfoBean = this.f71706i1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessHostBand6G1Enable();
    }

    public Boolean S0() {
        WirelessInfoBean wirelessInfoBean = this.f71706i1;
        if (wirelessInfoBean == null) {
            return null;
        }
        return wirelessInfoBean.getWirelessHostBand6G2Enable();
    }

    public List<WirelessBandCardBean> T0(WirelessInfoBean wirelessInfoBean) {
        ArrayList<WirelessBandCardBean> arrayList = new ArrayList<>();
        if (wirelessInfoBean == null) {
            return arrayList;
        }
        WirelessHostBean wirelessHostBean = null;
        WirelessHostBean host = wirelessInfoBean.getBandOn2G4() != null ? wirelessInfoBean.getBandOn2G4().getHost() : null;
        WirelessHostBean host2 = wirelessInfoBean.getBandOn5G1() != null ? wirelessInfoBean.getBandOn5G1().getHost() : null;
        WirelessHostBean host3 = wirelessInfoBean.getBandOn5G2() != null ? wirelessInfoBean.getBandOn5G2().getHost() : null;
        WirelessHostBean host4 = wirelessInfoBean.getBandOn6G() != null ? wirelessInfoBean.getBandOn6G().getHost() : null;
        if (wirelessInfoBean.getBandOn6G2() != null) {
            wirelessHostBean = wirelessInfoBean.getBandOn6G2().getHost();
        }
        if (host != null) {
            L1(arrayList, host, 1);
        }
        if (host2 != null) {
            L1(arrayList, host2, 2);
        }
        if (host3 != null) {
            L1(arrayList, host3, 3);
        }
        if (host4 != null) {
            L0(arrayList, host4, 4);
        }
        if (wirelessHostBean != null) {
            L0(arrayList, wirelessHostBean, 5);
        }
        for (WirelessBandCardBean wirelessBandCardBean : arrayList) {
            wirelessBandCardBean.setTitle(Q0(wirelessBandCardBean.getBands()));
        }
        return arrayList;
    }

    public LiveData<Boolean> U0() {
        return this.f71707i2;
    }

    public LiveData<Boolean> V0() {
        return this.f71705b2;
    }

    public void X0() {
        ArrayList arrayList = new ArrayList();
        if (Q()) {
            arrayList.add(this.f71755g.v());
        }
        if (k1()) {
            arrayList.add(this.f71711y1.i());
        }
        z.mergeDelayError(arrayList, 1).subscribe();
        E();
    }

    public LiveData<Integer> Y0() {
        return this.f71709v2;
    }

    public void a1() {
        this.f71707i2.q(Boolean.TRUE);
    }

    public boolean b1(List<String> list) {
        HashMap hashMap = new HashMap();
        for (GenericDevice next : this.f60585c.i()) {
            hashMap.put(next.getDeviceId(), next);
        }
        for (String str : list) {
            GenericDevice genericDevice = (GenericDevice) hashMap.get(str);
            if (genericDevice != null && OnboardingDeviceModel.fromModelOrDefault(genericDevice.getDeviceModel()).isOutdoor()) {
                return true;
            }
        }
        return false;
    }

    public boolean c1(String str, String str2, String str3, WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        WirelessHostBean wirelessHostBean = this.Z;
        if (wirelessHostBean != null) {
            String encryptionMode = wirelessHostBean.getEncryptionMode();
            String password = this.Z.getPassword();
            if ("none".equals(encryptionMode) || "owe".equals(encryptionMode)) {
                password = "";
            }
            this.f71765q = !TextUtils.equals(this.Z.getSsid(), str) || !TextUtils.equals(password, str2);
            Boolean valueOf = t0() ? Boolean.valueOf(s0(str3)) : null;
            if (!q0()) {
                str3 = null;
            }
            return this.f71765q || !Objects.equals(wirelessSettingAdvancedBean.getEnable2G4(), this.f71706i1.getWirelessHostBand2G4Enable()) || !Objects.equals(wirelessSettingAdvancedBean.getEnable5G1(), this.f71706i1.getWirelessHostBand5G1Enable()) || !Objects.equals(wirelessSettingAdvancedBean.getEnable5G2(), this.f71706i1.getWirelessHostBand5G2Enable()) || (t0() && !Objects.equals(valueOf, this.Z.getEnableWPA3())) || !Objects.equals(str3, encryptionMode) || this.Z.isEnableHideSSID() != wirelessSettingAdvancedBean.isHideSSID();
        }
        this.f71765q = false;
        return false;
    }

    public boolean d1(String str, String str2, WirelessSettingAdvancedBean wirelessSettingAdvancedBean, String str3, boolean z10) {
        boolean isHideSSID = wirelessSettingAdvancedBean.isHideSSID();
        if (this.f71704b1 != null) {
            Boolean wirelessHostBand6G1Enable = this.f71706i1.getWirelessHostBand6G1Enable();
            Boolean wirelessHostBand6G2Enable = this.f71706i1.getWirelessHostBand6G2Enable();
            if (z10) {
                String encryptionMode = this.f71704b1.getEncryptionMode();
                String password = this.f71704b1.getPassword();
                if ("none".equals(encryptionMode) || "owe".equals(encryptionMode)) {
                    password = "";
                }
                this.f71765q = !TextUtils.equals(this.f71704b1.getSsid(), str) || !TextUtils.equals(password, str2);
                boolean z11 = !Objects.equals(wirelessHostBand6G1Enable, wirelessSettingAdvancedBean.getEnable6G1()) || !Objects.equals(wirelessHostBand6G2Enable, wirelessSettingAdvancedBean.getEnable6G2());
                if (!this.f71765q && this.f71704b1.isEnableHideSSID() == isHideSSID && TextUtils.equals(encryptionMode, str3) && !z11) {
                    return false;
                }
            } else {
                Boolean bool = Boolean.TRUE;
                if (!bool.equals(wirelessHostBand6G1Enable) && !bool.equals(wirelessHostBand6G2Enable)) {
                    return false;
                }
            }
            return true;
        }
        this.f71765q = false;
        return false;
    }

    public boolean e1() {
        return this.f60585c.U0() && this.f71710x1.r();
    }

    public boolean f1() {
        return this.f60585c.a1();
    }

    public Boolean g1(Boolean bool) {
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
        return Boolean.valueOf(bool2.equals(this.f71706i1.getWirelessHostBand5G1Enable()) && !bool2.equals(this.f71706i1.getWirelessGuestBand5G1Enable()) && !bool2.equals(this.f71706i1.getWirelessIoTBand5G1Enable()) && !bool2.equals(bool3));
    }

    public Boolean h1(Boolean bool) {
        if (bool == null) {
            return null;
        }
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(bool2.equals(this.f71706i1.getWirelessHostBand5G1Enable()) && !bool2.equals(this.f71706i1.getWirelessGuestBand5G2Enable()) && !bool2.equals(this.f71706i1.getWirelessIoTBand5G2Enable()));
    }

    public Boolean i1(Boolean bool) {
        k f10;
        WirelessMloBean mlo;
        Boolean bool2 = null;
        if (bool == null) {
            return null;
        }
        Boolean bool3 = Boolean.TRUE;
        if (bool3.equals(bool)) {
            return Boolean.FALSE;
        }
        if (!(!g0() || (f10 = this.f71753e.s0().f()) == null || f10.c() == null || (mlo = ((WirelessMloInfoBean) f10.c()).getMlo()) == null || !mlo.isEnable() || mlo.getBand() == null)) {
            bool2 = Boolean.valueOf(mlo.getBand().contains("band6"));
        }
        return Boolean.valueOf(bool3.equals(this.f71706i1.getWirelessHostBand6G1Enable()) && !bool3.equals(bool2));
    }

    public Boolean j1(Boolean bool) {
        if (bool == null) {
            return null;
        }
        Boolean bool2 = Boolean.TRUE;
        return bool2.equals(bool) ? Boolean.FALSE : Boolean.valueOf(bool2.equals(this.f71706i1.getWirelessHostBand6G2Enable()));
    }

    public boolean k1() {
        return this.f60585c.C1();
    }

    public boolean l1() {
        return this.f71753e.G0();
    }

    public boolean m1() {
        return this.f71753e.H0();
    }

    public boolean n1() {
        return this.f71753e.A0();
    }

    public boolean o1() {
        return this.f71708v1;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        J1();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r0 = P0().f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean p1() {
        /*
            r3 = this;
            boolean r0 = r3.q1()
            r1 = 0
            if (r0 == 0) goto L_0x0024
            com.tplink.tpm5.component.more.afc.repository.h r0 = r3.f71710x1
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x0024
            androidx.lifecycle.LiveData r0 = r3.P0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean r0 = (com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean) r0
            if (r0 == 0) goto L_0x0024
            java.lang.String r2 = "gw"
            boolean r0 = r0.isWireless6gSyncAfc(r2)
            if (r0 == 0) goto L_0x0024
            r1 = 1
        L_0x0024:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.a3.p1():boolean");
    }

    public boolean q1() {
        return this.f60585c.k9() && this.f71710x1.r();
    }

    public boolean r1() {
        return !U() && !j0();
    }

    /* access modifiers changed from: protected */
    public String v() {
        return f3.f71747u;
    }
}
