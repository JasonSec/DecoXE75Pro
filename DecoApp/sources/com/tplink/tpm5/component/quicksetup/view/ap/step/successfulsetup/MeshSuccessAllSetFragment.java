package com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.qa;
import sb.c;
import sb.d;

public class MeshSuccessAllSetFragment extends MeshOnboardingBaseFragment<qa, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f77212r;

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f77212r == null) {
            this.f77212r = new c();
        }
        if (!this.f77212r.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/successfulsetup/MeshSuccessAllSetFragment", "lambda$initView$0", new Object[]{view}))) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true ^ this.f77875o.h1());
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, this.f77875o.h1());
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.y(Integer.valueOf(MeshOnboardingActivity.f76511y1), intent);
            }
        }
    }

    @NonNull
    public static MeshSuccessAllSetFragment F1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshSuccessAllSetFragment meshSuccessAllSetFragment = new MeshSuccessAllSetFragment();
        meshSuccessAllSetFragment.setArguments(bundle);
        return meshSuccessAllSetFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public qa q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return qa.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        int i10;
        ImageView imageView;
        j1(((qa) this.f21616j).f84707k.f22378b);
        ((qa) this.f21616j).f84704h.setText(R.string.onboarding_you_are_all_set);
        ((qa) this.f21616j).f84700d.setVisibility(8);
        ((qa) this.f21616j).f84703g.setOnClickListener(new f(this));
        ((qa) this.f21616j).f84705i.setVisibility(8);
        ((qa) this.f21616j).f84698b.setVisibility(0);
        if (OnboardingStep.SUCCESSFUL_SUIT_SETUP.equals(this.f77876p.a())) {
            imageView = ((qa) this.f21616j).f84698b;
            i10 = R.mipmap.ill_onboarding_suit_all_set;
        } else {
            imageView = ((qa) this.f21616j).f84698b;
            i10 = R.drawable.svg_all_set_success;
        }
        imageView.setImageResource(i10);
        T t10 = this.f21616j;
        g.x(((qa) t10).f84707k.f22378b, ((qa) t10).f84704h);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
