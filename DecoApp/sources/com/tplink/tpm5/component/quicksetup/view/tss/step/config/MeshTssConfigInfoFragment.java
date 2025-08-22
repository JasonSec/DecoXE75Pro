package com.tplink.tpm5.component.quicksetup.view.tss.step.config;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssInternetInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssIpTvBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssOperationMode;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.o;
import gk.jc;
import sb.c;

public class MeshTssConfigInfoFragment extends MeshOnboardingBaseFragment<jc, o> {
    private static final String E = "Deco_Network";
    private static final String F = "_6G";
    private static final String G = "_MLO";
    private static final String H = "12345678";
    private QsTssSyncResult A;
    private MeshInfoBean B;
    private String C;
    private c D;

    /* renamed from: r  reason: collision with root package name */
    private String f78425r;

    /* renamed from: s  reason: collision with root package name */
    private String f78426s;

    /* renamed from: t  reason: collision with root package name */
    private String f78427t;

    /* renamed from: u  reason: collision with root package name */
    private String f78428u;

    /* renamed from: v  reason: collision with root package name */
    private String f78429v;

    /* renamed from: w  reason: collision with root package name */
    private String f78430w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f78431x = false;

    /* renamed from: y  reason: collision with root package name */
    private boolean f78432y = false;

