package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.OnTheGoProfileAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.KidShieldLocationActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.map.KidShieldLocationCardFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileInfoActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileOfflineFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileInsightsViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import dagger.hilt.android.AndroidEntryPoint;
import g8.c2;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
public class OnTheGoInsightsActivity extends a {

    /* renamed from: v2  reason: collision with root package name */
    private ProfileSummaryBean f37797v2;

    /* renamed from: w2  reason: collision with root package name */
    private OnTheGoProfileDetailViewModel f37798w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f37799x2;

    private void A4() {
        this.Z.f47306f.O();
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.b.svg_unlock_outline).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new i(this)).L(B0(), "TPModalBottomSheet");
        W1(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_LOCK_DEVICE);
    }

    private void B4(CharSequence charSequence) {
        TPSnackBar.p(this.Z.getRoot(), charSequence, new e());
    }

    private void C3() {
        this.Z.f47302b.O();
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.b.svg_circle_time).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new r(this)).L(B0(), "TPModalBottomSheet");
        W1(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_ADJUST_TIME);
    }

    private void d4() {
        B0().u().C(c.d.insights_location_frame_ly, KidShieldLocationCardFragment.h2(this.f37798w2.M4(), this.f37798w2.T4())).s();
        this.Z.f47312l.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public void e4(TPModalBottomSheet tPModalBottomSheet, View view) {
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> d52 = this.f37798w2.d5(this, this.f37797v2, false);
        tPWheelView.setData(d52);
        a10.f47197f.setText(getString(c.f.kid_shield_lock_device, new Object[]{this.f37797v2.getProfileName()}));
        a10.f47196e.setText(c.f.kid_shield_lock_device_content);
        a10.f47194c.setText(c.f.kid_shield_select_duration);
        a10.f47195d.setContentDescription(d52.get(tPWheelView.getSelectedPosition()));
        a10.f47195d.setOnItemSelectedListener(new s(a10, d52));
        a10.f47193b.setOnClickListener(new t(this, tPWheelView, tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f47197f);
    }

    /* access modifiers changed from: private */
    public void f4(TPModalBottomSheet tPModalBottomSheet, View view) {
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> d52 = this.f37798w2.d5(this, this.f37797v2, true);
        tPWheelView.setData(d52);
        a10.f47196e.setText(c.h.parental_control_reward_add_subtract_only_tip);
        a10.f47194c.setText(getString(c.h.parental_control_remaining_time, new Object[]{this.f37798w2.Q4(this, this.f37797v2.getTodayScreenTimeLimit().intValue() - this.f37797v2.getTodayScreenTimeUsed().intValue())}));
        tPWheelView.setContentDescription(this.f37798w2.X4(tPModalBottomSheet.requireContext(), d52.get(tPWheelView.getSelectedPosition()), tPWheelView.getRightText()));
        tPWheelView.setOnItemSelectedListener(new k(this, d52, tPWheelView, tPModalBottomSheet));
        a10.f47193b.setOnClickListener(new l(this, tPWheelView, d52, tPModalBottomSheet));
        tPWheelView.setSelectedPosition(0);
        tPModalBottomSheet.C0(a10.f47197f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.f37799x2 == null) {
            this.f37799x2 = new sb.c();
        }
        if (!this.f37799x2.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/inisghts/OnTheGoInsightsActivity", "lambda$initLocationView$4", new Object[]{view}))) {
            Intent intent = new Intent(this, KidShieldLocationActivity.class);
            intent.putExtra(AtHomeBaseActivity.S, this.f37798w2.M4());
            intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37798w2.T4());
            startActivity(intent);
            W1(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_LOCATION);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet, View view) {
        int i10;
        OnTheGoProfileDetailViewModel onTheGoProfileDetailViewModel;
        if (this.f37799x2 == null) {
            this.f37799x2 = new sb.c();
        }
        if (!this.f37799x2.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/inisghts/OnTheGoInsightsActivity", "lambda$initLockKidDeviceSheet$17", new Object[]{view}))) {
            int selectedPosition = tPWheelView.getSelectedPosition();
            if (selectedPosition == 0) {
                onTheGoProfileDetailViewModel = this.f37798w2;
                i10 = 60;
            } else if (selectedPosition == 1) {
                onTheGoProfileDetailViewModel = this.f37798w2;
                i10 = 120;
            } else if (selectedPosition == 2) {
                onTheGoProfileDetailViewModel = this.f37798w2;
                i10 = 240;
            } else if (selectedPosition != 3) {
                if (selectedPosition == 4) {
                    onTheGoProfileDetailViewModel = this.f37798w2;
                    i10 = -1440;
                }
                tPModalBottomSheet.dismiss();
            } else {
                onTheGoProfileDetailViewModel = this.f37798w2;
                i10 = 1440;
            }
            onTheGoProfileDetailViewModel.I5(i10);
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(List list, TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet, WheelView wheelView, a aVar, int i10) {
        String string;
        boolean z10 = true;
        if ((i10 != 0 || TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37797v2.getTerminalStatus())) && i10 != list.size() - 1) {
            z10 = false;
        }
        if (z10) {
            string = "";
        } else {
            string = getString((String.valueOf(-1.0f).equals(list.get(i10)) || String.valueOf(1.0f).equals(list.get(i10))) ? c.k.speedtest_unit_hour : c.k.common_hours);
        }
        wheelView.setRightText(string);
        tPWheelView.announceForAccessibility(this.f37798w2.X4(tPModalBottomSheet.requireContext(), (String) list.get(i10), wheelView.getRightText()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet, DialogInterface dialogInterface, int i10) {
        this.f37798w2.Z4(tPWheelView.getSelectedPosition(), list, this.f37797v2.getTerminalStatus());
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f37799x2 == null) {
            this.f37799x2 = new sb.c();
        }
        if (!this.f37799x2.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/inisghts/OnTheGoInsightsActivity", "lambda$initRewardOwnerDialog$14", new Object[]{view}))) {
            if (!TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37797v2.getTerminalStatus()) || this.f37797v2.getTodayScreenTimeLimit().intValue() > this.f37797v2.getTodayScreenTimeUsed().intValue() || !this.f37798w2.g5(this.f37797v2)) {
                this.f37798w2.Z4(tPWheelView.getSelectedPosition(), list, this.f37797v2.getTerminalStatus());
                tPModalBottomSheet.dismiss();
                return;
            }
            new b(this).m(c.f.kidshield_bedtime_offtime_alert_meassage).B(c.k.common_ok, new p(this, tPWheelView, list, tPModalBottomSheet)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(k kVar) {
        String string;
        int intValue = ((h8.a) kVar.c()).a().intValue();
        if (kVar.j()) {
            this.Z.f47309i.setVisibility(8);
            this.Z.f47306f.setEnabled(true);
            this.Z.f47306f.O();
            if (intValue == 0) {
                string = getString(c.f.kid_shield_device_unlock_succeed, new Object[]{((h8.a) kVar.c()).b()});
            } else if (intValue == 1440) {
                string = getString(c.f.kid_shield_device_lock_today, new Object[]{((h8.a) kVar.c()).b()});
            } else if (intValue == -1440 || intValue > 0) {
                string = getString(c.f.kid_shield_device_lock, new Object[]{((h8.a) kVar.c()).b()});
            } else {
                return;
            }
            B4(string);
        } else if (kVar.g()) {
            this.Z.f47309i.setVisibility(8);
            this.Z.f47306f.setEnabled(true);
            this.Z.f47306f.O();
            B4(intValue == 0 ? getString(c.f.kid_shield_device_unlock_failed, new Object[]{((h8.a) kVar.c()).b()}) : getString(c.f.kid_shield_device_lock_failed, new Object[]{((h8.a) kVar.c()).b()}));
            E3();
        } else {
            this.Z.f47309i.setVisibility(0);
            this.Z.f47306f.setEnabled(false);
            this.Z.f47306f.setInProgress(true);
            this.Z.f47323w.setTextColor(ContextCompat.getColor(this, c.a.kid_shield_expired_text_color));
            this.Z.f47323w.setText(intValue == 0 ? c.f.kid_shield_unlocking_device : c.f.kid_shield_locking_device);
            this.Z.f47323w.setContentDescription(getString(intValue == 0 ? c.f.kid_shield_unlocking_device : c.f.kid_shield_locking_device));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(k kVar) {
        String string;
        int intValue = ((h8.a) kVar.c()).a().intValue();
        String valueOf = String.valueOf(((float) Math.abs(intValue)) / 60.0f);
        if (kVar.j()) {
            this.Z.f47309i.setVisibility(8);
            this.Z.f47302b.setEnabled(true);
            this.Z.f47302b.O();
            this.Z.f47323w.setVisibility(0);
            if (intValue == 1440) {
                string = getString(c.f.kid_shield_no_limit_today_success_tip, new Object[]{((h8.a) kVar.c()).b()});
            } else if (intValue == -1440) {
                string = getString(c.f.kid_shield_device_lock_today, new Object[]{((h8.a) kVar.c()).b()});
            } else if (intValue < 0) {
                string = getString(c.f.kid_shield_subtract_time_success_tip, new Object[]{getString(c.k.homecare_qos_hour, new Object[]{valueOf})});
            } else if (intValue > 0) {
                string = getString(c.f.kid_shield_add_time_success_tip, new Object[]{getString(c.k.homecare_qos_hour, new Object[]{valueOf})});
            } else {
                return;
            }
            B4(string);
        } else if (kVar.g()) {
            this.Z.f47309i.setVisibility(8);
            this.Z.f47302b.setEnabled(true);
            this.Z.f47302b.O();
            this.Z.f47323w.setVisibility(0);
            B4(getString(c.f.kid_shield_no_limit_today_fail_tip));
            E3();
        } else {
            this.Z.f47309i.setVisibility(0);
            this.Z.f47302b.setEnabled(false);
            this.Z.f47302b.setInProgress(true);
            this.Z.f47323w.setVisibility(0);
            this.Z.f47323w.setTextColor(ContextCompat.getColor(this, c.a.kid_shield_expired_text_color));
            TPTextView tPTextView = this.Z.f47323w;
            int i10 = c.f.kid_shield_adjusting_time;
            tPTextView.setText(i10);
            this.Z.f47323w.setContentDescription(getString(i10));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(ProfileDetailBean profileDetailBean) {
        String str;
        if (profileDetailBean != null && (str = this.P) != null && str.equals(profileDetailBean.getProfileInfo().getProfileId())) {
            this.f37797v2.setProfileDetailBean(profileDetailBean);
            E3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(String str) {
        if (str != null && str.equals(this.f37797v2.getTerminalId())) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(DialogInterface dialogInterface, int i10) {
        n0.g(this);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 r4(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s4() {
        return g.s(this.Z.f47315o.getText().toString(), this.Z.f47323w.getContentDescription().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t4() {
        return getString(c.h.mp_hs_parent_control_insights_edit_profile_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(View view) {
        if (this.f37799x2 == null) {
            this.f37799x2 = new sb.c();
        }
        if (!this.f37799x2.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/inisghts/OnTheGoInsightsActivity", "lambda$updateBasicView$5", new Object[]{view}))) {
            OnTheGoProfileOfflineFragment.G3(this.f37798w2.k5()).show(B0(), "");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v4() {
        return getString(c.f.on_the_go_profile_activate_to_learn_more);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(View view) {
        if (this.f37799x2 == null) {
            this.f37799x2 = new sb.c();
        }
        if (!this.f37799x2.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/inisghts/OnTheGoInsightsActivity", "lambda$updateBasicView$7", new Object[]{view}))) {
            ProfileSummaryBean profileSummaryBean = this.f37797v2;
            if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced()) {
                C3();
                return;
            }
            this.Z.f47302b.O();
            z4(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x4() {
        return g.s(this.Z.f47315o.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y4() {
        return getString(c.h.mp_hs_parent_control_insights_edit_profile_hint);
    }

    private void z4(boolean z10) {
        new b(this).J(c.f.kid_shield_advanced_title).m(z10 ? c.f.kid_shield_advanced_setup_lock_content : c.f.kid_shield_advanced_setup_adjust_content).B(c.f.kid_shield_action, new j(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0151, code lost:
        if (r14.f37797v2.timeLimitEnabled() != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x01ec, code lost:
        if (r3 != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x01f0, code lost:
        r2 = 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void E3() {
        /*
            r14 = this;
            com.bumptech.glide.l r0 = com.bumptech.glide.c.H(r14)
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r1 = r14.f37797v2
            java.lang.String r1 = r1.getAvatarId()
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.view.n0.e(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.bumptech.glide.k r0 = r0.p(r1)
            r1 = 1111490560(0x42400000, float:48.0)
            int r1 = com.tplink.libtputility.platform.a.b(r14, r1)
            com.bumptech.glide.request.a r0 = r0.z0(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            com.bumptech.glide.request.a r0 = r0.k()
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_default
            com.bumptech.glide.request.a r0 = r0.z(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            com.bumptech.glide.request.a r0 = r0.B0(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            g8.i r1 = r14.Z
            com.google.android.material.imageview.ShapeableImageView r1 = r1.f47318r
            r0.u1(r1)
            g8.i r0 = r14.Z
            android.widget.TextView r0 = r0.f47315o
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r1 = r14.f37797v2
            java.lang.String r1 = r1.getProfileName()
            r0.setText(r1)
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            r1 = 0
            r0.setBackground(r1)
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            r1 = 0
            r0.setPadding(r1, r1, r1, r1)
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.String r0 = r0.getTerminalStatus()
            java.lang.String r2 = "PROTECTED"
            boolean r0 = r2.equals(r0)
            r3 = 1
            if (r0 == 0) goto L_0x009f
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.String r0 = r0.getOnlineStatus()
            java.lang.String r4 = "OFFLINE"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x009f
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.u r4 = new com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.u
            r4.<init>(r14)
            r0.setOnClickListener(r4)
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            r0.setImportantForAccessibility(r3)
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.design.util.accessibility.d r0 = r0.g()
            com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.v r4 = new com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.v
            r4.<init>(r14)
            r0.h(r4)
            goto L_0x00a7
        L_0x009f:
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            r4 = 2
            r0.setImportantForAccessibility(r4)
        L_0x00a7:
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.String r0 = r0.getTerminalStatus()
            r4 = 8
            if (r0 == 0) goto L_0x01f4
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.String r0 = r0.getTerminalStatus()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0155
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.String r0 = r0.getOnlineStatus()
            java.lang.String r2 = "ONLINE"
            boolean r0 = r2.equals(r0)
            g8.i r2 = r14.Z
            android.widget.ImageView r2 = r2.f47322v
            if (r0 == 0) goto L_0x00d2
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kidshield
            goto L_0x00d4
        L_0x00d2:
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_attention_grey
        L_0x00d4:
            r2.setImageResource(r3)
            g8.i r2 = r14.Z
            com.tplink.design.text.TPTextView r2 = r2.f47323w
            if (r0 == 0) goto L_0x00e4
            int r3 = com.tplink.apps.design.c.k.common_online
            java.lang.String r3 = r14.getString(r3)
            goto L_0x00fb
        L_0x00e4:
            com.tplink.apps.extensions.spannable.a r5 = com.tplink.apps.extensions.spannable.a.H()
            int r3 = com.tplink.apps.design.c.k.common_offline
            java.lang.String r7 = r14.getString(r3)
            int r8 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_terminal_offline
            r9 = 0
            r10 = 16
            r11 = 16
            r12 = 0
            r6 = r14
            android.text.SpannableStringBuilder r3 = r5.A(r6, r7, r8, r9, r10, r11, r12)
        L_0x00fb:
            r2.setText(r3)
            g8.i r2 = r14.Z
            com.tplink.design.text.TPTextView r2 = r2.f47323w
            if (r0 == 0) goto L_0x0107
            int r3 = com.tplink.apps.design.c.k.common_online
            goto L_0x0109
        L_0x0107:
            int r3 = com.tplink.apps.design.c.k.common_offline
        L_0x0109:
            java.lang.String r3 = r14.getString(r3)
            r2.setContentDescription(r3)
            int r2 = pb.b.c.colorOnSuccessContainer
            int r2 = e7.c.c(r14, r2)
            g8.i r3 = r14.Z
            com.tplink.design.text.TPTextView r3 = r3.f47323w
            if (r0 == 0) goto L_0x011d
            goto L_0x011f
        L_0x011d:
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
        L_0x011f:
            int r0 = androidx.core.content.ContextCompat.getColor(r14, r2)
            r3.setTextColor(r0)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47306f
            r0.setVisibility(r1)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47306f
            int r2 = com.tplink.apps.design.c.k.common_lock
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_lock_device
            android.text.SpannableStringBuilder r3 = r14.V2(r14, r2, r3)
            r0.setDefaultText((java.lang.CharSequence) r3)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47306f
            java.lang.String r2 = r14.getString(r2)
            r0.setContentDescription(r2)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47302b
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r14.f37797v2
            boolean r2 = r2.timeLimitEnabled()
            if (r2 == 0) goto L_0x01f0
            goto L_0x01ee
        L_0x0155:
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.String r0 = r0.getTerminalStatus()
            java.lang.String r2 = "LOCKED"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x01f4
            g8.i r0 = r14.Z
            android.widget.ImageView r0 = r0.f47322v
            int r2 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kidshield_user_lock
            r0.setImageResource(r2)
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r14.f37797v2
            com.tplink.apps.feature.parentalcontrols.onthego.view.n0.k(r14, r0, r2)
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            boolean r0 = r0.timeLimitEnabled()
            if (r0 == 0) goto L_0x0194
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r14.f37797v2
            java.lang.Integer r2 = r2.getTodayScreenTimeUsed()
            int r2 = r2.intValue()
            if (r0 > r2) goto L_0x0194
            goto L_0x0195
        L_0x0194:
            r3 = r1
        L_0x0195:
            int r0 = pb.b.c.colorSecondaryVariant
            int r0 = e7.c.c(r14, r0)
            g8.i r2 = r14.Z
            com.tplink.design.text.TPTextView r2 = r2.f47323w
            int r0 = androidx.core.content.ContextCompat.getColor(r14, r0)
            r2.setTextColor(r0)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47306f
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r14.f37797v2
            boolean r2 = r2.timeLimitEnabled()
            if (r2 == 0) goto L_0x01ca
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r14.f37797v2
            java.lang.Integer r2 = r2.getTodayScreenTimeUsed()
            int r2 = r2.intValue()
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r5 = r14.f37797v2
            java.lang.Integer r5 = r5.getTodayScreenTimeLimit()
            int r5 = r5.intValue()
            if (r2 < r5) goto L_0x01ca
            r2 = r4
            goto L_0x01cb
        L_0x01ca:
            r2 = r1
        L_0x01cb:
            r0.setVisibility(r2)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47306f
            int r2 = com.tplink.apps.design.c.k.common_unlock
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_unlock_device
            android.text.SpannableStringBuilder r5 = r14.V2(r14, r2, r5)
            r0.setDefaultText((java.lang.CharSequence) r5)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47306f
            java.lang.String r2 = r14.getString(r2)
            r0.setContentDescription(r2)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47302b
            if (r3 == 0) goto L_0x01f0
        L_0x01ee:
            r2 = r1
            goto L_0x01f1
        L_0x01f0:
            r2 = r4
        L_0x01f1:
            r0.setVisibility(r2)
        L_0x01f4:
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47302b
            int r2 = com.tplink.apps.design.c.k.common_adjust
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_adjust
            android.text.SpannableStringBuilder r3 = r14.V2(r14, r2, r3)
            r0.setDefaultText((java.lang.CharSequence) r3)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47302b
            java.lang.String r2 = r14.getString(r2)
            r0.setContentDescription(r2)
            g8.i r0 = r14.Z
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f47302b
            com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.w r2 = new com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.w
            r2.<init>(r14)
            r0.setOnClickListener(r2)
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            if (r0 == 0) goto L_0x02e3
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            r2 = 1440(0x5a0, float:2.018E-42)
            if (r0 > r2) goto L_0x02e3
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            if (r0 < 0) goto L_0x02e3
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            boolean r0 = r0.timeLimitEnabled()
            if (r0 == 0) goto L_0x02e3
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r14.f37797v2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r14.f37797v2
            java.lang.Integer r2 = r2.getTodayScreenTimeUsed()
            if (r2 != 0) goto L_0x0258
            r2 = r1
            goto L_0x0262
        L_0x0258:
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r14.f37797v2
            java.lang.Integer r2 = r2.getTodayScreenTimeUsed()
            int r2 = r2.intValue()
        L_0x0262:
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r3 = r14.f37797v2
            int r3 = r3.getAdjustTime()
            r5 = -1440(0xfffffffffffffa60, float:NaN)
            if (r3 != r5) goto L_0x026d
            r0 = r2
        L_0x026d:
            if (r0 > 0) goto L_0x0273
            r0 = 100
            r3 = r1
            goto L_0x0279
        L_0x0273:
            int r3 = r2 * 100
            int r3 = r3 / r0
            r13 = r3
            r3 = r0
            r0 = r13
        L_0x0279:
            g8.i r5 = r14.Z
            android.widget.ProgressBar r5 = r5.f47319s
            r5.setVisibility(r4)
            g8.i r4 = r14.Z
            com.tplink.design.card.TPConstraintCardView r4 = r4.f47325y
            r4.setVisibility(r1)
            g8.i r1 = r14.Z
            android.widget.ProgressBar r1 = r1.f47319s
            r1.setProgress(r0)
            g8.i r1 = r14.Z
            android.widget.ProgressBar r1 = r1.A
            r1.setProgress(r0)
            g8.i r0 = r14.Z
            android.widget.TextView r0 = r0.C
            java.lang.String r1 = b7.b.b0(r14, r2)
            r0.setText(r1)
            r14.y3(r3, r2)
            g8.i r0 = r14.Z
            com.tplink.design.card.TPConstraintCardView r0 = r0.f47325y
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            g8.i r4 = r14.Z
            android.widget.TextView r4 = r4.D
            java.lang.CharSequence r4 = r4.getText()
            r1.append(r4)
            java.lang.String r4 = ", "
            r1.append(r4)
            java.lang.String r5 = b7.b.c0(r14, r2)
            r1.append(r5)
            r1.append(r4)
            g8.i r5 = r14.Z
            android.widget.TextView r5 = r5.f47326z
            java.lang.CharSequence r5 = r5.getText()
            r1.append(r5)
            r1.append(r4)
            java.lang.String r2 = r14.X2(r3, r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setContentDescription(r1)
            goto L_0x02f1
        L_0x02e3:
            g8.i r0 = r14.Z
            android.widget.ProgressBar r0 = r0.f47319s
            r0.setVisibility(r4)
            g8.i r0 = r14.Z
            com.tplink.design.card.TPConstraintCardView r0 = r0.f47325y
            r0.setVisibility(r4)
        L_0x02f1:
            g8.i r0 = r14.Z
            android.view.View r0 = r0.f47316p
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            g8.i r1 = r14.Z
            com.tplink.design.card.TPConstraintCardView r1 = r1.f47325y
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x030a
            android.content.res.Resources r1 = r14.getResources()
            int r2 = pb.b.f.tpds_all_dp_296
            goto L_0x0310
        L_0x030a:
            android.content.res.Resources r1 = r14.getResources()
            int r2 = pb.b.f.tpds_all_dp_180
        L_0x0310:
            float r1 = r1.getDimension(r2)
            int r1 = (int) r1
            r0.height = r1
            g8.i r0 = r14.Z
            com.tplink.design.text.TPTextView r0 = r0.f47323w
            java.lang.CharSequence r0 = r0.getContentDescription()
            if (r0 != 0) goto L_0x033c
            g8.i r0 = r14.Z
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f47317q
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.design.util.accessibility.d r0 = r0.g()
            com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.x r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.x
            r1.<init>(r14)
            com.tplink.design.util.accessibility.d r0 = r0.r(r1)
            com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.y r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.y
            r1.<init>(r14)
            goto L_0x0356
        L_0x033c:
            g8.i r0 = r14.Z
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f47317q
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.design.util.accessibility.d r0 = r0.g()
            com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.f r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.f
            r1.<init>(r14)
            com.tplink.design.util.accessibility.d r0 = r0.r(r1)
            com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.g r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.g
            r1.<init>(r14)
        L_0x0356:
            r0.h(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.OnTheGoInsightsActivity.E3():void");
    }

    /* access modifiers changed from: protected */
    public Fragment W2(String str, String str2) {
        return OnTheGoInsightsModeFragment.g5(str, str2);
    }

    /* access modifiers changed from: protected */
    public void Y2() {
        if (this.f37797v2 != null) {
            Intent intent = new Intent(this, OnTheGoProfileInfoActivity.class);
            intent.putExtra(OnTheGoProfileCreateFragment.M3, this.P);
            intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37797v2.getTerminalId());
            startActivity(intent);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        super.e2(bundle);
        d4();
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString(AtHomeBaseActivity.S);
            this.P = string;
            this.f37798w2.c5(string);
            ProfileSummaryBean P4 = this.f37798w2.P4(this.P);
            this.f37797v2 = P4;
            if (this.P == null || P4 == null) {
                finish();
                return;
            }
            this.f37798w2.e5(P4.getTerminalId());
            this.f37798w2.O4();
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileInsightsViewModel> j2() {
        return OnTheGoProfileInsightsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        if (this.P == null || this.f37797v2 == null) {
            finish();
            return;
        }
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a();
        this.Q = aVar;
        aVar.T0(this.f37797v2.getProfileName());
        super.l2();
    }

    /* access modifiers changed from: protected */
    public void m2() {
        super.m2();
        this.f37798w2 = (OnTheGoProfileDetailViewModel) new w0(this).a(OnTheGoProfileDetailViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void n2() {
        this.f37798w2.G4().j(this, new m(this));
        this.f37798w2.E4().j(this, new n(this));
        this.f37798w2.N4().j(this, new o(this));
        this.f37798w2.R4().j(this, new q(this));
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        ProfileSummaryBean profileSummaryBean = this.f37797v2;
        if (profileSummaryBean != null) {
            W1(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_INSIGHT_HIDE, new OnTheGoProfileAnalysisBean(profileSummaryBean.getTerminalModel(), this.f37797v2.getTerminalSystemVersion()).toString());
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        ProfileSummaryBean profileSummaryBean = this.f37797v2;
        if (profileSummaryBean != null) {
            W1(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_INSIGHT_SHOW, new OnTheGoProfileAnalysisBean(profileSummaryBean.getProfileName(), this.f37797v2.getTerminalModel(), this.f37797v2.getTerminalSystemVersion()).toString());
        }
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ProfileSummaryBean profileSummaryBean = this.f37797v2;
        if (profileSummaryBean != null && profileSummaryBean.isShowAdvanced()) {
            this.Z.f47306f.O();
            z4(true);
        } else if (TerminalInfoBean.TerminalStatus.PROTECTED.equals(this.f37797v2.getTerminalStatus())) {
            A4();
        } else if (TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37797v2.getTerminalStatus())) {
            this.Z.f47306f.setEnabled(false);
            this.f37798w2.I5(0);
        } else if (TerminalInfoBean.TerminalStatus.EXPIRED.equals(this.f37797v2.getTerminalStatus())) {
            n<String, Bundle> g22 = AtHomeBaseActivity.g2("pkgmgr/familyCare", "");
            R1((String) g22.f9452a, (Bundle) g22.f9453b);
        }
    }
}
