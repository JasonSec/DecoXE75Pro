package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshAutoUpdateFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.k0;
import gk.va;
import java.util.TimeZone;
import sb.c;
import sb.d;

public class MeshConfigBackupSetupFragment extends MeshOnboardingBaseFragment<va, k0> {

    /* renamed from: r  reason: collision with root package name */
    private c f76670r;

    private void G1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshAutoBackupConfigFragment.H1(this.f77876p), MeshAutoBackupConfigFragment.class.getSimpleName());
        }
    }

    private void H1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshAutoUpdateFragment.R1(this.f77876p), MeshAutoUpdateFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public void I1() {
        ((va) this.f21616j).f85907c.setInProgress(false);
        ((va) this.f21616j).f85907c.setEnabled(true);
        if (!((k0) this.f77872l).a0()) {
            ((k0) this.f77872l).t((AutoUpdateBean) null, (TimeZone) null);
        } else if (this.f77875o.r1()) {
            AutoUpdateBean autoUpdateBean = new AutoUpdateBean();
            autoUpdateBean.setEnableAutoUpdate(Boolean.TRUE);
            autoUpdateBean.setTimeBegin(180);
            autoUpdateBean.setTimeEnd(300);
            ((k0) this.f77872l).t(autoUpdateBean, TimeZone.getDefault());
        } else {
            H1();
            return;
        }
        O1();
    }

    /* access modifiers changed from: private */
    public void J1(Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            if (intValue == 0) {
                I1();
            } else if (intValue == 1) {
                P1();
            } else if (intValue == 2) {
                Q1();
            } else if (intValue == 3) {
                ((va) this.f21616j).f85907c.setInProgress(true);
                ((va) this.f21616j).f85907c.setEnabled(false);
            }
        }
    }

    private void K1() {
        ((k0) this.f77872l).v(false);
    }

    private void L1() {
        T t10 = this.f21616j;
        g.x(((va) t10).f85908d.f22378b, ((va) t10).f85910f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f76670r == null) {
            this.f76670r = new c();
        }
        if (!this.f76670r.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSetupFragment", "lambda$initView$0", new Object[]{view}))) {
            K1();
        }
    }

    @NonNull
    public static MeshConfigBackupSetupFragment N1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshConfigBackupSetupFragment meshConfigBackupSetupFragment = new MeshConfigBackupSetupFragment();
        meshConfigBackupSetupFragment.setArguments(bundle);
        return meshConfigBackupSetupFragment;
    }

    private void O1() {
        if (this.f77875o.q1()) {
            ((k0) this.f77872l).s(true);
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
                this.f77877q.l();
                return;
            }
            return;
        }
        G1();
    }

    private void P1() {
        ((va) this.f21616j).f85907c.setInProgress(false);
        ((va) this.f21616j).f85907c.setEnabled(true);
        TPSnackBar.u(getString(R.string.common_failed), ((va) this.f28066b).getRoot());
    }

    private void Q1() {
        ((va) this.f21616j).f85907c.setInProgress(false);
        ((va) this.f21616j).f85907c.setEnabled(true);
        Class<MeshConfigBackupSameSsidFragment> cls = MeshConfigBackupSameSsidFragment.class;
        MeshConfigBackupSameSsidFragment meshConfigBackupSameSsidFragment = (MeshConfigBackupSameSsidFragment) getChildFragmentManager().s0(cls.getName());
        if (meshConfigBackupSameSsidFragment == null || !meshConfigBackupSameSsidFragment.isVisible() || !meshConfigBackupSameSsidFragment.isAdded()) {
            MeshConfigBackupSameSsidFragment meshConfigBackupSameSsidFragment2 = new MeshConfigBackupSameSsidFragment();
            meshConfigBackupSameSsidFragment2.y3(new a0(this));
            meshConfigBackupSameSsidFragment2.show(getChildFragmentManager(), cls.getName());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: F1 */
    public va q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return va.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((va) this.f21616j).f85908d.f22378b);
        if (S0()) {
            L1();
        }
        super.g1();
    }

    public boolean m() {
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((va) this.f21616j).f85910f.setText(R.string.onboarding_config_backup_restore_unplug_device_title);
        ((va) this.f21616j).f85907c.setOnClickListener(new y(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((k0) this.f77872l).G().j(getViewLifecycleOwner(), new z(this));
    }
}
