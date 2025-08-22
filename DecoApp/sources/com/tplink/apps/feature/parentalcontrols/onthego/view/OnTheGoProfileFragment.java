package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.q3;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.s;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.OnTheGoInsightsActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileInfoActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileOfflineFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import com.tplink.nbu.bean.kidshield.TerminalType;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.c2;
import g8.z;
import i8.u;
import java.util.List;
import kotlin.d1;
import pb.b;
import sb.c;
import sb.d;
import z3.f;

@AndroidEntryPoint
public class OnTheGoProfileFragment extends a<z> {

    /* renamed from: o  reason: collision with root package name */
    private OnTheGoProfileViewModel f37615o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public OnTheGoProfileDetailViewModel f37616p;

    /* renamed from: q  reason: collision with root package name */
    private s f37617q;

    /* renamed from: r  reason: collision with root package name */
    private TPModalBottomSheet f37618r;

    /* renamed from: s  reason: collision with root package name */
    private c f37619s;

    class a implements q3.e {
        a() {
        }

        public void a(View view) {
            ProfileSummaryBean profileSummaryBean = (ProfileSummaryBean) view.getTag();
            String profileId = profileSummaryBean.getProfileId();
            if ("UNDONE".equals(profileSummaryBean.getTerminalStatus())) {
                OnTheGoProfileFragment.this.I2(profileSummaryBean);
                return;
            }
            if (profileSummaryBean.isIOSPlatform()) {
                OnTheGoProfileFragment.this.f37616p.P5(profileSummaryBean.getTerminalId());
            }
            Intent intent = new Intent(OnTheGoProfileFragment.this.getActivity(), OnTheGoInsightsActivity.class);
            intent.putExtra(AtHomeBaseActivity.S, profileId);
            OnTheGoProfileFragment.this.startActivity(intent);
        }

        public void b(View view) {
            ProfileSummaryBean profileSummaryBean = (ProfileSummaryBean) view.getTag();
            if ("UNDONE".equals(profileSummaryBean.getTerminalStatus())) {
                OnTheGoProfileFragment.this.I2(profileSummaryBean);
            } else if (profileSummaryBean.isShowAdvanced()) {
                OnTheGoProfileFragment.this.G2(true);
            } else if (TerminalInfoBean.TerminalStatus.PROTECTED.equals(profileSummaryBean.getTerminalStatus())) {
                OnTheGoProfileFragment.this.K2(profileSummaryBean);
            } else if (TerminalInfoBean.TerminalStatus.LOCKED.equals(profileSummaryBean.getTerminalStatus())) {
                OnTheGoProfileFragment.this.f37616p.c5(profileSummaryBean.getProfileId());
                OnTheGoProfileFragment.this.f37616p.e5(profileSummaryBean.getTerminalId());
                OnTheGoProfileFragment.this.f37616p.I5(0);
            } else if (TerminalInfoBean.TerminalStatus.EXPIRED.equals(profileSummaryBean.getTerminalStatus())) {
                n<String, Bundle> g22 = AtHomeBaseActivity.g2("pkgmgr/familyCare", "");
                OnTheGoProfileFragment.this.U0((String) g22.f9452a, (Bundle) g22.f9453b);
            }
        }

        public void c(View view) {
            ProfileSummaryBean profileSummaryBean = (ProfileSummaryBean) view.getTag();
            if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced()) {
                OnTheGoProfileFragment.this.M2(profileSummaryBean);
            } else {
                OnTheGoProfileFragment.this.G2(false);
            }
        }

