package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.ta;
import sb.c;
import sb.d;

public class MeshConfigBackupGuideFragment extends MeshOnboardingBaseFragment<ta, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f76656r;

    private void F1() {
        T t10 = this.f21616j;
        g.x(((ta) t10).f85477n.f22378b, ((ta) t10).f85465b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f76656r == null) {
            this.f76656r = new c();
        }
        if (!this.f76656r.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            J1();
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.l();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f76656r == null) {
            this.f76656r = new c();
        }
        if (!this.f76656r.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f77876p.b().setConfigImport(true);
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
            }
            A1(MeshConfigBackupConfirmFragment.V1(this.f77876p));
        }
    }

    @NonNull
    public static MeshConfigBackupGuideFragment I1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshConfigBackupGuideFragment meshConfigBackupGuideFragment = new MeshConfigBackupGuideFragment();
        meshConfigBackupGuideFragment.setArguments(bundle);
        return meshConfigBackupGuideFragment;
    }

    private void J1() {
        this.f77876p.b().setConfigImport(false);
        this.f77876p.b().setAppLocalConfigImport(false);
        this.f77875o.S2((ConfigBackupBean) null);
        this.f77876p.b().setConfigBackupBean((ConfigBackupSetResult) null);
        this.f77876p.b().setNickNameBean((QsNickNameBean) null);
        this.f77877q.Z(this.f77876p);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: E1 */
    public ta q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ta.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((ta) this.f21616j).f85477n.f22378b);
        if (S0()) {
            F1();
        }
        super.g1();
    }

    public boolean m() {
        J1();
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((ta) this.f21616j).f85466c.setOnClickListener(new j(this));
        ((ta) this.f21616j).f85471h.setOnClickListener(new k(this));
        ((ta) this.f21616j).f85465b.setText(getString(R.string.onboarding_config_backup_title, this.f77876p.b().getRealDeviceModel()));
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
