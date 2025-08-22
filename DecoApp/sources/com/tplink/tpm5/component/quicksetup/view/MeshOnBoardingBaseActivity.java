package com.tplink.tpm5.component.quicksetup.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.flow.c;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.w4;

public abstract class MeshOnBoardingBaseActivity extends BaseMvvmActivity<w4> implements d<MeshOnboardingCriteria> {
    private static final String X = "MeshOnBoardingBaseActivity";
    protected static final String Y;
    protected static final String Z;
    protected t0 M;
    protected OnboardingDeviceModel P;
    protected MeshOnboardingAttachmentBean Q;
    protected c<MeshOnboardingCriteria> S;
    protected b<MeshOnboardingCriteria> W;

    static {
        String simpleName = MeshOnBoardingBaseActivity.class.getSimpleName();
        Y = simpleName + ".EXTRA_DEVICE_MODEL";
        Z = simpleName + ".EXTRA_DEVICE_ATTACH";
    }

    public void G(c<MeshOnboardingCriteria> cVar) {
        this.S = cVar;
    }

    public void Z(b<MeshOnboardingCriteria> bVar) {
        this.W = new b.C0509b(bVar).e(bVar.b()).d(bVar.a()).c();
        t0 t0Var = this.M;
        if (t0Var != null) {
            t0Var.J3(bVar.b());
        }
    }

    public void d() {
        b<MeshOnboardingCriteria> c10 = this.S.c(this, this.W, (OnboardingFlowControlState) null);
        this.W = c10;
        if (c10.a() == null) {
            finish();
        }
    }

    public void e() {
        if (B0().B0() > 0) {
            B0().r1();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        if (getIntent() != null) {
            Intent intent = getIntent();
            String str = Y;
            if (intent.hasExtra(str)) {
                this.P = (OnboardingDeviceModel) getIntent().getSerializableExtra(str);
            }
            Intent intent2 = getIntent();
            String str2 = Z;
            if (intent2.hasExtra(str2)) {
                this.Q = (MeshOnboardingAttachmentBean) getIntent().getSerializableExtra(str2);
            }
            j2();
            k2();
            this.W = l2();
            this.M = (t0) new w0((a1) this, (w0.b) new u0((FragmentActivity) this, this.W.b())).a(t0.class);
            m2();
        }
    }

    public void g(Fragment fragment, String str) {
        if (fragment != null) {
            FragmentManager B0 = B0();
            if (fragment instanceof TPModalBottomSheet) {
                ((TPModalBottomSheet) fragment).show(B0, str);
                return;
            }
            f0 u10 = B0.u();
            Fragment r02 = B0.r0(R.id.fragment_content_view);
            if (r02 != null && r02.isAdded()) {
                u10.y(r02);
            }
            (fragment.isAdded() ? u10.T(fragment) : u10.M(h2(), i2()).g(R.id.fragment_content_view, fragment, str).o(str)).r();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: g2 */
    public w4 t1(@Nullable Bundle bundle) {
        return w4.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public int h2() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int i2() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public abstract void j2();

    /* access modifiers changed from: protected */
    public abstract void k2();

    public void l() {
        b<MeshOnboardingCriteria> f10 = this.S.f(this, this.W, (OnboardingFlowControlState) null);
        this.W = f10;
        if (f10.a() == null) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public abstract b<MeshOnboardingCriteria> l2();

    /* access modifiers changed from: protected */
    public abstract void m2();

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
    }

    public void t() {
        b<MeshOnboardingCriteria> d10 = this.S.d(this, this.W, (OnboardingFlowControlState) null);
        this.W = d10;
        if (d10.a() == null) {
            finish();
        }
    }
}
