package com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV1Fragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.l;

public class MeshInternetDetectRouterV1Fragment extends MeshInternetDetectBaseFragment {
    private Fragment A9() {
        return new MeshTemplateErrorPageFragment.a().B(true, new l7(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new v6(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(R.string.advanced_pppoe))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_internet_connection_type), new w6(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new x6(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new y6(this)).a();
    }

    private Fragment B9() {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        String str = "";
        MeshTemplateErrorPageFragment.a b10 = new MeshTemplateErrorPageFragment.a().B(true, new z6(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).b(getString(R.string.advanced_ip), (wanBean == null || wanBean.getIpInfo() == null) ? str : wanBean.getIpInfo().getIp()).b(getString(R.string.advanced_subnet_mask), (wanBean == null || wanBean.getIpInfo() == null) ? str : wanBean.getIpInfo().getMask()).b(getString(R.string.advanced_default_gateway), (wanBean == null || wanBean.getIpInfo() == null) ? str : wanBean.getIpInfo().getGateway()).b(getString(R.string.advanced_primary_dns), (wanBean == null || wanBean.getIpInfo() == null) ? str : wanBean.getIpInfo().getDns1());
        String string = getString(R.string.advanced_alternate_dns);
        if (!(wanBean == null || wanBean.getIpInfo() == null)) {
            str = wanBean.getIpInfo().getDns2();
        }
        return b10.b(string, str).c(getString(R.string.common_edit), new a7(this)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new b7(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new c7(this)).a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003e, code lost:
        if (r5.f77875o.I1() != false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0040, code lost:
        D9(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0044, code lost:
        I8();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005e, code lost:
        if (r5.f77875o.I1() != false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void C9(@androidx.annotation.NonNull com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getDialStatus()
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = 1
            r3 = 0
            r4 = -1
            switch(r1) {
                case -1381388741: goto L_0x0028;
                case -775651656: goto L_0x001d;
                case -579210487: goto L_0x0012;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x0032
        L_0x0012:
            java.lang.String r1 = "connected"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x001b
            goto L_0x0032
        L_0x001b:
            r4 = 2
            goto L_0x0032
        L_0x001d:
            java.lang.String r1 = "connecting"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0026
            goto L_0x0032
        L_0x0026:
            r4 = r2
            goto L_0x0032
        L_0x0028:
            java.lang.String r1 = "disconnected"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r4 = r3
        L_0x0032:
            switch(r4) {
                case 0: goto L_0x0061;
                case 1: goto L_0x0048;
                case 2: goto L_0x0036;
                default: goto L_0x0035;
            }
        L_0x0035:
            goto L_0x008f
        L_0x0036:
            r5.f76915u = r3
            com.tplink.tpm5.component.quicksetup.viewmodel.common.t0 r6 = r5.f77875o
            boolean r6 = r6.I1()
            if (r6 == 0) goto L_0x0044
        L_0x0040:
            r5.D9(r0)
            goto L_0x008f
        L_0x0044:
            r5.I8()
            goto L_0x008f
        L_0x0048:
            int r6 = r5.f76915u
            int r6 = r6 + r2
            r5.f76915u = r6
            r1 = 3
            if (r6 >= r1) goto L_0x0056
            r0 = 5
            r5.p5(r0)
            goto L_0x008f
        L_0x0056:
            r5.f76915u = r3
            com.tplink.tpm5.component.quicksetup.viewmodel.common.t0 r6 = r5.f77875o
            boolean r6 = r6.I1()
            if (r6 == 0) goto L_0x0044
            goto L_0x0040
        L_0x0061:
            r5.f76915u = r3
            com.tplink.tpm5.component.quicksetup.viewmodel.common.t0 r1 = r5.f77875o
            boolean r1 = r1.I1()
            if (r1 == 0) goto L_0x006c
            goto L_0x0040
        L_0x006c:
            int r6 = r6.getErrorCode()
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r5.f76916v
            java.lang.String r6 = r5.z9(r6)
            r0.setTipMessage(r6)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r6 = r5.f77876p
            java.lang.Object r6 = r6.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r6 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r6
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r0 = r5.f76916v
            r6.setMeshInfoBean(r0)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r6 = r5.f77876p
            com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV1Fragment r6 = com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV1Fragment.g2(r6)
            r5.A1(r6)
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectRouterV1Fragment.C9(com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void D9(java.lang.String r5) {
        /*
            r4 = this;
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r4.f77876p
            java.lang.Object r0 = r0.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r0
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r0 = r0.getWanBean()
            java.lang.String r0 = r0.getDialType()
            int r1 = r0.hashCode()
            r2 = -2081758056(0xffffffff83eae498, float:-1.38057665E-36)
            r3 = 1
            if (r1 == r2) goto L_0x0039
            r2 = -285428441(0xffffffffeefcb527, float:-3.910461E28)
            if (r1 == r2) goto L_0x002f
            r2 = 106882118(0x65ee446, float:4.1921268E-35)
            if (r1 == r2) goto L_0x0025
            goto L_0x0043
        L_0x0025:
            java.lang.String r1 = "pppoe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0043
            r0 = 0
            goto L_0x0044
        L_0x002f:
            java.lang.String r1 = "dynamic_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0043
            r0 = 2
            goto L_0x0044
        L_0x0039:
            java.lang.String r1 = "static_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0043
            r0 = r3
            goto L_0x0044
        L_0x0043:
            r0 = -1
        L_0x0044:
            if (r0 == 0) goto L_0x0052
            if (r0 == r3) goto L_0x004d
            androidx.fragment.app.Fragment r5 = r4.y9(r5)
            goto L_0x0056
        L_0x004d:
            androidx.fragment.app.Fragment r5 = r4.B9()
            goto L_0x0056
        L_0x0052:
            androidx.fragment.app.Fragment r5 = r4.A9()
        L_0x0056:
            r4.A1(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectRouterV1Fragment.D9(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        this.f77875o.i3(true);
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J9(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        this.f77875o.i3(true);
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P9(View view) {
        I8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        this.f77875o.i3(true);
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        I8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        this.f77875o.i3(true);
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    @NonNull
    public static MeshInternetDetectRouterV1Fragment W9(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInternetDetectRouterV1Fragment meshInternetDetectRouterV1Fragment = new MeshInternetDetectRouterV1Fragment();
        meshInternetDetectRouterV1Fragment.setArguments(bundle);
        return meshInternetDetectRouterV1Fragment;
    }

    private void X9() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(new com.tplink.tpm5.component.quicksetup.view.ap.flow.d());
        }
    }

    private Fragment y9(String str) {
        MeshTemplateErrorPageFragment.a z10;
        String string;
        MeshTemplateErrorPageFragment.b k7Var;
        if ("connected".equals(str)) {
            z10 = new MeshTemplateErrorPageFragment.a().B(true, new u6(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new d7(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).q(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_6)).z(getString(R.string.common_try_again), new e7(this));
            string = getString(R.string.quicksetup_common_contact_us_problem);
            k7Var = new f7(this);
        } else {
            z10 = new MeshTemplateErrorPageFragment.a().B(true, new g7(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new h7(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(R.string.advanced_dynamic_ip))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_internet_connection_type), new i7(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new j7(this));
            string = getString(R.string.quicksetup_common_contact_us_problem);
            k7Var = new k7(this);
        }
        return z10.C(string, k7Var).a();
    }

    private String z9(int i10) {
        int i11;
        if (i10 != 1) {
            switch (i10) {
                case s.a.f56579r:
                    i11 = R.string.quicksetup_search_internet_ipv4_unknown_error;
                    break;
                case s.a.f56575q:
                    i11 = R.string.advanced_ipv4_pppoe_timeout;
                    break;
                case s.a.f56571p:
                    i11 = R.string.advanced_ipv4_pppoe_isp_error;
                    break;
                case -2101:
                    i11 = R.string.quicksetup_search_internet_ipv4_error_invalid;
                    break;
                default:
                    return "";
            }
        } else {
            i11 = R.string.advanced_ipv4_unknow_error;
        }
        return getString(i11);
    }

    /* access modifiers changed from: protected */
    public void H8(InternetBean internetBean) {
        X9();
        int i10 = ((l) this.f77872l).i(internetBean, false);
        if (i10 == 0) {
            this.f76915u = 0;
            this.f76916v.setMasterInternetStatus("online");
            if (!this.f77875o.I1()) {
                this.f77876p.b().setWanBean(new QsWanBean("dynamic_ip", true));
                A1(MeshRouterWanV1Fragment.g2(this.f77876p));
                return;
            }
            b6();
        } else if (i10 == 1) {
            this.f76915u = 0;
            p5(5);
        } else if (i10 == 2) {
            this.f76916v.setMasterInternetStatus("offline");
            C9(internetBean.getIpv4());
        } else if (i10 == 3) {
            V8();
        }
    }

    /* access modifiers changed from: protected */
    public void I8() {
        if (this.f77877q != null) {
            this.f77876p.b().getMeshInfoBean().setTipMessage((String) null);
            this.f77877q.Z(this.f77876p);
        }
        A1(MeshRouterWanV1Fragment.g2(this.f77876p));
    }

    /* access modifiers changed from: protected */
    public void J8() {
        if (this.f77876p.b().getWanBean() != null) {
            this.f77875o.I3(this.f77876p.b().getWanBean());
        }
    }

    /* access modifiers changed from: protected */
    public void W8(int i10) {
        A1(MeshRouterWanV1Fragment.g2(this.f77876p));
    }
}
