package com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.DialogFragment;
import b.b;
import b7.b;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.OnTheGoRemindAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import i8.l;
import i8.t;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import sb.c;
import sb.d;

public class ManageAppGuideFragment extends BaseMvvmFragment<l> {

    /* renamed from: p  reason: collision with root package name */
    public static final String f37644p = "TAG_PAGE_ADVANCED_FEATURE";

    /* renamed from: q  reason: collision with root package name */
    public static final String f37645q = "TAG_PAGE_INSTALL_PC_APP";

    /* renamed from: r  reason: collision with root package name */
    public static final String f37646r = "TAG_PAGE_WIRED_KID_PHONE";

    /* renamed from: s  reason: collision with root package name */
    public static final String f37647s = "TAG_PAGE_INSTALL_REMIND";

    /* renamed from: t  reason: collision with root package name */
    public static final String f37648t = "com.tplink.tpm5.component.parentalcontrol.avira.onthego.view.advancedsetting.AlarmReceiver";

    /* renamed from: u  reason: collision with root package name */
    public static final String f37649u = "alarm_notification_tag";

    /* renamed from: v  reason: collision with root package name */
    private static final String f37650v = "PAGE_TAG_KEY";

    /* renamed from: w  reason: collision with root package name */
    public static final String f37651w = "https://www.tp-link.com/kidshield/";

    /* renamed from: j  reason: collision with root package name */
    private final Calendar f37652j = Calendar.getInstance();

    /* renamed from: k  reason: collision with root package name */
    private String f37653k = f37645q;

    /* renamed from: l  reason: collision with root package name */
    private q f37654l;

    /* renamed from: m  reason: collision with root package name */
    private DialogFragment f37655m;

    /* renamed from: n  reason: collision with root package name */
    private g<Intent> f37656n;

    /* renamed from: o  reason: collision with root package name */
    private c f37657o;

    private boolean C1() {
        if (e7.c.o(getContext())) {
            return true;
        }
        M1(this.f37656n);
        return false;
    }

    private boolean D1(Calendar calendar) {
        return calendar.after(b.K());
    }

    private void E1() {
        if (getArguments() != null && getArguments().containsKey(f37650v)) {
            this.f37653k = getArguments().getString(f37650v);
        }
    }

