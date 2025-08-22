package com.tplink.tpm5.component.quicksetup.view.easymesh.step.prepare;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.za;
import sb.c;
import sb.d;

public class MeshDeviceLedGuideFragment extends MeshOnboardingBaseFragment<za, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f78103r;

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f78103r == null) {
            this.f78103r = new c();
        }
        if (!this.f78103r.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/prepare/MeshDeviceLedGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            new LedGuideTipFragment().show(getChildFragmentManager(), LedGuideTipFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78103r == null) {
            this.f78103r = new c();
        }
        if (!this.f78103r.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/prepare/MeshDeviceLedGuideFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    @NonNull
    public static MeshDeviceLedGuideFragment H1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshDeviceLedGuideFragment meshDeviceLedGuideFragment = new MeshDeviceLedGuideFragment();
        meshDeviceLedGuideFragment.setArguments(bundle);
        return meshDeviceLedGuideFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: E1 */
    public za q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return za.d(layoutInflater, viewGroup, false);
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
        j1(((za) this.f21616j).f86879l.f22378b);
        ((za) this.f21616j).f86877j.setOnClickListener(new e(this));
        ((za) this.f28066b).f86869b.setImageResource(this.f77873m.getDeviceLedOffResource());
        ((za) this.f28066b).f86872e.setImageResource(this.f77873m.getDeviceLedDotResource());
        ((za) this.f28066b).f86872e.setAnimation(AnimationUtils.loadAnimation(((za) this.f28066b).f86872e.getContext(), R.anim.alpha_from_zero_to_one));
        ((za) this.f21616j).f86878k.setOnClickListener(new f(this));
        g.g(((za) this.f21616j).f86877j).g();
        T t10 = this.f21616j;
        g.x(((za) t10).f86879l.f22378b, ((za) t10).f86873f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
