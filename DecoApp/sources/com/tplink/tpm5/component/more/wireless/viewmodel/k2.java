package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.SaveResultType;
import com.tplink.tpm5.component.analysis.bean.WirelessModifyAnalysisBean;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.afc.repository.h;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class k2 extends f3 {

    /* renamed from: y1  reason: collision with root package name */
    private static final long f71807y1 = 5;
    private final a Z = new a();

    /* renamed from: b1  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f71808b1 = new SingleLiveEvent2<>();

    /* renamed from: i1  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f71809i1 = new SingleLiveEvent2<>();

    /* renamed from: v1  reason: collision with root package name */
    private WirelessInfoBean f71810v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private final h f71811x1;

    public k2(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        this.f71756h.r(this.f71753e.p0(), new a2(this));
        this.f71811x1 = (h) t.a(this.f60585c, h.class);
    }

    /* access modifiers changed from: private */
    public void L0(k<WirelessInfoBean> kVar) {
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
            if (this.f71810v1 == null || kVar.e() == ResourceStatus.SUCCESS) {
                this.f71810v1 = c10;
            }
            this.f71756h.n(c10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T0(boolean z10, b bVar) throws Exception {
        this.f71808b1.q(null);
        if (z10 && !R0()) {
            e1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U0() throws Exception {
        c1();
        this.f71753e.n0().subscribe();
        this.f71808b1.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V0(Throwable th2) throws Exception {
        this.f71808b1.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W0(Boolean bool) throws Exception {
        this.f71809i1.n(Boolean.valueOf(Boolean.TRUE.equals(bool) && !R0()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(boolean z10, b bVar) throws Exception {
        this.f71808b1.q(null);
        if (z10 && !R0()) {
            e1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(boolean z10, String str, String str2, String str3, boolean z11, List list) throws Exception {
        c1();
        this.f71753e.n0().subscribe();
        this.f71808b1.n(0);
        f1(z10, str, str2, str3, z11, list, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z0(boolean z10, String str, String str2, String str3, boolean z11, List list, Throwable th2) throws Exception {
        this.f71808b1.n(1);
        f1(z10, str, str2, str3, z11, list, false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 a1(AfcSettingBean afcSettingBean) throws Exception {
        return afcSettingBean.isAfcLoading() ? z.empty() : z.never();
    }

    private void e1() {
        if (O0()) {
            this.Z.e();
            this.Z.b(this.f71811x1.B(true).o(this.f71811x1.l().flatMap(new b2()).repeatWhen(new c2())).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
        }
    }

    private void f1(boolean z10, String str, String str2, String str3, boolean z11, List<String> list, boolean z12) {
        boolean z13;
        String str4 = str2;
        String str5 = str3;
        boolean z14 = z11;
        List<String> list2 = list;
        k f10 = this.f71753e.s0().f();
        WirelessModifyAnalysisBean wirelessModifyAnalysisBean = new WirelessModifyAnalysisBean();
        if (f10 != null && f10.c() != null) {
            WirelessMloBean mlo = ((WirelessMloInfoBean) f10.c()).getMlo();
            boolean z15 = true;
            boolean z16 = !TextUtils.equals(mlo.getSsid(), str);
            boolean z17 = !TextUtils.equals(mlo.getPassword(), str4);
            boolean z18 = mlo.isEnableHideSsid() != z14;
            boolean z19 = !TextUtils.equals(mlo.getEncryptionMode(), str5);
            if (list2 == null || mlo.getBand() == null) {
                z13 = false;
            } else {
                Collections.sort(list);
                Collections.sort(mlo.getBand());
                z13 = !Arrays.equals(list.toArray(), mlo.getBand().toArray());
            }
            if (str4 != null) {
                wirelessModifyAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str2).name().toLowerCase());
            }
            if (!Objects.equals(Boolean.valueOf(z10), Boolean.valueOf(mlo.isEnable()))) {
                wirelessModifyAnalysisBean.setEnable(Boolean.valueOf(z10));
            }
            if (z16) {
                wirelessModifyAnalysisBean.setSsid(true);
            }
            if (z17) {
                wirelessModifyAnalysisBean.setPassword(true);
            }
            if (!z18 || !z14) {
                z15 = false;
            }
            wirelessModifyAnalysisBean.setHideSSid(z15);
            if (z13) {
                wirelessModifyAnalysisBean.setBand(list2);
            }
            if (z19) {
                wirelessModifyAnalysisBean.setMode(str5);
            }
            wirelessModifyAnalysisBean.setSaveResult(z12 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
            sk.c.k().v(a.b.K, a.C0470a.f59096c2, wirelessModifyAnalysisBean.toString());
        }
    }

    public void H0(boolean z10) {
        this.f71753e.f0(z10).R(new h2(this, z10)).L0(new i2(this), new j2(this));
    }

    public void I0() {
        this.f71753e.z0().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new g2(this)).subscribe();
    }

    public LiveData<Boolean> J0() {
        return this.f71809i1;
    }

    public LiveData<Integer> K0() {
        return this.f71808b1;
    }

    public Boolean M0(Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool) || bool == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!bool2.equals(this.f71810v1.getWirelessHostBand5G1Enable()) && !bool2.equals(this.f71810v1.getWirelessGuestBand5G1Enable()) && !bool2.equals(this.f71810v1.getWirelessIoTBand5G1Enable()));
    }

    public Boolean N0(Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool) || bool == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!bool2.equals(this.f71810v1.getWirelessHostBand6G1Enable()) && !bool2.equals(this.f71810v1.getWirelessGuestBand6G1Enable()));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        r0 = r3.f71811x1.m().f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean O0() {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository r0 = r3.f71753e
            boolean r0 = r0.A0()
            r1 = 0
            if (r0 == 0) goto L_0x000a
            return r1
        L_0x000a:
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            boolean r0 = r0.k9()
            if (r0 == 0) goto L_0x0037
            com.tplink.tpm5.component.more.afc.repository.h r0 = r3.f71811x1
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x0037
            boolean r0 = r3.W()
            if (r0 == 0) goto L_0x0037
            com.tplink.tpm5.component.more.afc.repository.h r0 = r3.f71811x1
            androidx.lifecycle.LiveData r0 = r0.m()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean r0 = (com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean) r0
            if (r0 == 0) goto L_0x0037
            java.lang.String r2 = "gw"
            boolean r0 = r0.isWireless6gSyncAfc(r2)
            if (r0 == 0) goto L_0x0037
            r1 = 1
        L_0x0037:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.k2.O0():boolean");
    }

    public boolean P0() {
        return !this.f60585c.u4();
    }

    public boolean Q0(boolean z10, String str, String str2, String str3, List<String> list, boolean z11) {
        boolean z12;
        k f10 = this.f71753e.s0().f();
        if (f10 == null || f10.c() == null) {
            this.f71765q = false;
            return false;
        }
        WirelessMloBean mlo = ((WirelessMloInfoBean) f10.c()).getMlo();
        if (!z10) {
            return mlo.isEnable();
        }
        String encryptionMode = mlo.getEncryptionMode();
        String password = mlo.getPassword();
        if ("none".equals(encryptionMode) || "owe".equals(encryptionMode)) {
            password = "";
        }
        this.f71765q = !TextUtils.equals(mlo.getSsid(), str) || !TextUtils.equals(password, str2);
        if (!q0()) {
            str3 = null;
        }
        if (list == null || mlo.getBand() == null) {
            z12 = false;
        } else {
            Collections.sort(list);
            Collections.sort(mlo.getBand());
            z12 = !Arrays.equals(list.toArray(), mlo.getBand().toArray());
        }
        return this.f71765q || !Objects.equals(Boolean.valueOf(z10), Boolean.valueOf(mlo.isEnable())) || z12 || !Objects.equals(Boolean.valueOf(z11), Boolean.valueOf(mlo.isEnableHideSsid())) || !Objects.equals(str3, encryptionMode);
    }

    public boolean R0() {
        return this.f71753e.M0();
    }

    public boolean S0() {
        return this.f60585c.v9();
    }

    public void c1() {
        this.f71753e.J1();
    }

    public void d1(boolean z10, boolean z11, String str, String str2, String str3, boolean z12, List<String> list) {
        if (g(true, str2, str3, z10)) {
            WirelessMloInfoBean wirelessMloInfoBean = new WirelessMloInfoBean();
            boolean z13 = z11;
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            boolean z14 = z12;
            List<String> list2 = list;
            wirelessMloInfoBean.setMlo(new WirelessMloBean(z13, str4, str5, str6, z14, list2));
            this.f71753e.T1(wirelessMloInfoBean).R(new d2(this, z11)).L0(new e2(this, z13, str4, str5, str6, z14, list2), new f2(this, z13, str4, str5, str6, z14, list2));
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.Z.e();
    }
}
