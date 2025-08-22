package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.DashPathEffect;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.h;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.k;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.o;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.design.chart.f;
import com.tplink.apps.feature.security.homeshield.adapter.x;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.apps.feature.security.homeshield.bean.analysis.SecurityProtectionLocationAnalysisBean;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusScanScaffoldViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.layout.AppBarStateChangeListener;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import o8.a0;
import o8.b0;
import o8.c0;
import o8.d0;
import o8.e0;
import o8.y;
import o8.z;
import pb.b;

@AndroidEntryPoint
public class AntivirusScanScaffoldFragment extends q4<o8.e> {
    private z A;
    private b0 B;
    private c0 C;
    private sb.c D;

    /* renamed from: o  reason: collision with root package name */
    private AntivirusScanScaffoldViewModel f39253o;

    /* renamed from: p  reason: collision with root package name */
    private RotateAnimation f39254p;

    /* renamed from: q  reason: collision with root package name */
    private int f39255q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f39256r = 0;

    /* renamed from: s  reason: collision with root package name */
    private final g<Intent> f39257s = D2();

    /* renamed from: t  reason: collision with root package name */
    private boolean f39258t = true;

    /* renamed from: u  reason: collision with root package name */
    private boolean f39259u = true;

    /* renamed from: v  reason: collision with root package name */
    private boolean f39260v = true;

    /* renamed from: w  reason: collision with root package name */
    private d0 f39261w;

    /* renamed from: x  reason: collision with root package name */
    private y f39262x;

    /* renamed from: y  reason: collision with root package name */
    private a0 f39263y;

    /* renamed from: z  reason: collision with root package name */
    private e0 f39264z;

    class a extends h {
        a() {
        }

        public String h(float f10) {
            return b7.b.b((int) (6.0f - f10));
        }
    }

    class b extends l {
        b() {
        }

        public String h(float f10) {
            return String.valueOf(f10);
        }
    }

    class c extends x {
        c(Fragment fragment, ViewPager2 viewPager2) {
            super(fragment, viewPager2);
        }

        public Fragment A(int i10) {
            return i10 == 1 ? AntivirusPageFragment.p1(1) : i10 == 2 ? AntivirusPageFragment.p1(2) : AntivirusPageFragment.p1(0);
        }

        public int getItemCount() {
            return 3;
        }
    }

    class d implements c.b {
        d() {
        }

