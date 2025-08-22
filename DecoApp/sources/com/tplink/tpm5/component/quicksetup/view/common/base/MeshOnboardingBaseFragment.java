package com.tplink.tpm5.component.quicksetup.view.common.base;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import t1.c;

public abstract class MeshOnboardingBaseFragment<T extends c, V extends a> extends BaseFragment<T> {
    /* access modifiers changed from: protected */

    /* renamed from: l  reason: collision with root package name */
    public V f77872l;

    /* renamed from: m  reason: collision with root package name */
    protected OnboardingDeviceModel f77873m;

    /* renamed from: n  reason: collision with root package name */
    protected EnumOperationMode f77874n;

    /* renamed from: o  reason: collision with root package name */
    protected t0 f77875o;

    /* renamed from: p  reason: collision with root package name */
    protected b<MeshOnboardingCriteria> f77876p;
    /* access modifiers changed from: protected */

    /* renamed from: q  reason: collision with root package name */
    public d<MeshOnboardingCriteria> f77877q;

    private void v1() {
        u0 u0Var;
        a1 a1Var;
        if (getActivity() == null || !w1()) {
            u0Var = this.f77876p == null ? new u0((Fragment) this) : new u0((Fragment) this, this.f77876p.b());
            a1Var = this;
        } else {
            a1Var = getActivity();
            u0Var = this.f77876p == null ? new u0(getActivity()) : new u0(getActivity(), this.f77876p.b());
        }
        this.f77875o = (t0) new w0(a1Var, (w0.b) u0Var).a(t0.class);
        if (r1() != null) {
            this.f77872l = (a) new w0(a1Var, (w0.b) u0Var).a(r1());
        }
        this.f77875o.Q2(true);
        this.f77875o.k3(L0());
        this.f77875o.N0().j(getViewLifecycleOwner(), new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(QsNegotiationResult qsNegotiationResult) {
        if (qsNegotiationResult != null && this.f77876p.b().getMeshInfoBean() != null) {
            this.f77876p.b().getMeshInfoBean().setNegotiationResult(qsNegotiationResult);
        }
    }

    /* access modifiers changed from: protected */
    public void A1(Fragment fragment) {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null && fragment != null) {
            dVar.g(fragment, fragment.getClass().getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void B1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.t();
        }
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return getClass().getSimpleName();
    }

    /* access modifiers changed from: protected */
    public void h() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.d();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        if (bundle == null) {
            bundle = getArguments();
        }
        y1(bundle);
        v1();
        z1();
        t1();
        u1();
    }

    public boolean m() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar == null) {
            return super.m();
        }
        dVar.s();
        return true;
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof d) {
            this.f77877q = (d) context;
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menu.clear();
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        b<MeshOnboardingCriteria> bVar = this.f77876p;
        if (bVar != null) {
            com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        }
    }

    /* access modifiers changed from: protected */
    public void p() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.s();
        }
    }

    /* access modifiers changed from: protected */
    public void p0() {
    }

    /* access modifiers changed from: protected */
    public void p1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.e();
        }
    }

    /* access modifiers changed from: protected */
    public int q1() {
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        return onboardingDeviceModel == null ? R.mipmap.ic_common_category_image : onboardingDeviceModel.getCategoryDeviceRes();
    }

    /* access modifiers changed from: protected */
    public abstract Class<V> r1();

    /* access modifiers changed from: protected */
    public void s1() {
        if (getActivity() != null) {
            FeedBackWebActivity.g4(getActivity());
        }
    }

    /* access modifiers changed from: protected */
    public abstract void t1();

    /* access modifiers changed from: protected */
    public abstract void u1();

    /* access modifiers changed from: protected */
    public boolean w1() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void y1(Bundle bundle) {
        b<MeshOnboardingCriteria> e10 = com.tplink.tpm5.component.onboarding.content.b.e(bundle, MeshOnboardingCriteria.class);
        this.f77876p = e10;
        if (e10 != null) {
            this.f77873m = e10.b().getDeviceModel();
            this.f77874n = this.f77876p.b().getAppOnboardingMode();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void z1();
}
