package com.tplink.tpm5.component.quicksetup.view.re.step.powerguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.tb;
import sb.c;

public class MeshPoEPowerGuideFragment extends MeshOnboardingBaseFragment<tb, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f78366r;

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78366r == null) {
            this.f78366r = new c();
        }
        if (!this.f78366r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/powerguide/MeshPoEPowerGuideFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    @NonNull
    public static MeshPoEPowerGuideFragment F1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshPoEPowerGuideFragment meshPoEPowerGuideFragment = new MeshPoEPowerGuideFragment();
        meshPoEPowerGuideFragment.setArguments(bundle);
        return meshPoEPowerGuideFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public tb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return tb.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        B1();
        return true;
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
        j1(((tb) this.f21616j).f85484g.f22378b);
        ((tb) this.f21616j).f85479b.setOnClickListener(new a(this));
        T t10 = this.f21616j;
        g.x(((tb) t10).f85484g.f22378b, ((tb) t10).f85482e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
