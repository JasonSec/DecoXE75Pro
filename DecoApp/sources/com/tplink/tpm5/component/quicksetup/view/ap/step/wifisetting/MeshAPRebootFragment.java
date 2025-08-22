package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshShowWiFiInfoFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.ga;
import org.jetbrains.annotations.NotNull;
import sb.c;

public class MeshAPRebootFragment extends MeshOnboardingBaseFragment<ga, a> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f77748t = "reboot_time";

    /* renamed from: u  reason: collision with root package name */
    private static final int f77749u = 100;

    /* renamed from: r  reason: collision with root package name */
    private int f77750r = 120;

    /* renamed from: s  reason: collision with root package name */
    private c f77751s;

    @NonNull
    private String G1() {
        if ("bridge".equals(this.f77876p.b().getMeshInfoBean().getFrontModem())) {
            return getString(R.string.delta_device_create_new_network_for_bridge_mode, Integer.valueOf((int) Math.ceil(((double) this.f77750r) / 60.0d)));
        }
        return getString(R.string.quicksetup_create_new_network_reboot_tips, Integer.valueOf((int) Math.ceil(((double) this.f77750r) / 60.0d)));
    }

    private void H1(boolean z10) {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar == null) {
            return;
        }
        if (z10) {
            MeshShowWiFiInfoFragment k32 = MeshShowWiFiInfoFragment.k3(this.f77876p);
            this.f77877q.g(k32, k32.getClass().getSimpleName());
            return;
        }
        dVar.l();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(boolean z10, float f10) {
        if (f10 == ((float) ((ga) this.f21616j).f82082f.getProgressView().getMaxProgress())) {
            H1(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f77751s == null) {
            this.f77751s = new c();
        }
        if (!this.f77751s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshAPRebootFragment", "lambda$initView$1", new Object[]{view}))) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent();
        intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, true);
        intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.y(Integer.valueOf(MeshOnboardingActivity.f76511y1), intent);
        }
        this.f77875o.R3();
    }

    @NonNull
    public static MeshAPRebootFragment L1(int i10, b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        bundle.putInt(f77748t, i10);
        MeshAPRebootFragment meshAPRebootFragment = new MeshAPRebootFragment();
        meshAPRebootFragment.setArguments(bundle);
        return meshAPRebootFragment;
    }

    private void M1() {
        new x2.b(requireContext()).J(R.string.easy_mesh_reboot_quit_title).m(R.string.easy_mesh_reboot_quit_message).B(R.string.internet_backup_quit, new h(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public ga q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ga.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77750r = 120;
        if (getArguments() != null) {
            this.f77750r = getArguments().getInt(f77748t, 120);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        int i10 = this.f77750r;
        if (i10 > 5) {
            i10 -= 5;
        }
        int i11 = i10 * 1000;
        boolean z10 = true;
        boolean z11 = OnboardingStep.EASY_MESH_AGENT_BIND_DEVICE == this.f77876p.a();
        ((ga) this.f21616j).f82082f.getProgressView().setProgressAnimatorDuration(i11);
        ((ga) this.f21616j).f82082f.getProgressView().setMaxProgress(100);
        ((ga) this.f21616j).f82082f.getProgressView().setProgress(100.0f);
        ((ga) this.f21616j).f82082f.getProgressView().setContentDescription(Integer.toString(i11));
        ((ga) this.f21616j).f82082f.setOnProgressListener(new i(this, z11));
        if (z11) {
            ((ga) this.f21616j).f82081e.setVisibility(8);
            ((ga) this.f21616j).f82080d.setVisibility(0);
            ((ga) this.f21616j).f82080d.setText(R.string.working_mode_reboot_tip);
            ((ga) this.f21616j).f82078b.setVisibility(0);
            ((ga) this.f21616j).f82078b.setOnClickListener(new j(this));
        } else {
            ((ga) this.f21616j).f82081e.setVisibility(0);
            ((ga) this.f21616j).f82080d.setVisibility(8);
            ((ga) this.f21616j).f82081e.setText(G1());
            ((ga) this.f21616j).f82078b.setVisibility(8);
        }
        if (this.f77876p.b().getMasterResult() == null || !Boolean.TRUE.equals(this.f77876p.b().getMasterResult().getHomeshieldSupport())) {
            z10 = false;
        }
        if (z10) {
            ((ga) this.f21616j).f82079c.setVisibility(0);
            ((ga) this.f21616j).f82079c.setText(R.string.easy_mesh_agent_reboot_no_homeshield_note);
        } else if (EnumOperationMode.MODE_ROUTER.equals(this.f77875o.Z()) || "bridge".equals(this.f77876p.b().getMeshInfoBean().getFrontModem())) {
            ((ga) this.f21616j).f82079c.setVisibility(8);
        } else {
            ((ga) this.f21616j).f82079c.setVisibility(0);
        }
        g.b(((ga) this.f21616j).f82083g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