        @NonNull
        public String a(int i10) {
            if (((com.github.mikephil.charting.data.a) ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).f49314o.getData()).m() <= 0) {
                return "";
            }
            List N1 = ((com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).f49314o.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return "";
            }
            BarEntry barEntry = (BarEntry) N1.get(i10);
            return AntivirusScanScaffoldFragment.this.v2(barEntry.o(), barEntry.K());
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39270a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39270a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39270a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39270a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.view.AntivirusScanScaffoldFragment.e.<clinit>():void");
        }
    }

    private String A2(boolean z10) {
        return z10 ? AntivirusAnalysis.LABEL_ENTRY_SECURITY_FREE_TRIAL_TAG : (this.f39253o.g0() || !this.f39253o.f0()) ? AntivirusAnalysis.LABEL_ENTRY_SECURITY_UPGRADE : AntivirusAnalysis.LABEL_ENTRY_SECURITY_FREE_TRIAL;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initSecurityPageView$29", new Object[]{view})) && ((o8.e) this.f28066b).M.getVisibility() == 0) {
            int currentItem = this.C.f49290c.getCurrentItem();
            if (currentItem == 0) {
                I2(0, true);
            } else if (currentItem == 1) {
                I2(1, true);
            } else if (currentItem == 2) {
                I2(2, true);
            }
        }
    }

    private String B2(String str) {
        return str == null ? getString(c.k.common_no_info) : str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        int i10 = 1;
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initSecurityPageView$30", new Object[]{view}))) {
            int currentItem = this.C.f49290c.getCurrentItem();
            if (currentItem == 0) {
                I2(0, false);
                return;
            }
            if (currentItem != 1) {
                i10 = 2;
                if (currentItem != 2) {
                    return;
                }
            }
            I2(i10, false);
        }
    }

    private SpannableString C2(String str, int i10) {
        return com.tplink.apps.extensions.spannable.a.H().u(str, String.valueOf(i10), "sans-serif-medium", (int) (requireContext().getResources().getConfiguration().fontScale * 17.0f), E0(B0(b.c.colorPrimary)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C3() {
        if (((o8.e) this.f28066b).f49309j.getVisibility() == 0) {
            return com.tplink.design.util.accessibility.g.s(((o8.e) this.f28066b).f49318s.getText().toString(), ((o8.e) this.f28066b).f49309j.getText().toString());
        } else if (((o8.e) this.f28066b).M.getVisibility() != 0) {
            return ((o8.e) this.f28066b).f49318s.getText().toString();
        } else {
            com.tplink.design.util.accessibility.g.g(((o8.e) this.f28066b).f49317r).g();
            return com.tplink.design.util.accessibility.g.s(((o8.e) this.f28066b).f49318s.getText().toString(), ((o8.e) this.f28066b).M.getText().toString());
        }
    }

    private g<Intent> D2() {
        return registerForActivityResult(new b.n(), new l0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D3() {
        if (((o8.e) this.f28066b).A.getVisibility() != 0) {
            return ((o8.e) this.f28066b).B.getText().toString();
        }
        return com.tplink.design.util.accessibility.g.s(((o8.e) this.f28066b).B.getText().toString(), ((o8.e) this.f28066b).A.getText().toString());
    }

    private String E2() {
        int i10 = this.f39255q;
        if (i10 < 0) {
            return getString(c.f.security_scan_failed_to_detect);
        }
        if (i10 == 0) {
            return getString(c.f.security_scan_no_found_risk);
        }
        if (i10 == 1) {
            return getString(c.f.security_scan_found_risk);
        }
        return getString(c.f.security_scan_found_risks, String.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initWebProtectionNoEffectView$14", new Object[]{view}))) {
            Q2();
        }
    }

    private String F2(int i10) {
        if (i10 == 0) {
            return "";
        }
        if (i10 == 1) {
            return getString(c.f.security_scan_found_risk_tip);
        }
        return getString(c.f.security_scan_found_risks_tips, String.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initWebProtectionNoEffectView$15", new Object[]{view}))) {
            G2(AntivirusSecurityType.WEB_PROTECTION, AntivirusAnalysis.LABEL_SECURITY_WEB_PROTECTION);
        }
    }

    private void G2(AntivirusSecurityType antivirusSecurityType, String str) {
        Intent intent = new Intent(requireContext(), AntivirusSecurityTypeActivity.class);
        intent.putExtra("ANTIVIRUS_SECURITY_TYPE", antivirusSecurityType);
        startActivity(intent);
        Y0("CategorySecurity", "ActionEntry", str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initWebProtectionNoEffectView$16", new Object[]{view}))) {
            G2(AntivirusSecurityType.WEB_PROTECTION, AntivirusAnalysis.LABEL_SECURITY_WEB_PROTECTION);
        }
    }

    private void H2(int i10) {
        I2(i10, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(AntivirusSecurityType antivirusSecurityType, String str, boolean z10) {
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        if (z10) {
            u2(antivirusSecurityType, str);
            return;
        }
        if (AntivirusSecurityType.WEB_PROTECTION.equals(antivirusSecurityType)) {
            tPIndeterminateProgressButton = this.f39264z.f49327b;
        } else if (AntivirusSecurityType.INTRUSION_PREVENTION.equals(antivirusSecurityType)) {
            tPIndeterminateProgressButton = this.A.f49482b;
        } else if (AntivirusSecurityType.IOT_PROTECTION.equals(antivirusSecurityType)) {
            tPIndeterminateProgressButton = this.B.f49273b;
        } else {
            return;
        }
        tPIndeterminateProgressButton.setInProgress(false);
    }

    private void I2(int i10, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, this.f39253o.E());
        bundle.putString("label", A2(z10));
        bundle.putString("module", "security");
        bundle.putInt("extra_idx", i10);
        bundle.putString("appEntry", "securityTab");
        U0("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3() {
        ((o8.e) this.f28066b).F.startAnimation(this.f39254p);
    }

    private void J2() {
        T0("tplink://modular.platform/feature/more/camera_security");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(DialogInterface dialogInterface, int i10) {
        this.f39264z.f49327b.setInProgress(true);
        this.A.f49482b.setInProgress(true);
        this.B.f49273b.setInProgress(true);
        this.f39253o.v0(true);
    }

    private void K2() {
        AntivirusSecurityDetailActivity.l4(requireActivity(), this.f39257s, this.f39253o.J());
        Y0("CategorySecurity", "ActionEntry", AntivirusAnalysis.LABEL_SECURITY_DETAIL);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(Integer num) {
        i4();
    }

    /* access modifiers changed from: private */
    public void L2(Boolean bool) {
        e0 e0Var = this.f39264z;
        if (e0Var != null) {
            e0Var.f49327b.setInProgress(false);
        }
        z zVar = this.A;
        if (zVar != null) {
            zVar.f49482b.setInProgress(false);
        }
        b0 b0Var = this.B;
        if (b0Var != null) {
            b0Var.f49273b.setInProgress(false);
        }
        if (!Boolean.TRUE.equals(bool)) {
            TPSnackBar.u(getString(c.k.advanced_setting_failed), requireParentFragment().requireView());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$updateIntrusionPreventionEnableView$17", new Object[]{view}))) {
            G2(AntivirusSecurityType.INTRUSION_PREVENTION, "intrusionPrevention");
        }
    }

    private void M2() {
        int i10 = 0;
        if (this.f39253o.f0()) {
            ((o8.e) this.f28066b).M.setText(this.f39253o.t());
            ((o8.e) this.f28066b).M.setVisibility(0);
            ((o8.e) this.f28066b).f49309j.setVisibility(8);
            return;
        }
        ((o8.e) this.f28066b).M.setVisibility(8);
        TextView textView = ((o8.e) this.f28066b).f49309j;
        if (!this.f39253o.g0()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$updateIotProtectionEnableView$21", new Object[]{view}))) {
            G2(AntivirusSecurityType.IOT_PROTECTION, AntivirusAnalysis.LABEL_SECURITY_IOT_PROTECTION);
        }
    }

    private void N2() {
        if (this.A != null) {
            if (!this.f39253o.h0() || this.f39253o.g0()) {
                this.A.f49482b.setInProgress(false);
                H2(1);
                return;
            }
            this.A.f49482b.setInProgress(true);
            O3(AntivirusSecurityType.INTRUSION_PREVENTION, AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$updateWebProtectionEnableView$13", new Object[]{view}))) {
            G2(AntivirusSecurityType.WEB_PROTECTION, AntivirusAnalysis.LABEL_SECURITY_WEB_PROTECTION);
        }
    }

    private void O2() {
        if (this.B != null) {
            if (!this.f39253o.h0() || this.f39253o.g0()) {
                this.B.f49273b.setInProgress(false);
                H2(2);
                return;
            }
            this.B.f49273b.setInProgress(true);
            O3(AntivirusSecurityType.IOT_PROTECTION, AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION);
        }
    }

    private void O3(AntivirusSecurityType antivirusSecurityType, String str) {
        if (this.f39253o.b0()) {
            u2(antivirusSecurityType, str);
        } else {
            Q3(antivirusSecurityType, str);
        }
    }

    /* access modifiers changed from: private */
    public void P2(com.tplink.apps.data.security.homeshield.model.g gVar) {
        if (gVar != null && gVar.v() && "network_security".equals(this.f39253o.J())) {
            this.f39253o.z0("client_security");
            this.f39253o.B0();
        }
    }

    /* access modifiers changed from: private */
    public void P3(Boolean bool) {
        b0 b0Var;
        z zVar;
        e0 e0Var;
        if (Boolean.TRUE.equals(bool)) {
            if (((o8.e) this.f28066b).S.getVisibility() == 0 && (e0Var = this.f39264z) != null && e0Var.f49328c.getVisibility() == 8) {
                TPIndeterminateProgressButton tPIndeterminateProgressButton = this.f39264z.f49327b;
                int i10 = c.f.security_scan_home_care_free_trial;
                tPIndeterminateProgressButton.setDefaultText(i10);
                this.f39264z.f49327b.setContentDescription(getString(i10));
            }
            if (((o8.e) this.f28066b).f49311l.getVisibility() == 0 && (zVar = this.A) != null && zVar.f49483c.getVisibility() == 8) {
                TPIndeterminateProgressButton tPIndeterminateProgressButton2 = this.A.f49482b;
                int i11 = c.f.security_scan_home_care_free_trial;
                tPIndeterminateProgressButton2.setDefaultText(i11);
                this.A.f49482b.setContentDescription(getString(i11));
            }
            if (((o8.e) this.f28066b).f49313n.getVisibility() == 0 && (b0Var = this.B) != null && b0Var.f49274c.getVisibility() == 8) {
                TPIndeterminateProgressButton tPIndeterminateProgressButton3 = this.B.f49273b;
                int i12 = c.f.security_scan_home_care_free_trial;
                tPIndeterminateProgressButton3.setDefaultText(i12);
                this.B.f49273b.setContentDescription(getString(i12));
            }
            M2();
        }
    }

    private void Q2() {
        if (this.f39264z != null) {
            if (!this.f39253o.h0() || this.f39253o.g0()) {
                this.f39264z.f49327b.setInProgress(false);
                H2(0);
                return;
            }
            this.f39264z.f49327b.setInProgress(true);
            O3(AntivirusSecurityType.WEB_PROTECTION, AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION);
        }
    }

    private void Q3(AntivirusSecurityType antivirusSecurityType, String str) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.n0();
        if (childFragmentManager.s0("showFSecurePpSheet") == null) {
            FSecurePrivacyPolicyFragment H3 = FSecurePrivacyPolicyFragment.H3(false, "ActionSecurity");
            H3.show(childFragmentManager, "showFSecurePpSheet");
            H3.I3(new m0(this, antivirusSecurityType, str));
        }
    }

    private void R2() {
        c0 c0Var = this.C;
        if (c0Var != null) {
            c0Var.getRoot().setVisibility(8);
        }
        ((o8.e) this.f28066b).M.setVisibility(8);
        ((o8.e) this.f28066b).f49309j.setVisibility(8);
    }

    private void R3(boolean z10) {
        int i10 = 0;
        if (z10) {
            J0().post(new f1(this));
            ((o8.e) this.f28066b).F.setImageResource(this.f39253o.h0() ? c.e.ic_network_diagnostics_scanning : c.e.ill_circle_scanning);
            ((o8.e) this.f28066b).A.setVisibility(8);
            ((o8.e) this.f28066b).B.setText(c.f.security_scan_title);
            ((o8.e) this.f28066b).B.setActivated(false);
            ((o8.e) this.f28066b).f49325z.setVisibility(8);
        } else {
            ((o8.e) this.f28066b).F.clearAnimation();
            this.f39254p.reset();
            ((o8.e) this.f28066b).F.setImageResource(c.e.ill_scan_result_bg);
        }
        ((o8.e) this.f28066b).C.setVisibility(this.f39253o.h0() ? 0 : 8);
        if (this.f39253o.h0()) {
            ImageView imageView = ((o8.e) this.f28066b).E;
            if (z10) {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            ((o8.e) this.f28066b).D.setVisibility(8);
            return;
        }
        ((o8.e) this.f28066b).E.setVisibility(8);
        ImageView imageView2 = ((o8.e) this.f28066b).D;
        if (z10) {
            i10 = 8;
        }
        imageView2.setVisibility(i10);
    }

    private void S2() {
        if (!this.f39253o.i0()) {
            ((o8.e) this.f28066b).W.setVisibility(8);
        } else if ((this.f39253o.h0() || this.f39253o.g0()) && !this.f39253o.g0()) {
            ((o8.e) this.f28066b).W.setVisibility(8);
            ((o8.e) this.f28066b).f49301b.setVisibility(0);
            ((o8.e) this.f28066b).W.setOnClickListener(new v0(this));
            ((o8.e) this.f28066b).f49301b.setOnClickListener(new w0(this));
        } else {
            ((o8.e) this.f28066b).W.setVisibility(0);
        }
        ((o8.e) this.f28066b).f49301b.setVisibility(8);
        ((o8.e) this.f28066b).W.setOnClickListener(new v0(this));
        ((o8.e) this.f28066b).f49301b.setOnClickListener(new w0(this));
    }

    private void S3(AntivirusSecurityType antivirusSecurityType) {
        String str;
        this.f39264z.f49327b.setInProgress(false);
        this.A.f49482b.setInProgress(false);
        this.B.f49273b.setInProgress(false);
        int i10 = e.f39270a[antivirusSecurityType.ordinal()];
        if (i10 == 1) {
            str = getString(c.f.security_antivirus_turn_on_note_message, getString(c.f.security_scan_web_protection_title), getString(c.f.homecare_guide_item_iot_protection_title));
        } else if (i10 != 2) {
            str = getString(c.f.security_antivirus_turn_on_note_message, getString(c.f.home_care_antivirus_intrusion_prevention), getString(c.f.homecare_guide_item_iot_protection_title));
        } else {
            str = getString(c.f.security_antivirus_turn_on_note_message, getString(c.f.security_scan_web_protection_title), getString(c.f.home_care_antivirus_intrusion_prevention));
        }
        new x2.b(requireContext()).n(str).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_turn_on, new s0(this)).O();
    }

    private void T2() {
        ((o8.e) this.f28066b).f49304e.d(new AppBarStateChangeListener() {
            public void onStateChanged(@NonNull AppBarLayout appBarLayout, @NonNull AppBarStateChangeListener.State state, int i10) {
                if (AntivirusScanScaffoldFragment.this.isResumed() && ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).f49308i.isNestedScrollingEnabled()) {
                    float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                    if (abs == 0.0f) {
                        ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).L.setNavigationIcon(c.f.mp_svg_nav_drawer);
                        ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).L.setTitleTextColor(ContextCompat.getColor(AntivirusScanScaffoldFragment.this.requireContext(), b.e.tpds_color_text_color_primary));
                        ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).L.setTitle(c.k.common_security);
                    } else {
                        ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).L.setTitle("");
                        ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).L.setTitleTextColor(ContextCompat.getColor(AntivirusScanScaffoldFragment.this.requireContext(), b.e.tpds_color_surface));
                        ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).L.setNavigationIcon(c.f.mp_svg_nav_drawer_surface);
                    }
                    ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).f49303d.setAlpha(abs);
                    ((o8.e) AntivirusScanScaffoldFragment.this.f28066b).f49302c.setAlpha(abs);
                }
            }
        });
    }

    private void T3() {
        this.f39253o.z().j(this, new b0(this));
        this.f39253o.G().j(this, new c0(this));
        this.f39253o.N().j(this, new d0(this));
        this.f39253o.H().j(this, new e0(this));
        this.f39253o.C().j(this, new f0(this));
        this.f39253o.M().j(this, new g0(this));
        this.f39253o.O().j(this, new h0(this));
        this.f39253o.F().j(this, new i0(this));
        this.f39253o.u().j(this, new k0(this));
    }

    private void U2() {
        T t10 = this.f28066b;
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(((o8.e) t10).f49314o, (com.tplink.apps.design.chart.a) ((o8.e) t10).f49314o.getRenderer(), new d());
        ViewCompat.B1(((o8.e) this.f28066b).f49314o, cVar);
        ((o8.e) this.f28066b).f49314o.setAccessibilityHelper(cVar);
    }

    /* access modifiers changed from: private */
    public void U3(String str) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        S2();
        if (AccessControlModeBean.Mode.WHITE_LIST.equals(str)) {
            tPTwoLineItemView = ((o8.e) this.f28066b).W;
            i10 = c.f.wifi_access_control_allow_list_mode;
        } else {
            tPTwoLineItemView = ((o8.e) this.f28066b).W;
            i10 = c.f.wifi_access_control_block_list_mode;
        }
        tPTwoLineItemView.setContentText(i10);
        ((o8.e) this.f28066b).f49301b.setContentText(i10);
    }

    private void V2() {
        if (!this.f39253o.X()) {
            ((o8.e) this.f28066b).H.setVisibility(8);
        } else if ((this.f39253o.h0() || this.f39253o.g0()) && !this.f39253o.g0()) {
            ((o8.e) this.f28066b).H.setVisibility(8);
            ((o8.e) this.f28066b).G.setVisibility(0);
            ((o8.e) this.f28066b).H.setOnClickListener(new x0(this));
            ((o8.e) this.f28066b).G.setOnClickListener(new y0(this));
        } else {
            ((o8.e) this.f28066b).H.setVisibility(0);
        }
        ((o8.e) this.f28066b).G.setVisibility(8);
        ((o8.e) this.f28066b).H.setOnClickListener(new x0(this));
        ((o8.e) this.f28066b).G.setOnClickListener(new y0(this));
    }

    /* access modifiers changed from: private */
    public void V3(AntivirusModel antivirusModel) {
        ((o8.e) this.f28066b).f49319t.setVisibility(this.f39253o.d0() ? 8 : 0);
        if (antivirusModel != null) {
            if (this.f39253o.h0()) {
                R2();
                j4(antivirusModel);
                r4(antivirusModel.getWebProtection());
                a4(antivirusModel.getIntrusionPrevention());
                d4(antivirusModel.getIotPrevention());
            } else {
                o4();
            }
            m4();
        }
        e0 e0Var = this.f39264z;
        if (e0Var != null) {
            e0Var.f49327b.setEnabled(true);
            this.f39264z.getRoot().setEnabled(true);
        }
        z zVar = this.A;
        if (zVar != null) {
            zVar.f49482b.setEnabled(true);
            this.A.getRoot().setEnabled(true);
        }
        b0 b0Var = this.B;
        if (b0Var != null) {
            b0Var.f49273b.setEnabled(true);
            this.B.getRoot().setEnabled(true);
        }
    }

    private void W2() {
        ((o8.e) this.f28066b).f49314o.getLegend().g(true);
        Legend legend = ((o8.e) this.f28066b).f49314o.getLegend();
        legend.b0(20.0f);
        legend.d0(true);
        legend.e0(36.0f);
        legend.f0(6.0f);
        legend.i(14.0f);
        legend.X(8.0f);
        legend.h(ContextCompat.getColor(requireContext(), B0(16842808)));
        legend.Y(Legend.LegendHorizontalAlignment.LEFT);
        legend.c0(Legend.LegendVerticalAlignment.TOP);
        ArrayList arrayList = new ArrayList();
        String string = getString(c.f.security_scan_web_protection_title);
        Legend.LegendForm legendForm = Legend.LegendForm.SQUARE;
        arrayList.add(new com.github.mikephil.charting.components.e(string, legendForm, 10.0f, 10.0f, (DashPathEffect) null, E0(c.a.antivirus_security_bar_chart)));
        Legend.LegendForm legendForm2 = legendForm;
        arrayList.add(new com.github.mikephil.charting.components.e(getString(c.f.home_care_antivirus_intrusion_prevention), legendForm2, 10.0f, 10.0f, (DashPathEffect) null, ContextCompat.getColor(requireContext(), b.e.tpds_green)));
        arrayList.add(new com.github.mikephil.charting.components.e(getString(c.f.homecare_guide_item_iot_protection_title), legendForm2, 10.0f, 10.0f, (DashPathEffect) null, ContextCompat.getColor(requireContext(), b.e.tpds_yellow)));
        legend.k(0.0f);
        legend.L(arrayList);
    }

    /* access modifiers changed from: private */
    public void W3(Integer num) {
        if (num != null) {
            V2();
            if (num.intValue() == 0) {
                TPTwoLineItemView tPTwoLineItemView = ((o8.e) this.f28066b).H;
                int i10 = c.k.common_off;
                tPTwoLineItemView.setContentText(i10);
                ((o8.e) this.f28066b).G.setContentText(i10);
                return;
            }
            ((o8.e) this.f28066b).H.setContentText((CharSequence) w2(num.intValue()));
            ((o8.e) this.f28066b).G.setContentText((CharSequence) w2(num.intValue()));
        }
    }

    private void X2() {
        BarChart barChart = ((o8.e) this.f28066b).f49314o;
        barChart.setTouchEnabled(true);
        barChart.setScaleEnabled(false);
        barChart.getDescription().g(false);
        AntivirusBarChartMarkerView antivirusBarChartMarkerView = new AntivirusBarChartMarkerView(requireContext());
        antivirusBarChartMarkerView.setResourcesDelegate(G0());
        antivirusBarChartMarkerView.setChartView(barChart);
        barChart.setMarker(antivirusBarChartMarkerView);
        barChart.setMinOffset(0.0f);
        barChart.setExtraOffsets(0.0f, 2.0f, 0.0f, 2.0f);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r((float) com.tplink.libtputility.platform.a.b(requireContext(), 4.0f), (float) com.tplink.libtputility.platform.a.b(requireContext(), 4.0f), 0.0f);
        xAxis.a0(1.0f);
        xAxis.p0(1.0f);
        xAxis.e0(0.0f);
        xAxis.c0(7.0f);
        xAxis.i(13.0f);
        xAxis.f0(true);
        xAxis.h0(false);
        xAxis.h(ContextCompat.getColor(requireContext(), b.e.tpds_gray_dark_alpha_40));
        xAxis.u0(new a());
        f.a(requireContext(), xAxis, c.l.Widget_MP_BarChart_Axis);
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.T0(100.0f);
        axisLeft.h0(false);
        axisLeft.e0(0.0f);
        axisLeft.Y(ContextCompat.getColor(requireContext(), c.d.color_report_barchart_dash_line));
        axisLeft.g(false);
        YAxis axisRight = barChart.getAxisRight();
        axisRight.h0(false);
        axisRight.e0(0.0f);
        axisRight.g(false);
        W2();
        T t10 = this.f28066b;
        u uVar = new u(((o8.e) t10).f49314o, ((o8.e) t10).f49314o.getAnimator(), ((o8.e) this.f28066b).f49314o.getViewPortHandler());
        uVar.v(k.e(4.0f));
        ((o8.e) this.f28066b).f49314o.setRenderer(uVar);
        ((o8.e) this.f28066b).f49314o.setHighlightFullBarEnabled(true);
    }

    /* access modifiers changed from: private */
    public void X3(Integer num) {
        if (num != null) {
            a3();
            if (num.intValue() >= 0) {
                if (num.intValue() == 0) {
                    ((o8.e) this.f28066b).J.setContentText((CharSequence) z2(0));
                    ((o8.e) this.f28066b).I.setContentText((CharSequence) z2(0));
                    return;
                }
                ((o8.e) this.f28066b).J.setContentText((CharSequence) z2(num.intValue()));
                ((o8.e) this.f28066b).I.setContentText((CharSequence) z2(num.intValue()));
                return;
            }
        }
        TPTwoLineItemView tPTwoLineItemView = ((o8.e) this.f28066b).J;
        int i10 = c.k.common_disabled;
        tPTwoLineItemView.setContentText(i10);
        ((o8.e) this.f28066b).I.setContentText(i10);
    }

    private void Y2() {
        ((o8.e) this.f28066b).K.setOnClickListener(new z0(this));
        ((o8.e) this.f28066b).f49325z.setOnClickListener(new a1(this));
        ((o8.e) this.f28066b).f49319t.setVisibility(this.f39253o.d0() ? 8 : 0);
    }

    private void Y3() {
        b3();
        this.f39259u = true;
        ((o8.e) this.f28066b).f49311l.setVisibility(0);
        ((o8.e) this.f28066b).f49310k.setVisibility(8);
        this.A.f49483c.setVisibility(8);
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.A.f49482b;
        int i10 = c.k.common_turn_on;
        tPIndeterminateProgressButton.setDefaultText(i10);
        this.A.f49482b.setContentDescription(getString(i10));
        this.A.f49486f.setText(x2(c.f.intrusion_prevention_state));
        this.A.f49485e.setText(c.f.intrusion_prevention_title_disable_note);
    }

    private void Z2() {
        this.f39253o.t0();
    }

    private void Z3(AntivirusModelDetail antivirusModelDetail) {
        int i10;
        TextView textView;
        ConstraintLayout constraintLayout;
        TextView textView2;
        StringBuilder sb2;
        if (this.f39262x == null) {
            y a10 = y.a(((o8.e) this.f28066b).f49310k.inflate());
            this.f39262x = a10;
            a10.getRoot().setOnClickListener(new b1(this));
            com.tplink.design.util.accessibility.g.g(this.f39262x.getRoot()).g();
        }
        this.f39259u = false;
        ((o8.e) this.f28066b).f49311l.setVisibility(8);
        ((o8.e) this.f28066b).f49310k.setVisibility(0);
        this.f39262x.f49479e.setText(B2(String.valueOf(antivirusModelDetail.getTotal())));
        if (antivirusModelDetail.getTotal() == 1) {
            textView = this.f39262x.f49480f;
            i10 = c.f.web_protection_time_total;
        } else {
            textView = this.f39262x.f49480f;
            i10 = c.f.web_protection_times_total;
        }
        textView.setText(i10);
        if (antivirusModelDetail.getTotal() <= 0) {
            this.f39262x.f49480f.setVisibility(8);
            this.f39262x.f49479e.setVisibility(8);
            this.f39262x.f49478d.setVisibility(0);
            constraintLayout = this.f39262x.getRoot();
            sb2 = new StringBuilder();
            sb2.append(y2(c.f.intrusion_prevention_state));
            sb2.append(", ");
            textView2 = this.f39262x.f49478d;
        } else {
            this.f39262x.f49480f.setVisibility(0);
            this.f39262x.f49479e.setVisibility(0);
            this.f39262x.f49478d.setVisibility(8);
            constraintLayout = this.f39262x.getRoot();
            sb2 = new StringBuilder();
            sb2.append(y2(c.f.intrusion_prevention_state));
            sb2.append(", ");
            sb2.append(this.f39262x.f49479e.getText());
            sb2.append(", ");
            textView2 = this.f39262x.f49480f;
        }
        sb2.append(textView2.getText());
        constraintLayout.setContentDescription(sb2.toString());
        this.f39262x.f49477c.setText(y2(c.f.intrusion_prevention_state));
    }

    private void a3() {
        if (!this.f39253o.Y()) {
            ((o8.e) this.f28066b).J.setVisibility(8);
        } else if ((this.f39253o.h0() || this.f39253o.g0()) && !this.f39253o.g0()) {
            ((o8.e) this.f28066b).J.setVisibility(8);
            ((o8.e) this.f28066b).I.setVisibility(0);
            ((o8.e) this.f28066b).J.setOnClickListener(new c1(this));
            ((o8.e) this.f28066b).I.setOnClickListener(new d1(this));
        } else {
            ((o8.e) this.f28066b).J.setVisibility(0);
        }
        ((o8.e) this.f28066b).I.setVisibility(8);
        ((o8.e) this.f28066b).J.setOnClickListener(new c1(this));
        ((o8.e) this.f28066b).I.setOnClickListener(new d1(this));
    }

    private void a4(AntivirusModelDetail antivirusModelDetail) {
        if (antivirusModelDetail == null || !antivirusModelDetail.getEnabled()) {
            Y3();
        } else {
            Z3(antivirusModelDetail);
        }
    }

    private void b3() {
        View.OnClickListener onClickListener;
        View view;
        if (this.A == null) {
            z a10 = z.a(((o8.e) this.f28066b).f49311l.inflate());
            this.A = a10;
            a10.f49482b.setEnabled(false);
            this.A.getRoot().setEnabled(false);
            this.A.f49482b.setOnClickListener(new g1(this));
            if (com.tplink.design.util.accessibility.g.q(requireContext())) {
                com.tplink.design.util.accessibility.g.g(this.A.f49486f).g();
                view = this.A.f49486f;
                onClickListener = new h1(this);
            } else {
                view = this.A.getRoot();
                onClickListener = new i1(this);
            }
            view.setOnClickListener(onClickListener);
        }
    }

    private void b4() {
        c3();
        this.f39260v = true;
        ((o8.e) this.f28066b).f49313n.setVisibility(0);
        ((o8.e) this.f28066b).f49312m.setVisibility(8);
        this.B.f49274c.setVisibility(8);
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.B.f49273b;
        int i10 = c.k.common_turn_on;
        tPIndeterminateProgressButton.setDefaultText(i10);
        this.B.f49273b.setContentDescription(getString(i10));
        this.B.f49278g.setText(x2(c.f.iot_protection_state));
        this.B.f49277f.setText(c.f.iot_protection_title_disable_note);
    }

    private void c3() {
        View.OnClickListener onClickListener;
        View view;
        if (this.B == null) {
            b0 a10 = b0.a(((o8.e) this.f28066b).f49313n.inflate());
            this.B = a10;
            a10.f49273b.setEnabled(false);
            this.B.getRoot().setEnabled(false);
            this.B.f49273b.setOnClickListener(new k1(this));
            if (com.tplink.design.util.accessibility.g.q(requireContext())) {
                com.tplink.design.util.accessibility.g.g(this.B.f49278g).g();
                view = this.B.f49278g;
                onClickListener = new z(this);
            } else {
                view = this.B.getRoot();
                onClickListener = new a0(this);
            }
            view.setOnClickListener(onClickListener);
        }
    }

    private void c4(AntivirusModelDetail antivirusModelDetail) {
        int i10;
        TextView textView;
        ConstraintLayout constraintLayout;
        TextView textView2;
        StringBuilder sb2;
        if (this.f39263y == null) {
            a0 a10 = a0.a(((o8.e) this.f28066b).f49312m.inflate());
            this.f39263y = a10;
            a10.getRoot().setOnClickListener(new j1(this));
            com.tplink.design.util.accessibility.g.g(this.f39263y.getRoot()).g();
        }
        this.f39260v = false;
        ((o8.e) this.f28066b).f49313n.setVisibility(8);
        ((o8.e) this.f28066b).f49312m.setVisibility(0);
        this.f39263y.f49240f.setText(B2(String.valueOf(antivirusModelDetail.getTotal())));
        if (antivirusModelDetail.getTotal() == 1) {
            textView = this.f39263y.f49241g;
            i10 = c.f.web_protection_time_total;
        } else {
            textView = this.f39263y.f49241g;
            i10 = c.f.web_protection_times_total;
        }
        textView.setText(i10);
        if (antivirusModelDetail.getTotal() <= 0) {
            this.f39263y.f49241g.setVisibility(8);
            this.f39263y.f49240f.setVisibility(8);
            this.f39263y.f49239e.setVisibility(0);
            constraintLayout = this.f39263y.getRoot();
            sb2 = new StringBuilder();
            sb2.append(y2(c.f.iot_protection_state));
            sb2.append(", ");
            textView2 = this.f39263y.f49239e;
        } else {
            this.f39263y.f49241g.setVisibility(0);
            this.f39263y.f49240f.setVisibility(0);
            this.f39263y.f49239e.setVisibility(8);
            constraintLayout = this.f39263y.getRoot();
            sb2 = new StringBuilder();
            sb2.append(y2(c.f.iot_protection_state));
            sb2.append(", ");
            sb2.append(this.f39263y.f49240f.getText());
            sb2.append(", ");
            textView2 = this.f39263y.f49241g;
        }
        sb2.append(textView2.getText());
        constraintLayout.setContentDescription(sb2.toString());
        this.f39263y.f49238d.setText(y2(c.f.iot_protection_state));
    }

    private void d3() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.f39254p = rotateAnimation;
        rotateAnimation.setDuration(1800);
        this.f39254p.setRepeatCount(-1);
        this.f39254p.setRepeatMode(1);
        this.f39254p.setInterpolator(new LinearInterpolator());
    }

    private void d4(AntivirusModelDetail antivirusModelDetail) {
        if (antivirusModelDetail == null || !antivirusModelDetail.getEnabled()) {
            b4();
        } else {
            c4(antivirusModelDetail);
        }
    }

    private void e3() {
        View.OnClickListener onClickListener;
        View view;
        if (this.C == null) {
            c0 a10 = c0.a(((o8.e) this.f28066b).P.inflate());
            this.C = a10;
            c cVar = new c(this, a10.f49290c);
            ((RecyclerView) this.C.f49290c.getChildAt(0)).setNestedScrollingEnabled(false);
            this.C.f49290c.setVisibility(0);
            this.C.f49291d.setVisibility(0);
            this.C.f49290c.setAdapter(cVar);
            c0 c0Var = this.C;
            c0Var.f49291d.setViewPager(c0Var.f49290c, 8000, 8000, this);
            com.tplink.design.util.accessibility.g.g(this.C.f49291d).r(new y(this, cVar));
            if (!com.tplink.design.util.accessibility.g.q(requireContext())) {
                view = ((o8.e) this.f28066b).M;
                onClickListener = new j0(this);
            } else {
                view = ((o8.e) this.f28066b).f49317r;
                onClickListener = new u0(this);
            }
            view.setOnClickListener(onClickListener);
            this.C.f49289b.setOnClickListener(new e1(this));
        }
    }

    private void e4(boolean z10) {
        int i10 = 8;
        if (!z10) {
            ((o8.e) this.f28066b).f49314o.setVisibility(8);
            ((o8.e) this.f28066b).f49316q.setVisibility(8);
            return;
        }
        AntivirusModel y10 = this.f39253o.y();
        if (y10 == null) {
            ((o8.e) this.f28066b).f49314o.setVisibility(8);
            ((o8.e) this.f28066b).f49316q.setVisibility(0);
            return;
        }
        int totalLastWeek = y10.getTotalLastWeek();
        ((o8.e) this.f28066b).f49314o.setVisibility(totalLastWeek == 0 ? 8 : 0);
        TPBlankView tPBlankView = ((o8.e) this.f28066b).f49316q;
        if (totalLastWeek == 0) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    private void f3() {
        if (this.f39253o.h0()) {
            g4();
            p4();
            Y3();
            b4();
            return;
        }
        o4();
    }

    private void f4(AntivirusModel antivirusModel) {
        AntivirusModelDetail webProtection = antivirusModel.getWebProtection();
        AntivirusModelDetail intrusionPrevention = antivirusModel.getIntrusionPrevention();
        AntivirusModelDetail iotPrevention = antivirusModel.getIotPrevention();
        int[] iArr = new int[7];
        int[] iArr2 = new int[7];
        int[] iArr3 = new int[7];
        if (webProtection != null) {
            for (int i10 = 0; i10 < webProtection.getSecurityEvents().size(); i10++) {
                iArr[i10] = webProtection.getSecurityEvents().get(i10).intValue();
            }
        }
        if (iotPrevention != null) {
            for (int i11 = 0; i11 < iotPrevention.getSecurityEvents().size(); i11++) {
                iArr3[i11] = iotPrevention.getSecurityEvents().get(i11).intValue();
            }
        }
        if (intrusionPrevention != null) {
            for (int i12 = 0; i12 < intrusionPrevention.getSecurityEvents().size(); i12++) {
                iArr2[i12] = intrusionPrevention.getSecurityEvents().get(i12).intValue();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < 7; i13++) {
            arrayList.add(new BarEntry(((float) i13) + 0.5f, new float[]{(float) iArr[i13], (float) iArr3[i13], (float) iArr2[i13]}));
        }
        com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "Protection Times");
        bVar.z1(E0(c.a.antivirus_security_bar_chart), ContextCompat.getColor(requireContext(), b.e.tpds_yellow), ContextCompat.getColor(requireContext(), b.e.tpds_green));
        bVar.b2(new String[]{"web_protection", "iot_protection", "intrusion_prevention"});
        bVar.a2(0);
        com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a(bVar);
        aVar.T(0.75f);
        aVar.L(new b());
        aVar.J(false);
        ((o8.e) this.f28066b).f49314o.setData(aVar);
        ((o8.e) this.f28066b).f49314o.O();
        ((o8.e) this.f28066b).f49314o.invalidate();
        U2();
    }

    private void g3() {
        d3();
        R3(true);
        T2();
        f3();
        Y2();
        a3();
        S2();
        V2();
        X2();
        if (I0() != null) {
            I0().a(((o8.e) this.f28066b).f49305f, IAMPageId.PAGE_SECURITY);
        }
        com.tplink.design.util.accessibility.g.g(((o8.e) this.f28066b).f49317r).r(new n0(this));
        com.tplink.design.util.accessibility.g.g(((o8.e) this.f28066b).f49306g).r(new o0(this));
    }

    private void g4() {
        ((o8.e) this.f28066b).f49318s.setText(H0(this.f39253o.P()));
        t2(false);
    }

    private void h3() {
        View.OnClickListener onClickListener;
        View view;
        if (this.f39264z == null) {
            e0 a10 = e0.a(((o8.e) this.f28066b).S.inflate());
            this.f39264z = a10;
            a10.f49327b.setEnabled(false);
            this.f39264z.getRoot().setEnabled(false);
            this.f39264z.f49327b.setOnClickListener(new p0(this));
            if (com.tplink.design.util.accessibility.g.q(requireContext())) {
                com.tplink.design.util.accessibility.g.g(this.f39264z.f49331f).g();
                view = this.f39264z.f49331f;
                onClickListener = new q0(this);
            } else {
                view = this.f39264z.getRoot();
                onClickListener = new r0(this);
            }
            view.setOnClickListener(onClickListener);
        }
    }

    private void h4() {
        int A2 = this.f39253o.A() / 86400;
        ((o8.e) this.f28066b).f49318s.setText(C2(H0(this.f39253o.Q(A2)), A2));
        t2(true);
    }

    private boolean i3(com.tplink.apps.data.security.homeshield.model.g gVar, com.tplink.apps.data.security.homeshield.model.c cVar) {
        return this.f39253o.Z() ? gVar != null && "unknown".equals(gVar.n()) && cVar != null && "unknown".equals(cVar.g()) : gVar != null && "unknown".equals(gVar.n());
    }

    private void i4() {
        int i10;
        TextView textView;
        if (!this.f39253o.h0() && !this.f39253o.g0()) {
            textView = ((o8.e) this.f28066b).f49318s;
            i10 = this.f39253o.S();
        } else if (this.f39253o.g0()) {
            textView = ((o8.e) this.f28066b).f49318s;
            i10 = this.f39253o.R();
        } else {
            j4(this.f39253o.y());
            return;
        }
        textView.setText(H0(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(ActivityResult activityResult) {
        int c10 = activityResult.c();
        if (c10 == 1) {
            this.f39253o.z0("network_security");
            R3(true);
            this.f39253o.D();
        } else if (c10 == 2) {
            this.f39253o.z0("client_security");
        } else if (c10 == 3) {
            if (this.f39253o.Z()) {
                R3(true);
            }
            this.f39253o.B0();
            this.f39253o.y0(true);
            return;
        } else {
            return;
        }
        this.f39253o.y0(false);
    }

    private void j4(AntivirusModel antivirusModel) {
        int i10;
        TextView textView;
        if (antivirusModel != null) {
            int totalLastWeek = antivirusModel.getTotalLastWeek();
            ((o8.e) this.f28066b).f49321v.setText(String.valueOf(totalLastWeek));
            if (totalLastWeek == 1) {
                textView = ((o8.e) this.f28066b).f49323x;
                i10 = c.k.common_unit_time;
            } else {
                textView = ((o8.e) this.f28066b).f49323x;
                i10 = c.k.common_unit_times;
            }
            textView.setText(i10);
            int i11 = 8;
            ((o8.e) this.f28066b).f49314o.setVisibility(totalLastWeek == 0 ? 8 : 0);
            TPBlankView tPBlankView = ((o8.e) this.f28066b).f49316q;
            if (totalLastWeek == 0) {
                i11 = 0;
            }
            tPBlankView.setVisibility(i11);
            f4(antivirusModel);
            if (antivirusModel.isAllProtectionOff()) {
                g4();
            } else {
                h4();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initAccessControlView$4", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/client/client_access_control");
        }
    }

    private void k4(boolean z10, o oVar) {
        R3(false);
        boolean z11 = true;
        if (z10) {
            this.f39255q = -1;
            ((o8.e) this.f28066b).E.setImageResource(c.b.svg_scan_risk);
            ((o8.e) this.f28066b).B.setActivated(true);
            ((o8.e) this.f28066b).f49325z.setVisibility(0);
        } else {
            int V = this.f39253o.V(oVar);
            this.f39255q = V;
            ((o8.e) this.f28066b).E.setImageResource(V == 0 ? c.b.svg_scan_safety : c.b.svg_scan_risk);
            TPTextView tPTextView = ((o8.e) this.f28066b).B;
            if (this.f39255q <= 0) {
                z11 = false;
            }
            tPTextView.setActivated(z11);
            ((o8.e) this.f28066b).f49325z.setVisibility(8);
        }
        m4();
        ((o8.e) this.f28066b).B.setText(E2());
        if (this.f39255q != 0 || this.f39256r <= 0) {
            ((o8.e) this.f28066b).C.setVisibility(0);
            return;
        }
        ((o8.e) this.f28066b).E.setImageResource(c.b.svg_scan_detail_tips);
        ((o8.e) this.f28066b).C.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initAccessControlView$5", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/client/client_access_control");
        }
    }

    private void l4(boolean z10, o oVar) {
        boolean z11 = false;
        R3(false);
        if (z10) {
            this.f39255q = -1;
            ((o8.e) this.f28066b).D.setImageResource(c.b.svg_scan_detail_risk);
            ((o8.e) this.f28066b).B.setActivated(true);
            ((o8.e) this.f28066b).f49325z.setVisibility(0);
        } else {
            int V = this.f39253o.V(oVar);
            this.f39255q = V;
            ((o8.e) this.f28066b).D.setImageResource(V == 0 ? c.b.svg_scan_safety_surface : c.b.svg_scan_detail_risk);
            TPTextView tPTextView = ((o8.e) this.f28066b).B;
            if (this.f39255q > 0) {
                z11 = true;
            }
            tPTextView.setActivated(z11);
            ((o8.e) this.f28066b).f49325z.setVisibility(8);
        }
        ((o8.e) this.f28066b).B.setText(E2());
        m4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initCameraSecurityView$8", new Object[]{view}))) {
            J2();
        }
    }

    private void m4() {
        int i10 = 0;
        this.f39256r = 0;
        if (this.f39258t) {
            this.f39256r = 0 + 1;
        }
        if (this.f39259u) {
            this.f39256r++;
        }
        if (this.f39260v) {
            this.f39256r++;
        }
        ((o8.e) this.f28066b).A.setText(F2(this.f39256r));
        if (this.f39253o.d0()) {
            ((o8.e) this.f28066b).A.setVisibility(8);
        } else if (((o8.e) this.f28066b).D.getVisibility() == 0 || ((o8.e) this.f28066b).E.getVisibility() == 0) {
            TPTextView tPTextView = ((o8.e) this.f28066b).A;
            if (this.f39256r == 0) {
                i10 = 8;
            }
            tPTextView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initCameraSecurityView$9", new Object[]{view}))) {
            J2();
        }
    }

    /* access modifiers changed from: private */
    public void n4(o oVar) {
        if (oVar != null) {
            com.tplink.apps.data.security.homeshield.model.g f10 = oVar.f();
            com.tplink.apps.data.security.homeshield.model.c e10 = oVar.e();
            boolean i32 = i3(f10, e10);
            boolean z10 = true;
            if (this.f39253o.h0()) {
                if ((f10 == null || !f10.u()) && (!this.f39253o.Z() || e10 == null || !e10.i())) {
                    z10 = false;
                }
                if (!z10) {
                    k4(i32, oVar);
                    this.f39253o.y0(false);
                } else {
                    return;
                }
            } else {
                if (f10 == null || !f10.u()) {
                    z10 = false;
                }
                if (!z10) {
                    l4(i32, oVar);
                } else {
                    return;
                }
            }
            s4(oVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initCommonView$10", new Object[]{view}))) {
            K2();
        }
    }

    private void o4() {
        Button button;
        int i10;
        ((o8.e) this.f28066b).f49318s.setText(H0(this.f39253o.g0() ? this.f39253o.R() : this.f39253o.S()));
        t2(false);
        this.f39258t = !this.f39253o.B();
        this.f39259u = !this.f39253o.w();
        this.f39260v = !this.f39253o.x();
        ((o8.e) this.f28066b).S.setVisibility(8);
        ((o8.e) this.f28066b).Q.setVisibility(8);
        ((o8.e) this.f28066b).f49311l.setVisibility(8);
        ((o8.e) this.f28066b).f49310k.setVisibility(8);
        ((o8.e) this.f28066b).f49313n.setVisibility(8);
        ((o8.e) this.f28066b).f49312m.setVisibility(8);
        M2();
        e3();
        if (this.f39253o.g0()) {
            Button button2 = this.C.f49289b;
            i10 = c.k.home_care_upgrade;
            button2.setText(i10);
            button = this.C.f49289b;
        } else {
            this.C.f49289b.setText(this.f39253o.f0() ? c.f.security_go_to_trial : c.k.home_care_upgrade);
            button = this.C.f49289b;
            i10 = this.f39253o.f0() ? c.f.security_go_to_trial : c.k.home_care_upgrade;
        }
        button.setContentDescription(getString(i10));
        this.C.getRoot().setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initCommonView$11", new Object[]{view}))) {
            this.f39253o.z0("network_security");
            R3(true);
            this.f39253o.D();
        }
    }

    private void p4() {
        h3();
        this.f39258t = true;
        ((o8.e) this.f28066b).S.setVisibility(0);
        ((o8.e) this.f28066b).Q.setVisibility(8);
        this.f39264z.f49328c.setVisibility(8);
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.f39264z.f49327b;
        int i10 = c.k.common_turn_on;
        tPIndeterminateProgressButton.setDefaultText(i10);
        this.f39264z.f49327b.setContentDescription(getString(i10));
        this.f39264z.f49331f.setText(x2(c.f.web_protection_state));
        this.f39264z.f49330e.setText(c.f.web_protection_title_disable_note);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initDeviceIsolationView$6", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/client/client_isolation");
        }
    }

    private void q4(AntivirusModelDetail antivirusModelDetail) {
        int i10;
        TextView textView;
        ConstraintLayout constraintLayout;
        TextView textView2;
        StringBuilder sb2;
        if (this.f39261w == null) {
            d0 a10 = d0.a(((o8.e) this.f28066b).Q.inflate());
            this.f39261w = a10;
            a10.getRoot().setOnClickListener(new t0(this));
            com.tplink.design.util.accessibility.g.g(this.f39261w.getRoot()).g();
        }
        this.f39258t = false;
        ((o8.e) this.f28066b).S.setVisibility(8);
        ((o8.e) this.f28066b).Q.setVisibility(0);
        this.f39261w.f49298e.setText(B2(String.valueOf(antivirusModelDetail.getTotal())));
        if (antivirusModelDetail.getTotal() == 1) {
            textView = this.f39261w.f49299f;
            i10 = c.f.web_protection_time_total;
        } else {
            textView = this.f39261w.f49299f;
            i10 = c.f.web_protection_times_total;
        }
        textView.setText(i10);
        if (antivirusModelDetail.getTotal() <= 0) {
            this.f39261w.f49299f.setVisibility(8);
            this.f39261w.f49298e.setVisibility(8);
            this.f39261w.f49297d.setVisibility(0);
            constraintLayout = this.f39261w.getRoot();
            sb2 = new StringBuilder();
            sb2.append(y2(c.f.web_protection_state));
            sb2.append(", ");
            textView2 = this.f39261w.f49297d;
        } else {
            this.f39261w.f49299f.setVisibility(0);
            this.f39261w.f49298e.setVisibility(0);
            this.f39261w.f49297d.setVisibility(8);
            constraintLayout = this.f39261w.getRoot();
            sb2 = new StringBuilder();
            sb2.append(y2(c.f.web_protection_state));
            sb2.append(", ");
            sb2.append(this.f39261w.f49298e.getText());
            sb2.append(", ");
            textView2 = this.f39261w.f49299f;
        }
        sb2.append(textView2.getText());
        constraintLayout.setContentDescription(sb2.toString());
        this.f39261w.f49296c.setText(y2(c.f.web_protection_state));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initDeviceIsolationView$7", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/client/client_isolation");
        }
    }

    private void r4(AntivirusModelDetail antivirusModelDetail) {
        if (antivirusModelDetail == null || !antivirusModelDetail.getEnabled()) {
            p4();
        } else {
            q4(antivirusModelDetail);
        }
    }

    private void s2() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(((o8.e) this.f28066b).f49317r);
        cVar.K(((o8.e) this.f28066b).f49318s.getId(), 7, ((o8.e) this.f28066b).f49317r.getId(), 7);
        cVar.L(((o8.e) this.f28066b).f49318s.getId(), 3, ((o8.e) this.f28066b).f49317r.getId(), 3, com.tplink.libtputility.platform.a.b(requireContext(), 16.0f));
        cVar.F(((o8.e) this.f28066b).f49318s.getId(), 4);
        cVar.f1(((o8.e) this.f28066b).f49318s.getId(), 0.0f);
        cVar.L(((o8.e) this.f28066b).f49309j.getId(), 3, ((o8.e) this.f28066b).f49318s.getId(), 4, com.tplink.libtputility.platform.a.b(requireContext(), 8.0f));
        cVar.L(((o8.e) this.f28066b).f49309j.getId(), 6, ((o8.e) this.f28066b).f49318s.getId(), 6, 0);
        cVar.L(((o8.e) this.f28066b).f49309j.getId(), 4, ((o8.e) this.f28066b).f49317r.getId(), 4, com.tplink.libtputility.platform.a.b(requireContext(), 8.0f));
        cVar.f1(((o8.e) this.f28066b).f49309j.getId(), 0.0f);
        cVar.D1(((o8.e) this.f28066b).f49309j.getId(), ((o8.e) this.f28066b).f49309j.getVisibility());
        cVar.L(((o8.e) this.f28066b).M.getId(), 3, ((o8.e) this.f28066b).f49318s.getId(), 4, com.tplink.libtputility.platform.a.b(requireContext(), 8.0f));
        cVar.L(((o8.e) this.f28066b).M.getId(), 6, ((o8.e) this.f28066b).f49318s.getId(), 6, 0);
        cVar.L(((o8.e) this.f28066b).M.getId(), 4, ((o8.e) this.f28066b).f49317r.getId(), 4, com.tplink.libtputility.platform.a.b(requireContext(), 8.0f));
        ((o8.e) this.f28066b).M.setInsetTop(com.tplink.libtputility.platform.a.b(requireContext(), 4.0f));
        ((o8.e) this.f28066b).M.setInsetBottom(com.tplink.libtputility.platform.a.b(requireContext(), 4.0f));
        cVar.f1(((o8.e) this.f28066b).M.getId(), 0.0f);
        cVar.D1(((o8.e) this.f28066b).M.getId(), ((o8.e) this.f28066b).M.getVisibility());
        cVar.r(((o8.e) this.f28066b).f49317r);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initIntrusionPreventionNoEffectView$18", new Object[]{view}))) {
            N2();
        }
    }

    private void s4(o oVar) {
        Y0("CategorySecurity", AntivirusAnalysis.ACTION_SECURITY_STATUS, rd.b.a().z(this.f39253o.F0(this.f39255q, this.f39256r, oVar)));
    }

    private void t2(boolean z10) {
        int i10 = 0;
        ((o8.e) this.f28066b).f49322w.setVisibility(z10 ? 0 : 8);
        ((o8.e) this.f28066b).f49321v.setVisibility(z10 ? 0 : 8);
        ((o8.e) this.f28066b).f49323x.setVisibility(z10 ? 0 : 8);
        ((o8.e) this.f28066b).f49324y.setVisibility(z10 ? 0 : 8);
        TextView textView = ((o8.e) this.f28066b).f49322w;
        if (!z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        ((o8.e) this.f28066b).f49320u.setContentDescription(((o8.e) this.f28066b).f49321v.getText() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((o8.e) this.f28066b).f49323x.getText() + ", " + ((o8.e) this.f28066b).f49322w.getText());
        e4(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initIntrusionPreventionNoEffectView$19", new Object[]{view}))) {
            G2(AntivirusSecurityType.INTRUSION_PREVENTION, "intrusionPrevention");
        }
    }

    private void t4(String str) {
        Y0(str, "ActionTurnOn", new SecurityProtectionLocationAnalysisBean(AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_CARD).toString());
    }

    private void u2(AntivirusSecurityType antivirusSecurityType, String str) {
        if (!this.f39253o.W()) {
            S3(antivirusSecurityType);
        } else {
            this.f39253o.x0(antivirusSecurityType);
        }
        t4(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initIntrusionPreventionNoEffectView$20", new Object[]{view}))) {
            G2(AntivirusSecurityType.INTRUSION_PREVENTION, "intrusionPrevention");
        }
    }

    /* access modifiers changed from: private */
    public String v2(float f10, float[] fArr) {
        String str;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        String str4;
        StringBuilder sb4;
        String c10 = b7.b.c((int) (6.0f - f10));
        float f11 = fArr[0];
        if (f11 != 0.0f) {
            if (f11 == 1.0f) {
                sb4 = new StringBuilder();
                sb4.append(getString(c.f.security_scan_web_protection_title));
                sb4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str4 = getString(c.k.home_care_antivirus_time_num, Integer.valueOf((int) fArr[0]));
            } else {
                sb4 = new StringBuilder();
                sb4.append(getString(c.f.security_scan_web_protection_title));
                sb4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str4 = getString(c.k.home_care_antivirus_times_num, Integer.valueOf((int) fArr[0]));
            }
            sb4.append(str4);
            str = sb4.toString();
        } else {
            str = "";
        }
        float f12 = fArr[1];
        if (f12 != 0.0f) {
            if (f12 == 1.0f) {
                sb3 = new StringBuilder();
                sb3.append(getString(c.f.homecare_guide_item_iot_protection_title));
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str3 = getString(c.k.home_care_antivirus_time_num, Integer.valueOf((int) fArr[1]));
            } else {
                sb3 = new StringBuilder();
                sb3.append(getString(c.f.homecare_guide_item_iot_protection_title));
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str3 = getString(c.k.home_care_antivirus_times_num, Integer.valueOf((int) fArr[1]));
            }
            sb3.append(str3);
            str = sb3.toString();
        }
        float f13 = fArr[2];
        if (f13 != 0.0f) {
            if (f13 == 1.0f) {
                sb2 = new StringBuilder();
                sb2.append(getString(c.f.home_care_antivirus_intrusion_prevention));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str2 = getString(c.k.home_care_antivirus_time_num, Integer.valueOf((int) fArr[2]));
            } else {
                sb2 = new StringBuilder();
                sb2.append(getString(c.f.home_care_antivirus_intrusion_prevention));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                str2 = getString(c.k.home_care_antivirus_times_num, Integer.valueOf((int) fArr[2]));
            }
            sb2.append(str2);
            str = sb2.toString();
        }
        return com.tplink.design.util.accessibility.g.s(c10, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initIoTProtectionNoEffectView$22", new Object[]{view}))) {
            O2();
        }
    }

    private SpannableString w2(int i10) {
        return com.tplink.apps.extensions.spannable.a.H().h(requireContext(), i10 != 1 ? c.f.camera_security_multiple_camera_protected : c.f.camera_security_single_camera_protected, String.valueOf(i10), "sans-serif-light", (int) (requireContext().getResources().getConfiguration().fontScale * 18.0f), B0(b.c.colorPrimary));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initIoTProtectionNoEffectView$23", new Object[]{view}))) {
            G2(AntivirusSecurityType.IOT_PROTECTION, AntivirusAnalysis.LABEL_SECURITY_IOT_PROTECTION);
        }
    }

    private SpannableString x2(int i10) {
        return com.tplink.apps.extensions.spannable.a.H().h(requireContext(), i10, getString(c.f.security_antivirus_disabled), "sans-serif-body", (int) (requireContext().getResources().getConfiguration().fontScale * 17.0f), B0(b.c.colorError));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initIoTProtectionNoEffectView$24", new Object[]{view}))) {
            G2(AntivirusSecurityType.IOT_PROTECTION, AntivirusAnalysis.LABEL_SECURITY_IOT_PROTECTION);
        }
    }

    private SpannableString y2(int i10) {
        return com.tplink.apps.extensions.spannable.a.H().h(requireContext(), i10, getString(c.k.common_enabled).toLowerCase(), "sans-serif-body", (int) (requireContext().getResources().getConfiguration().fontScale * 17.0f), B0(b.c.colorOnSuccessContainer));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y3(x xVar) {
        return com.tplink.design.util.accessibility.g.s(getString(c.f.mp_security_page_control), getString(c.f.mp_security_page_of_total, Integer.valueOf(this.C.f49290c.getCurrentItem() + 1), Integer.valueOf(xVar.getItemCount())));
    }

    private SpannableString z2(int i10) {
        return com.tplink.apps.extensions.spannable.a.H().h(requireContext(), i10 != 1 ? c.f.security_device_isolation_count : c.f.security_device_isolation, String.valueOf(i10), "sans-serif-light", (int) (requireContext().getResources().getConfiguration().fontScale * 18.0f), B0(b.c.colorPrimary));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusScanScaffoldFragment", "lambda$initSecurityPageView$28", new Object[]{view}))) {
            int currentItem = this.C.f49290c.getCurrentItem();
            if (currentItem == 0) {
                I2(0, true);
            } else if (currentItem == 1) {
                I2(1, true);
            } else if (currentItem == 2) {
                I2(2, true);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        this.f39253o.r();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        this.f39253o.q();
        V3(this.f39253o.y());
        if (!S0() && this.f39254p != null && ((o8.e) this.f28066b).F.getAnimation() == null) {
            this.f39253o.E0();
        }
        this.f39253o.t0();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        ((o8.e) this.f28066b).L.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f39253o = (AntivirusScanScaffoldViewModel) new w0(this).a(AntivirusScanScaffoldViewModel.class);
        j1(((o8.e) this.f28066b).L);
        this.f39253o.s();
        Z2();
        g3();
        T3();
        if (com.tplink.design.util.accessibility.g.E(requireContext())) {
            s2();
        }
        ((o8.e) this.f28066b).L.setNavigationContentDescription((CharSequence) getString(c.f.mp_security_dashboard_network_app_settings));
    }

    /* access modifiers changed from: protected */
    /* renamed from: r2 */
    public o8.e q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return o8.e.d(layoutInflater, viewGroup, false);
    }
}
