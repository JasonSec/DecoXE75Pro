package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KSPCreateAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.toast.TPToast;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfilePairResult;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import dagger.hilt.android.AndroidEntryPoint;
import f7.b;
import i8.v;
import i8.x;
import java.util.Locale;
import org.apache.commons.codec.language.l;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class OnTheGoProfileCreateFragment extends c<v> {
    public static final String E4 = "ON_THE_GO_PAGE_CREATE";
    public static final String G5 = "ON_THE_GO_PAGE_ERROR";
    private static final String G6 = "?p=";
    public static final String M3 = "PROFILE_ID";
    public static final String M4 = "ON_THE_GO_PAGE_SCAN";
    public static final String M5 = "IS_CREATE_PROFILE_FAILED";
    private static final String P7 = "&l=";
    public static final String S4 = "ON_THE_GO_PAGE_SETTING";
    private c E3;
    private String O2 = null;
    private String V2 = null;

    /* renamed from: w3  reason: collision with root package name */
    private String f37941w3 = "";

    /* renamed from: x2  reason: collision with root package name */
    private OnTheGoProfileViewModel f37942x2;

    /* renamed from: y2  reason: collision with root package name */
    private String f37943y2 = E4;

    private void N3(String str) {
        ClipboardManager clipboardManager = (ClipboardManager) requireActivity().getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText("link", str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(newPlainText);
        }
        TPToast.r(requireContext(), new o0());
    }

    private void O3(ProfilePairResult profilePairResult) {
        String str = "";
        String pairingUrl = profilePairResult.getPairingUrl() == null ? str : profilePairResult.getPairingUrl();
        if (profilePairResult.getPairingToken() != null) {
            str = profilePairResult.getPairingToken();
        }
        this.f37941w3 = pairingUrl + G6 + str + P7 + (Locale.getDefault().getLanguage() + l.f94698d + Locale.getDefault().getCountry());
    }

    private void P3() {
        this.f37942x2.O(this.O2);
    }

    /* access modifiers changed from: private */
    public void Q3(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            m4(G5);
            n4(false);
        }
    }

    /* access modifiers changed from: private */
    public void R3(ProfileDetailBean profileDetailBean) {
        if (profileDetailBean == null || profileDetailBean.getTerminalInfo() == null || profileDetailBean.getProfileInfo() == null) {
            m4(G5);
            n4(false);
            return;
        }
        if (!"UNDONE".equals(profileDetailBean.getTerminalInfo().getTerminalStatus())) {
            Intent intent = new Intent(requireActivity(), OnTheGoProfileInfoActivity.class);
            intent.putExtra(M3, profileDetailBean.getProfileInfo().getProfileId());
            intent.putExtra(OnTheGoBaseFragment.f37725o, profileDetailBean.getTerminalInfo().getTerminalId());
            startActivity(intent);
        }
        dismiss();
        n4(true);
    }

    private void S3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.d.sheet_kid_shield_create));
        b2(new q0(this));
    }

    private void T3() {
        i4();
        m4(this.f37943y2);
        ((v) this.Y).f48164h.setOnClickListener(new b0(this));
        ((v) this.Y).f48167k.setOnClickListener(new i0(this));
        ((v) this.Y).f48165i.setOnClickListener(new j0(this));
        ((v) this.Y).f48181y.setOnClickListener(new k0(this));
        ((v) this.Y).f48168l.setOnClickListener(new l0(this));
        ((v) this.Y).f48171o.setOnClickListener(new m0(this));
        g.x(W0(), ((v) this.Y).f48161e);
        g.g(((v) this.Y).f48171o).g().r(new n0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(TPModalBottomSheet tPModalBottomSheet) {
        String str = this.f37943y2;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2078414303:
                if (str.equals(G5)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1867758812:
                if (str.equals(M4)) {
                    c10 = 1;
                    break;
                }
                break;
            case -1026392023:
                if (str.equals(S4)) {
                    c10 = 2;
                    break;
                }
                break;
            case -63992861:
                if (str.equals(E4)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 3:
                dismiss();
                return;
            case 1:
                m4(E4);
                f3("CategoryKSPOnboarding", KidShieldAnalysis.ACTION_CATEGORY_KSP_HIDE_QR_CODE);
                return;
            case 2:
                m4(M4);
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$initView$1", new Object[]{view}))) {
            m4(M4);
            f3("CategoryKSPOnboarding", KidShieldAnalysis.ACTION_CATEGORY_KSP_SHOW_QR_CODE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$initView$2", new Object[]{view}))) {
            m4(S4);
            f3("CategoryKSPOnboarding", KidShieldAnalysis.ACTION_CATEGORY_KSP_SCAN_COMPLETE);
            f3("CategoryKSPOnboarding", KidShieldAnalysis.ACTION_CATEGORY_KSP_HIDE_QR_CODE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$initView$3", new Object[]{view}))) {
            ((v) this.Y).f48165i.setInProgress(true);
            this.f37942x2.M(this.O2, this.V2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$initView$4", new Object[]{view}))) {
            m4(E4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$initView$5", new Object[]{view}))) {
            l4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$initView$6", new Object[]{view}))) {
            ((v) this.Y).f48166j.setVisibility(0);
            ((v) this.Y).f48171o.setVisibility(8);
            ((v) this.Y).f48173q.setVisibility(8);
            P3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c4() {
        return getString(c.k.common_tap_to_retry);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(ServiceVersionInfo serviceVersionInfo) {
        i4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(x xVar, View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$showShareLinkDlg$10", new Object[]{view}))) {
            a.w(requireActivity(), getString(c.k.common_share), xVar.f48191e.getText().toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(TPModalBottomSheet tPModalBottomSheet, View view) {
        x a10 = x.a(view);
        a10.f48191e.setText(this.f37941w3);
        a10.f48188b.setOnClickListener(new c0(this, a10));
        a10.f48193g.setOnClickListener(new d0(this, a10));
        g.g(a10.f48188b).g();
        g.b(a10.f48195i);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(x xVar, View view) {
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileCreateFragment", "lambda$showShareLinkDlg$9", new Object[]{view}))) {
            N3(xVar.f48191e.getText().toString());
        }
    }

    public static OnTheGoProfileCreateFragment h4(String str, String str2, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        bundle.putBoolean(M5, z10);
        OnTheGoProfileCreateFragment onTheGoProfileCreateFragment = new OnTheGoProfileCreateFragment();
        onTheGoProfileCreateFragment.setArguments(bundle);
        return onTheGoProfileCreateFragment;
    }

    private void i4() {
        boolean e02 = this.f37942x2.e0();
        ((v) this.Y).f48160d.setText(e02 ? c.f.on_the_go_create_profile_note : c.f.on_the_go_create_profile_android_note);
        ((v) this.Y).f48163g.setVisibility(e02 ? 8 : 0);
        ((v) this.Y).f48162f.setImageResource(e02 ? c.b.svg_kid_shield_connect_device : c.b.svg_kid_shield_connect_android_device);
    }

    private void j4() {
        this.f37942x2.V().j(getViewLifecycleOwner(), new e0(this));
        this.f37942x2.Q().j(getViewLifecycleOwner(), new f0(this));
        this.f37942x2.P().j(getViewLifecycleOwner(), new g0(this));
        this.f37942x2.b0().j(getViewLifecycleOwner(), new h0(this));
    }

    private void k4(boolean z10) {
        int i10 = 4;
        int i11 = 0;
        ((v) this.Y).f48174r.setVisibility(z10 ? 4 : 0);
        ImageView imageView = ((v) this.Y).f48175s;
        if (!z10) {
            i10 = 0;
        }
        imageView.setVisibility(i10);
        ((v) this.Y).f48171o.setVisibility(z10 ? 0 : 8);
        ((v) this.Y).f48173q.setVisibility(z10 ? 0 : 8);
        ((v) this.Y).f48166j.setVisibility(8);
        ((v) this.Y).f48167k.setVisibility(z10 ? 8 : 0);
        TPUnderlineButton tPUnderlineButton = ((v) this.Y).f48168l;
        if (z10) {
            i11 = 8;
        }
        tPUnderlineButton.setVisibility(i11);
    }

    private void l4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.HALF_SCREEN).A(c.f.mp_svg_nav_info).z(false).h(false).m(c.f.mp_svg_nav_cross).j(c.k.common_close).f(c.d.sheet_kid_shield_share_link).g(new p0(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void m4(String str) {
        View view;
        int i10 = 8;
        ((v) this.Y).f48159c.setVisibility(E4.equals(str) ? 0 : 8);
        ((v) this.Y).f48169m.setVisibility(M4.equals(str) ? 0 : 8);
        ((v) this.Y).f48179w.setVisibility((S4.equals(str) || G5.equals(str)) ? 0 : 8);
        ((v) this.Y).f48164h.setVisibility(8);
        ((v) this.Y).f48167k.setVisibility(8);
        ((v) this.Y).f48165i.setVisibility(8);
        ((v) this.Y).f48181y.setVisibility(8);
        int i11 = 2;
        ((v) this.Y).f48167k.setImportantForAccessibility(2);
        str.hashCode();
        boolean z10 = true;
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2078414303:
                if (str.equals(G5)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1867758812:
                if (str.equals(M4)) {
                    c10 = 1;
                    break;
                }
                break;
            case -1026392023:
                if (str.equals(S4)) {
                    c10 = 2;
                    break;
                }
                break;
            case -63992861:
                if (str.equals(E4)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((v) this.Y).f48178v.setText(c.f.kid_shield_create_profile_failed_title);
                if (!G5.equals(this.f37943y2)) {
                    ((v) this.Y).f48178v.setCompoundDrawablesRelativeWithIntrinsicBounds(c.f.mp_svg_warning_circle_yellow, 0, 0, 0);
                }
                ((v) this.Y).f48177u.setVisibility(8);
                ((v) this.Y).f48180x.setImageResource(c.b.svg_kid_shield_connect_failed);
                ((v) this.Y).f48165i.O();
                u2(Integer.valueOf(c.f.mp_svg_nav_cross));
                q2(Integer.valueOf(c.k.common_close));
                ((v) this.Y).f48165i.setVisibility(0);
                view = ((v) this.Y).f48181y;
                break;
            case 1:
                u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
                q2(Integer.valueOf(c.k.talkback_back));
                boolean z11 = ((v) this.Y).f48174r.getVisibility() == 0;
                ((v) this.Y).f48167k.setVisibility(z11 ? 0 : 8);
                Button button = ((v) this.Y).f48167k;
                if (z11) {
                    i11 = 1;
                }
                button.setImportantForAccessibility(i11);
                ((v) this.Y).f48168l.setVisibility(z11 ? 0 : 8);
                if (((v) this.Y).f48166j.getVisibility() != 0) {
                    z10 = false;
                }
                ((v) this.Y).f48171o.setVisibility((z11 || z10) ? 8 : 0);
                TextView textView = ((v) this.Y).f48173q;
                if (!z11 && !z10) {
                    i10 = 0;
                }
                textView.setVisibility(i10);
                break;
            case 2:
                ((v) this.Y).f48178v.setText(c.f.kid_shield_create_profile_setup_title);
                ((v) this.Y).f48178v.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                ((v) this.Y).f48177u.setVisibility(8);
                ((v) this.Y).f48180x.setImageResource(this.f37942x2.e0() ? c.b.svg_kid_shield_connect_device : c.b.svg_kid_shield_connect_android_device);
                ((v) this.Y).f48165i.O();
                u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
                q2(Integer.valueOf(c.k.talkback_back));
                view = ((v) this.Y).f48165i;
                break;
            case 3:
                u2(Integer.valueOf(c.f.mp_svg_nav_cross));
                q2(Integer.valueOf(c.k.common_close));
                view = ((v) this.Y).f48164h;
                break;
        }
        view.setVisibility(0);
        this.f37943y2 = str;
    }

    private void n4(boolean z10) {
        g3("CategoryKSPOnboarding", KidShieldAnalysis.ACTION_CATEGORY_KSP_CREATE_RESULT, new KSPCreateAnalysisBean(z10 ? "success" : "fail").toString());
    }

    /* access modifiers changed from: private */
    public void o4(ProfilePairResult profilePairResult) {
        boolean z10;
        if (profilePairResult == null) {
            z10 = true;
        } else {
            O3(profilePairResult);
            ((v) this.Y).f48174r.setImageBitmap(b.b(this.f37941w3, getResources().getDimensionPixelSize(b.f.tpds_all_dp_240)));
            z10 = false;
        }
        k4(z10);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        if (getArguments() != null) {
            this.O2 = getArguments().getString(M3);
            this.V2 = getArguments().getString(OnTheGoBaseFragment.f37725o);
            this.f37943y2 = getArguments().getBoolean(M5, false) ? G5 : E4;
        }
        S3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: M3 */
    public v G2(@NonNull View view, @Nullable Bundle bundle) {
        return v.a(view);
    }

    public void dismiss() {
        if (M4.equals(this.f37943y2)) {
            f3("CategoryKSPOnboarding", KidShieldAnalysis.ACTION_CATEGORY_KSP_HIDE_QR_CODE);
        }
        super.dismiss();
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.f37942x2.v0();
        this.f37942x2.N();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f37942x2 = (OnTheGoProfileViewModel) new w0(this).a(OnTheGoProfileViewModel.class);
        P3();
        T3();
        j4();
    }
}
