package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import b4.h;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.adapter.AntivirusHistoryAdapter;
import com.tplink.apps.feature.security.homeshield.adapter.p0;
import com.tplink.apps.feature.security.homeshield.adapter.q;
import com.tplink.apps.feature.security.homeshield.adapter.t0;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.apps.feature.security.homeshield.bean.analysis.SecurityProtectionLocationAnalysisBean;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusScanScaffoldViewModel;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import o8.c;
import pb.b;
import sb.d;
import z3.f;

@AndroidEntryPoint
public class AntivirusSecurityTypeActivity extends s4<c> {

    /* renamed from: y1  reason: collision with root package name */
    public static final String f39285y1 = "ANTIVIRUS_SECURITY_TYPE";
    private AntivirusSecurityType S = AntivirusSecurityType.WEB_PROTECTION;
    /* access modifiers changed from: private */
    public AntivirusSecurityViewModel W;
    private AntivirusScanScaffoldViewModel X;
    private MenuItem Y;
    private p0 Z;

    /* renamed from: b1  reason: collision with root package name */
    private t0 f39286b1;

    /* renamed from: i1  reason: collision with root package name */
    private AntivirusHistoryAdapter f39287i1;

    /* renamed from: v1  reason: collision with root package name */
    private q f39288v1;

    /* renamed from: x1  reason: collision with root package name */
    private sb.c f39289x1;

    class a implements h {
        a() {
        }

        public void b(@NonNull f fVar) {
        }

        public void m(@NonNull f fVar) {
            AntivirusSecurityTypeActivity.this.W.h0();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39291a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39291a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39291a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39291a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.view.AntivirusSecurityTypeActivity.b.<clinit>():void");
        }
    }

    private void G2(boolean z10) {
        this.W.a1(this.S, z10);
        int i10 = b.f39291a[this.S.ordinal()];
        String str = i10 != 1 ? i10 != 2 ? i10 != 3 ? null : AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION : AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION : AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION;
        if (str == null) {
            return;
        }
        if (z10) {
            x3(str);
        } else {
            y3(str);
        }
    }

    private void H2() {
        if (this.W.p0()) {
            G2(true);
        } else {
            o3();
        }
    }

    private String I2(boolean z10) {
        return z10 ? AntivirusAnalysis.LABEL_ENTRY_SECURITY_FREE_TRIAL_TAG : (this.X.g0() || !this.X.f0()) ? AntivirusAnalysis.LABEL_ENTRY_SECURITY_UPGRADE : AntivirusAnalysis.LABEL_ENTRY_SECURITY_FREE_TRIAL;
    }

    private void J2() {
        Intent intent = new Intent(this, AntivirusAllowListActivity.class);
        intent.putExtra("ANTIVIRUS_SECURITY_TYPE", this.S);
        startActivity(intent);
    }

    private void K2(int i10) {
        L2(i10, false);
    }

