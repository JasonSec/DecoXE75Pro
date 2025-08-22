package com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.wan.b;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteType;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.flow.c;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV2Fragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.l;
import java.util.Locale;
import java.util.Objects;

public class MeshInternetDetectRouterV2Fragment extends MeshInternetDetectBaseFragment {
    private void A9(QsWanBean qsWanBean, InternetIPBean internetIPBean) {
        if (this.f76916v.isJapanRegion() && this.f76916v.isDSLiteDSLiteTypeSupport()) {
            qsWanBean.setDialType(DsLiteType.TRANSIX.equals(internetIPBean.getDsliteType()) ? DialType.DS_LITE_TRANSIX : DsLiteType.XPASS.equals(internetIPBean.getDsliteType()) ? DialType.DS_LITE_XPASS : DsLiteType.V6_CONNECT.equals(internetIPBean.getDsliteType()) ? DialType.DS_LITE_V6_CONNECT : DialType.DS_LITE_OTHER);
        }
    }

    private void B9(boolean z10) {
        if (this.f77877q == null || !l6()) {
            return;
        }
        if (this.f77875o.A1()) {
            l9(z10);
        } else if (this.f77873m.isSupportPoESwitch() && this.f77873m.isPoE()) {
            n9(z10);
        } else if (!this.f77873m.isSupportPoESwitch() || !this.f77873m.isOutdoor()) {
            j9(z10);
        } else {
            m9(z10);
        }
    }

    private void C9(boolean z10) {
        B9(z10);
        b6();
    }

    private void D9(QsWanBean qsWanBean) {
        if (this.f76916v.isJapanRegion() && this.f76916v.isV6PlusCarrierSupport()) {
            qsWanBean.setDialType(DialType.MAP_E_OCN);
        }
    }

    private void E9(QsWanBean qsWanBean, InternetIPBean internetIPBean, InternetIPBean internetIPBean2) {
        String str;
        if (this.f76916v.isJapanRegion() && this.f76916v.isV6PlusCarrierSupport()) {
            String ip2 = (internetIPBean2 == null || internetIPBean2.getIpInfoBean() == null) ? null : internetIPBean2.getIpInfoBean().getIp();
            boolean z10 = internetIPBean.getCarrier() == null || Objects.equals(internetIPBean.getCarrier(), 3);
            if (Objects.equals(internetIPBean.getCarrier(), 2) || (z10 && b.h(ip2))) {
                str = DialType.MAP_E_IPV6_OPTION;
            } else if (Objects.equals(internetIPBean.getCarrier(), 1) || (z10 && !b.h(ip2))) {
                str = DialType.MAP_E_V6_PLUS;
            } else {
                return;
            }
            qsWanBean.setDialType(str);
        }
    }

    private void j9(boolean z10) {
        int o10;
        OnboardingStep onboardingStep;
        com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
        if (z10) {
            bVar.p(OnboardingStep.WAN_SETTING);
            bVar.p(OnboardingStep.WAN_DIAL_STATUS_DETECT);
        }
        if (this.f76916v.isAvsSupport()) {
            o10 = bVar.o() - 1;
            onboardingStep = OnboardingStep.ALEXA_SETUP;
        } else if (this.f76916v.isTelephonySupport() && this.f76916v.isDectSupport()) {
            bVar.n(bVar.o() - 1, OnboardingStep.TELEPHONY_SETUP);
            o10 = bVar.o() - 1;
            onboardingStep = OnboardingStep.DECT_SETUP;
        } else if (this.f76916v.isTelephonySupport()) {
            o10 = bVar.o() - 1;
            onboardingStep = OnboardingStep.TELEPHONY_SETUP;
        } else {
            if (this.f77873m.isSupportCombo()) {
                o10 = bVar.o() - 1;
                onboardingStep = OnboardingStep.COMBO_CONNECT;
            }
            this.f77877q.G(bVar);
        }
        bVar.n(o10, onboardingStep);
        this.f77877q.G(bVar);
    }