        public void d() {
            OnTheGoProfileFragment.this.c2();
            OnTheGoProfileFragment.this.X0("CategoryKSPOnboarding", "ActionKSPProfileCreate");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(List list) {
        if (list != null) {
            this.f37617q.Z(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(k kVar) {
        String string;
        this.f37617q.a0(this.f37616p.K4(), !kVar.j());
        int intValue = ((h8.a) kVar.c()).a().intValue();
        if (kVar.j()) {
            if (intValue == 0) {
                string = getString(c.f.kid_shield_device_unlock_succeed, ((h8.a) kVar.c()).b());
            } else if (intValue == 1440) {
                string = getString(c.f.kid_shield_device_lock_today, ((h8.a) kVar.c()).b());
            } else if (intValue == -1440 || intValue > 0) {
                string = getString(c.f.kid_shield_device_lock, ((h8.a) kVar.c()).b());
            } else {
                return;
            }
        } else if (!kVar.g()) {
            return;
        } else {
            if (intValue == 0) {
                string = getString(c.f.kid_shield_device_unlock_failed, ((h8.a) kVar.c()).b());
            } else {
                string = getString(c.f.kid_shield_device_lock_failed, ((h8.a) kVar.c()).b());
            }
        }
        N2(string);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(k kVar) {
        String str;
        this.f37617q.a0(this.f37616p.K4(), !kVar.j());
        int intValue = ((h8.a) kVar.c()).a().intValue();
        String valueOf = String.valueOf(((float) Math.abs(intValue)) / 60.0f);
        if (kVar.j()) {
            if (intValue == 1440) {
                str = getString(c.f.kid_shield_no_limit_today_success_tip, ((h8.a) kVar.c()).b());
            } else if (intValue == -1440) {
                str = getString(c.f.kid_shield_device_lock_today, ((h8.a) kVar.c()).b());
            } else if (intValue < 0) {
                str = getString(c.f.kid_shield_subtract_time_success_tip, getString(c.k.homecare_qos_hour, valueOf));
            } else if (intValue > 0) {
                str = getString(c.f.kid_shield_add_time_success_tip, getString(c.k.homecare_qos_hour, valueOf));
            } else {
                return;
            }
        } else if (kVar.g()) {
            str = getString(c.f.kid_shield_no_limit_today_fail_tip);
        } else {
            return;
        }
        N2(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(n nVar) {
        FragmentActivity requireActivity;
        String H4;
        String str;
        b.d();
        Boolean bool = nVar != null ? (Boolean) nVar.f9452a : null;
        if (bool == null || !bool.booleanValue()) {
            int intValue = nVar != null ? ((Integer) nVar.f9453b).intValue() : -1;
            if (intValue == -16024) {
                requireActivity = requireActivity();
                H4 = this.f37616p.H4();
                str = TerminalInfoBean.AdvancedStatus.PRESUPERVISED;
            } else if (intValue == -16027) {
                requireActivity = requireActivity();
                H4 = this.f37616p.H4();
                str = TerminalInfoBean.AdvancedStatus.SUPERVISED;
            } else {
                b.k(requireContext(), Integer.valueOf(c.k.common_failed), (CharSequence) null);
                return;
            }
            n0.h(requireActivity, H4, str);
            return;
        }
        TPModalBottomSheet tPModalBottomSheet = this.f37618r;
        if (tPModalBottomSheet != null) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(ServiceVersionInfo serviceVersionInfo) {
        if (serviceVersionInfo != null) {
            this.f37617q.X(Boolean.valueOf(serviceVersionInfo.isBetaVersion()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(ProfileDetailBean profileDetailBean) {
        if (profileDetailBean == null || profileDetailBean.getTerminalInfo() == null || profileDetailBean.getProfileInfo() == null) {
            String str = null;
            String profileId = (profileDetailBean == null || profileDetailBean.getProfileInfo() == null) ? null : profileDetailBean.getProfileInfo().getProfileId();
            if (!(profileDetailBean == null || profileDetailBean.getTerminalInfo() == null)) {
                str = profileDetailBean.getTerminalInfo().getTerminalId();
            }
            b2(profileId, str, true);
        } else if ("UNDONE".equals(profileDetailBean.getTerminalInfo().getTerminalStatus())) {
            this.f37615o.q();
        } else {
            Intent intent = new Intent(requireActivity(), OnTheGoProfileInfoActivity.class);
            intent.putExtra(OnTheGoProfileCreateFragment.M3, profileDetailBean.getProfileInfo().getProfileId());
            intent.putExtra(OnTheGoBaseFragment.f37725o, profileDetailBean.getTerminalInfo().getTerminalId());
            startActivity(intent);
        }
        TPModalBottomSheet tPModalBottomSheet = this.f37618r;
        if (tPModalBottomSheet != null) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public void G2(boolean z10) {
        new x2.b(requireContext()).J(c.f.kid_shield_advanced_title).m(z10 ? c.f.kid_shield_advanced_setup_lock_content : c.f.kid_shield_advanced_setup_adjust_content).B(c.f.kid_shield_action, new u(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void H2() {
        if (isAdded()) {
            n<String, Bundle> g22 = AtHomeBaseActivity.g2("pkgmgr/familyCare", "");
            U0((String) g22.f9452a, (Bundle) g22.f9453b);
        }
    }

    /* access modifiers changed from: private */
    public void I2(ProfileSummaryBean profileSummaryBean) {
        TerminalInfoBean terminalInfoBean = profileSummaryBean.getTerminalInfoBean();
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).h(false).A(c.f.mp_svg_nav_cross).x(c.k.common_close).f(c.d.sheet_kid_shield_continue_setup).g(new q(this, terminalInfoBean.getTerminalName(), getString(c.k.two_placeholder_format, terminalInfoBean.getModel(), terminalInfoBean.getSystemVersion()), profileSummaryBean, profileSummaryBean.getProfileId(), terminalInfoBean.getTerminalId())).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void J2(String str, String str2) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).d(true).n(getString(c.h.family_care_delete_title, str2)).B(c.k.common_delete, new l(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void K2(ProfileSummaryBean profileSummaryBean) {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.b.svg_unlock_outline).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new r(this, profileSummaryBean)).L(getChildFragmentManager(), "TPModalBottomSheet");
        Y0(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_LOCK_DEVICE);
    }

    private void L2(int i10) {
        new x2.b(requireContext()).n(getString(c.h.family_care_owner_max_allowed, Integer.valueOf(i10))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void M2(ProfileSummaryBean profileSummaryBean) {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.b.svg_circle_time).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new k(this, profileSummaryBean)).L(getChildFragmentManager(), "TPModalBottomSheet");
        Y0(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_ADJUST_TIME);
    }

    private void N2(CharSequence charSequence) {
        TPSnackBar.p(((z) this.f28066b).getRoot(), charSequence, new i());
    }

    private void O2() {
        if (this.f37615o.Z().f() == null || this.f37615o.Z().f().isEmpty()) {
            ((z) this.f28066b).f47752c.n0();
        }
        this.f37615o.Z().j(getViewLifecycleOwner(), new d(this));
        this.f37615o.U().j(getViewLifecycleOwner(), new o(this));
        this.f37616p.G4().j(getViewLifecycleOwner(), new v(this));
        this.f37616p.E4().j(getViewLifecycleOwner(), new w(this));
        this.f37616p.I4().j(getViewLifecycleOwner(), new x(this));
        this.f37615o.b0().j(getViewLifecycleOwner(), new y(this));
        this.f37615o.Q().j(getViewLifecycleOwner(), new z(this));
    }

    private void b2(String str, String str2, boolean z10) {
        OnTheGoProfileCreateFragment.h4(str, str2, z10).show(getChildFragmentManager(), OnTheGoProfileCreateFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void c2() {
        if (!this.f37615o.m() && !this.f37615o.d0()) {
            new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).h(false).A(c.f.mp_svg_nav_cross).x(c.k.common_close).f(c.d.sheet_parent_control_avira_guide_info_kid).g(new p(this)).L(getParentFragmentManager(), "TPModalBottomSheet");
        } else if (this.f37615o.R() < this.f37615o.j()) {
            new OnTheGoProfileCreateFragment().show(getChildFragmentManager(), OnTheGoProfileCreateFragment.class.getName());
        } else {
            L2(this.f37615o.j());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: d2 */
    public void w2(TPModalBottomSheet tPModalBottomSheet, View view, ProfileSummaryBean profileSummaryBean) {
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> d52 = this.f37616p.d5(requireContext(), profileSummaryBean, false);
        tPWheelView.setData(d52);
        a10.f47197f.setText(getString(c.f.kid_shield_lock_device, profileSummaryBean.getProfileName()));
        a10.f47196e.setText(c.f.kid_shield_lock_device_content);
        a10.f47194c.setText(c.f.kid_shield_select_duration);
        a10.f47195d.setContentDescription(d52.get(tPWheelView.getSelectedPosition()));
        a10.f47195d.setOnItemSelectedListener(new m(a10, d52));
        a10.f47193b.setOnClickListener(new n(this, tPWheelView, profileSummaryBean, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    /* renamed from: e2 */
    public void x2(TPModalBottomSheet tPModalBottomSheet, View view, ProfileSummaryBean profileSummaryBean) {
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> d52 = this.f37616p.d5(requireContext(), profileSummaryBean, true);
        tPWheelView.setData(d52);
        a10.f47196e.setText(c.h.parental_control_reward_add_subtract_only_tip);
        a10.f47194c.setText(getString(c.h.parental_control_remaining_time, this.f37616p.Q4(requireContext(), profileSummaryBean.getTodayScreenTimeLimit().intValue() - profileSummaryBean.getTodayScreenTimeUsed().intValue())));
        tPWheelView.setContentDescription(this.f37616p.X4(tPModalBottomSheet.requireContext(), d52.get(tPWheelView.getSelectedPosition()), tPWheelView.getRightText()));
        ProfileSummaryBean profileSummaryBean2 = profileSummaryBean;
        TPModalBottomSheet tPModalBottomSheet2 = tPModalBottomSheet;
        tPWheelView.setOnItemSelectedListener(new s(this, profileSummaryBean2, d52, tPWheelView, tPModalBottomSheet2));
        a10.f47193b.setOnClickListener(new t(this, profileSummaryBean2, tPWheelView, d52, tPModalBottomSheet2));
        tPWheelView.setSelectedPosition(0);
    }

    private void f2() {
        s sVar = new s(G0(), new g(this));
        this.f37617q = sVar;
        sVar.B(new a());
        ((z) this.f28066b).f47753d.setAdapter(this.f37617q);
        ((z) this.f28066b).f47752c.P(new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f37619s == null) {
            this.f37619s = new sb.c();
        }
        if (!this.f37619s.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileFragment", "lambda$handleCreateOnTheGoProfile$0", new Object[]{view}))) {
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(TPModalBottomSheet tPModalBottomSheet, View view) {
        i8.z a10 = i8.z.a(view);
        a10.f48202b.setOnClickListener(new j(this));
        tPModalBottomSheet.C0(a10.f48206f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(TPWheelView tPWheelView, ProfileSummaryBean profileSummaryBean, TPModalBottomSheet tPModalBottomSheet, View view) {
        int i10;
        OnTheGoProfileDetailViewModel onTheGoProfileDetailViewModel;
        if (this.f37619s == null) {
            this.f37619s = new sb.c();
        }
        if (!this.f37619s.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileFragment", "lambda$initLockKidDeviceSheet$24", new Object[]{view}))) {
            int selectedPosition = tPWheelView.getSelectedPosition();
            this.f37616p.c5(profileSummaryBean.getProfileId());
            this.f37616p.e5(profileSummaryBean.getTerminalId());
            if (selectedPosition == 0) {
                onTheGoProfileDetailViewModel = this.f37616p;
                i10 = 60;
            } else if (selectedPosition == 1) {
                onTheGoProfileDetailViewModel = this.f37616p;
                i10 = 120;
            } else if (selectedPosition == 2) {
                onTheGoProfileDetailViewModel = this.f37616p;
                i10 = 240;
            } else if (selectedPosition != 3) {
                if (selectedPosition == 4) {
                    onTheGoProfileDetailViewModel = this.f37616p;
                    i10 = -1440;
                }
                tPModalBottomSheet.dismiss();
            } else {
                onTheGoProfileDetailViewModel = this.f37616p;
                i10 = 1440;
            }
            onTheGoProfileDetailViewModel.I5(i10);
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(ProfileSummaryBean profileSummaryBean, List list, TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        String string;
        boolean z10 = true;
        if ((i10 != 0 || TerminalInfoBean.TerminalStatus.LOCKED.equals(profileSummaryBean.getTerminalStatus())) && i10 != list.size() - 1) {
            z10 = false;
        }
        if (z10) {
            string = "";
        } else {
            string = getString((String.valueOf(-1.0f).equals(list.get(i10)) || String.valueOf(1.0f).equals(list.get(i10))) ? c.k.speedtest_unit_hour : c.k.common_hours);
        }
        wheelView.setRightText(string);
        tPWheelView.announceForAccessibility(this.f37616p.X4(tPModalBottomSheet.requireContext(), (String) list.get(i10), wheelView.getRightText()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(TPWheelView tPWheelView, List list, ProfileSummaryBean profileSummaryBean, TPModalBottomSheet tPModalBottomSheet, DialogInterface dialogInterface, int i10) {
        this.f37616p.Z4(tPWheelView.getSelectedPosition(), list, profileSummaryBean.getTerminalStatus());
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(ProfileSummaryBean profileSummaryBean, TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f37619s == null) {
            this.f37619s = new sb.c();
        }
        if (!this.f37619s.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileFragment", "lambda$initRewareOwnerDialog$20", new Object[]{view}))) {
            this.f37616p.c5(profileSummaryBean.getProfileId());
            this.f37616p.e5(profileSummaryBean.getTerminalId());
            if (!TerminalInfoBean.TerminalStatus.LOCKED.equals(profileSummaryBean.getTerminalStatus()) || profileSummaryBean.getTodayScreenTimeLimit().intValue() > profileSummaryBean.getTodayScreenTimeUsed().intValue() || !this.f37616p.g5(profileSummaryBean)) {
                this.f37616p.Z4(tPWheelView.getSelectedPosition(), list, profileSummaryBean.getTerminalStatus());
                tPModalBottomSheet.dismiss();
                return;
            }
            new x2.b(requireContext()).m(c.f.kidshield_bedtime_offtime_alert_meassage).B(c.k.common_ok, new f(this, tPWheelView, list, profileSummaryBean, tPModalBottomSheet)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(View view) {
        if (this.f37619s == null) {
            this.f37619s = new sb.c();
        }
        if (!this.f37619s.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileFragment", "lambda$initView$2", new Object[]{view}))) {
            OnTheGoProfileOfflineFragment.G3(this.f37615o.e0()).show(getChildFragmentManager(), "");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(f fVar) {
        this.f37615o.q();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(DialogInterface dialogInterface, int i10) {
        n0.g(requireActivity());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(String str, String str2, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f37619s == null) {
            this.f37619s = new sb.c();
        }
        if (!this.f37619s.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileFragment", "lambda$showContinueSetupFragment$4", new Object[]{view}))) {
            b2(str, str2, false);
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(u uVar, String str, String str2, View view) {
        if (this.f37619s == null) {
            this.f37619s = new sb.c();
        }
        if (!this.f37619s.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileFragment", "lambda$showContinueSetupFragment$5", new Object[]{view}))) {
            uVar.f48154h.setInProgress(true);
            this.f37615o.X(str, str2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(ProfileSummaryBean profileSummaryBean, View view) {
        if (this.f37619s == null) {
            this.f37619s = new sb.c();
        }
        if (!this.f37619s.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileFragment", "lambda$showContinueSetupFragment$6", new Object[]{view}))) {
            J2(profileSummaryBean.getProfileId(), profileSummaryBean.getProfileName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(String str, String str2, ProfileSummaryBean profileSummaryBean, String str3, String str4, TPModalBottomSheet tPModalBottomSheet, View view) {
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        TPModalBottomSheet tPModalBottomSheet2 = tPModalBottomSheet;
        this.f37618r = tPModalBottomSheet2;
        u a10 = u.a(view);
        a10.f48152f.setText(str5);
        a10.f48150d.setText(str6);
        a10.f48151e.setImageResource(b7.a.c(TerminalType.PAD.equals(profileSummaryBean.getTerminalType()) ? "tablet" : "phone"));
        a10.f48155i.setText(com.tplink.apps.extensions.spannable.a.H().n(requireContext(), c.f.kid_shield_continue_create_start_over_note, getString(c.k.quicksetup_create_network_category_nor_right_ap_start), "sans-serif-body", e7.c.d(requireContext(), 17), B0(b.c.colorPrimary)));
        a10.f48155i.setOnClickListener(new a0(this, str7, str8, tPModalBottomSheet2));
        g.g(a10.f48155i).g();
        a10.f48155i.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        a10.f48154h.setOnClickListener(new b0(this, a10, str7, str8));
        g.g(a10.f48148b).g();
        a10.f48148b.setOnClickListener(new c0(this, profileSummaryBean));
        g.g(a10.f48152f).r(new e(str5, str6));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.design.dialog.b.l(requireContext());
        this.f37616p.Q5(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 y2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(List list) {
        this.f37617q.Y(list, this.f37615o.m(), this.f37615o.d0());
        ((z) this.f28066b).f47752c.w();
    }

    /* access modifiers changed from: protected */
    /* renamed from: a2 */
    public z q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return z.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        this.f37615o.u0();
        X0(KidShieldAnalysis.CATEGORY_KSP_DASHBOARD, KidShieldAnalysis.ACTION_KSP_EXIT);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (S0()) {
            this.f37615o.Y().subscribe();
        } else {
            this.f37615o.q();
        }
        X0(KidShieldAnalysis.CATEGORY_KSP_DASHBOARD, KidShieldAnalysis.ACTION_KSP_ENTRY);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f37615o = (OnTheGoProfileViewModel) new w0(requireParentFragment()).a(OnTheGoProfileViewModel.class);
        this.f37616p = (OnTheGoProfileDetailViewModel) new w0(this).a(OnTheGoProfileDetailViewModel.class);
        f2();
        O2();
    }
}