    private void L2(int i10, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, this.X.E());
        bundle.putString("label", I2(z10));
        bundle.putString("module", "security");
        bundle.putInt("extra_idx", i10);
        bundle.putString("appEntry", "securityTab");
        R1("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    private void M2() {
        AntivirusIntroduceFragment.O2(this.S).show(B0(), AntivirusIntroduceFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void N2(Boolean bool) {
        com.tplink.design.dialog.b.d();
        ((c) this.J).f49285g.setInProgress(false);
        if (!Boolean.TRUE.equals(bool)) {
            TPSnackBar.u(getString(c.k.advanced_setting_failed), ((o8.c) this.J).getRoot());
        }
    }

    private void O2() {
        String str;
        int i10 = b.f39291a[this.S.ordinal()];
        if (i10 == 1) {
            this.W.X0();
            str = AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION;
        } else if (i10 != 2) {
            this.W.b1();
            str = AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION;
        } else {
            this.W.Y0();
            str = AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION;
        }
        t0 t0Var = this.f39286b1;
        if (t0Var != null) {
            t0Var.w(true);
        }
        p0 p0Var = this.Z;
        if (p0Var != null) {
            p0Var.o(true);
        }
        this.f39288v1.p(false);
        V1(str, AntivirusAnalysis.ACTION_DEFAULT_CLOSE);
    }

    private void P2() {
        if (getIntent().hasExtra("ANTIVIRUS_SECURITY_TYPE")) {
            this.S = (AntivirusSecurityType) getIntent().getSerializableExtra("ANTIVIRUS_SECURITY_TYPE");
        }
    }

    private void Q2() {
        AntivirusSecurityType antivirusSecurityType = AntivirusSecurityType.INTRUSION_PREVENTION;
        this.Z = new p0(this, antivirusSecurityType, this.W.N());
        this.f39288v1 = new q(antivirusSecurityType, !this.W.N());
        ((o8.c) this.J).f49283e.setText(c.f.intrusion_prevention_title_disable);
        ((o8.c) this.J).f49282d.setBlankLabel(c.f.intrusion_prevention_title_disable_note);
        ((o8.c) this.J).f49282d.setBlankImage(c.e.ic_intrusion_prevention_guide);
    }

    private void R2() {
        AntivirusSecurityType antivirusSecurityType = AntivirusSecurityType.IOT_PROTECTION;
        this.Z = new p0(this, antivirusSecurityType, this.W.O());
        this.f39288v1 = new q(antivirusSecurityType, !this.W.O());
        ((o8.c) this.J).f49283e.setText(c.f.iot_protection_title_disable);
        ((o8.c) this.J).f49282d.setBlankLabel(c.f.iot_protection_title_disable_note);
        ((o8.c) this.J).f49282d.setBlankImage(c.e.ill_client_isolation);
    }

    private void S2() {
        int i10 = b.f39291a[this.S.ordinal()];
        if (i10 == 1) {
            Q2();
        } else if (i10 != 2) {
            T2();
        } else {
            R2();
        }
        ((o8.c) this.J).f49285g.setOnClickListener(new r3(this));
        AntivirusHistoryAdapter antivirusHistoryAdapter = new AntivirusHistoryAdapter(this, this.W.o0());
        this.f39287i1 = antivirusHistoryAdapter;
        antivirusHistoryAdapter.H(new z2(this));
        this.f39287i1.O(new a3(this));
        t0 t0Var = this.f39286b1;
        if (t0Var != null) {
            t0Var.v(new b3(this));
        }
        p0 p0Var = this.Z;
        if (p0Var != null) {
            p0Var.m(new c3(this));
        }
        this.f39288v1.k(new d3(this));
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        t0 t0Var2 = this.f39286b1;
        if (t0Var2 != null) {
            concatAdapter.f(t0Var2);
        }
        p0 p0Var2 = this.Z;
        if (p0Var2 != null) {
            concatAdapter.f(p0Var2);
        }
        concatAdapter.f(this.f39287i1);
        concatAdapter.f(this.f39288v1);
        ((o8.c) this.J).f49286h.S(false);
        ((o8.c) this.J).f49286h.p0(false);
        ((o8.c) this.J).f49286h.Q();
        ((o8.c) this.J).f49286h.a0(new a());
        ((o8.c) this.J).f49284f.setAdapter(concatAdapter);
    }

    private void T2() {
        this.f39286b1 = new t0(this, F1(), this.W.Q());
        this.f39288v1 = new q(AntivirusSecurityType.WEB_PROTECTION, !this.W.Q());
        ((o8.c) this.J).f49283e.setText(c.f.web_protection_title_disable);
        ((o8.c) this.J).f49282d.setBlankLabel(c.f.web_protection_title_disable_note);
        ((o8.c) this.J).f49282d.setBlankImage(c.e.ic_malicious_content_filter_guide);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f39289x1 == null) {
            this.f39289x1 = new sb.c();
        }
        int i10 = 1;
        if (!this.f39289x1.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityTypeActivity", "lambda$initView$2", new Object[]{view}))) {
            if (!this.X.h0() || this.X.g0()) {
                ((o8.c) this.J).f49285g.setInProgress(false);
                int i11 = b.f39291a[this.S.ordinal()];
                if (i11 != 1) {
                    i10 = 2;
                    if (i11 != 2) {
                        K2(0);
                        return;
                    }
                }
                K2(i10);
                return;
            }
            ((o8.c) this.J).f49285g.setInProgress(true);
            j3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        String str;
        if (this.f39289x1 == null) {
            this.f39289x1 = new sb.c();
        }
        if (!this.f39289x1.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityTypeActivity", "lambda$initView$3", new Object[]{view}))) {
            int i10 = b.f39291a[((AntivirusSecurityType) view.getTag()).ordinal()];
            if (i10 == 1) {
                str = AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION;
            } else if (i10 == 2) {
                str = AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION;
            } else if (i10 == 3) {
                str = AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION;
            } else {
                return;
            }
            V1(str, "ActionExpand");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        n8.a aVar;
        if (this.f39289x1 == null) {
            this.f39289x1 = new sb.c();
        }
        if (!this.f39289x1.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityTypeActivity", "lambda$initView$4", new Object[]{view})) && (aVar = (n8.a) view.getTag()) != null && !aVar.m()) {
            p3(aVar.f());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f39289x1 == null) {
            this.f39289x1 = new sb.c();
        }
        if (!this.f39289x1.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityTypeActivity", "lambda$initView$5", new Object[]{view}))) {
            M2();
            V1(AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION, AntivirusAnalysis.ACTION_DETAIL_INFO_INTRO);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        String str;
        M2();
        AntivirusSecurityType antivirusSecurityType = this.S;
        if (antivirusSecurityType == AntivirusSecurityType.INTRUSION_PREVENTION) {
            str = AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION;
        } else if (antivirusSecurityType == AntivirusSecurityType.IOT_PROTECTION) {
            str = AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION;
        } else {
            return;
        }
        V1(str, AntivirusAnalysis.ACTION_DETAIL_INFO_INTRO);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f39289x1 == null) {
            this.f39289x1 = new sb.c();
        }
        if (!this.f39289x1.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityTypeActivity", "lambda$initView$7", new Object[]{view}))) {
            O2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(boolean z10) {
        if (z10) {
            H2();
        } else {
            ((o8.c) this.J).f49285g.setInProgress(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.design.dialog.b.l(this);
        G2(false);
        V1(str, AntivirusAnalysis.ACTION_TURN_OFF_CONFIRM);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(AdapterView adapterView, View view, int i10, long j10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2 || !this.W.o0()) {
                    return;
                }
            } else if (this.W.n0()) {
                J2();
                return;
            } else if (!this.W.o0()) {
                return;
            }
            k3();
            return;
        }
        m3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(DialogInterface dialogInterface, int i10) {
        ((o8.c) this.J).f49285g.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.design.dialog.b.l(this);
        G2(true);
        x3(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(DialogInterface dialogInterface) {
        ((o8.c) this.J).f49285g.O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(String str, DialogInterface dialogInterface, int i10) {
        ArrayList arrayList = new ArrayList(this.W.R());
        if (arrayList.size() >= this.W.T()) {
            com.tplink.design.dialog.b.k(this, (Integer) null, getString(c.f.parent_control_block_website_up_to_limit, new Object[]{Integer.toString(this.W.T()), getString(c.k.parent_control_filter_website)}));
        } else {
            arrayList.add(str);
            this.W.c1(arrayList);
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(Boolean bool) {
        ((o8.c) this.J).f49286h.S(Boolean.TRUE.equals(bool));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            TPSnackBar.u(getString(c.k.common_failed_to_save_changes, new Object[]{getString(c.f.security_approved_websites)}), ((o8.c) this.J).getRoot());
        }
    }

    private void j3() {
        if (this.X.b0()) {
            H2();
        } else {
            l3();
        }
    }

    private void k3() {
        new AntivirusWebsiteWhiteListFragment().show(B0(), AntivirusWebsiteWhiteListFragment.class.getSimpleName());
    }

    private void l3() {
        FragmentManager B0 = B0();
        B0.n0();
        if (B0.s0("showFSecurePpSheet") == null) {
            FSecurePrivacyPolicyFragment H3 = FSecurePrivacyPolicyFragment.H3(false, "ActionSecurity");
            H3.show(B0, "showFSecurePpSheet");
            H3.I3(new f3(this));
        }
    }

    private void m3() {
        String str;
        String str2;
        String string;
        String string2;
        int i10 = b.f39291a[this.S.ordinal()];
        if (i10 == 1) {
            if (this.W.p0()) {
                string = getString(c.f.security_antivirus_turn_off_message, new Object[]{getString(c.f.home_care_antivirus_intrusion_prevention)});
            } else {
                string = getString(c.f.security_antivirus_turn_off_note_message, new Object[]{getString(c.f.security_scan_web_protection_title), getString(c.f.homecare_guide_item_iot_protection_title)});
            }
            str = AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION;
        } else if (i10 != 2) {
            if (this.W.p0()) {
                str2 = getString(c.f.security_antivirus_turn_off_message, new Object[]{getString(c.f.security_scan_web_protection_title)});
            } else {
                str2 = getString(c.f.security_antivirus_turn_off_note_message, new Object[]{getString(c.f.home_care_antivirus_intrusion_prevention), getString(c.f.homecare_guide_item_iot_protection_title)});
            }
            str = AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION;
        } else {
            if (this.W.p0()) {
                string2 = getString(c.f.security_antivirus_turn_off_message, new Object[]{getString(c.f.homecare_guide_item_iot_protection_title)});
            } else {
                string2 = getString(c.f.security_antivirus_turn_off_note_message, new Object[]{getString(c.f.security_scan_web_protection_title), getString(c.f.home_care_antivirus_intrusion_prevention)});
            }
            str = AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION;
        }
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).n(str2).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_turn_off_anyway, new q3(this, str)).O();
    }

    private void n3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_turn_off, 0));
        if (this.W.n0()) {
            arrayList.add(new TPSimplePopupMenuItem(c.f.exceptions, 0));
        }
        if (this.W.o0() && AntivirusSecurityType.WEB_PROTECTION == this.S) {
            arrayList.add(new TPSimplePopupMenuItem(c.f.security_approved_websites, 0));
        }
        new TPListPopupWindow(this, ((o8.c) this.J).f49287i.f22378b.findViewById(c.g.common_option_more)).k(new TPSimplePopupAdapter(this, arrayList)).l(d0.f9815c).o(new p3(this)).m(-getResources().getDimensionPixelSize(b.f.tpds_card_view_margin_horizontal)).f().a();
    }

    private void o3() {
        String str;
        String str2;
        int i10 = b.f39291a[this.S.ordinal()];
        if (i10 == 1) {
            str2 = getString(c.f.security_antivirus_turn_on_note_message, new Object[]{getString(c.f.security_scan_web_protection_title), getString(c.f.homecare_guide_item_iot_protection_title)});
            str = AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION;
        } else if (i10 != 2) {
            str2 = getString(c.f.security_antivirus_turn_on_note_message, new Object[]{getString(c.f.home_care_antivirus_intrusion_prevention), getString(c.f.homecare_guide_item_iot_protection_title)});
            str = AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION;
        } else {
            str2 = getString(c.f.security_antivirus_turn_on_note_message, new Object[]{getString(c.f.security_scan_web_protection_title), getString(c.f.home_care_antivirus_intrusion_prevention)});
            str = AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION;
        }
        new x2.b(this).n(str2).r(c.k.common_cancel, new g3(this)).B(c.k.common_turn_on, new h3(this, str)).x(new i3(this)).O();
    }

    private void p3(String str) {
        new x2.b(this).J(c.f.security_web_approve_title).m(c.f.security_web_approve_content).B(c.k.common_approve, new e3(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void q3() {
        this.W.P().j(this, new y2(this));
        this.W.c0().j(this, new j3(this));
        this.W.Y().j(this, new k3(this));
        this.W.a0().j(this, new l3(this));
        this.W.U().j(this, new m3(this));
        this.W.M().j(this, new n3(this));
        this.W.k0().j(this, new o3(this));
    }

    /* access modifiers changed from: private */
    public void r3(List<n8.a> list) {
        if (this.S == AntivirusSecurityType.INTRUSION_PREVENTION) {
            ((o8.c) this.J).f49286h.X();
            if (!this.W.H()) {
                ((o8.c) this.J).f49286h.S(false);
            }
            AntivirusHistoryAdapter antivirusHistoryAdapter = this.f39287i1;
            if (antivirusHistoryAdapter != null) {
                antivirusHistoryAdapter.P(list);
                this.f39288v1.o(list.isEmpty());
            }
        }
    }

    /* access modifiers changed from: private */
    public void s3(List<n8.a> list) {
        if (this.S == AntivirusSecurityType.IOT_PROTECTION) {
            ((o8.c) this.J).f49286h.X();
            if (!this.W.H()) {
                ((o8.c) this.J).f49286h.S(false);
            }
            AntivirusHistoryAdapter antivirusHistoryAdapter = this.f39287i1;
            if (antivirusHistoryAdapter != null) {
                antivirusHistoryAdapter.P(list);
                this.f39288v1.o(list.isEmpty());
            }
        }
    }

    private void t3(AntivirusModelDetail antivirusModelDetail) {
        p0 p0Var = this.Z;
        if (p0Var != null) {
            p0Var.p(antivirusModelDetail);
        }
        if (antivirusModelDetail.getEnabled()) {
            ((o8.c) this.J).f49280b.setVisibility(8);
            ((o8.c) this.J).f49284f.setVisibility(0);
            MenuItem menuItem = this.Y;
            if (menuItem != null) {
                menuItem.setVisible(true);
                return;
            }
            return;
        }
        ((o8.c) this.J).f49280b.setVisibility(0);
        ((o8.c) this.J).f49284f.setVisibility(8);
        MenuItem menuItem2 = this.Y;
        if (menuItem2 != null) {
            menuItem2.setVisible(false);
        }
        T t10 = this.J;
        g.z(((o8.c) t10).f49283e, Integer.valueOf(((o8.c) t10).f49287i.f22378b.getId()));
    }

    /* access modifiers changed from: private */
    public void u3(AntivirusDetail antivirusDetail) {
        AntivirusModelDetail antivirusModelDetail;
        if (antivirusDetail == null || antivirusDetail.getState() != 1) {
            ((o8.c) this.J).f49284f.setVisibility(8);
            ((o8.c) this.J).f49280b.setVisibility(0);
        } else {
            ((o8.c) this.J).f49284f.setVisibility(0);
            ((o8.c) this.J).f49280b.setVisibility(8);
        }
        if (antivirusDetail != null && antivirusDetail.getModulesStatus() != null) {
            int i10 = b.f39291a[this.S.ordinal()];
            if (i10 != 1) {
                AntivirusModel modulesStatus = antivirusDetail.getModulesStatus();
                if (i10 != 2) {
                    w3(modulesStatus.getWebProtection());
                    return;
                }
                antivirusModelDetail = modulesStatus.getIotPrevention();
            } else {
                antivirusModelDetail = antivirusDetail.getModulesStatus().getIntrusionPrevention();
            }
            t3(antivirusModelDetail);
        }
    }

    /* access modifiers changed from: private */
    public void v3(List<n8.a> list) {
        if (this.S == AntivirusSecurityType.WEB_PROTECTION) {
            ((o8.c) this.J).f49286h.X();
            if (!this.W.H()) {
                ((o8.c) this.J).f49286h.S(false);
            }
            AntivirusHistoryAdapter antivirusHistoryAdapter = this.f39287i1;
            if (antivirusHistoryAdapter != null) {
                antivirusHistoryAdapter.P(list);
                this.f39288v1.o(list.isEmpty());
            }
        }
    }

    private void w3(AntivirusModelDetail antivirusModelDetail) {
        t0 t0Var = this.f39286b1;
        if (t0Var != null) {
            t0Var.y(antivirusModelDetail);
        }
        if (antivirusModelDetail.getEnabled()) {
            ((o8.c) this.J).f49280b.setVisibility(8);
            ((o8.c) this.J).f49284f.setVisibility(0);
            MenuItem menuItem = this.Y;
            if (menuItem != null) {
                menuItem.setVisible(true);
                return;
            }
            return;
        }
        ((o8.c) this.J).f49280b.setVisibility(0);
        ((o8.c) this.J).f49284f.setVisibility(8);
        MenuItem menuItem2 = this.Y;
        if (menuItem2 != null) {
            menuItem2.setVisible(false);
        }
        T t10 = this.J;
        g.z(((o8.c) t10).f49283e, Integer.valueOf(((o8.c) t10).f49287i.f22378b.getId()));
    }

    private void x3(String str) {
        W1(str, "ActionTurnOn", new SecurityProtectionLocationAnalysisBean(AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL).toString());
    }

    private void y3(String str) {
        V1(str, "ActionTurnOff");
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: F2 */
    public o8.c t1(@Nullable Bundle bundle) {
        return o8.c.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (AntivirusSecurityViewModel) new w0(this).a(AntivirusSecurityViewModel.class);
        this.X = (AntivirusScanScaffoldViewModel) new w0(this).a(AntivirusScanScaffoldViewModel.class);
        P2();
        S2();
        q3();
        this.W.V0(this.S);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_more, menu);
        MenuItem findItem = menu.findItem(c.g.common_option_more);
        this.Y = findItem;
        findItem.setIcon(c.f.mp_svg_nav_more);
        this.Y.setVisible(true);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_option_more) {
            return super.onOptionsItemSelected(menuItem);
        }
        n3();
        return true;
    }
}