    @NonNull
    private QsWanBean k9(InternetIPBean internetIPBean, InternetIPBean internetIPBean2) {
        if (!this.f76916v.isDsLiteSupport() || !internetIPBean.getAutoDetectType().equals("dslite")) {
            if (this.f76916v.isV6PlusSupport()) {
                if (internetIPBean.getAutoDetectType().equals("v6_plus")) {
                    QsWanBean qsWanBean = new QsWanBean("v6_plus", false);
                    if (this.f76916v.isV6PlusCarrierSupport()) {
                        E9(qsWanBean, internetIPBean, internetIPBean2);
                    }
                    return qsWanBean;
                } else if (internetIPBean.getAutoDetectType().equals("ocn")) {
                    QsWanBean qsWanBean2 = new QsWanBean("ocn", false);
                    if (this.f76916v.isV6PlusCarrierSupport()) {
                        D9(qsWanBean2);
                    }
                    return qsWanBean2;
                }
            }
            return new QsWanBean("dynamic_ip", true);
        }
        QsWanBean qsWanBean3 = new QsWanBean("dslite", false);
        if (this.f76916v.isDSLiteDSLiteTypeSupport()) {
            A9(qsWanBean3, internetIPBean);
        }
        return qsWanBean3;
    }

    private void l9(boolean z10) {
        OnboardingStep onboardingStep;
        c cVar = new c();
        cVar.n(OnboardingStep.INTERNET_DETECT);
        if (!z10 && this.f76916v.getWanVersion() >= 1) {
            cVar.n(OnboardingStep.WAN_SETTING);
        }
        cVar.n(OnboardingStep.WIFI_SETTING);
        if (this.f76916v.getWirelessVersion() >= 1) {
            cVar.n(OnboardingStep.WIFI_CONNECT);
            cVar.n(OnboardingStep.WAN_DIAL_STATUS_DETECT);
        }
        if (this.f76916v.isAvsSupport()) {
            onboardingStep = OnboardingStep.ALEXA_SETUP;
        } else if (this.f76916v.isTelephonySupport() && this.f76916v.isDectSupport()) {
            cVar.n(OnboardingStep.TELEPHONY_SETUP);
            onboardingStep = OnboardingStep.DECT_SETUP;
        } else if (this.f76916v.isTelephonySupport()) {
            onboardingStep = OnboardingStep.TELEPHONY_SETUP;
        } else {
            if (this.f77873m.isSupportCombo()) {
                onboardingStep = OnboardingStep.COMBO_CONNECT;
            }
            cVar.n(OnboardingStep.SUCCESSFUL_SETUP);
            this.f77877q.G(cVar);
        }
        cVar.n(onboardingStep);
        cVar.n(OnboardingStep.SUCCESSFUL_SETUP);
        this.f77877q.G(cVar);
    }

