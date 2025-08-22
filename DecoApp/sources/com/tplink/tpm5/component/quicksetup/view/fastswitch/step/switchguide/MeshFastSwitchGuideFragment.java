package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.switchguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.flow.c;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.tss.flow.e;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.n3;

public class MeshFastSwitchGuideFragment extends MeshOnboardingBaseFragment<n3, a> implements d<MeshOnboardingCriteria> {
    @NonNull
    public static MeshFastSwitchGuideFragment D1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchGuideFragment meshFastSwitchGuideFragment = new MeshFastSwitchGuideFragment();
        meshFastSwitchGuideFragment.setArguments(bundle);
        return meshFastSwitchGuideFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public n3 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return n3.d(layoutInflater, viewGroup, false);
    }

    public void G(c<MeshOnboardingCriteria> cVar) {
    }

    public void Z(b<MeshOnboardingCriteria> bVar) {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(bVar);
        }
    }

    public void d() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.d();
        }
    }

    public void e() {
        getChildFragmentManager().v1();
    }

    public void g(Fragment fragment, String str) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (fragment != null) {
            if (fragment instanceof TPModalBottomSheet) {
                ((TPModalBottomSheet) fragment).show(childFragmentManager, str);
                return;
            }
            f0 u10 = childFragmentManager.u();
            Fragment r02 = childFragmentManager.r0(R.id.content);
            if (r02 != null && r02.isAdded()) {
                u10.y(r02);
            }
            (fragment.isAdded() ? u10.T(fragment) : u10.g(R.id.content, fragment, str).o(str)).r();
        }
    }

    public void l() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    public void s() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.s();
        }
    }

    public void t() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.t();
        }
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(this.f77876p.b().isTssV2Setup() ? new e() : new com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b());
        }
        MeshFastSwitchGuidePageFragment y12 = MeshFastSwitchGuidePageFragment.y1(this.f77875o.w1(), this.f77876p.b().getTssDeviceList() == null ? 0 : this.f77876p.b().getTssDeviceList().size());
        y12.k0(this);
        g(y12, MeshFastSwitchGuidePageFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