    /* renamed from: z  reason: collision with root package name */
    private boolean f78433z = false;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int L1() {
        /*
            r2 = this;
            java.lang.String r0 = r2.C
            int r1 = r0.hashCode()
            switch(r1) {
                case -2081758056: goto L_0x0073;
                case -1380801655: goto L_0x0068;
                case -1322525251: goto L_0x005e;
                case -1011595271: goto L_0x0054;
                case -285428441: goto L_0x0049;
                case 109850: goto L_0x003e;
                case 3239225: goto L_0x0034;
                case 3269186: goto L_0x002a;
                case 3447932: goto L_0x0020;
                case 106882114: goto L_0x0016;
                case 106882118: goto L_0x000b;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x007d
        L_0x000b:
            java.lang.String r1 = "pppoe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 2
            goto L_0x007e
        L_0x0016:
            java.lang.String r1 = "pppoa"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 3
            goto L_0x007e
        L_0x0020:
            java.lang.String r1 = "pptp"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 5
            goto L_0x007e
        L_0x002a:
            java.lang.String r1 = "l2tp"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 4
            goto L_0x007e
        L_0x0034:
            java.lang.String r1 = "ipoa"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 1
            goto L_0x007e
        L_0x003e:
            java.lang.String r1 = "ocn"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 8
            goto L_0x007e
        L_0x0049:
            java.lang.String r1 = "dynamic_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 10
            goto L_0x007e
        L_0x0054:
            java.lang.String r1 = "v6_plus"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 7
            goto L_0x007e
        L_0x005e:
            java.lang.String r1 = "dslite"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 6
            goto L_0x007e
        L_0x0068:
            java.lang.String r1 = "bridge"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 9
            goto L_0x007e
        L_0x0073:
            java.lang.String r1 = "static_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007d
            r0 = 0
            goto L_0x007e
        L_0x007d:
            r0 = -1
        L_0x007e:
            switch(r0) {
                case 0: goto L_0x00a9;
                case 1: goto L_0x00a5;
                case 2: goto L_0x00a1;
                case 3: goto L_0x009d;
                case 4: goto L_0x0099;
                case 5: goto L_0x0095;
                case 6: goto L_0x0091;
                case 7: goto L_0x008d;
                case 8: goto L_0x0089;
                case 9: goto L_0x0085;
                default: goto L_0x0081;
            }
        L_0x0081:
            r0 = 2131951933(0x7f13013d, float:1.9540294E38)
            return r0
        L_0x0085:
            r0 = 2131951835(0x7f1300db, float:1.9540096E38)
            return r0
        L_0x0089:
            r0 = 2131952013(0x7f13018d, float:1.9540457E38)
            return r0
        L_0x008d:
            r0 = 2131952020(0x7f130194, float:1.954047E38)
            return r0
        L_0x0091:
            r0 = 2131952006(0x7f130186, float:1.9540443E38)
            return r0
        L_0x0095:
            r0 = 2131958793(0x7f131c09, float:1.9554208E38)
            return r0
        L_0x0099:
            r0 = 2131952011(0x7f13018b, float:1.9540453E38)
            return r0
        L_0x009d:
            r0 = 2131959097(0x7f131d39, float:1.9554825E38)
            return r0
        L_0x00a1:
            r0 = 2131952117(0x7f1301f5, float:1.9540668E38)
            return r0
        L_0x00a5:
            r0 = 2131959092(0x7f131d34, float:1.9554815E38)
            return r0
        L_0x00a9:
            r0 = 2131952131(0x7f130203, float:1.9540696E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.tss.step.config.MeshTssConfigInfoFragment.L1():int");
    }

    private QsMacCloneBean M1() {
        if (this.B.getMacCloneVersion() <= 0 || TextUtils.isEmpty(this.A.getMacClone())) {
            return null;
        }
        QsMacCloneBean qsMacCloneBean = new QsMacCloneBean();
        qsMacCloneBean.setEnable(true);
        qsMacCloneBean.setMac(this.A.getMacClone());
        qsMacCloneBean.setCloneMode("custom");
        return qsMacCloneBean;
    }

    private EnumOperationMode N1() {
        return QsTssOperationMode.MODE_AP.equals(this.A.getOperationMode()) ? EnumOperationMode.MODE_AP : QsTssOperationMode.MODE_3G_MODEM.equals(this.A.getOperationMode()) ? EnumOperationMode.MODE_LTE : QsTssOperationMode.MODE_5G_MODEM.equals(this.A.getOperationMode()) ? EnumOperationMode.MODE_MOBILE_5G : QsTssOperationMode.MODE_DSL_MODEM.equals(this.A.getOperationMode()) ? EnumOperationMode.MODE_DSL_MODEM : EnumOperationMode.MODE_ROUTER;
    }

    private QsVlanBean O1() {
        if (this.B.getVlanVersion() <= 0 || this.A.getVlan() == null) {
            return null;
        }
        QsVlanBean qsVlanBean = new QsVlanBean();
        if (this.A.getVlan().getId() != null) {
            qsVlanBean.setEnable(true);
            qsVlanBean.setId(this.A.getVlan().getId());
            qsVlanBean.setVlanTag(this.A.getVlan().getTag());
            qsVlanBean.setPriority(this.A.getVlan().getPriority());
        } else {
            qsVlanBean.setEnable(false);
        }
        QsTssIpTvBean iptv = this.A.getVlan().getIptv();
        if (this.B.getVlanVersion() <= 2 || iptv == null) {
            return qsVlanBean;
        }
        if (iptv.getId() != null) {
            qsVlanBean.setIptvEnable(Boolean.TRUE);
            qsVlanBean.setIptvId(iptv.getId());
            qsVlanBean.setIptvTag(iptv.getTag());
            qsVlanBean.setIptvPriority(iptv.getPriority());
            qsVlanBean.setIptvMode("normal");
            return qsVlanBean;
        }
        qsVlanBean.setIptvEnable(Boolean.FALSE);
        return qsVlanBean;
    }

    @Nullable
    private QsWanBean P1() {
        String str = this.C;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2081758056:
                if (str.equals("static_ip")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1322525251:
                if (str.equals("dslite")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1011595271:
                if (str.equals("v6_plus")) {
                    c10 = 2;
                    break;
                }
                break;
            case -285428441:
                if (str.equals("dynamic_ip")) {
                    c10 = 3;
                    break;
                }
                break;
            case 109850:
                if (str.equals("ocn")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3269186:
                if (str.equals("l2tp")) {
                    c10 = 5;
                    break;
                }
                break;
            case 3447932:
                if (str.equals("pptp")) {
                    c10 = 6;
                    break;
                }
                break;
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 7;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new QsWanBean("static_ip", false, this.A.getIpv4().getIpInfo());
            case 1:
                QsWanBean qsWanBean = new QsWanBean("dslite", false);
                if ("auto".equals(this.A.getIpv4().getAftrType())) {
                    qsWanBean.setAftrType("auto");
                } else {
                    qsWanBean.setAftrType("manual");
                    qsWanBean.setAftrName(this.A.getIpv4().getAftrName());
                }
                return qsWanBean;
            case 2:
            case 3:
            case 4:
                String str2 = this.C;
                return new QsWanBean(str2, "dynamic_ip".equals(str2));
            case 5:
            case 6:
                QsWanBean qsWanBean2 = new QsWanBean(this.C, false, this.A.getIpv4().getUserInfo());
                if ("static_ip".equals(this.A.getIpv4().getSecondaryConnection())) {
                    qsWanBean2.setSecondaryConnection("static_ip");
                    qsWanBean2.setConnectionInfo(this.A.getIpv4().getConnectionInfo());
                } else {
                    qsWanBean2.setSecondaryConnection("dynamic_ip");
                }
                return qsWanBean2;
            case 7:
                QsWanBean qsWanBean3 = new QsWanBean("pppoe", true, this.A.getIpv4().getUserInfo());
                if (this.B.getPppoeServiceVersion() > 0) {
                    qsWanBean3.setServiceInfoBean(this.A.getIpv4().getServiceInfo());
                }
                return qsWanBean3;
            default:
                return null;
        }
    }

    private void Q1() {
        this.f77876p.b().setTssWirelessInfo(new QsWirelessBean(this.f78425r, this.f78426s, this.f78429v, this.f78430w, this.f78427t, this.f78428u));
        if (this.f77876p.b().getAppOnboardingMode() == EnumOperationMode.MODE_ROUTER) {
            this.f77876p.b().setWanBean(P1());
            this.f77876p.b().setVlanBean(O1());
            this.f77876p.b().setMacCloneBean(M1());
        }
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void R1() {
        /*
            r13 = this;
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult r0 = r13.A
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssInternetInfoBean r0 = r0.getIpv4()
            java.lang.String r0 = r0.getDialType()
            java.lang.String r1 = "dynamic_ip"
            if (r0 != 0) goto L_0x0011
            r13.C = r1
            return
        L_0x0011:
            int r2 = r0.hashCode()
            java.lang.String r3 = "pppoe"
            java.lang.String r4 = "pppoa"
            java.lang.String r5 = "pptp"
            java.lang.String r6 = "l2tp"
            java.lang.String r7 = "ipoa"
            java.lang.String r8 = "ocn"
            java.lang.String r9 = "v6_plus"
            java.lang.String r10 = "dslite"
            java.lang.String r11 = "bridge"
            java.lang.String r12 = "static_ip"
            switch(r2) {
                case -2081758056: goto L_0x0080;
                case -1380801655: goto L_0x0077;
                case -1322525251: goto L_0x006f;
                case -1011595271: goto L_0x0067;
                case -285428441: goto L_0x005e;
                case 109850: goto L_0x0055;
                case 3239225: goto L_0x004d;
                case 3269186: goto L_0x0045;
                case 3447932: goto L_0x003d;
                case 106882114: goto L_0x0035;
                case 106882118: goto L_0x002d;
                default: goto L_0x002c;
            }
        L_0x002c:
            goto L_0x0088
        L_0x002d:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0088
            r0 = 2
            goto L_0x0089
        L_0x0035:
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x0088
            r0 = 3
            goto L_0x0089
        L_0x003d:
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x0088
            r0 = 5
            goto L_0x0089
        L_0x0045:
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L_0x0088
            r0 = 4
            goto L_0x0089
        L_0x004d:
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L_0x0088
            r0 = 1
            goto L_0x0089
        L_0x0055:
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x0088
            r0 = 8
            goto L_0x0089
        L_0x005e:
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0088
            r0 = 10
            goto L_0x0089
        L_0x0067:
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L_0x0088
            r0 = 7
            goto L_0x0089
        L_0x006f:
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0088
            r0 = 6
            goto L_0x0089
        L_0x0077:
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L_0x0088
            r0 = 9
            goto L_0x0089
        L_0x0080:
            boolean r0 = r0.equals(r12)
            if (r0 == 0) goto L_0x0088
            r0 = 0
            goto L_0x0089
        L_0x0088:
            r0 = -1
        L_0x0089:
            switch(r0) {
                case 0: goto L_0x00aa;
                case 1: goto L_0x00a7;
                case 2: goto L_0x00a4;
                case 3: goto L_0x00a1;
                case 4: goto L_0x009e;
                case 5: goto L_0x009b;
                case 6: goto L_0x0098;
                case 7: goto L_0x0095;
                case 8: goto L_0x0092;
                case 9: goto L_0x008f;
                default: goto L_0x008c;
            }
        L_0x008c:
            r13.C = r1
            goto L_0x00ac
        L_0x008f:
            r13.C = r11
            goto L_0x00ac
        L_0x0092:
            r13.C = r8
            goto L_0x00ac
        L_0x0095:
            r13.C = r9
            goto L_0x00ac
        L_0x0098:
            r13.C = r10
            goto L_0x00ac
        L_0x009b:
            r13.C = r5
            goto L_0x00ac
        L_0x009e:
            r13.C = r6
            goto L_0x00ac
        L_0x00a1:
            r13.C = r4
            goto L_0x00ac
        L_0x00a4:
            r13.C = r3
            goto L_0x00ac
        L_0x00a7:
            r13.C = r7
            goto L_0x00ac
        L_0x00aa:
            r13.C = r12
        L_0x00ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.tss.step.config.MeshTssConfigInfoFragment.R1():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void S1(@androidx.annotation.NonNull com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean r2) {
        /*
            r1 = this;
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand24()
            if (r0 == 0) goto L_0x001b
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand24()
            java.lang.String r0 = r0.getSsid()
            r1.f78425r = r0
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand24()
        L_0x0014:
            java.lang.String r0 = r0.getPassword()
            r1.f78426s = r0
            goto L_0x0045
        L_0x001b:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand51()
            if (r0 == 0) goto L_0x0030
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand51()
            java.lang.String r0 = r0.getSsid()
            r1.f78425r = r0
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand51()
            goto L_0x0014
        L_0x0030:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand52()
            if (r0 == 0) goto L_0x0045
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand52()
            java.lang.String r0 = r0.getSsid()
            r1.f78425r = r0
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand52()
            goto L_0x0014
        L_0x0045:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand61()
            if (r0 == 0) goto L_0x0060
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand61()
            java.lang.String r0 = r0.getSsid()
            r1.f78427t = r0
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand61()
        L_0x0059:
            java.lang.String r0 = r0.getPassword()
            r1.f78428u = r0
            goto L_0x0075
        L_0x0060:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand62()
            if (r0 == 0) goto L_0x0075
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand62()
            java.lang.String r0 = r0.getSsid()
            r1.f78427t = r0
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getBand62()
            goto L_0x0059
        L_0x0075:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getMlo()
            if (r0 == 0) goto L_0x008f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r2.getMlo()
            java.lang.String r0 = r0.getSsid()
            r1.f78429v = r0
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r2 = r2.getMlo()
            java.lang.String r2 = r2.getPassword()
            r1.f78430w = r2
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.tss.step.config.MeshTssConfigInfoFragment.S1(com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean):void");
    }

    private void T1() {
        QsTssWirelessInfoBean wireless = this.A.getWireless();
        if (wireless == null) {
            this.f78425r = ((o) this.f77872l).j();
            this.f78426s = H;
        } else {
            S1(wireless);
        }
        if (TextUtils.isEmpty(this.f78425r)) {
            this.f78425r = E;
        }
        if (TextUtils.isEmpty(this.f78426s)) {
            this.f78426s = H;
        }
        if (TextUtils.isEmpty(this.f78427t)) {
            this.f78427t = this.f78425r + F;
        }
        if (TextUtils.isEmpty(this.f78428u)) {
            this.f78428u = H;
        }
        if (TextUtils.isEmpty(this.f78429v)) {
            this.f78429v = this.f78425r + G;
        }
        if (TextUtils.isEmpty(this.f78430w)) {
            this.f78430w = H;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.D == null) {
            this.D = new c();
        }
        if (!this.D.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/config/MeshTssConfigInfoFragment", "lambda$initView$0", new Object[]{view}))) {
            boolean z10 = !this.f78431x;
            this.f78431x = z10;
            d2(z10, ((jc) this.f21616j).f82923r);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.D == null) {
            this.D = new c();
        }
        if (!this.D.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/config/MeshTssConfigInfoFragment", "lambda$initView$1", new Object[]{view}))) {
            boolean z10 = !this.f78432y;
            this.f78432y = z10;
            d2(z10, ((jc) this.f21616j).f82915j);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(View view) {
        if (this.D == null) {
            this.D = new c();
        }
        if (!this.D.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/config/MeshTssConfigInfoFragment", "lambda$initView$2", new Object[]{view}))) {
            boolean z10 = !this.f78433z;
            this.f78433z = z10;
            d2(z10, ((jc) this.f21616j).f82920o);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.D == null) {
            this.D = new c();
        }
        if (!this.D.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/config/MeshTssConfigInfoFragment", "lambda$initView$3", new Object[]{view}))) {
            Q1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y1() {
        return getString(R.string.wireless_network_password_hide_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a2() {
        return getString(R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b2(TPTwoLineItemView tPTwoLineItemView) {
        return g.s((String) tPTwoLineItemView.getTitle().getText(), getString(R.string.wireless_hidden_network_new));
    }

    @NonNull
    public static MeshTssConfigInfoFragment c2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssConfigInfoFragment meshTssConfigInfoFragment = new MeshTssConfigInfoFragment();
        meshTssConfigInfoFragment.setArguments(bundle);
        return meshTssConfigInfoFragment;
    }

    private void d2(boolean z10, TPTwoLineItemView tPTwoLineItemView) {
        TransformationMethod transformationMethod;
        TextView textView;
        if (z10) {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility);
            g.g(tPTwoLineItemView).h(new e(this)).r(new f(tPTwoLineItemView));
            textView = tPTwoLineItemView.getContent();
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            g.g(tPTwoLineItemView).h(new g(this)).r(new h(this, tPTwoLineItemView));
            textView = tPTwoLineItemView.getContent();
            transformationMethod = PasswordTransformationMethod.getInstance();
        }
        textView.setTransformationMethod(transformationMethod);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: K1 */
    public jc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return jc.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.A = this.f77875o.R0().f();
        this.B = this.f77876p.b().getMeshInfoBean();
        this.f77876p.b().setAppOnboardingMode(N1());
        this.f77875o.M3(this.f77876p.b().getAppOnboardingMode());
        if (this.A.getIpv4() == null) {
            this.A.setIpv4(new QsTssInternetInfoBean());
        }
        R1();
        T1();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((jc) this.f21616j).f82912g.f22378b);
        ((jc) this.f21616j).f82912g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((jc) this.f21616j).f82912g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((jc) this.f21616j).f82908c.setContentText(L1());
        ((jc) this.f21616j).f82924s.setContentText(this.f78425r);
        ((jc) this.f21616j).f82923r.setContentText(this.f78426s);
        d2(this.f78431x, ((jc) this.f21616j).f82923r);
        ((jc) this.f21616j).f82923r.setOnClickListener(new a(this));
        if (this.B.isWirelessBand6gSupport()) {
            ((jc) this.f21616j).f82916k.setContentText(this.f78427t);
            ((jc) this.f21616j).f82915j.setContentText(this.f78428u);
            d2(this.f78432y, ((jc) this.f21616j).f82915j);
            ((jc) this.f21616j).f82915j.setOnClickListener(new b(this));
            ((jc) this.f21616j).f82914i.setVisibility(0);
        }
        if (this.B.isWirelessMloSupport()) {
            ((jc) this.f21616j).f82921p.setContentText(this.f78429v);
            ((jc) this.f21616j).f82920o.setContentText(this.f78430w);
            d2(this.f78433z, ((jc) this.f21616j).f82920o);
            ((jc) this.f21616j).f82920o.setOnClickListener(new c(this));
            ((jc) this.f21616j).f82919n.setVisibility(0);
        }
        ((jc) this.f21616j).f82910e.setOnClickListener(new d(this));
        T t10 = this.f21616j;
        g.x(((jc) t10).f82912g.f22378b, ((jc) t10).f82913h);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
