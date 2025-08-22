package com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentbind;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshShowWiFiInfoFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshAPRebootFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.o;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class EasyMeshAgentBindFragment extends MeshOnboardingBaseFragment<yb, o> {

    /* renamed from: r  reason: collision with root package name */
    private static final String f78019r = "pag/onboarding/softap/mesh_onboarding_device_communication.pag";

    /* renamed from: s  reason: collision with root package name */
    private static final String f78020s = "pag/onboarding/softap/mesh_onboarding_search_device_success.pag";

    private void H1(int i10) {
        if (this.f77877q != null) {
            MeshAPRebootFragment L1 = MeshAPRebootFragment.L1(i10, this.f77876p);
            this.f77877q.g(L1, L1.getClass().getSimpleName());
        }
    }

    private void I1() {
        if (this.f77877q != null) {
            MeshShowWiFiInfoFragment k32 = MeshShowWiFiInfoFragment.k3(this.f77876p);
            this.f77877q.g(k32, k32.getClass().getSimpleName());
        }
    }

    private void J1(QsMasterResult qsMasterResult) {
        this.f77875o.q3();
        this.f77875o.S();
        this.f77875o.G2(qsMasterResult);
        this.f77876p.b().setMasterResult(qsMasterResult);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(QsMasterResult qsMasterResult) {
        H1(qsMasterResult.getRebootTime().intValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(QsMasterResult qsMasterResult) {
        if (qsMasterResult == null) {
            Q1();
            return;
        }
        J1(qsMasterResult);
        if (qsMasterResult.getRebootTime() == null || qsMasterResult.getRebootTime().intValue() <= 0) {
            I1();
            return;
        }
        P1(f78020s);
        ((yb) this.f28066b).f86657b.setText(R.string.easy_mesh_agent_reboot_tip);
        this.f21617k.postDelayed(new a(this, qsMasterResult), 3000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        ((o) this.f77872l).q(this.f77876p.b().getMeshInfoBean(), this.f77876p.b().getNickNameBean());
        meshTemplateErrorPageFragment.z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    @NonNull
    public static EasyMeshAgentBindFragment O1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshAgentBindFragment easyMeshAgentBindFragment = new EasyMeshAgentBindFragment();
        easyMeshAgentBindFragment.setArguments(bundle);
        return easyMeshAgentBindFragment;
    }

    private void P1(String str) {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), str);
            boolean equals = f78020s.equals(str);
            boolean equals2 = f78020s.equals(str);
            R.replaceImage(equals ? 1 : 0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f77876p.b().getDeviceModel().getCategoryImageResource(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor()))));
            ((yb) this.f28066b).f86660e.setComposition(R);
            ((yb) this.f28066b).f86660e.setRepeatCount(equals2 ? 1 : 0);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((yb) this.f28066b).f86660e;
            Objects.requireNonNull(pAGView);
            bVar.post(new a(pAGView));
        }
    }

    private void Q1() {
        A1(new MeshTemplateErrorPageFragment.a().x(getString(R.string.mesh_onboarding_create_wifi_failed_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.mesh_onboarding_create_wifi_failed_tip_1)).n(getString(R.string.mesh_onboarding_create_wifi_failed_tip_2)).p(getString(R.string.mesh_onboarding_create_wifi_failed_note)).z(getString(R.string.common_try_again), new b(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new c(this)).a());
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.F1;
    }

    /* access modifiers changed from: protected */
    public void h1() {
        if (getContext() != null) {
            P1(f78019r);
        }
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((o) this.f77872l).q(this.f77876p.b().getMeshInfoBean(), this.f77876p.b().getNickNameBean());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((yb) this.f21616j).f86657b.setText(R.string.fast_switch_config_title);
        T t10 = this.f21616j;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((o) this.f77872l).v().j(getViewLifecycleOwner(), new d(this));
    }
}
