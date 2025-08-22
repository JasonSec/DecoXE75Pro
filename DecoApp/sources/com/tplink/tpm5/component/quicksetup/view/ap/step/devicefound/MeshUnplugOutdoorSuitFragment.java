package com.tplink.tpm5.component.quicksetup.view.ap.step.devicefound;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.oc;
import java.util.Objects;
import org.libpag.PAGView;
import sb.c;

public class MeshUnplugOutdoorSuitFragment extends MeshOnboardingBaseFragment<oc, a> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f76751s = "pag/onboarding/installguide/mesh_onboarding_unplug_outdoor.pag";

    /* renamed from: r  reason: collision with root package name */
    private c f76752r;

    private void F1() {
        this.f77875o.e3(MeshUnplugOutdoorSuitFragment.class.getName());
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    private void G1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshPoeSwitchSelectFragment.K1(this.f77876p), MeshPoeSwitchSelectFragment.class.getName());
        }
    }

    private void H1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshPlugIndoorSuitFragment.F1(this.f77876p), MeshPlugIndoorSuitFragment.class.getName());
        }
    }

    private void I1() {
        g.g(((oc) this.f21616j).f84179c).g();
        T t10 = this.f21616j;
        g.x(((oc) t10).f84183g.f22378b, ((oc) t10).f84180d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f76752r == null) {
            this.f76752r = new c();
        }
        if (!this.f76752r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshUnplugOutdoorSuitFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f77873m.isSupportPoESwitch()) {
                G1();
            } else {
                F1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f76752r == null) {
            this.f76752r = new c();
        }
        if (!this.f76752r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshUnplugOutdoorSuitFragment", "lambda$initView$1", new Object[]{view}))) {
            H1();
        }
    }

    @NonNull
    public static MeshUnplugOutdoorSuitFragment L1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.l(bundle, bVar);
        MeshUnplugOutdoorSuitFragment meshUnplugOutdoorSuitFragment = new MeshUnplugOutdoorSuitFragment();
        meshUnplugOutdoorSuitFragment.setArguments(bundle);
        return meshUnplugOutdoorSuitFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public oc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return oc.d(layoutInflater, viewGroup, false);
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
        j1(((oc) this.f21616j).f84183g.f22378b);
        ((oc) this.f21616j).f84183g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((oc) this.f21616j).f84183g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((oc) this.f21616j).f84179c.setOnClickListener(new m(this));
        ((oc) this.f21616j).f84181e.setComposition(ExtensionsKt.R(requireContext(), f76751s));
        ((oc) this.f21616j).f84181e.setRepeatCount(0);
        g7.b bVar = this.f21617k;
        PAGView pAGView = ((oc) this.f21616j).f84181e;
        Objects.requireNonNull(pAGView);
        bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        ((oc) this.f21616j).f84182f.setOnClickListener(new n(this));
        I1();
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
