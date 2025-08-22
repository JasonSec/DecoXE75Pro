package com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.more.pin.view.PinVerifyFragment;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.l;
import com.tplink.tpm5.util.spannable.d;
import nk.b;

public class MeshInternetDetectCPEFragment extends MeshInternetDetectBaseFragment {
    private void H9(InternetCpeBean internetCpeBean) {
        String str;
        boolean z10;
        String str2;
        if (internetCpeBean != null) {
            str2 = internetCpeBean.getSimStatus();
            z10 = internetCpeBean.getWanReady() != null && internetCpeBean.getWanReady().booleanValue();
            str = internetCpeBean.getDialStatus();
        } else {
            str2 = null;
            z10 = false;
            str = null;
        }
        boolean z11 = SimStatus.READY.equals(str2) || SimStatus.PIN_VERIFIED.equals(str2);
        CpeProfileBean I9 = I9(internetCpeBean);
        if (l6() && "connected".equals(str) && z11 && z10 && I9 != null) {
            this.f76916v.setMasterInternetStatus("online");
            this.f77876p.b().setCpeWan(I9);
            za(true);
        } else if (!this.f76916v.isPinSupport() || z11) {
            za(false);
        } else {
            L9(z10, ((l) this.f77872l).o(internetCpeBean), str, str2);
        }
    }

    private CpeProfileBean I9(InternetCpeBean internetCpeBean) {
        if (internetCpeBean == null || internetCpeBean.getAutoDetectProfileId() == null || internetCpeBean.getAutoDetectProfileId().intValue() < 0 || internetCpeBean.getProfiles() == null) {
            return null;
        }
        for (CpeProfileBean next : internetCpeBean.getProfiles()) {
            if (internetCpeBean.getAutoDetectProfileId().equals(next.getId())) {
                return next;
            }
        }
        return null;
    }

