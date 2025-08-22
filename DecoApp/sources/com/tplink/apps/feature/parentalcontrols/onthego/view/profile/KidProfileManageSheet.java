package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.w0;
import b7.b;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.KidShieldLocationActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.c2;
import i8.s;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import pb.b;
import sb.c;
import sb.d;
import td.a;

@AndroidEntryPoint
public class KidProfileManageSheet extends a<s> {
    public static final float E3 = -2.0f;
    public static final float E4 = -0.5f;
    public static final float G5 = 2.0f;
    public static final float M3 = -1.0f;
    public static final float M4 = 0.5f;
    public static final float S4 = 1.0f;
    private String O2;
    private ProfileSummaryBean V2;

    /* renamed from: w3  reason: collision with root package name */
    private c f37929w3;

    /* renamed from: x2  reason: collision with root package name */
    private OnTheGoProfileDetailViewModel f37930x2;

    /* renamed from: y2  reason: collision with root package name */
    private String f37931y2;

    private String Q3(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        return b.g0(requireContext(), i10);
    }

    private String R3(String str, CharSequence charSequence) {
        try {
            float parseFloat = Float.parseFloat(str);
            if (parseFloat < 0.0f) {
                int i10 = c.f.parent_control_adjust_time_reduce;
                return getString(i10, String.valueOf(Math.abs(parseFloat)) + charSequence);
            }
            int i11 = c.f.parent_control_adjust_time_add;
            return getString(i11, str + charSequence);
        } catch (Exception unused) {
            return str + charSequence;
        }
    }

