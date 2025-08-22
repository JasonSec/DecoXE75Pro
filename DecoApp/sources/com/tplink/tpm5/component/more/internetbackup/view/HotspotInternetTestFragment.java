package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.fixedwanport.view.AutoWanPortActivity;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.view.flow.InternetBackupConnectWifiActivity;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import g7.b;
import gk.fp;
import java.util.Objects;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class HotspotInternetTestFragment extends BaseMvvmModalSheet<fp> {
    private static final String O2 = "pag/internetbackup/internet_detect.pag";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f63228x2 = "EXTRA_START_TESTING";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f63229y2 = "EXTRA_SWITCH_HOTSPOT";
    private g<Intent> V1;

    /* renamed from: b2  reason: collision with root package name */
    private k0 f63230b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f63231i2 = false;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f63232v2 = false;

    /* renamed from: w2  reason: collision with root package name */
    private c f63233w2;

    private void G3() {
        if (getActivity() != null) {
            MeshOnboardingAttachmentBean O = this.f63230b2.O();
            InternetBackupConnectWifiActivity.n2(getActivity(), this.V1, O.getOnboardingDeviceModel(), O);
        }
    }

    private void H3(int i10) {
        TextView textView;
        int i11;
        e4(true);
        ((fp) this.Y).f81948q.setVisibility(8);
        ((fp) this.Y).f81949r.setVisibility(0);
        ((fp) this.Y).f81940i.setImageResource(R.mipmap.ill_hotspot_internet_test_fail);
        ((fp) this.Y).f81943l.setText(R.string.common_try_again);
        ((fp) this.Y).f81943l.setOnClickListener(new s(this));
        if (i10 == 4) {
            ((fp) this.Y).f81941j.setText(R.string.internet_backup_hotspot_no_internet_access);
            ((fp) this.Y).f81946o.setVisibility(8);
            ((fp) this.Y).f81947p.setVisibility(0);
            textView = ((fp) this.Y).f81947p;
            i11 = R.string.internet_backup_hotspot_fail_tip_3;
        } else {
            ((fp) this.Y).f81941j.setText(R.string.internet_backup_hotspot_connection_failed);
            ((fp) this.Y).f81946o.setVisibility(0);
            ((fp) this.Y).f81947p.setVisibility(0);
            ((fp) this.Y).f81936e.setText(getString(R.string.internet_backup_hotspot_fail_tip_1, this.f63230b2.P().getSsid()));
            textView = ((fp) this.Y).f81937f;
            i11 = R.string.internet_backup_hotspot_fail_tip_2;
        }
        textView.setText(i11);
        com.tplink.design.util.accessibility.g.b(((fp) this.Y).f81941j);
    }

    private void I3() {
        TextView textView;
        TPTopBar tPTopBar;
        if (getArguments() != null) {
            this.f63231i2 = getArguments().getBoolean(f63228x2, false);
            this.f63232v2 = getArguments().getBoolean(f63229y2, false);
        }
        if (this.f63231i2) {
            a4();
        } else {
            e4(true);
        }
        ((fp) this.Y).f81934c.setOnClickListener(new o(this));
        ((fp) this.Y).f81935d.setOnClickListener(new p(this));
        com.tplink.design.util.accessibility.g.g(((fp) this.Y).f81944m).t();
        com.tplink.design.util.accessibility.g.g(((fp) this.Y).f81939h).t();
        if (this.f63231i2) {
            tPTopBar = W0();
            textView = ((fp) this.Y).f81944m;
        } else {
            tPTopBar = W0();
            textView = ((fp) this.Y).f81939h;
        }
        com.tplink.design.util.accessibility.g.x(tPTopBar, textView);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(TPModalBottomSheet tPModalBottomSheet) {
        if (!this.f63231i2 && ((fp) this.Y).f81947p.getVisibility() == 0) {
            b4();
        } else if (this.f63231i2 || !this.f63230b2.g1()) {
            dismiss();
            return;
        } else {
            Y3();
        }
        this.f63230b2.j1(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f63233w2 == null) {
            this.f63233w2 = new c();
        }
        if (!this.f63233w2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotInternetTestFragment", "lambda$handleTestFailedPage$7", new Object[]{view}))) {
            a4();
            com.tplink.design.util.accessibility.g.b(((fp) this.Y).f81944m);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f63233w2 == null) {
            this.f63233w2 = new c();
        }
        if (!this.f63233w2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotInternetTestFragment", "lambda$initView$2", new Object[]{view}))) {
            a4();
            this.f63230b2.j1(true);
            com.tplink.design.util.accessibility.g.b(((fp) this.Y).f81944m);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.f63233w2 == null) {
            this.f63233w2 = new c();
        }
        if (!this.f63233w2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotInternetTestFragment", "lambda$initView$3", new Object[]{view}))) {
            if (this.f63230b2.g1()) {
                Y3();
            } else {
                dismiss();
            }
            this.f63230b2.j1(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
        p.t().F2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent(getContext(), AutoWanPortActivity.class));
        dialogInterface.dismiss();
        dismiss();
        p.t().F2(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f63233w2 == null) {
            this.f63233w2 = new c();
        }
        if (!this.f63233w2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotInternetTestFragment", "lambda$showInternetResultView$6", new Object[]{view}))) {
            if (this.f63231i2 || !this.f63230b2.g1()) {
                dismiss();
            } else {
                Y3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(DialogInterface dialogInterface, int i10) {
        new HotspotModifyFragment().show(getParentFragmentManager(), HotspotModifyFragment.class.getName());
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(Integer num) {
        if (num == null || num.intValue() <= 0) {
            H3(1);
        } else {
            this.f63230b2.U(num);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(Integer num) {
        int intValue = num.intValue();
        if (intValue == -1) {
            G3();
        } else if (intValue == 0) {
            if (this.f63232v2) {
                k0 k0Var = this.f63230b2;
                k0Var.f1(new InternetBackupBean(k0Var.P().getId()));
            }
            this.f63230b2.Z();
            Z3();
        } else if (intValue == 2) {
            c4();
        } else if (intValue != 4) {
            H3(1);
        } else {
            H3(4);
        }
        if (num.intValue() != 0) {
            p.t().J3(num.intValue());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(ActivityResult activityResult) {
        if (activityResult.c() != InternetBackupConnectWifiActivity.f63275b1) {
            a4();
        } else {
            H3(1);
        }
    }

    @NonNull
    public static HotspotInternetTestFragment W3(boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f63228x2, z10);
        bundle.putBoolean(f63229y2, z11);
        HotspotInternetTestFragment hotspotInternetTestFragment = new HotspotInternetTestFragment();
        hotspotInternetTestFragment.setArguments(bundle);
        return hotspotInternetTestFragment;
    }

    private void X3() {
        if (getContext() != null) {
            ((fp) this.Y).f81942k.setComposition(ExtensionsKt.R(getContext(), O2));
            ((fp) this.Y).f81942k.setRepeatCount(0);
            b U2 = U2();
            PAGView pAGView = ((fp) this.Y).f81942k;
            Objects.requireNonNull(pAGView);
            U2.post(new a(pAGView));
        }
    }

    private void Y3() {
        if (getContext() != null) {
            new x2.b(getContext()).d(false).J(R.string.internet_backup_fixed_wan_port_title).n(getString(R.string.internet_backup_fixed_wan_port_note, getString(R.string.internet_backup_fixed_wan_port))).B(R.string.client_list_failed_button_go_set, new g(this)).r(R.string.common_cancel, new k(this)).O();
        }
    }

    private void Z3() {
        e4(true);
        ((fp) this.Y).f81948q.setVisibility(8);
        ((fp) this.Y).f81949r.setVisibility(0);
        ((fp) this.Y).f81941j.setText(this.f63232v2 ? R.string.internet_backup_switch_hotspot_success : R.string.internet_backup_hotspot_stable_title);
        ((fp) this.Y).f81940i.setImageResource(R.drawable.svg_hotspot_internet_test_success);
        ((fp) this.Y).f81946o.setVisibility(8);
        ((fp) this.Y).f81947p.setVisibility(8);
        ((fp) this.Y).f81943l.setText(R.string.common_done);
        ((fp) this.Y).f81943l.setOnClickListener(new j(this));
        com.tplink.design.util.accessibility.g.b(((fp) this.Y).f81941j);
    }

    private void a4() {
        X3();
        e4(false);
        ((fp) this.Y).f81933b.setVisibility(8);
        ((fp) this.Y).f81948q.setVisibility(0);
        ((fp) this.Y).f81949r.setVisibility(8);
        k0 k0Var = this.f63230b2;
        k0Var.i1(k0Var.P().getId());
    }

    private void b4() {
        if (getContext() != null) {
            new x2.b(getContext()).d(false).J(R.string.internet_backup_quit_setup_title).m(R.string.internet_backup_quit_setup_message).B(R.string.internet_backup_quit, new h(this)).r(R.string.common_cancel, new i()).O();
        }
    }

    private void c4() {
        if (getContext() != null) {
            new x2.b(getContext()).d(false).m(R.string.internet_backup_hotspot_fail_tip).B(R.string.internet_backup_hotspot_enter_password, new q(this)).O();
        }
    }

    private void d4() {
        this.f63230b2.a0().j(getViewLifecycleOwner(), new m(this));
        this.f63230b2.b0().j(getViewLifecycleOwner(), new n(this));
    }

    private void e4(boolean z10) {
        if (W0() != null) {
            W0().setStartOptionVisible(z10);
            W0().setFocusable(z10);
            W0().setImportantForAccessibility(z10 ? 1 : 2);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: F3 */
    public fp G2(@NonNull View view, @Nullable Bundle bundle) {
        return fp.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_hotspot_internet_test));
        setCancelable(false);
        a2(false);
        q2(Integer.valueOf(R.string.common_close));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        b2(new l(this));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (((fp) this.Y).f81933b.getVisibility() == 8 && ((fp) this.Y).f81949r.getVisibility() == 8) {
            return true;
        }
        return super.m();
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        k0 k0Var = this.f63230b2;
        if (k0Var != null) {
            k0Var.Y0();
            this.f63230b2.K();
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63230b2 = (k0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(k0.class);
        this.V1 = registerForActivityResult(new b.n(), new r(this));
        I3();
        d4();
    }
}