    private List<String> F1() {
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), ExifInterface.LONGITUDE_EAST);
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        String string = getString(c.f.kid_shield_remind_today, new SimpleDateFormat(bestDateTimePattern, Locale.getDefault()).format(this.f37652j.getTime()));
        instance.add(5, 1);
        return Arrays.asList(new String[]{string, getString(c.f.kid_shield_remind_next_day, new SimpleDateFormat(bestDateTimePattern, Locale.getDefault()).format(instance.getTime()))});
    }

    private int G1() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        return (instance.get(11) < 23 || instance.get(12) < 45) ? 0 : 1;
    }

    private int H1() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        int i10 = instance.get(11);
        int i11 = instance.get(12);
        if (G1() == 1) {
            return 0;
        }
        return i11 >= 45 ? i10 + 1 : i10;
    }

    private int I1() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        int i10 = instance.get(12);
        if (i10 >= 45) {
            return 0;
        }
        if (i10 >= 30) {
            return 3;
        }
        return i10 >= 15 ? 2 : 1;
    }

    private PendingIntent J1() {
        Intent intent = new Intent(f37648t);
        intent.putExtra(f37648t, f37649u);
        intent.setPackage(requireContext().getPackageName());
        return PendingIntent.getBroadcast(requireContext(), (int) System.currentTimeMillis(), intent, S1() ? 167772160 : 134217728);
    }

    private String K1(t tVar) {
        Calendar instance = Calendar.getInstance();
        instance.add(5, L1(tVar.f48143c));
        instance.set(11, tVar.f48144d.getSelectedHour());
        instance.set(12, tVar.f48144d.getSelectedMinute());
        return b.A(requireContext(), instance.getTimeInMillis());
    }

    private int L1(TPWheelView tPWheelView) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        int i10 = instance.get(11);
        int i11 = instance.get(12);
        if (i10 != 23 || i11 < 45) {
            return tPWheelView.getSelectedPosition();
        }
        return 1;
    }

    private void M1(g<Intent> gVar) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", requireActivity().getPackageName());
        intent.putExtra("android.provider.extra.CHANNEL_ID", requireActivity().getApplicationInfo().uid);
        intent.putExtra("app_package", requireActivity().getPackageName());
        intent.putExtra("app_uid", requireActivity().getApplicationInfo().uid);
        gVar.b(intent);
    }

    private void N1(long j10) {
        ((AlarmManager) requireContext().getSystemService("alarm")).set(0, j10, J1());
    }

    private void O1() {
        ((l) this.f28066b).f48090k.f22382d.setTitle(c.f.kid_shield_manage_more_apps);
        ((l) this.f28066b).f48084e.setText(c.f.kid_shield_website_content);
        ((l) this.f28066b).f48081b.setVisibility(0);
        ((l) this.f28066b).f48081b.setText(f37651w);
        TPUnderlineButton tPUnderlineButton = ((l) this.f28066b).f48081b;
        tPUnderlineButton.setContentDescription("https://www.tp-link.com/kidshield/," + getString(c.k.common_button));
        ((l) this.f28066b).f48081b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.f.mp_svg_share_action, 0);
        ((l) this.f28066b).f48089j.setVisibility(0);
        ((l) this.f28066b).f48089j.setText(c.f.kid_shield_download_app_note);
        ((l) this.f28066b).f48088i.setVisibility(8);
        ((l) this.f28066b).f48085f.setVisibility(8);
        ((l) this.f28066b).f48086g.setVisibility(8);
        ((l) this.f28066b).f48087h.setVisibility(8);
        ((l) this.f28066b).f48083d.setVisibility(0);
        ((l) this.f28066b).f48083d.setText(c.k.common_got_it);
        ((l) this.f28066b).f48082c.setVisibility(0);
        ((l) this.f28066b).f48082c.setText(c.f.kid_shield_no_computer);
        ((l) this.f28066b).f48081b.setOnClickListener(new n(this));
        ((l) this.f28066b).f48083d.setOnClickListener(new o(this));
        ((l) this.f28066b).f48082c.setOnClickListener(new p(this));
    }

    private void P1() {
        ((l) this.f28066b).f48090k.f22382d.setTitle(c.f.kid_shield_install_next_time);
        ((l) this.f28066b).f48084e.setVisibility(8);
        ((l) this.f28066b).f48081b.setVisibility(8);
        ((l) this.f28066b).f48089j.setVisibility(8);
        ((l) this.f28066b).f48088i.setVisibility(0);
        ((l) this.f28066b).f48088i.setImageResource(c.b.svg_install_next_time);
        ((l) this.f28066b).f48085f.setVisibility(0);
        ((l) this.f28066b).f48085f.setText(c.f.kid_shield_no_problem);
        ((l) this.f28066b).f48086g.setVisibility(0);
        ((l) this.f28066b).f48086g.setText(c.f.kid_shield_do_later_tip_1);
        ((l) this.f28066b).f48087h.setVisibility(0);
        ((l) this.f28066b).f48087h.setText(c.f.kid_shield_do_later_tip_2);
        ((l) this.f28066b).f48083d.setVisibility(0);
        ((l) this.f28066b).f48083d.setText(c.f.kid_shield_remind_me_later);
        ((l) this.f28066b).f48082c.setVisibility(0);
        ((l) this.f28066b).f48082c.setText(c.f.kid_shield_no_thanks);
        ((l) this.f28066b).f48083d.setOnClickListener(new h(this));
        ((l) this.f28066b).f48082c.setOnClickListener(new i(this));
    }

    private void Q1() {
        String str = this.f37653k;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 591778916:
                if (str.equals(f37645q)) {
                    c10 = 0;
                    break;
                }
                break;
            case 650355636:
                if (str.equals(f37647s)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1994639498:
                if (str.equals(f37646r)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                O1();
                break;
            case 1:
                P1();
                break;
            case 2:
                R1();
                break;
        }
        ((l) this.f28066b).f48090k.f22382d.setNavigationOnClickListener(new l(this));
        this.f37656n = registerForActivityResult(new b.n(), new m(this));
    }

    private void R1() {
        ((l) this.f28066b).f48090k.f22382d.setTitle(c.f.kid_shield_wire_kid_device);
        ((l) this.f28066b).f48084e.setText(getString(c.f.kid_shield_connect_kid_phone_content));
        ((l) this.f28066b).f48081b.setVisibility(8);
        ((l) this.f28066b).f48089j.setVisibility(8);
        ((l) this.f28066b).f48088i.setVisibility(0);
        ((l) this.f28066b).f48088i.setImageResource(c.b.svg_wired_kid_device);
        ((l) this.f28066b).f48085f.setVisibility(8);
        ((l) this.f28066b).f48086g.setVisibility(8);
        ((l) this.f28066b).f48087h.setVisibility(8);
        ((l) this.f28066b).f48083d.setVisibility(0);
        ((l) this.f28066b).f48083d.setText(c.k.common_ok);
        ((l) this.f28066b).f48082c.setVisibility(8);
        ((l) this.f28066b).f48083d.setOnClickListener(new k(this));
    }

    private boolean S1() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$initInstallPcAppView$2", new Object[]{view}))) {
            i2(f37651w);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        q qVar;
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$initInstallPcAppView$3", new Object[]{view})) && (qVar = this.f37654l) != null) {
            qVar.d0(f37646r);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        q qVar;
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$initInstallPcAppView$4", new Object[]{view})) && (qVar = this.f37654l) != null) {
            qVar.d0(f37647s);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(View view) {
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$initInstallRemindView$6", new Object[]{view}))) {
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$initInstallRemindView$7", new Object[]{view}))) {
            q qVar = this.f37654l;
            if (qVar != null) {
                qVar.d0((String) null);
            }
            Y0("CategoryKSPManagement", KidShieldAnalysis.ACTION_KSP_INSTALL_TIME, new OnTheGoRemindAnalysisBean(Boolean.FALSE).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(ActivityResult activityResult) {
        Context context;
        int i10;
        if (activityResult == null || activityResult.c() != 0) {
            context = requireContext();
            i10 = c.f.kid_shield_set_reminder_fail;
        } else if (e7.c.o(getContext())) {
            N1(this.f37652j.getTimeInMillis());
            h2();
            return;
        } else {
            context = requireContext();
            i10 = c.f.kid_shield_permission_deny;
        }
        com.tplink.design.dialog.b.j(context, Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        q qVar;
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$initWiredView$5", new Object[]{view})) && (qVar = this.f37654l) != null) {
            qVar.d0((String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(DialogInterface dialogInterface) {
        q qVar = this.f37654l;
        if (qVar != null) {
            qVar.d0((String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(t tVar, View view) {
        if (this.f37657o == null) {
            this.f37657o = new sb.c();
        }
        if (!this.f37657o.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/ManageAppGuideFragment", "lambda$showAlarmTimeSheet$10", new Object[]{view}))) {
            this.f37652j.add(5, L1(tVar.f48143c));
            this.f37652j.set(11, tVar.f48144d.getSelectedHour());
            this.f37652j.set(12, tVar.f48144d.getSelectedMinute());
            if (!D1(this.f37652j)) {
                com.tplink.design.dialog.b.k(requireContext(), Integer.valueOf(c.f.kid_shield_select_time_pass), (CharSequence) null);
            } else if (C1()) {
                h2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(TPModalBottomSheet tPModalBottomSheet, View view) {
        t a10 = t.a(view);
        a10.f48143c.setData(F1());
        a10.f48143c.setSelectedPosition(G1());
        a10.f48144d.set24Hour(true);
        a10.f48144d.getTPWheelMinuteView().setData(new ArrayList(Arrays.asList(new Integer[]{0, 15, 30, 45})));
        a10.f48144d.getTPWheelHourView().setSelectedPosition(H1());
        a10.f48144d.getTPWheelMinuteView().setSelectedPosition(I1());
        a10.f48144d.getTPWheelHourView().setAutoFitTextSize(false);
        a10.f48144d.getTPWheelMinuteView().setAutoFitTextSize(false);
        a10.f48145e.setContentDescription(K1(a10));
        a10.f48144d.setOnTimeSelectedListener(new e(this, a10));
        a10.f48143c.setOnItemSelectedListener(new f(this, a10));
        a10.f48142b.setOnClickListener(new g(this, a10));
        Y0("CategoryKSPManagement", KidShieldAnalysis.ACTION_KSP_INSTALL_TIME, new OnTheGoRemindAnalysisBean(Boolean.TRUE).toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(t tVar, boolean z10, int i10, int i11, int i12, boolean z11) {
        tVar.f48145e.announceForAccessibility(K1(tVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(t tVar, WheelView wheelView, a aVar, int i10) {
        tVar.f48145e.announceForAccessibility(K1(tVar));
    }

    public static ManageAppGuideFragment g2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f37650v, str);
        ManageAppGuideFragment manageAppGuideFragment = new ManageAppGuideFragment();
        manageAppGuideFragment.setArguments(bundle);
        return manageAppGuideFragment;
    }

    private void h2() {
        N1(this.f37652j.getTimeInMillis());
        td.a.f("Set kid shield alarm notification!!!");
        androidx.appcompat.app.c u10 = com.tplink.design.dialog.b.u(requireContext(), (Integer) null, getString(c.f.kid_shield_remind_setup_succeed, b7.b.A(requireContext(), this.f37652j.getTimeInMillis())));
        if (u10 != null) {
            u10.setOnDismissListener(new d(this));
        }
        DialogFragment dialogFragment = this.f37655m;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    private void i2(String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        startActivity(Intent.createChooser(intent, ""));
        X0("CategoryKSPManagement", KidShieldAnalysis.ACTION_KSP_SHARE_LINK);
    }

    private void j2() {
        this.f37655m = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.HALF_SCREEN).h(false).A(c.b.svg_kid_shield_time_black).z(false).m(c.f.mp_svg_cross_circle).j(c.k.common_close).f(c.d.sheet_kid_shield_alarm_time).g(new j(this)).L(getChildFragmentManager(), "");
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public l q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        E1();
        return l.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        String str = this.f37653k;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 591778916:
                if (str.equals(f37645q)) {
                    c10 = 0;
                    break;
                }
                break;
            case 650355636:
                if (str.equals(f37647s)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1994639498:
                if (str.equals(f37646r)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return KidShieldAnalysis.CATEGORY_KSP_INSTALL_COMPUTER;
            case 1:
                return KidShieldAnalysis.CATEGORY_KSP_INSTALL_NEXT_TIME;
            case 2:
                return KidShieldAnalysis.CATEGORY_KSP_WIRED_KID_DEVICE;
            default:
                return KidShieldAnalysis.CATEGORY_KSP_ADVANCED;
        }
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        if (L0() != null) {
            X0(L0(), KidShieldAnalysis.ACTION_KSP_EXIT);
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (L0() != null) {
            X0(L0(), KidShieldAnalysis.ACTION_KSP_ENTRY);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        Q1();
    }

    public boolean m() {
        requireActivity().onBackPressed();
        return true;
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof q) {
            this.f37654l = (q) context;
        }
    }
}