    private CharSequence J9() {
        return d.H().p(requireContext(), R.string.trouble_shooting_roaming_disable, requireActivity().getString(R.string.trouble_shooting_turn_on_roaming), false, b.s(requireContext()), b.v(requireContext()), new o4(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void K9(com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean r3, java.lang.String r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.String r0 = "no_signal"
            boolean r0 = r0.equals(r5)
            r1 = 0
            if (r0 != 0) goto L_0x0063
            java.lang.String r0 = "no_service"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L_0x0063
            V r0 = r2.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.l r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.l) r0
            boolean r0 = r0.o(r3)
            if (r0 == 0) goto L_0x001c
            goto L_0x0063
        L_0x001c:
            java.lang.String r3 = "connected"
            boolean r4 = r3.equals(r5)
            if (r4 != 0) goto L_0x0052
            java.lang.String r4 = "disconnected"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x002d
            goto L_0x0052
        L_0x002d:
            java.lang.String r3 = "connecting"
            boolean r3 = r3.equals(r5)
            r4 = 5
            if (r3 == 0) goto L_0x004c
            int r3 = r2.f76915u
            int r3 = r3 + 1
            r2.f76915u = r3
            r0 = 3
            if (r3 >= r0) goto L_0x0044
            r2.p5(r4)
            goto L_0x0049
        L_0x0044:
            r2.f76915u = r1
            r2.qa()
        L_0x0049:
            java.lang.String r3 = "ErrorWithReasonDeviceStatusConnecting"
            goto L_0x0071
        L_0x004c:
            r2.f76915u = r1
            r2.p5(r4)
            goto L_0x0070
        L_0x0052:
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x005b
            java.lang.String r3 = "ErrorWithReasonDeviceStatusConnected"
            goto L_0x005d
        L_0x005b:
            java.lang.String r3 = "ErrorWithReasonDeviceStatusDisconnectedWithError:"
        L_0x005d:
            r2.f76915u = r1
            r2.qa()
            goto L_0x0071
        L_0x0063:
            r2.f76915u = r1
            V r0 = r2.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.l r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.l) r0
            boolean r3 = r0.o(r3)
            r2.L9(r1, r3, r5, r4)
        L_0x0070:
            r3 = 0
        L_0x0071:
            if (r3 == 0) goto L_0x007e
            sk.c r4 = sk.c.k()
            java.lang.String r5 = "CategoryQuickSetup"
            java.lang.String r0 = "ActionQuickSetupAP"
            r4.v(r5, r0, r3)
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectCPEFragment.K9(com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void L9(boolean r4, boolean r5, java.lang.String r6, java.lang.String r7) {
        /*
            r3 = this;
            if (r5 == 0) goto L_0x0006
            r3.xa()
            return
        L_0x0006:
            java.lang.String r5 = "no_signal"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0012
            r3.sa()
            return
        L_0x0012:
            java.lang.String r5 = "no_service"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x001e
            r3.ra()
            return
        L_0x001e:
            if (r6 == 0) goto L_0x0095
            if (r7 != 0) goto L_0x0024
            goto L_0x0095
        L_0x0024:
            int r5 = r7.hashCode()
            r6 = 4
            r0 = 3
            r1 = 2
            r2 = 1
            switch(r5) {
                case -1040305831: goto L_0x006c;
                case -434863723: goto L_0x0062;
                case -284840886: goto L_0x0058;
                case -174483918: goto L_0x004e;
                case -21437972: goto L_0x0044;
                case 108386723: goto L_0x003a;
                case 1539358404: goto L_0x0030;
                default: goto L_0x002f;
            }
        L_0x002f:
            goto L_0x0076
        L_0x0030:
            java.lang.String r5 = "puk_lock"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0076
            r5 = r0
            goto L_0x0077
        L_0x003a:
            java.lang.String r5 = "ready"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0076
            r5 = 0
            goto L_0x0077
        L_0x0044:
            java.lang.String r5 = "blocked"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0076
            r5 = r6
            goto L_0x0077
        L_0x004e:
            java.lang.String r5 = "pin_verified"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0076
            r5 = r2
            goto L_0x0077
        L_0x0058:
            java.lang.String r5 = "unknown"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0076
            r5 = 6
            goto L_0x0077
        L_0x0062:
            java.lang.String r5 = "pin_lock"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0076
            r5 = r1
            goto L_0x0077
        L_0x006c:
            java.lang.String r5 = "no_sim"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0076
            r5 = 5
            goto L_0x0077
        L_0x0076:
            r5 = -1
        L_0x0077:
            if (r5 == 0) goto L_0x0091
            if (r5 == r2) goto L_0x0091
            if (r5 == r1) goto L_0x008d
            if (r5 == r0) goto L_0x0089
            if (r5 == r6) goto L_0x0085
            r3.V8()
            goto L_0x0094
        L_0x0085:
            r3.pa()
            goto L_0x0094
        L_0x0089:
            r3.wa()
            goto L_0x0094
        L_0x008d:
            r3.ua()
            goto L_0x0094
        L_0x0091:
            r3.za(r4)
        L_0x0094:
            return
        L_0x0095:
            r3.V8()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectCPEFragment.L9(boolean, boolean, java.lang.String, java.lang.String):void");
    }

    private void M9(InternetCpeBean internetCpeBean) {
        String str;
        String str2;
        if (internetCpeBean != null) {
            str2 = internetCpeBean.getSimStatus();
            str = internetCpeBean.getDialStatus();
            if (!(internetCpeBean.getActiveProfileId() == null || internetCpeBean.getProfiles() == null)) {
                ya(internetCpeBean);
            }
            if (!(this.f77876p.b().getCpeWan() == null || this.f77876p.b().getCpeWan().getId() != null || internetCpeBean.getActiveProfileId() == null)) {
                this.f77876p.b().getCpeWan().setId(internetCpeBean.getActiveProfileId());
            }
        } else {
            str2 = null;
            str = null;
        }
        if (!this.f76916v.isPinSupport() || SimStatus.READY.equals(str2) || SimStatus.PIN_VERIFIED.equals(str2)) {
            K9(internetCpeBean, str2, str);
            return;
        }
        this.f76915u = 0;
        L9(false, false, str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N9(View view) {
        ta();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z9(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ba(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ca(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void da(DialogInterface dialogInterface, int i10) {
        ((l) this.f77872l).s();
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ea(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void fa(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        va(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ga(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ha(String str) {
        if (SimStatus.PUK_LOCK.equals(str)) {
            wa();
        } else if ("blocked".equals(str)) {
            pa();
        } else {
            this.f77875o.V2(5);
            if (!l6()) {
                this.f77875o.i3(true);
            }
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ia(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ja(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        va(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ka(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void la(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        e9();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ma(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void na(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    @NonNull
    public static MeshInternetDetectCPEFragment oa(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInternetDetectCPEFragment meshInternetDetectCPEFragment = new MeshInternetDetectCPEFragment();
        meshInternetDetectCPEFragment.setArguments(bundle);
        return meshInternetDetectCPEFragment;
    }

    private void pa() {
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59567n2 : a.d.f59573o2).B(true, new g4(this)).x(getString(R.string.quicksetup_sim_blocked_title)).e(getString(R.string.quicksetup_sim_blocked_message)).d(R.drawable.svg_sim_card_locked).z(getString(R.string.common_try_again), new h4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new i4(this)).a());
    }

    private void qa() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.f59539i4).B(true, new d4(this)).x(getString(R.string.trouble_shooting_unable_to_connect_title)).e(getString(R.string.onboarding_optimize_cpe_error_tip_4)).z(getString(R.string.common_try_again), new e4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new f4(this)).a());
    }

    private void ra() {
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59591r2 : a.d.f59597s2).B(true, new w4(this)).x(getString(R.string.onboarding_optimize_cpe_error_no_service_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.quicksetup_sim_no_service_reset_deco)).n(getString(R.string.quicksetup_sim_no_service_message)).d(R.drawable.svg_no_service).z(getString(R.string.common_try_again), new x4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new y4(this)).a());
    }

    private void sa() {
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59579p2 : a.d.f59585q2).B(true, new z4(this)).x(getString(R.string.onboarding_optimize_cpe_error_no_signal_title)).e(getString(R.string.quicksetup_sim_no_signal_message)).d(R.drawable.svg_no_service).z(getString(R.string.common_try_again), new a4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new b4(this)).a());
    }

    private void ta() {
        new x2.b(requireContext()).J(R.string.trouble_shooting_turn_on_roaming).m(R.string.quicksetup_sim_roaming_disable_tips_message).B(R.string.common_turn_on, new c4(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void ua() {
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59543j2 : a.d.f59549k2).B(true, new t4(this)).x(getString(R.string.onboarding_optimize_cpe_error_pin_lock_title)).e(getString(R.string.quicksetup_sim_pin_lock_message)).d(R.drawable.svg_sim_card_locked).z(getString(R.string.quicksetup_sim_unlock_title), new u4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new v4(this)).a());
    }

    private void va(boolean z10) {
        PinVerifyFragment Z3 = PinVerifyFragment.Z3(z10 ? 3 : 2, -1, this.f77875o.B0());
        Z3.show(getChildFragmentManager(), Z3.getClass().getSimpleName());
        Z3.c4(new j4(this));
    }

    private void wa() {
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59555l2 : a.d.f59561m2).B(true, new z3(this)).x(getString(R.string.onboarding_optimize_cpe_error_puk_lock_title)).e(getString(R.string.onboarding_optimize_cpe_error_tip_3)).d(R.drawable.svg_sim_card_locked).z(getString(R.string.quicksetup_sim_unlock_title), new k4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new s4(this)).a());
    }

    private void xa() {
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59603t2 : a.d.f59609u2).B(true, new p4(this)).x(getString(R.string.onboarding_optimize_cpe_error_no_signal_title)).e(J9()).z(getString(R.string.common_try_again), new q4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new r4(this)).a());
    }

    private void ya(@NonNull InternetCpeBean internetCpeBean) {
        for (CpeProfileBean next : internetCpeBean.getProfiles()) {
            if (internetCpeBean.getActiveProfileId().equals(next.getId())) {
                this.f77876p.b().setCpeWan(next);
                return;
            }
        }
    }

    private void za(boolean z10) {
        if (l6() && this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
            if (z10) {
                bVar.p(OnboardingStep.WAN_SETTING);
                bVar.p(OnboardingStep.WAN_DIAL_STATUS_DETECT);
            }
            this.f77877q.G(bVar);
        }
        b6();
    }

    /* access modifiers changed from: protected */
    public void H8(@NonNull InternetBean internetBean) {
        InternetCpeBean internetCpeBean;
        if (internetBean.getCpeWan() != null) {
            this.f76916v.setInternetCpeBean(internetBean.getCpeWan());
        }
        int i10 = ((l) this.f77872l).i(internetBean, true);
        if (i10 == 0) {
            this.f76916v.setMasterInternetStatus("online");
            internetCpeBean = internetBean.getCpeWan();
        } else if (i10 == 1 || i10 == 2) {
            this.f76916v.setMasterInternetStatus("offline");
            boolean l62 = l6();
            internetCpeBean = internetBean.getCpeWan();
            if (!l62) {
                M9(internetCpeBean);
                return;
            }
        } else if (i10 == 3) {
            V8();
            return;
        } else {
            return;
        }
        H9(internetCpeBean);
    }

    /* access modifiers changed from: protected */
    public void I8() {
        A1(MeshCpeWanFragment.U2(this.f77876p));
    }

    /* access modifiers changed from: protected */
    public void J8() {
        if (this.f77876p.b().getCpeWan() != null) {
            this.f77875o.T2(this.f77876p.b().getCpeWan());
        }
    }

    /* access modifiers changed from: protected */
    public void V8() {
        this.f76915u = 0;
        A1(new MeshTemplateErrorPageFragment.a().A(l6() ? a.d.f59531h2 : a.d.f59537i2).B(true, new l4(this)).x(getString(R.string.onboarding_optimize_cpe_error_no_sim_title)).j(getString(R.string.onboarding_optimize_cpe_error_tip_1)).k(getString(R.string.onboarding_optimize_cpe_unplugged_tip1)).n(getString(R.string.onboarding_optimize_cpe_error_tip_2)).p(getString(R.string.trouble_shooting_device_restart)).d(R.drawable.svg_no_sim_card).z(getString(R.string.common_try_again), new m4(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new n4(this)).a());
    }

    /* access modifiers changed from: protected */
    public void W8(int i10) {
        this.f77876p.b().getMeshInfoBean().setTipType(i10);
        A1(MeshCpeWanFragment.U2(this.f77876p));
    }
}
