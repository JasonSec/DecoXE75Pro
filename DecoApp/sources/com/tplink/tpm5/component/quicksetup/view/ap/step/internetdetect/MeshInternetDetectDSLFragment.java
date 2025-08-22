package com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.DslMode;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetDslBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.l;
import com.tplink.tpm5.util.spannable.d;
import sk.c;

public class MeshInternetDetectDSLFragment extends MeshInternetDetectBaseFragment {
    private InternetDslBean A;

    /* access modifiers changed from: private */
    public /* synthetic */ void Aa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ba(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ca(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Da(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ea(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Fa(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ga(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ha(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ia(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ja(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ka(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void La(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ma(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Na(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Oa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Pa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Qa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ra(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Sa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        N8();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ta(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ua(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Va(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Wa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Xa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(51);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Ya(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Za(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    private String aa(String str) {
        return (str == null || str.isEmpty()) ? a.c.T1 : a.c.U1;
    }

    @NonNull
    public static MeshInternetDetectDSLFragment ab(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInternetDetectDSLFragment meshInternetDetectDSLFragment = new MeshInternetDetectDSLFragment();
        meshInternetDetectDSLFragment.setArguments(bundle);
        return meshInternetDetectDSLFragment;
    }

    @Nullable
    private CharSequence ba() {
        if (getContext() == null) {
            return null;
        }
        return d.H().u(getContext(), R.string.onboarding_optimize_dsl_ad_vd_error_tip_1, getString(DslMode.ADSL.equals(this.f77876p.b().getDslWan().getMode()) ? R.string.common_adsl : R.string.common_vdsl), getString(R.string.onboarding_optimize_dsl_ad_vd_error_tip_2), true, nk.b.s(getContext()), nk.b.v(getContext()), nk.b.s(getContext()), nk.b.v(getContext()), 1, 0, (d.s) null, new a5(this));
    }

    private void bb() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.f59640z3).B(true, new c6(this)).x(getString(R.string.onboarding_optimize_dsl_error_title)).e(ba()).h(getString(R.string.onboarding_optimize_dslite_error_tip_2)).z(getString(R.string.common_try_again), new d6(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new e6(this)).a());
    }

    @Nullable
    private CharSequence ca() {
        if (getContext() == null) {
            return null;
        }
        return d.H().p(getContext(), R.string.onboarding_optimize_dsl_pppoe_offline_connected_subtitle, getString(R.string.onboarding_optimize_dsl_internet_connection_settings), false, nk.b.s(getContext()), nk.b.v(getContext()), new b6(this));
    }

    private void cb() {
        com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
        bVar.p(OnboardingStep.WAN_SETTING);
        bVar.p(OnboardingStep.WAN_DIAL_STATUS_DETECT);
        if (l6() && this.f77877q != null) {
            if (this.f76916v.isTelephonySupport()) {
                bVar.n(bVar.o() - 1, OnboardingStep.TELEPHONY_SETUP);
            }
            if (this.f76916v.isDectSupport() && this.f76916v.isTelephonySupport()) {
                bVar.n(bVar.o() - 1, OnboardingStep.DECT_SETUP);
            }
            this.f77877q.G(bVar);
        }
        b6();
    }

    private void da(@NonNull InternetBean internetBean) {
        this.f76916v.setMasterInternetStatus("online");
        this.f76916v.setDslMode(internetBean.getDslWan() != null ? internetBean.getDslWan().getMode() : null);
        eb();
    }

    private void db() {
        if (this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
            if (l6()) {
                if (this.f76916v.isTelephonySupport()) {
                    bVar.n(bVar.o() - 1, OnboardingStep.TELEPHONY_SETUP);
                }
                if (this.f76916v.isDectSupport() && this.f76916v.isTelephonySupport()) {
                    bVar.n(bVar.o() - 1, OnboardingStep.DECT_SETUP);
                }
                this.f77877q.G(bVar);
            }
        }
    }

    private void ea(@NonNull InternetBean internetBean) {
        InternetIPBean ipv4 = internetBean.getIpv4();
        InternetDslBean dslWan = internetBean.getDslWan();
        this.A = dslWan;
        String str = null;
        if (dslWan == null || dslWan.getMode() == null) {
            V8();
        } else if (ipv4 != null) {
            String inetStatus = ipv4.getInetStatus();
            if ("online".equals(inetStatus)) {
                da(internetBean);
            } else {
                String aa2 = aa(inetStatus);
                QsDslWanBean dslWan2 = this.f77876p.b().getDslWan();
                if (this.A.getMode() == null || dslWan2 == null || this.A.getMode().equals(dslWan2.getMode())) {
                    e6(ipv4, (InternetIPBean) null);
                } else {
                    this.f76915u = 0;
                    bb();
                }
                str = aa2;
            }
        } else {
            e6((InternetIPBean) null, (InternetIPBean) null);
            str = a.c.S1;
        }
        if (str != null) {
            c.k().v(a.b.f59301n, a.C0470a.V, str);
        }
    }

    private void eb() {
        db();
        b6();
    }

    private boolean fa(@NonNull InternetBean internetBean) {
        return internetBean.getDslWan() != null && !TextUtils.isEmpty(internetBean.getDslWan().getMode()) && internetBean.getIpv4() != null && "online".equals(internetBean.getIpv4().getInetStatus()) && "connected".equals(internetBean.getIpv4().getDialStatus()) && Boolean.TRUE.equals(internetBean.getIpv4().getWanReady());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ga(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ha(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ia(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ja(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ka(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void la(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ma(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void na(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void oa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void pa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void qa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ra(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void sa(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ta(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ua(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void va(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void wa(View view) {
        W8(49);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void xa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ya(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void za(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: protected */
    public MeshTemplateErrorPageFragment.a B5(@NonNull String str) {
        QsDslWanBean dslWan = this.f77876p.b().getDslWan();
        return new MeshTemplateErrorPageFragment.a().A(L5(str)).B(true, new y5(this)).x(getString(R.string.onboarding_optimize_l2tp_error_title, getString(R.string.advanced_vpn_server))).e(getString(R.string.trouble_shooting_do_the_following)).f(getString(R.string.onboarding_optimize_l2tp_error_tip_1, getString(A5(str)))).b(getString(R.string.advanced_vpn_server), (dslWan == null || dslWan.getIpv4() == null || dslWan.getIpv4().getUserInfo() == null) ? "" : dslWan.getIpv4().getUserInfo().getVpnServer()).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new z5(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new a6(this));
    }

    /* access modifiers changed from: protected */
    public MeshTemplateErrorPageFragment.a C5(@NonNull String str) {
        MeshTemplateErrorPageFragment.a f10;
        QsDslWanBean dslWan = this.f77876p.b().getDslWan();
        if (dslWan == null || dslWan.getIpv4() == null || dslWan.getIpv4().getUserInfo() == null || TextUtils.isEmpty(dslWan.getIpv4().getUserInfo().getUsername())) {
            f10 = new MeshTemplateErrorPageFragment.a().A(I5(str)).B(true, new m5(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(s5(R.string.onboarding_optimize_pppoe_error_tip_1, getString(R.string.onboarding_optimize_pppoe_error_tip_2), new n5(this)));
        } else {
            f10 = new MeshTemplateErrorPageFragment.a().A(F5(str)).B(true, new o5(this)).x(getString(R.string.onboarding_optimize_pppoe_error_title, getString(A5(str)))).e(getString(R.string.trouble_shooting_do_the_following)).f(getString(R.string.onboarding_optimize_pppoe_error_tip_3, getString(A5(str)))).b(getString(R.string.common_username), dslWan.getIpv4().getUserInfo().getUsername()).b(getString(R.string.common_password), dslWan.getIpv4().getUserInfo().getPassword()).c(getString(R.string.common_edit), new p5(this));
        }
        return f10.h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5));
    }

    /* access modifiers changed from: protected */
    public MeshTemplateErrorPageFragment.a E5(@NonNull String str) {
        QsDslWanBean dslWan = this.f77876p.b().getDslWan();
        boolean z10 = dslWan == null || dslWan.getIpv4() == null || dslWan.getIpv4().getIpInfo() == null;
        String str2 = "";
        MeshTemplateErrorPageFragment.a b10 = new MeshTemplateErrorPageFragment.a().A(K5(str)).B(true, new q5(this)).x(getString(R.string.onboarding_optimize_l2tp_error_title, getString(R.string.onboarding_optimize_l2tp_error_tip_2))).e(getString(R.string.trouble_shooting_do_the_following)).f(getString(R.string.onboarding_optimize_static_ip_error_tip_1)).b(getString(R.string.advanced_ip), z10 ? str2 : dslWan.getIpv4().getIpInfo().getIp()).b(getString(R.string.advanced_subnet_mask), z10 ? str2 : dslWan.getIpv4().getIpInfo().getMask()).b(getString(R.string.advanced_default_gateway), z10 ? str2 : dslWan.getIpv4().getIpInfo().getGateway()).b(getString(R.string.advanced_primary_dns), z10 ? str2 : dslWan.getIpv4().getIpInfo().getDns1());
        String string = getString(R.string.advanced_alternate_dns);
        if (!z10) {
            str2 = dslWan.getIpv4().getIpInfo().getDns2();
        }
        return b10.b(string, str2).c(getString(R.string.common_edit), new r5(this)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new s5(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new t5(this));
    }

    /* access modifiers changed from: protected */
    public String F5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59509d4 : a.d.W3;
    }

    /* access modifiers changed from: protected */
    public String G5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59497b4 : a.d.U3;
    }

    /* access modifiers changed from: protected */
    public String H5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59527g4 : a.d.Z3;
    }

    /* access modifiers changed from: protected */
    public void H8(InternetBean internetBean) {
        if (internetBean == null) {
            db();
            V8();
        } else if (!l6()) {
            ea(internetBean);
        } else {
            this.f76915u = 0;
            this.f77875o.W2(internetBean);
            this.f77875o.p3(internetBean);
            this.f77875o.U2(internetBean);
            this.f76916v.setMasterInternetStatus("online");
            this.f76916v.setDslMode(internetBean.getDslWan() == null ? null : internetBean.getDslWan().getMode());
            if (fa(internetBean)) {
                cb();
            } else {
                eb();
            }
        }
    }

    /* access modifiers changed from: protected */
    public String I5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59515e4 : a.d.X3;
    }

    /* access modifiers changed from: protected */
    public void I8() {
        String str = null;
        if (this.f77877q != null) {
            this.f77876p.b().getMeshInfoBean().setDslMode((String) null);
            this.f77877q.Z(this.f77876p);
        }
        b<MeshOnboardingCriteria> bVar = this.f77876p;
        InternetDslBean internetDslBean = this.A;
        if (internetDslBean != null) {
            str = internetDslBean.getMode();
        }
        A1(MeshDslWanFragment.A4(bVar, str, this.f77876p.b().getDslWan(), true, this.f76916v.isTelephonySupport(), ((l) this.f77872l).l()));
    }

    /* access modifiers changed from: protected */
    public String J5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59503c4 : a.d.V3;
    }

    /* access modifiers changed from: protected */
    public void J8() {
        if (this.f77876p.b().getDslWan() != null) {
            this.f77875o.X2(this.f77876p.b().getDslWan());
        }
    }

    /* access modifiers changed from: protected */
    public String K5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59533h4 : a.d.f59491a4;
    }

    /* access modifiers changed from: protected */
    public String L5(@NonNull String str) {
        return "pptp".equals(str) ? a.d.f59521f4 : a.d.Y3;
    }

    /* access modifiers changed from: protected */
    public void O8(@NonNull String str, boolean z10) {
        MeshTemplateErrorPageFragment.a aVar;
        MeshTemplateErrorPageFragment.a aVar2;
        MeshTemplateErrorPageFragment.b bVar;
        String str2;
        QsDslWanBean dslWan = this.f77876p.b().getDslWan();
        boolean z11 = (dslWan == null || dslWan.getIpv4() == null || !"auto".equals(dslWan.getIpv4().getAftrType())) ? false : true;
        CharSequence s52 = z11 ? s5(R.string.onboarding_optimize_dslite_error_tip_3, getString(R.string.advanced_internet_connection_type), new l5(this)) : getString(R.string.onboarding_optimize_dslite_error_tip_2);
        if (z10) {
            aVar2 = aVar.B(true, new w5(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).f(v5(str)).g(s52).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new h6(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new o6(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a();
            aVar2 = aVar.B(true, new p6(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.trouble_shooting_dsl_check_telephone_cable)).n(v5(str)).o(s52).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new q6(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new r6(this);
        }
        MeshTemplateErrorPageFragment.a C = aVar2.C(str2, bVar);
        if (!(dslWan == null || dslWan.getIpv4() == null || TextUtils.isEmpty(dslWan.getIpv4().getAftrName()))) {
            C.b(getString(R.string.advanced_ipv4_ds_lite_aftr_name), dslWan.getIpv4().getAftrName()).c(getString(R.string.common_edit), new s6(this));
        }
        C.A(x5(z10, z11));
        A1(C.a());
    }

    /* access modifiers changed from: protected */
    public String Q5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.S3 : a.d.O3;
    }

    /* access modifiers changed from: protected */
    public void R8(@NonNull String str, boolean z10) {
        String str2;
        MeshTemplateErrorPageFragment.a aVar;
        MeshTemplateErrorPageFragment.b bVar;
        if (z10) {
            aVar = new MeshTemplateErrorPageFragment.a().A(u5(str, true)).B(true, new e5(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_6)).z(getString(R.string.common_try_again), new f5(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new g5(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a().A(u5(str, false)).B(true, new h5(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.trouble_shooting_dsl_check_telephone_cable)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).p(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(A5(str)))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_internet_connection_type), new i5(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new j5(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new k5(this);
        }
        A1(aVar.C(str2, bVar).a());
    }

    /* access modifiers changed from: protected */
    public String S5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.Q3 : a.d.M3;
    }

    /* access modifiers changed from: protected */
    public String T5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.T3 : a.d.P3;
    }

    /* access modifiers changed from: protected */
    public String U5(@NonNull String str) {
        return "pppoa".equals(str) ? a.d.R3 : a.d.N3;
    }

    /* access modifiers changed from: protected */
    public void V8() {
        this.f76915u = 0;
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59615v2 : a.d.f59621w2).B(true, new u5(this)).x(getString(R.string.onboarding_dsl_not_connected)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dsl_unplugged_tip1)).n(getString(R.string.trouble_shooting_device_restart)).d(R.drawable.svg_dsl_ethernet_outlet_unplugged).z(getString(R.string.common_try_again), new v5(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new x5(this)).a());
    }

    /* access modifiers changed from: protected */
    public void W8(int i10) {
        this.f77876p.b().getMeshInfoBean().setTipType(i10);
        InternetDslBean internetDslBean = this.A;
        if (internetDslBean != null) {
            A1(MeshDslWanFragment.A4(this.f77876p, internetDslBean.getMode(), this.f77876p.b().getDslWan(), true, this.f76916v.isTelephonySupport(), ((l) this.f77872l).l()));
        }
    }

    /* access modifiers changed from: protected */
    public String Z5(@NonNull String str) {
        return "ipoa".equals(str) ? a.d.L3 : a.d.K3;
    }

    /* access modifiers changed from: protected */
    public void Z8(@NonNull String str, boolean z10, int i10) {
        MeshTemplateErrorPageFragment.b bVar;
        String str2;
        MeshTemplateErrorPageFragment.a aVar;
        if (z10) {
            aVar = new MeshTemplateErrorPageFragment.a().A(S5(str)).B(true, new f6(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(ca()).j(getString(DslMode.ADSL.equals(this.f77876p.b().getDslWan().getMode()) ? R.string.onboarding_optimize_dsl_pppoe_offline_connected_adsl : R.string.onboarding_optimize_dsl_pppoe_offline_connected_vdsl)).n(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(A5(str)))).o(getString(R.string.onboarding_optimize_dslite_error_tip_2)).p(r5(R.string.onboarding_optimize_pppoe_error_tip_3, getString(A5(str)))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new g6(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new i6(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a().A(u5(str, true)).B(true, new j6(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_1)).l(q5(), new k6(this)).n(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_3)).o(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_4)).p(r5(R.string.onboarding_optimize_dynamic_ip_error_tip_7, getString(A5(str)))).q(s5(R.string.onboarding_optimize_dynamic_ip_error_tip_8, getString(R.string.advanced_internet_connection_type), new l6(this))).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new m6(this));
            str2 = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new n6(this);
        }
        A1(aVar.C(str2, bVar).a());
    }

    /* access modifiers changed from: protected */
    public void c9(@NonNull String str) {
        QsDslWanBean dslWan = this.f77876p.b().getDslWan();
        boolean z10 = dslWan == null || dslWan.getIpv4() == null || dslWan.getIpv4().getIpInfo() == null;
        MeshTemplateErrorPageFragment.a e10 = new MeshTemplateErrorPageFragment.a().A(Z5(str)).B(true, new t6(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.trouble_shooting_do_the_following));
        Object[] objArr = new Object[1];
        objArr[0] = getString("static_ip".equals(str) ? R.string.advanced_static_ip : R.string.quicksetup_ip_setting_ipoa);
        MeshTemplateErrorPageFragment.a f10 = e10.f(getString(R.string.onboarding_optimize_static_ip_error_tip_1, objArr));
        String str2 = "";
        MeshTemplateErrorPageFragment.a b10 = f10.b(getString(R.string.advanced_ip), z10 ? str2 : dslWan.getIpv4().getIpInfo().getIp()).b(getString(R.string.advanced_subnet_mask), z10 ? str2 : dslWan.getIpv4().getIpInfo().getMask()).b(getString(R.string.advanced_default_gateway), z10 ? str2 : dslWan.getIpv4().getIpInfo().getGateway()).b(getString(R.string.advanced_primary_dns), z10 ? str2 : dslWan.getIpv4().getIpInfo().getDns1());
        String string = getString(R.string.advanced_alternate_dns);
        if (!z10) {
            str2 = dslWan.getIpv4().getIpInfo().getDns2();
        }
        A1(b10.b(string, str2).c(getString(R.string.common_edit), new b5(this)).h(getString(R.string.onboarding_optimize_dynamic_ip_error_tip_5)).z(getString(R.string.common_try_again), new c5(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new d5(this)).a());
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0048  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String u5(@androidx.annotation.NonNull java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -1011595271(0xffffffffc3b447f9, float:-360.5623)
            r2 = 1
            if (r0 == r1) goto L_0x0029
            r1 = -285428441(0xffffffffeefcb527, float:-3.910461E28)
            if (r0 == r1) goto L_0x001f
            r1 = 109850(0x1ad1a, float:1.53933E-40)
            if (r0 == r1) goto L_0x0015
            goto L_0x0033
        L_0x0015:
            java.lang.String r0 = "ocn"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = r2
            goto L_0x0034
        L_0x001f:
            java.lang.String r0 = "dynamic_ip"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 2
            goto L_0x0034
        L_0x0029:
            java.lang.String r0 = "v6_plus"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 0
            goto L_0x0034
        L_0x0033:
            r4 = -1
        L_0x0034:
            if (r4 == 0) goto L_0x0048
            if (r4 == r2) goto L_0x0040
            if (r5 == 0) goto L_0x003d
            java.lang.String r4 = "OnBoardingOptBadDSLDHCP"
            goto L_0x003f
        L_0x003d:
            java.lang.String r4 = "OnBoardingOptBadDSLDHCPNoIP"
        L_0x003f:
            return r4
        L_0x0040:
            if (r5 == 0) goto L_0x0045
            java.lang.String r4 = "OnBoardingOptBadDSLOCN"
            goto L_0x0047
        L_0x0045:
            java.lang.String r4 = "OnBoardingOptBadDSLOCNNoIP"
        L_0x0047:
            return r4
        L_0x0048:
            if (r5 == 0) goto L_0x004d
            java.lang.String r4 = "OnBoardingOptBadDSLV6Plus"
            goto L_0x004f
        L_0x004d:
            java.lang.String r4 = "OnBoardingOptBadDSLV6PlusNoIP"
        L_0x004f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectDSLFragment.u5(java.lang.String, boolean):java.lang.String");
    }

    /* access modifiers changed from: protected */
    public String x5(boolean z10, boolean z11) {
        return z11 ? z10 ? "OnBoardingOptBadDSLiteWithAftr" : "OnBoardingOptBadDSLiteNoIPWithAftr" : z10 ? "OnBoardingOptBadDSLite" : "OnBoardingOptBadDSLiteNoIP";
    }
}
