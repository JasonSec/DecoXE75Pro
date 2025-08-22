package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.f;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.configbackup.bean.AppConfigBackupBean;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import gk.ra;
import java.util.ArrayList;
import java.util.List;
import rg.a;
import sb.c;

public class MeshConfigBackupConfirmFragment extends MeshOnboardingBaseFragment<ra, t0> {

    /* renamed from: r  reason: collision with root package name */
    private ConfigBackupBean f76649r;

    /* renamed from: s  reason: collision with root package name */
    private c f76650s;

    private ConfigBackupSetResult J1() {
        AppConfigBackupBean b10 = a.b(this.f76649r.getConfigFile());
        if (b10 != null) {
            this.f77876p.b().setNickNameBean(b10.getNickNameBean());
        }
        return b10;
    }

    @NonNull
    private String K1(long j10) {
        return String.format("%s: %s", new Object[]{requireContext().getString(R.string.onboarding_config_backup_restore_backup_time), jk.a.n(requireContext(), j10)});
    }

    private void L1() {
        if (this.f77877q != null) {
            this.f77876p.b().setConfigImport(false);
            this.f77876p.b().setAppLocalConfigImport(false);
            this.f77875o.S2((ConfigBackupBean) null);
            this.f77876p.b().setConfigBackupBean((ConfigBackupSetResult) null);
            this.f77876p.b().setNickNameBean((QsNickNameBean) null);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void M1() {
        ConfigBackupBean configBackupBean = this.f76649r;
        if (configBackupBean == null) {
            ((ra) this.f21616j).f84971i.setEnabled(false);
            return;
        }
        this.f77875o.S2(configBackupBean);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
        }
        if (this.f76649r.isGenerateFromDevice()) {
            this.f77875o.Y(this.f76649r, false);
            return;
        }
        Y1(true);
        ConfigBackupSetResult J1 = J1();
        if (J1 == null) {
            X1();
        } else {
            Q1(J1, true);
        }
    }

    /* access modifiers changed from: private */
    public void N1(String str) {
        if (str != null) {
            if (t0.G6.equals(str)) {
                this.f77875o.F2((String) null);
                W1();
            } else if (t0.P7.equals(str)) {
                this.f77875o.F2((String) null);
                L1();
            }
        }
    }

    /* access modifiers changed from: private */
    public void O1(k<ConfigBackupSetResult> kVar) {
        if (kVar != null && !kVar.i()) {
            if (kVar.h()) {
                Y1(true);
            } else if (kVar.g()) {
                X1();
            } else if (kVar.j() && kVar.c() != null) {
                Q1(kVar.c(), false);
            }
        }
    }

    /* access modifiers changed from: private */
    public void P1(List<ConfigBackupBean> list) {
        if (list == null || list.isEmpty()) {
            td.a.f("Onboarding-handleBackupConfigResult -> invalid config data");
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f77875o.o1()) {
            arrayList.addAll(list);
        } else {
            for (ConfigBackupBean next : list) {
                if (!next.isGenerateFromDevice()) {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.isEmpty()) {
            td.a.f("Onboarding-handleBackupConfigResult -> invalid config data");
        } else if (arrayList.size() == 1) {
            ((ra) this.f21616j).f84972j.setVisibility(0);
            ((ra) this.f21616j).f84969g.setVisibility(8);
            ((ra) this.f21616j).f84971i.setEnabled(true);
            this.f76649r = (ConfigBackupBean) arrayList.get(0);
            a2((ConfigBackupBean) arrayList.get(0));
        } else {
            ((ra) this.f21616j).f84972j.setVisibility(8);
            ((ra) this.f21616j).f84969g.setVisibility(0);
            ((ra) this.f21616j).f84971i.setEnabled(false);
            Z1(arrayList);
        }
    }

    private void Q1(ConfigBackupSetResult configBackupSetResult, boolean z10) {
        this.f77876p.b().setAppLocalConfigImport(z10);
        this.f77876p.b().setConfigBackupBean(configBackupSetResult);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
        }
        A1(MeshConfigBackupSettingFragment.t2(configBackupSetResult, z10, this.f77876p));
        Y1(false);
    }

    private void R1() {
        T t10 = this.f21616j;
        g.x(((ra) t10).f84973k.f22378b, ((ra) t10).f84964b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f76650s == null) {
            this.f76650s = new c();
        }
        if (!this.f76650s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupConfirmFragment", "lambda$initView$0", new Object[]{view}))) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int T1(ConfigBackupBean configBackupBean, ConfigBackupBean configBackupBean2) {
        String str = "";
        String networkName = configBackupBean.getNetworkName() == null ? str : configBackupBean.getNetworkName();
        if (configBackupBean2.getNetworkName() != null) {
            str = configBackupBean2.getNetworkName();
        }
        if (!networkName.equalsIgnoreCase(str)) {
            return networkName.compareToIgnoreCase(str);
        }
        return Long.compare(configBackupBean2.getBackupTime(), configBackupBean.getBackupTime());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        ConfigBackupBean configBackupBean;
        if (this.f76650s == null) {
            this.f76650s = new c();
        }
        if (!this.f76650s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupConfirmFragment", "lambda$showMoreDeviceConfig$2", new Object[]{view})) && (configBackupBean = (ConfigBackupBean) view.getTag()) != null) {
            ((ra) this.f21616j).f84971i.setEnabled(true);
            this.f76649r = configBackupBean;
        }
    }

    @NonNull
    public static MeshConfigBackupConfirmFragment V1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshConfigBackupConfirmFragment meshConfigBackupConfirmFragment = new MeshConfigBackupConfirmFragment();
        meshConfigBackupConfirmFragment.setArguments(bundle);
        return meshConfigBackupConfirmFragment;
    }

    private void W1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.e();
        }
        M1();
    }