    private void S3(int i10, List<String> list) {
        int i11;
        OnTheGoProfileDetailViewModel onTheGoProfileDetailViewModel;
        if (i10 == 0 && !TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37931y2)) {
            onTheGoProfileDetailViewModel = this.f37930x2;
            i11 = -1440;
        } else if (i10 == list.size() - 1) {
            onTheGoProfileDetailViewModel = this.f37930x2;
            i11 = 1440;
        } else {
            float parseFloat = Float.parseFloat(list.get(i10)) * 60.0f;
            a.g("adjustTime", String.valueOf(parseFloat));
            this.f37930x2.x4((int) parseFloat);
            return;
        }
        onTheGoProfileDetailViewModel.x4(i11);
    }

    private void T3() {
        if (getArguments() != null && getArguments().containsKey(AtHomeBaseActivity.S)) {
            String string = getArguments().getString(AtHomeBaseActivity.S);
            this.V2 = this.f37930x2.P4(string);
            this.f37930x2.c5(string);
            this.f37930x2.e5(this.V2.getTerminalId());
            this.f37931y2 = this.V2.getTerminalStatus();
            this.O2 = this.V2.getOnlineStatus();
        }
        if (this.f37931y2 == null || this.O2 == null || this.V2 == null) {
            dismiss();
        }
        if (this.V2.getProfileDetailBean() == null) {
            this.f37930x2.O4();
        }
    }

    private List<String> U3(boolean z10) {
        int i10;
        ArrayList arrayList = new ArrayList();
        if (z10) {
            if (!TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37931y2)) {
                arrayList.add(getString(c.f.kid_shield_lock_for_today));
            }
            float intValue = (float) (this.V2.getTodayScreenTimeLimit().intValue() - this.V2.getTodayScreenTimeUsed().intValue());
            if (intValue >= Math.abs(-2.0f) * 60.0f) {
                arrayList.add(String.valueOf(-2.0f));
            }
            if (intValue >= Math.abs(-1.0f) * 60.0f) {
                arrayList.add(String.valueOf(-1.0f));
            }
            if (intValue >= Math.abs(-0.5f) * 60.0f) {
                arrayList.add(String.valueOf(-0.5f));
            }
            Calendar instance = Calendar.getInstance(TimeZone.getTimeZone(this.V2.getTerminalTimeZone()));
            int i11 = instance.get(11);
            int i12 = instance.get(12);
            if (i11 < 23 || i12 <= 30) {
                arrayList.add(String.valueOf(0.5f));
            }
            if (i11 < 23 || i12 == 0) {
                arrayList.add(String.valueOf(1.0f));
            }
            if (i11 < 22 || (i11 == 22 && i12 == 0)) {
                arrayList.add(String.valueOf(2.0f));
            }
            i10 = c.h.parent_control_insights_no_limit_for_today;
        } else {
            arrayList.add(getString(c.f.kid_shield_lock_for_today));
            i10 = c.f.kid_shield_lock_lock_until_allow;
        }
        arrayList.add(getString(i10));
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x01a5, code lost:
        if (r4 != false) goto L_0x026e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x026c, code lost:
        if (r12.V2.timeLimitEnabled() != false) goto L_0x026e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0270, code lost:
        r4 = 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void V3() {
        /*
            r12 = this;
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48140o
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r1 = r12.V2
            java.lang.String r1 = r1.getProfileName()
            r0.setText(r1)
            com.bumptech.glide.l r0 = com.bumptech.glide.c.G(r12)
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r1 = r12.V2
            java.lang.String r1 = r1.getAvatarId()
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.view.n0.e(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.bumptech.glide.k r0 = r0.p(r1)
            android.content.Context r1 = r12.requireContext()
            r2 = 1111490560(0x42400000, float:48.0)
            int r1 = com.tplink.libtputility.platform.a.b(r1, r2)
            com.bumptech.glide.request.a r0 = r0.z0(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            com.bumptech.glide.request.a r0 = r0.k()
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_default
            com.bumptech.glide.request.a r0 = r0.z(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            com.bumptech.glide.request.a r0 = r0.B0(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            T r1 = r12.Y
            i8.s r1 = (i8.s) r1
            android.widget.ImageView r1 = r1.f48127b
            r0.u1(r1)
            java.lang.String r0 = "EXPIRED"
            java.lang.String r1 = r12.f37931y2
            boolean r0 = r0.equals(r1)
            r1 = -1440(0xfffffffffffffa60, float:NaN)
            r2 = 8
            r3 = 0
            if (r0 == 0) goto L_0x00ee
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f48137l
            r0.setClickable(r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48131f
            r0.setVisibility(r2)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48128c
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_attention_grey
            r0.setImageResource(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_expired
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            android.content.Context r4 = r12.requireContext()
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
            int r4 = androidx.core.content.ContextCompat.getColor(r4, r5)
            r0.setTextColor(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            r0.setVisibility(r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_manage_renew_subscription
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_renew_subscription
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r3, r3, r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48129d
            r0.setVisibility(r2)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48133h
            r0.setVisibility(r2)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48132g
            r0.setVisibility(r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48132g
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_manage_remove_profile
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48132g
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_remove_profile
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r3, r3, r3)
            goto L_0x02b2
        L_0x00ee:
            java.lang.String r0 = "LOCKED"
            java.lang.String r4 = r12.f37931y2
            boolean r0 = r0.equals(r4)
            r4 = 1
            if (r0 == 0) goto L_0x01a9
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f48137l
            r0.setClickable(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48131f
            r0.setVisibility(r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48128c
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kidshield_user_lock
            r0.setImageResource(r5)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r5 = r12.V2
            int r5 = r5.getBlockDuration()
            if (r5 != r1) goto L_0x0127
            int r5 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_complete_lock_locked
            goto L_0x0129
        L_0x0127:
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_lock_for_today
        L_0x0129:
            r0.setText(r5)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            android.content.Context r5 = r12.requireContext()
            int r6 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_locked_text_color
            int r5 = androidx.core.content.ContextCompat.getColor(r5, r6)
            r0.setTextColor(r5)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r5 = r12.V2
            boolean r5 = r5.timeLimitEnabled()
            if (r5 == 0) goto L_0x0165
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r5 = r12.V2
            java.lang.Integer r5 = r5.getTodayScreenTimeUsed()
            int r5 = r5.intValue()
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r6 = r12.V2
            java.lang.Integer r6 = r6.getTodayScreenTimeLimit()
            int r6 = r6.intValue()
            if (r5 < r6) goto L_0x0165
            r5 = r2
            goto L_0x0166
        L_0x0165:
            r5 = r3
        L_0x0166:
            r0.setVisibility(r5)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_manage_unlock_device
            r0.setText(r5)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_unlock_device
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r5, r3, r3, r3)
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r12.V2
            boolean r0 = r0.timeLimitEnabled()
            if (r0 == 0) goto L_0x019e
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r12.V2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r5 = r12.V2
            java.lang.Integer r5 = r5.getTodayScreenTimeUsed()
            int r5 = r5.intValue()
            if (r0 > r5) goto L_0x019e
            goto L_0x019f
        L_0x019e:
            r4 = r3
        L_0x019f:
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48129d
            if (r4 == 0) goto L_0x0270
            goto L_0x026e
        L_0x01a9:
            java.lang.String r0 = "PROTECTED"
            java.lang.String r5 = r12.f37931y2
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x02b2
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f48137l
            r0.setClickable(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48131f
            r0.setVisibility(r3)
            java.lang.String r0 = "ONLINE"
            java.lang.String r4 = r12.O2
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x01f2
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48128c
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kidshield
            r0.setImageResource(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            int r4 = com.tplink.apps.design.c.k.common_online
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            android.content.Context r4 = r12.requireContext()
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_green
            goto L_0x023a
        L_0x01f2:
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48128c
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_attention_grey
            r0.setImageResource(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            com.tplink.apps.extensions.spannable.a r4 = com.tplink.apps.extensions.spannable.a.H()
            android.content.Context r5 = r12.requireContext()
            int r6 = com.tplink.apps.design.c.k.common_offline
            java.lang.String r6 = r12.getString(r6)
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_terminal_offline
            r8 = 0
            r9 = 16
            r10 = 16
            r11 = 0
            android.text.SpannableStringBuilder r4 = r4.A(r5, r6, r7, r8, r9, r10, r11)
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            com.tplink.apps.feature.parentalcontrols.onthego.view.profile.r r4 = new com.tplink.apps.feature.parentalcontrols.onthego.view.profile.r
            r4.<init>(r12)
            r0.setOnClickListener(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48138m
            android.content.Context r4 = r12.requireContext()
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
        L_0x023a:
            int r4 = androidx.core.content.ContextCompat.getColor(r4, r5)
            r0.setTextColor(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            r0.setVisibility(r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_manage_lock_device
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_lock_device
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r3, r3, r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48129d
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r4 = r12.V2
            boolean r4 = r4.timeLimitEnabled()
            if (r4 == 0) goto L_0x0270
        L_0x026e:
            r4 = r3
            goto L_0x0271
        L_0x0270:
            r4 = r2
        L_0x0271:
            r0.setVisibility(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48129d
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_manage_adjust_allowed_time
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48129d
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_adjust_time_hightlight
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r3, r3, r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48133h
            r0.setVisibility(r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48133h
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_manage_get_location
            r0.setText(r4)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48133h
            int r4 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_request_location
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r3, r3, r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48132g
            r0.setVisibility(r2)
        L_0x02b2:
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r12.V2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            if (r0 == 0) goto L_0x031e
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r12.V2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            r4 = 1440(0x5a0, float:2.018E-42)
            if (r0 > r4) goto L_0x031e
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r12.V2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            if (r0 < 0) goto L_0x031e
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r12.V2
            boolean r0 = r0.timeLimitEnabled()
            if (r0 == 0) goto L_0x031e
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r0 = r12.V2
            java.lang.Integer r0 = r0.getTodayScreenTimeLimit()
            int r0 = r0.intValue()
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r12.V2
            java.lang.Integer r2 = r2.getTodayScreenTimeUsed()
            if (r2 != 0) goto L_0x02f0
            r2 = r3
            goto L_0x02fa
        L_0x02f0:
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r2 = r12.V2
            java.lang.Integer r2 = r2.getTodayScreenTimeUsed()
            int r2 = r2.intValue()
        L_0x02fa:
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r4 = r12.V2
            int r4 = r4.getAdjustTime()
            if (r4 != r1) goto L_0x0303
            r0 = r2
        L_0x0303:
            r1 = 100
            if (r0 > 0) goto L_0x0308
            goto L_0x030b
        L_0x0308:
            int r2 = r2 * r1
            int r1 = r2 / r0
        L_0x030b:
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ProgressBar r0 = r0.f48139n
            r0.setVisibility(r3)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ProgressBar r0 = r0.f48139n
            r0.setProgress(r1)
            goto L_0x0327
        L_0x031e:
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ProgressBar r0 = r0.f48139n
            r0.setVisibility(r2)
        L_0x0327:
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f48137l
            com.tplink.apps.feature.parentalcontrols.onthego.view.profile.s r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.profile.s
            r1.<init>(r12)
            r0.setOnClickListener(r1)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.ImageView r0 = r0.f48131f
            com.tplink.apps.feature.parentalcontrols.onthego.view.profile.t r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.profile.t
            r1.<init>(r12)
            r0.setOnClickListener(r1)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48130e
            com.tplink.apps.feature.parentalcontrols.onthego.view.profile.u r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.profile.u
            r1.<init>(r12)
            r0.setOnClickListener(r1)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48129d
            com.tplink.apps.feature.parentalcontrols.onthego.view.profile.v r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.profile.v
            r1.<init>(r12)
            r0.setOnClickListener(r1)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f48133h
            com.tplink.apps.feature.parentalcontrols.onthego.view.profile.w r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.profile.w
            r1.<init>(r12)
            r0.setOnClickListener(r1)
            T r0 = r12.Y
            i8.s r0 = (i8.s) r0
            android.widget.TextView r0 = r0.f48132g
            com.tplink.apps.feature.parentalcontrols.onthego.view.profile.x r1 = new com.tplink.apps.feature.parentalcontrols.onthego.view.profile.x
            r1.<init>(r12)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.view.profile.KidProfileManageSheet.V3():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$initView$3", new Object[]{view})) && TerminalInfoBean.TerminalStatus.PROTECTED.equals(this.f37931y2) && TerminalInfoBean.OnlineStatus.OFFLINE.equals(this.O2)) {
            OnTheGoProfileOfflineFragment.G3(this.f37930x2.k5()).show(getChildFragmentManager(), "");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$initView$4", new Object[]{view}))) {
            if (TerminalInfoBean.TerminalStatus.EXPIRED.equals(this.f37931y2)) {
                v4();
                return;
            }
            dismiss();
            Intent intent = new Intent(requireActivity(), OnTheGoProfileInfoActivity.class);
            intent.putExtra(OnTheGoProfileCreateFragment.M3, this.f37930x2.M4());
            intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37930x2.T4());
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$initView$5", new Object[]{view}))) {
            dismiss();
            Intent intent = new Intent(requireActivity(), OnTheGoProfileInfoActivity.class);
            intent.putExtra(OnTheGoProfileCreateFragment.M3, this.f37930x2.M4());
            intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37930x2.T4());
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$initView$6", new Object[]{view}))) {
            if (TerminalInfoBean.TerminalStatus.PROTECTED.equals(this.f37931y2)) {
                t4();
            } else if (TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37931y2)) {
                q4(((s) this.Y).f48130e, false);
                this.f37930x2.I5(0);
                dismiss();
            } else if (TerminalInfoBean.TerminalStatus.EXPIRED.equals(this.f37931y2)) {
                r4();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$initView$7", new Object[]{view}))) {
            u4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$initView$8", new Object[]{view}))) {
            Intent intent = new Intent(requireActivity(), KidShieldLocationActivity.class);
            intent.putExtra(AtHomeBaseActivity.S, this.f37930x2.M4());
            intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37930x2.T4());
            startActivity(intent);
            dismiss();
            g3(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_LOCATION);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$initView$9", new Object[]{view}))) {
            s4();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(DialogInterface dialogInterface, int i10) {
        if (this.V2.isAdvancedDevice()) {
            n0.h(requireActivity(), this.V2.getProfileName(), this.V2.getAdvancedStatus());
        } else {
            this.f37930x2.Q5(this.V2.getProfileId());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(TPWheelView tPWheelView, TPModalBottomSheet tPModalBottomSheet, View view) {
        int i10;
        OnTheGoProfileDetailViewModel onTheGoProfileDetailViewModel;
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$showLockKidDeviceSheet$17", new Object[]{view}))) {
            int selectedPosition = tPWheelView.getSelectedPosition();
            if (selectedPosition != 0) {
                if (selectedPosition == 1) {
                    onTheGoProfileDetailViewModel = this.f37930x2;
                    i10 = -1440;
                }
                tPModalBottomSheet.dismiss();
                dismiss();
            }
            onTheGoProfileDetailViewModel = this.f37930x2;
            i10 = 1440;
            onTheGoProfileDetailViewModel.I5(i10);
            tPModalBottomSheet.dismiss();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(TPModalBottomSheet tPModalBottomSheet, View view) {
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> U3 = U3(false);
        tPWheelView.setData(U3);
        a10.f47197f.setText(getString(c.f.kid_shield_lock_device, this.V2.getProfileName()));
        a10.f47196e.setText(c.f.kid_shield_lock_device_content);
        a10.f47194c.setText(c.f.kid_shield_select_duration);
        a10.f47195d.setContentDescription(U3.get(tPWheelView.getSelectedPosition()));
        a10.f47195d.setOnItemSelectedListener(new n(a10, U3));
        a10.f47193b.setOnClickListener(new o(this, tPWheelView, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(List list, TPWheelView tPWheelView, WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        String string;
        boolean z10 = true;
        if ((i10 != 0 || TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37931y2)) && i10 != list.size() - 1) {
            z10 = false;
        }
        if (z10) {
            string = "";
        } else {
            string = getString((String.valueOf(-1.0f).equals(list.get(i10)) || String.valueOf(1.0f).equals(list.get(i10))) ? c.k.speedtest_unit_hour : c.k.common_hours);
        }
        wheelView.setRightText(string);
        tPWheelView.announceForAccessibility(R3((String) list.get(i10), wheelView.getRightText()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet, DialogInterface dialogInterface, int i10) {
        S3(tPWheelView.getSelectedPosition(), list);
        tPModalBottomSheet.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f37929w3 == null) {
            this.f37929w3 = new sb.c();
        }
        if (!this.f37929w3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/KidProfileManageSheet", "lambda$showRewardOwnerDialog$14", new Object[]{view}))) {
            if (!TerminalInfoBean.TerminalStatus.LOCKED.equals(this.f37931y2) || this.V2.getTodayScreenTimeLimit().intValue() > this.V2.getTodayScreenTimeUsed().intValue() || !this.f37930x2.g5(this.V2)) {
                S3(tPWheelView.getSelectedPosition(), list);
                tPModalBottomSheet.dismiss();
                dismiss();
                return;
            }
            new x2.b(requireContext()).m(c.f.kidshield_bedtime_offtime_alert_meassage).B(c.k.common_ok, new g(this, tPWheelView, list, tPModalBottomSheet)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(TPModalBottomSheet tPModalBottomSheet, View view) {
        c2 a10 = c2.a(view);
        TPWheelView tPWheelView = a10.f47195d;
        List<String> U3 = U3(true);
        tPWheelView.setData(U3);
        a10.f47196e.setText(c.h.parental_control_reward_add_subtract_only_tip);
        a10.f47194c.setText(getString(c.h.parental_control_remaining_time, Q3(this.V2.getTodayScreenTimeLimit().intValue() - this.V2.getTodayScreenTimeUsed().intValue())));
        tPWheelView.setContentDescription(R3(U3.get(tPWheelView.getSelectedPosition()), tPWheelView.getRightText()));
        tPWheelView.setOnItemSelectedListener(new f(this, U3, tPWheelView));
        a10.f47193b.setOnClickListener(new p(this, tPWheelView, U3, tPModalBottomSheet));
        tPWheelView.setSelectedPosition(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(DialogInterface dialogInterface, int i10) {
        r4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(k kVar) {
        if (kVar.j() || kVar.g()) {
            q4(((s) this.Y).f48129d, true);
            ((s) this.Y).f48135j.setVisibility(8);
            ((s) this.Y).f48138m.setVisibility(0);
            V3();
            return;
        }
        q4(((s) this.Y).f48129d, false);
        ((s) this.Y).f48135j.setVisibility(0);
        ((s) this.Y).f48138m.setVisibility(4);
        ((s) this.Y).f48134i.setText(c.f.kid_shield_adjusting_time);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(k kVar) {
        int intValue = ((h8.a) kVar.c()).a().intValue();
        if (kVar.j() || kVar.g()) {
            q4(((s) this.Y).f48130e, true);
            ((s) this.Y).f48135j.setVisibility(8);
            ((s) this.Y).f48138m.setVisibility(0);
            V3();
            return;
        }
        q4(((s) this.Y).f48130e, false);
        ((s) this.Y).f48135j.setVisibility(0);
        ((s) this.Y).f48138m.setVisibility(4);
        ((s) this.Y).f48134i.setText(intValue == 0 ? c.f.kid_shield_unlocking_device : c.f.kid_shield_locking_device);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(ProfileDetailBean profileDetailBean) {
        if (profileDetailBean != null) {
            this.f37931y2 = this.V2.getTerminalStatus();
            V3();
        }
    }

    public static KidProfileManageSheet p4(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        KidProfileManageSheet kidProfileManageSheet = new KidProfileManageSheet();
        kidProfileManageSheet.setArguments(bundle);
        return kidProfileManageSheet;
    }

    private void q4(TextView textView, boolean z10) {
        textView.setEnabled(z10);
        textView.setAlpha(z10 ? 1.0f : 0.4f);
    }

    private void r4() {
        n<String, Bundle> g22 = AtHomeBaseActivity.g2("pkgmgr/familyCare", "");
        c3((String) g22.f9452a, (Bundle) g22.f9453b);
    }

    private void s4() {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).d(true).J(c.f.kid_shield_remove_profile_message_title).m(c.f.kid_shield_remove_profile_note).B(c.k.common_delete, new h(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void t4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.b.svg_unlock_outline).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new q(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
        g3(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_LOCK_DEVICE);
    }

    private void u4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.b.svg_circle_time).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parental_control_reward).g(new l(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
        g3(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_ADJUST_TIME);
    }

    private void v4() {
        new x2.b(requireContext()).J(c.f.kid_shield_resume_subscription_title).m(c.f.kid_shield_resume_subscription_content).B(c.k.common_subscribe, new m(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void w4() {
        this.f37930x2 = (OnTheGoProfileDetailViewModel) (getParentFragment() != null ? new w0(getParentFragment()) : new w0(requireActivity())).a(OnTheGoProfileDetailViewModel.class);
        this.f37930x2.E4().j(this, new i(this));
        this.f37930x2.G4().j(this, new j(this));
        this.f37930x2.N4().j(this, new k(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        X1(false);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        U1(Boolean.FALSE);
        S1(Integer.valueOf(c.d.sheet_kid_profile_manage));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: P3 */
    public s G2(@NonNull View view, @Nullable Bundle bundle) {
        return s.a(view);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w4();
        T3();
        V3();
        g3(KidShieldAnalysis.CATEGORY_KSP_INSIGHT, KidShieldAnalysis.ACTION_KSP_CLICK, KidShieldAnalysis.LABEL_KSP_MANAGE);
    }
}
