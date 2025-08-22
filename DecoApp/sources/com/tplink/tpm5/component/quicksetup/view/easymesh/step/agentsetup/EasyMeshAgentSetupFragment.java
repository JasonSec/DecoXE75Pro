package com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentsetup;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshAgentBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshState;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshWifiConnectFailedFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.o;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import td.a;

public class EasyMeshAgentSetupFragment extends MeshOnboardingNetBaseFragment<yb, o> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78046t = "pag/onboarding/easymesh/easy_mesh_agent_setup.pag";

    private void U2(@NonNull QsEasyMeshAgentBean qsEasyMeshAgentBean) {
        d3(qsEasyMeshAgentBean.isNotSupportEasyMeshError() ? 3 : qsEasyMeshAgentBean.isSetupFailedError() ? 2 : 1);
    }

    private void V2() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public void W2(String str) {
        if (str != null) {
            a.g("easy_mesh_agent_error", str);
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2037935840:
                    if (str.equals(j.f75282d)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1957422987:
                    if (str.equals(t0.M5)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1723770409:
                    if (str.equals(j.f75287i)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -306531264:
                    if (str.equals("ERROR_CODE_LOCATION_OFF")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 878721494:
                    if (str.equals("ERROR_CODE_NO_LOCATION_PERMISSION")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    M2();
                    return;
                case 1:
                    H2();
                    return;
                case 2:
                    MeshWifiConnectFailedFragment k32 = MeshWifiConnectFailedFragment.k3(((o) this.f77872l).u(), "");
                    k32.l3(new h(this));
                    d<MeshOnboardingCriteria> dVar = this.f77877q;
                    if (dVar != null) {
                        dVar.g(k32, k32.getClass().getSimpleName());
                        return;
                    }
                    return;
                case 3:
                    I2();
                    return;
                case 4:
                    A2();
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2() {
        this.f77875o.y3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            this.f77875o.u3();
            ((o) this.f77872l).x();
            return;
        }
        d3(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(QsEasyMeshAgentBean qsEasyMeshAgentBean) {
        if (qsEasyMeshAgentBean == null) {
            this.f77875o.y3(false);
        } else if (!QsEasyMeshState.ACCESSED.equals(qsEasyMeshAgentBean.getAccessState()) || !qsEasyMeshAgentBean.isSetupSuccess()) {
            U2(qsEasyMeshAgentBean);
        } else {
            V2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            ((o) this.f77872l).D(this.f77875o.B0());
            ((o) this.f77872l).x();
        }
    }

    @NonNull
    public static EasyMeshAgentSetupFragment b3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshAgentSetupFragment easyMeshAgentSetupFragment = new EasyMeshAgentSetupFragment();
        easyMeshAgentSetupFragment.setArguments(bundle);
        return easyMeshAgentSetupFragment;
    }

    private void c3() {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), f78046t);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f77876p.b().getDeviceModel().getCategoryImageResource(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor()))));
            ((yb) this.f28066b).f86660e.setComposition(R);
            ((yb) this.f28066b).f86660e.setRepeatCount(0);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((yb) this.f28066b).f86660e;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        }
    }

    private void d3(int i10) {
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshAgentSetupFailedFragment.J1(i10), EasyMeshAgentSetupFailedFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.E1;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: T2 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (S0()) {
            c3();
            ((o) this.f77872l).U();
        } else if (this.f77875o.K1()) {
            this.f77875o.Z0();
        } else {
            this.f77875o.u3();
            ((o) this.f77872l).x();
        }
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((yb) this.f21616j).f86657b.setText(R.string.easy_mesh_agent_add_deco_to_easy_mesh_network);
        ((yb) this.f21616j).f86659d.setText(R.string.easy_mesh_setup_look_for_device_tip1);
        ((yb) this.f21616j).f86659d.setVisibility(0);
        T t10 = this.f21616j;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((o) this.f77872l).B().j(getViewLifecycleOwner(), new d(this));
        ((o) this.f77872l).A().j(getViewLifecycleOwner(), new e(this));
        this.f77875o.p0().j(getViewLifecycleOwner(), new f(this));
        this.f77875o.J0().j(getViewLifecycleOwner(), new g(this));
    }
}
