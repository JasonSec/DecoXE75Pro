package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import com.tplink.apps.architecture.f;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.flow.c;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.n3;
import org.jetbrains.annotations.NotNull;

public class MeshInstallGuideFragment extends MeshOnboardingBaseFragment<n3, a> implements d<MeshOnboardingCriteria> {
    @NonNull
    public static MeshInstallGuideFragment D1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshInstallGuideFragment meshInstallGuideFragment = new MeshInstallGuideFragment();
        meshInstallGuideFragment.setArguments(bundle);
        return meshInstallGuideFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public n3 q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return n3.d(layoutInflater, viewGroup, false);
    }

    public void G(c<MeshOnboardingCriteria> cVar) {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(cVar);
        }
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
            (fragment.isAdded() ? u10.T(fragment) : u10.M(R.anim.slide_in, 0).g(R.id.content, fragment, str).o(str)).r();
        }
    }

    public void l() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    public boolean m() {
        return f.a(this);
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
        if (this.f77876p.b().isDefaultApModeSetup()) {
            this.f77875o.M2(EnumOperationMode.MODE_AP);
        } else {
            this.f77876p.b().setAppOnboardingMode(this.f77875o.Z());
            d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
            }
        }
        MeshInstallGuidePageFragment u12 = MeshInstallGuidePageFragment.u1(this.f77876p);
        u12.k0(this);
        g(u12, MeshInstallGuidePageFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