    private void X1() {
        A1(MeshConfigBackupErrorFragment.I1(MeshConfigBackupErrorFragment.f76653v));
        Y1(false);
    }

    private void Y1(boolean z10) {
        ((ra) this.f21616j).f84971i.setInProgress(z10);
        ((ra) this.f21616j).f84971i.setEnabled(!z10);
    }

    private void Z1(@NonNull List<ConfigBackupBean> list) {
        list.sort(new f());
        com.tplink.tpm5.component.quicksetup.adapter.b bVar = new com.tplink.tpm5.component.quicksetup.adapter.b(list);
        bVar.k(new g(this));
        bVar.setHasStableIds(true);
        ((ra) this.f21616j).f84970h.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((ra) this.f21616j).f84970h.setAdapter(bVar);
        ((ra) this.f21616j).f84964b.setText(R.string.onboarding_config_backup_restore_more_device_title);
    }

    private void a2(@NonNull ConfigBackupBean configBackupBean) {
        ((ra) this.f21616j).f84966d.setImageResource(OnboardingDeviceModel.fromCloudModelOrDefault(configBackupBean.getDeviceModel()).getDeviceLargeImageResource(configBackupBean.getDeviceColor()));
        ((ra) this.f21616j).f84968f.setText(configBackupBean.getNetworkName());
        ((ra) this.f21616j).f84967e.setText(configBackupBean.getDeviceMac());
        ((ra) this.f21616j).f84965c.setText(K1(configBackupBean.getBackupTime()));
        ((ra) this.f21616j).f84964b.setText(getString(R.string.onboarding_config_backup_restore_one_device_title, configBackupBean.getNetworkName()));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: I1 */
    public ra q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ra.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((ra) this.f21616j).f84973k.f22378b);
        if (S0()) {
            R1();
        }
        super.g1();
    }

    public boolean m() {
        return f.a(this);
    }

    /* access modifiers changed from: protected */
    public Class<t0> r1() {
        return t0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((ra) this.f21616j).f84971i.setEnabled(false);
        ((ra) this.f21616j).f84971i.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.b0().j(getViewLifecycleOwner(), new c(this));
        this.f77875o.c0().j(getViewLifecycleOwner(), new d(this));
        this.f77875o.a0().j(getViewLifecycleOwner(), new e(this));
    }
}
