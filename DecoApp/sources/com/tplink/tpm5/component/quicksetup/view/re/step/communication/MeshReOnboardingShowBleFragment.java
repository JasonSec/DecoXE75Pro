package com.tplink.tpm5.component.quicksetup.view.re.step.communication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.c0;
import gk.qb;
import sb.c;
import sb.d;

public class MeshReOnboardingShowBleFragment extends MeshOnboardingBaseFragment<qb, c0> {

    /* renamed from: r  reason: collision with root package name */
    private c f78287r;

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78287r == null) {
            this.f78287r = new c();
        }
        if (!this.f78287r.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/communication/MeshReOnboardingShowBleFragment", "lambda$initView$0", new Object[]{view}))) {
            ((c0) this.f77872l).P();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78287r == null) {
            this.f78287r = new c();
        }
        if (!this.f78287r.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/communication/MeshReOnboardingShowBleFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.e();
            ((c0) this.f77872l).p0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78287r == null) {
            this.f78287r = new c();
        }
        if (!this.f78287r.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/communication/MeshReOnboardingShowBleFragment", "lambda$initView$2", new Object[]{view}))) {
            s1();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public qb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return qb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<c0> r1() {
        return c0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((qb) this.f21616j).f84715h.f22378b);
        ((qb) this.f21616j).f84715h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((qb) this.f21616j).f84715h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((qb) this.f21616j).f84713f.setOnClickListener(new h(this));
        ((qb) this.f21616j).f84716i.setOnClickListener(new i(this));
        ((qb) this.f21616j).f84712e.setOnClickListener(new j(this));
        g.g(((qb) this.f21616j).f84714g).t();
        T t10 = this.f21616j;
        g.x(((qb) t10).f84715h.f22378b, ((qb) t10).f84714g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