    private void m9(boolean z10) {
        com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
        if (z10) {
            bVar.p(OnboardingStep.WAN_SETTING);
            bVar.p(OnboardingStep.WAN_DIAL_STATUS_DETECT);
        }
        bVar.n(bVar.o(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
        this.f77877q.G(bVar);
    }

    private void n9(boolean z10) {
        com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
        if (z10) {
            bVar.p(OnboardingStep.WAN_SETTING);
            bVar.p(OnboardingStep.WAN_DIAL_STATUS_DETECT);
        }
        bVar.n(bVar.o(), OnboardingStep.POE_MOUNT_GUIDE);
        this.f77877q.G(bVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0011, code lost:
        if (r14 != null) goto L_0x0013;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0137, code lost:
        if (r14 != null) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void o9(java.lang.String r12, com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean r13, com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean r14) {
        /*
            r11 = this;
            r0 = 50
            java.lang.String r1 = "dynamic_ip"
            r2 = 0
            if (r12 != 0) goto L_0x0026
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r12 = r11.f76916v
            r12.setTipType(r0)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r1, r2)
            if (r14 == 0) goto L_0x001a
        L_0x0013:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean r13 = r14.convertToIpv6Bean()
            r12.setIpv6(r13)
        L_0x001a:
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r13 = r11.f77876p
            java.lang.Object r13 = r13.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r13 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r13
            r13.setWanBean(r12)
            return
        L_0x0026:
            int r3 = r12.hashCode()
            java.lang.String r4 = "pppoe"
            java.lang.String r5 = "ocn"
            java.lang.String r6 = "v6_plus"
            java.lang.String r7 = "dslite"
            java.lang.String r8 = "static_ip"
            r9 = 1
            r10 = -1
            switch(r3) {
                case -2081758056: goto L_0x007d;
                case -1322525251: goto L_0x0074;
                case -1011595271: goto L_0x006b;
                case -285428441: goto L_0x0062;
                case 109850: goto L_0x0059;
                case 3269186: goto L_0x004e;
                case 3447932: goto L_0x0043;
                case 106882118: goto L_0x003a;
                default: goto L_0x0039;
            }
        L_0x0039:
            goto L_0x0085
        L_0x003a:
            boolean r3 = r12.equals(r4)
            if (r3 != 0) goto L_0x0041
            goto L_0x0085
        L_0x0041:
            r10 = 7
            goto L_0x0085
        L_0x0043:
            java.lang.String r3 = "pptp"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L_0x004c
            goto L_0x0085
        L_0x004c:
            r10 = 6
            goto L_0x0085
        L_0x004e:
            java.lang.String r3 = "l2tp"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L_0x0057
            goto L_0x0085
        L_0x0057:
            r10 = 5
            goto L_0x0085
        L_0x0059:
            boolean r3 = r12.equals(r5)
            if (r3 != 0) goto L_0x0060
            goto L_0x0085
        L_0x0060:
            r10 = 4
            goto L_0x0085
        L_0x0062:
            boolean r3 = r12.equals(r1)
            if (r3 != 0) goto L_0x0069
            goto L_0x0085
        L_0x0069:
            r10 = 3
            goto L_0x0085
        L_0x006b:
            boolean r3 = r12.equals(r6)
            if (r3 != 0) goto L_0x0072
            goto L_0x0085
        L_0x0072:
            r10 = 2
            goto L_0x0085
        L_0x0074:
            boolean r3 = r12.equals(r7)
            if (r3 != 0) goto L_0x007b
            goto L_0x0085
        L_0x007b:
            r10 = r9
            goto L_0x0085
        L_0x007d:
            boolean r3 = r12.equals(r8)
            if (r3 != 0) goto L_0x0084
            goto L_0x0085
        L_0x0084:
            r10 = r2
        L_0x0085:
            switch(r10) {
                case 0: goto L_0x010b;
                case 1: goto L_0x00e8;
                case 2: goto L_0x00df;
                case 3: goto L_0x00d9;
                case 4: goto L_0x00d0;
                case 5: goto L_0x00c6;
                case 6: goto L_0x00c6;
                case 7: goto L_0x0094;
                default: goto L_0x0088;
            }
        L_0x0088:
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r12 = r11.f76916v
            r12.setTipType(r0)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r1, r2)
            goto L_0x0137
        L_0x0094:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r4, r9)
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r0 = r13.getUserInfoBean()
            if (r0 == 0) goto L_0x00b7
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r0 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r1 = r13.getUserInfoBean()
            java.lang.String r1 = r1.getUsername()
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r2 = r13.getUserInfoBean()
            java.lang.String r2 = r2.getPassword()
            r0.<init>(r1, r2)
            r12.setUserInfo(r0)
        L_0x00b7:
            com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean r0 = r13.getServiceInfoBean()
            if (r0 == 0) goto L_0x0137
            com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean r13 = r13.getServiceInfoBean()
            r12.setServiceInfoBean(r13)
            goto L_0x0137
        L_0x00c6:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r0 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r0.<init>(r12, r2)
            r11.q9(r13, r0)
            r12 = r0
            goto L_0x0137
        L_0x00d0:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r5, r2)
            r11.D9(r12)
            goto L_0x0137
        L_0x00d9:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r1, r9)
            goto L_0x0137
        L_0x00df:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r6, r2)
            r11.E9(r12, r13, r14)
            goto L_0x0137
        L_0x00e8:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r7, r2)
            java.lang.String r0 = r13.getAftrName()
            if (r0 == 0) goto L_0x00fa
            java.lang.String r0 = r13.getAftrName()
            r12.setAftrName(r0)
        L_0x00fa:
            java.lang.String r0 = r13.getAftrType()
            if (r0 == 0) goto L_0x0107
            java.lang.String r0 = r13.getAftrType()
            r12.setAftrType(r0)
        L_0x0107:
            r11.A9(r12, r13)
            goto L_0x0137
        L_0x010b:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r12 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r12.<init>(r8, r2)
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r13.getIpInfoBean()
            if (r0 == 0) goto L_0x0137
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r13 = r13.getIpInfoBean()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean r6 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean
            java.lang.String r1 = r13.getIp()
            java.lang.String r2 = r13.getMask()
            java.lang.String r3 = r13.getGateway()
            java.lang.String r4 = r13.getPrimaryDNS()
            java.lang.String r5 = r13.getSecondaryDNS()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r12.setIpInfo(r6)
        L_0x0137:
            if (r14 == 0) goto L_0x001a
            goto L_0x0013
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectRouterV2Fragment.o9(java.lang.String, com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean, com.tplink.tpm5.component.quicksetup.repository.bo.InternetIPBean):void");
    }

    private void p9(InternetBean internetBean) {
        this.f76915u = 0;
        this.f76916v.setMasterInternetStatus("online");
        if (l6()) {
            this.f76916v.setTipType(49);
            QsWanBean k92 = this.f76916v.isJapanRegion() ? k9(internetBean.getIpv4(), internetBean.getIpv6()) : s9(internetBean) ? new QsWanBean(internetBean.getIpv4().getAutoDetectType(), false) : new QsWanBean("dynamic_ip", true);
            if (internetBean.getIpv6() != null) {
                k92.setIpv6(internetBean.getIpv6().convertToIpv6Bean());
            }
            this.f77876p.b().setWanBean(k92);
            C9(t9(internetBean.getIpv4()));
        } else if (internetBean.getSpeedDiagnose() == null || !internetBean.getSpeedDiagnose().booleanValue()) {
            this.f76915u = 0;
            b6();
        } else {
            this.f76915u = 0;
            z9();
        }
    }

    private void q9(@NonNull InternetIPBean internetIPBean, QsWanBean qsWanBean) {
        if (internetIPBean.getUserInfoBean() != null) {
            UserInfoBean userInfoBean = internetIPBean.getUserInfoBean();
            qsWanBean.setUserInfo(new QsIpAccountBean(userInfoBean.getUsername(), userInfoBean.getPassword(), userInfoBean.getVpnServer()));
        }
        if (internetIPBean.getSecondaryConnection() != null) {
            qsWanBean.setSecondaryConnection(internetIPBean.getSecondaryConnection().name());
        }
        if (internetIPBean.getIpInfoBean() != null) {
            IPInfoBean ipInfoBean = internetIPBean.getIpInfoBean();
            qsWanBean.setIpInfo(new QsIpInfoBean(ipInfoBean.getIp(), ipInfoBean.getMask(), ipInfoBean.getGateway(), ipInfoBean.getPrimaryDNS(), ipInfoBean.getSecondaryDNS()));
        }
    }

    private boolean r9() {
        RegionCode region = RegionCode.getRegion(requireContext());
        return RegionCode.JP.getRegionCode().equals(region == null ? Locale.getDefault().getCountry() : region.getRegionCode());
    }

    private boolean s9(InternetBean internetBean) {
        return r9() && ((this.f76916v.isDsLiteSupport() && internetBean.getIpv4().getAutoDetectType().equals("dslite")) || (this.f76916v.isV6PlusSupport() && (internetBean.getIpv4().getAutoDetectType().equals("v6_plus") || internetBean.getIpv4().getAutoDetectType().equals("ocn"))));
    }

    private boolean t9(@NonNull InternetIPBean internetIPBean) {
        return Boolean.TRUE.equals(internetIPBean.getWanReady()) && "connected".equals(internetIPBean.getDialStatus());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    @NonNull
    public static MeshInternetDetectRouterV2Fragment x9(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInternetDetectRouterV2Fragment meshInternetDetectRouterV2Fragment = new MeshInternetDetectRouterV2Fragment();
        meshInternetDetectRouterV2Fragment.setArguments(bundle);
        return meshInternetDetectRouterV2Fragment;
    }

    private void y9(InternetIPBean internetIPBean) {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        if (wanBean != null) {
            String dialType = wanBean.getDialType();
            if (this.f76916v.isJapanRegion() && !TextUtils.isEmpty(dialType)) {
                internetIPBean.setConnectType(dialType);
            }
        }
    }

    private void z9() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.D2).B(true, new m7(this)).x(getString(R.string.onboarding_optimize_speed_diagnose_title)).j(getString(R.string.onboarding_optimize_speed_diagnose_tip1)).k(getString(R.string.onboarding_optimize_speed_diagnose_tip1_append)).n(getString(R.string.trouble_shooting_make_sure_connect_securely)).o(getString(R.string.network_speed_check_tip2)).p(getString(R.string.onboarding_optimize_speed_diagnose_tip3)).q(getString(R.string.onboarding_optimize_speed_diagnose_tip3_append)).z(getString(R.string.common_try_again), new n7(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new o7(this)).a());
    }

    /* access modifiers changed from: protected */
    public void H8(@NonNull InternetBean internetBean) {
        if (internetBean.getVlan() != null) {
            this.f76916v.setVlanBean(internetBean.getVlan());
        }
        int i10 = ((l) this.f77872l).i(internetBean, false);
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    this.f76916v.setTipType(49);
                    this.f76916v.setMasterInternetStatus("offline");
                    if (l6()) {
                        o9(internetBean.getIpv4().getAutoDetectType(), internetBean.getIpv4(), internetBean.getIpv6());
                    } else {
                        if (this.f77876p.b().getWanBean() == null) {
                            o9(internetBean.getIpv4().getAutoDetectType(), internetBean.getIpv4(), internetBean.getIpv6());
                        }
                        y9((InternetIPBean) com.tplink.libtputility.serialize.a.a(internetBean.getIpv4()));
                        e6(internetBean.getIpv4(), internetBean.getIpv6());
                        return;
                    }
                } else if (i10 == 3) {
                    B9(false);
                    V8();
                    return;
                } else {
                    return;
                }
            } else if (l6()) {
                this.f76916v.setTipType(50);
                QsWanBean qsWanBean = new QsWanBean("dynamic_ip", false);
                if (internetBean.getIpv6() != null) {
                    qsWanBean.setIpv6(internetBean.getIpv6().convertToIpv6Bean());
                }
                this.f77876p.b().setWanBean(qsWanBean);
            } else {
                this.f76915u = 0;
                p5(5);
                return;
            }
            C9(false);
            return;
        }
        p9(internetBean);
    }

    /* access modifiers changed from: protected */
    public void I8() {
        if (this.f77877q != null) {
            this.f77876p.b().getMeshInfoBean().setTipType(49);
            this.f77877q.Z(this.f77876p);
        }
        A1(MeshRouterWanV2Fragment.K1(this.f77876p));
    }

    /* access modifiers changed from: protected */
    public void J8() {
        QsWanBean wanBean = this.f77876p.b().getWanBean();
        QsVlanBean vlanBean = this.f77876p.b().getVlanBean();
        QsMacCloneBean macCloneBean = this.f77876p.b().getMacCloneBean();
        if (wanBean != null) {
            this.f77875o.j3(wanBean, vlanBean, macCloneBean);
        }
    }

    /* access modifiers changed from: protected */
    public void W8(int i10) {
        this.f77876p.b().getMeshInfoBean().setTipType(i10);
        A1(MeshRouterWanV2Fragment.K1(this.f77876p));
    }
}
